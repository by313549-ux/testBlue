package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* loaded from: classes.dex */
public class HC128Engine implements StreamCipher {
    private boolean initialised;
    private byte[] iv;
    private byte[] key;

    /* renamed from: p  reason: collision with root package name */
    private int[] f9183p = new int[512];

    /* renamed from: q  reason: collision with root package name */
    private int[] f9184q = new int[512];
    private int cnt = 0;
    private byte[] buf = new byte[4];
    private int idx = 0;

    private static int dim(int i8, int i9) {
        return mod512(i8 - i9);
    }

    private static int f1(int i8) {
        return (i8 >>> 3) ^ (rotateRight(i8, 7) ^ rotateRight(i8, 18));
    }

    private static int f2(int i8) {
        return (i8 >>> 10) ^ (rotateRight(i8, 17) ^ rotateRight(i8, 19));
    }

    private int g1(int i8, int i9, int i10) {
        return (rotateRight(i8, 10) ^ rotateRight(i10, 23)) + rotateRight(i9, 8);
    }

    private int g2(int i8, int i9, int i10) {
        return (rotateLeft(i8, 10) ^ rotateLeft(i10, 23)) + rotateLeft(i9, 8);
    }

    private byte getByte() {
        if (this.idx == 0) {
            int step = step();
            byte[] bArr = this.buf;
            bArr[0] = (byte) (step & 255);
            int i8 = step >> 8;
            bArr[1] = (byte) (i8 & 255);
            int i9 = i8 >> 8;
            bArr[2] = (byte) (i9 & 255);
            bArr[3] = (byte) ((i9 >> 8) & 255);
        }
        byte[] bArr2 = this.buf;
        int i10 = this.idx;
        byte b8 = bArr2[i10];
        this.idx = 3 & (i10 + 1);
        return b8;
    }

    private int h1(int i8) {
        int[] iArr = this.f9184q;
        return iArr[i8 & 255] + iArr[((i8 >> 16) & 255) + 256];
    }

    private int h2(int i8) {
        int[] iArr = this.f9183p;
        return iArr[i8 & 255] + iArr[((i8 >> 16) & 255) + 256];
    }

    private void init() {
        if (this.key.length == 16) {
            this.idx = 0;
            this.cnt = 0;
            int[] iArr = new int[1280];
            for (int i8 = 0; i8 < 16; i8++) {
                int i9 = i8 >> 2;
                iArr[i9] = ((this.key[i8] & 255) << ((i8 & 3) * 8)) | iArr[i9];
            }
            System.arraycopy(iArr, 0, iArr, 4, 4);
            int i10 = 0;
            while (true) {
                byte[] bArr = this.iv;
                if (i10 >= bArr.length || i10 >= 16) {
                    break;
                }
                int i11 = (i10 >> 2) + 8;
                iArr[i11] = ((bArr[i10] & 255) << ((i10 & 3) * 8)) | iArr[i11];
                i10++;
            }
            System.arraycopy(iArr, 8, iArr, 12, 4);
            for (int i12 = 16; i12 < 1280; i12++) {
                iArr[i12] = f2(iArr[i12 - 2]) + iArr[i12 - 7] + f1(iArr[i12 - 15]) + iArr[i12 - 16] + i12;
            }
            System.arraycopy(iArr, 256, this.f9183p, 0, 512);
            System.arraycopy(iArr, 768, this.f9184q, 0, 512);
            for (int i13 = 0; i13 < 512; i13++) {
                this.f9183p[i13] = step();
            }
            for (int i14 = 0; i14 < 512; i14++) {
                this.f9184q[i14] = step();
            }
            this.cnt = 0;
            return;
        }
        throw new IllegalArgumentException("The key must be 128 bits long");
    }

    private static int mod1024(int i8) {
        return i8 & 1023;
    }

    private static int mod512(int i8) {
        return i8 & 511;
    }

    private static int rotateLeft(int i8, int i9) {
        return (i8 >>> (-i9)) | (i8 << i9);
    }

    private static int rotateRight(int i8, int i9) {
        return (i8 << (-i9)) | (i8 >>> i9);
    }

    private int step() {
        int i8;
        int i9;
        int mod512 = mod512(this.cnt);
        if (this.cnt < 512) {
            int[] iArr = this.f9183p;
            iArr[mod512] = iArr[mod512] + g1(iArr[dim(mod512, 3)], this.f9183p[dim(mod512, 10)], this.f9183p[dim(mod512, 511)]);
            i8 = h1(this.f9183p[dim(mod512, 12)]);
            i9 = this.f9183p[mod512];
        } else {
            int[] iArr2 = this.f9184q;
            iArr2[mod512] = iArr2[mod512] + g2(iArr2[dim(mod512, 3)], this.f9184q[dim(mod512, 10)], this.f9184q[dim(mod512, 511)]);
            i8 = h2(this.f9184q[dim(mod512, 12)]);
            i9 = this.f9184q[mod512];
        }
        int i10 = i9 ^ i8;
        this.cnt = mod1024(this.cnt + 1);
        return i10;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "HC-128";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        CipherParameters cipherParameters2;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.iv = parametersWithIV.getIV();
            cipherParameters2 = parametersWithIV.getParameters();
        } else {
            this.iv = new byte[0];
            cipherParameters2 = cipherParameters;
        }
        if (cipherParameters2 instanceof KeyParameter) {
            this.key = ((KeyParameter) cipherParameters2).getKey();
            init();
            this.initialised = true;
            return;
        }
        throw new IllegalArgumentException("Invalid parameter passed to HC128 init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (!this.initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i10 + i9 <= bArr2.length) {
            for (int i11 = 0; i11 < i9; i11++) {
                bArr2[i10 + i11] = (byte) (bArr[i8 + i11] ^ getByte());
            }
            return i9;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        init();
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b8) {
        return (byte) (b8 ^ getByte());
    }
}
