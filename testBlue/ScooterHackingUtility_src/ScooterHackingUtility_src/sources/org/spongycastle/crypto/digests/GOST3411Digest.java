package org.spongycastle.crypto.digests;

import java.lang.reflect.Array;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.crypto.engines.GOST28147Engine;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithSBox;
import v6.a;
import v6.e;
import v6.g;

/* loaded from: classes.dex */
public class GOST3411Digest implements ExtendedDigest, e {
    private static final byte[] C2 = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};
    private static final int DIGEST_LENGTH = 32;
    private byte[][] C;
    private byte[] H;
    private byte[] K;
    private byte[] L;
    private byte[] M;
    byte[] S;
    private byte[] Sum;
    byte[] U;
    byte[] V;
    byte[] W;

    /* renamed from: a  reason: collision with root package name */
    byte[] f9149a;
    private long byteCount;
    private BlockCipher cipher;
    private byte[] sBox;
    short[] wS;
    short[] w_S;
    private byte[] xBuf;
    private int xBufOff;

    public GOST3411Digest() {
        this.H = new byte[32];
        this.L = new byte[32];
        this.M = new byte[32];
        this.Sum = new byte[32];
        this.C = (byte[][]) Array.newInstance(byte.class, 4, 32);
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.K = new byte[32];
        this.f9149a = new byte[8];
        this.wS = new short[16];
        this.w_S = new short[16];
        this.S = new byte[32];
        this.U = new byte[32];
        this.V = new byte[32];
        this.W = new byte[32];
        byte[] sBox = GOST28147Engine.getSBox("D-A");
        this.sBox = sBox;
        this.cipher.init(true, new ParametersWithSBox(null, sBox));
        reset();
    }

    public GOST3411Digest(GOST3411Digest gOST3411Digest) {
        this.H = new byte[32];
        this.L = new byte[32];
        this.M = new byte[32];
        this.Sum = new byte[32];
        this.C = (byte[][]) Array.newInstance(byte.class, 4, 32);
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.K = new byte[32];
        this.f9149a = new byte[8];
        this.wS = new short[16];
        this.w_S = new short[16];
        this.S = new byte[32];
        this.U = new byte[32];
        this.V = new byte[32];
        this.W = new byte[32];
        reset(gOST3411Digest);
    }

    public GOST3411Digest(byte[] bArr) {
        this.H = new byte[32];
        this.L = new byte[32];
        this.M = new byte[32];
        this.Sum = new byte[32];
        this.C = (byte[][]) Array.newInstance(byte.class, 4, 32);
        this.xBuf = new byte[32];
        this.cipher = new GOST28147Engine();
        this.K = new byte[32];
        this.f9149a = new byte[8];
        this.wS = new short[16];
        this.w_S = new short[16];
        this.S = new byte[32];
        this.U = new byte[32];
        this.V = new byte[32];
        this.W = new byte[32];
        byte[] e8 = a.e(bArr);
        this.sBox = e8;
        this.cipher.init(true, new ParametersWithSBox(null, e8));
        reset();
    }

    private byte[] A(byte[] bArr) {
        for (int i8 = 0; i8 < 8; i8++) {
            this.f9149a[i8] = (byte) (bArr[i8] ^ bArr[i8 + 8]);
        }
        System.arraycopy(bArr, 8, bArr, 0, 24);
        System.arraycopy(this.f9149a, 0, bArr, 24, 8);
        return bArr;
    }

    private void E(byte[] bArr, byte[] bArr2, int i8, byte[] bArr3, int i9) {
        this.cipher.init(true, new KeyParameter(bArr));
        this.cipher.processBlock(bArr3, i9, bArr2, i8);
    }

    private byte[] P(byte[] bArr) {
        for (int i8 = 0; i8 < 8; i8++) {
            byte[] bArr2 = this.K;
            int i9 = i8 * 4;
            bArr2[i9] = bArr[i8];
            bArr2[i9 + 1] = bArr[i8 + 8];
            bArr2[i9 + 2] = bArr[i8 + 16];
            bArr2[i9 + 3] = bArr[i8 + 24];
        }
        return this.K;
    }

    private void cpyBytesToShort(byte[] bArr, short[] sArr) {
        for (int i8 = 0; i8 < bArr.length / 2; i8++) {
            int i9 = i8 * 2;
            sArr[i8] = (short) ((bArr[i9] & 255) | ((bArr[i9 + 1] << 8) & 65280));
        }
    }

    private void cpyShortToBytes(short[] sArr, byte[] bArr) {
        for (int i8 = 0; i8 < bArr.length / 2; i8++) {
            int i9 = i8 * 2;
            bArr[i9 + 1] = (byte) (sArr[i8] >> 8);
            bArr[i9] = (byte) sArr[i8];
        }
    }

    private void finish() {
        g.r(this.byteCount * 8, this.L, 0);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        processBlock(this.L, 0);
        processBlock(this.Sum, 0);
    }

    private void fw(byte[] bArr) {
        cpyBytesToShort(bArr, this.wS);
        short[] sArr = this.w_S;
        short[] sArr2 = this.wS;
        sArr[15] = (short) (((((sArr2[0] ^ sArr2[1]) ^ sArr2[2]) ^ sArr2[3]) ^ sArr2[12]) ^ sArr2[15]);
        System.arraycopy(sArr2, 1, sArr, 0, 15);
        cpyShortToBytes(this.w_S, bArr);
    }

    private void sumByteArray(byte[] bArr) {
        int i8 = 0;
        int i9 = 0;
        while (true) {
            byte[] bArr2 = this.Sum;
            if (i8 != bArr2.length) {
                int i10 = (bArr2[i8] & 255) + (bArr[i8] & 255) + i9;
                bArr2[i8] = (byte) i10;
                i9 = i10 >>> 8;
                i8++;
            } else {
                return;
            }
        }
    }

    @Override // v6.e
    public e copy() {
        return new GOST3411Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        finish();
        byte[] bArr2 = this.H;
        System.arraycopy(bArr2, 0, bArr, i8, bArr2.length);
        reset();
        return 32;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "GOST3411";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 32;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    protected void processBlock(byte[] bArr, int i8) {
        System.arraycopy(bArr, i8, this.M, 0, 32);
        System.arraycopy(this.H, 0, this.U, 0, 32);
        System.arraycopy(this.M, 0, this.V, 0, 32);
        for (int i9 = 0; i9 < 32; i9++) {
            this.W[i9] = (byte) (this.U[i9] ^ this.V[i9]);
        }
        E(P(this.W), this.S, 0, this.H, 0);
        for (int i10 = 1; i10 < 4; i10++) {
            byte[] A = A(this.U);
            for (int i11 = 0; i11 < 32; i11++) {
                this.U[i11] = (byte) (A[i11] ^ this.C[i10][i11]);
            }
            this.V = A(A(this.V));
            for (int i12 = 0; i12 < 32; i12++) {
                this.W[i12] = (byte) (this.U[i12] ^ this.V[i12]);
            }
            int i13 = i10 * 8;
            E(P(this.W), this.S, i13, this.H, i13);
        }
        for (int i14 = 0; i14 < 12; i14++) {
            fw(this.S);
        }
        for (int i15 = 0; i15 < 32; i15++) {
            byte[] bArr2 = this.S;
            bArr2[i15] = (byte) (bArr2[i15] ^ this.M[i15]);
        }
        fw(this.S);
        for (int i16 = 0; i16 < 32; i16++) {
            byte[] bArr3 = this.S;
            bArr3[i16] = (byte) (this.H[i16] ^ bArr3[i16]);
        }
        for (int i17 = 0; i17 < 61; i17++) {
            fw(this.S);
        }
        byte[] bArr4 = this.S;
        byte[] bArr5 = this.H;
        System.arraycopy(bArr4, 0, bArr5, 0, bArr5.length);
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.byteCount = 0L;
        this.xBufOff = 0;
        int i8 = 0;
        while (true) {
            byte[] bArr = this.H;
            if (i8 >= bArr.length) {
                break;
            }
            bArr[i8] = 0;
            i8++;
        }
        int i9 = 0;
        while (true) {
            byte[] bArr2 = this.L;
            if (i9 >= bArr2.length) {
                break;
            }
            bArr2[i9] = 0;
            i9++;
        }
        int i10 = 0;
        while (true) {
            byte[] bArr3 = this.M;
            if (i10 >= bArr3.length) {
                break;
            }
            bArr3[i10] = 0;
            i10++;
        }
        int i11 = 0;
        while (true) {
            byte[][] bArr4 = this.C;
            if (i11 >= bArr4[1].length) {
                break;
            }
            bArr4[1][i11] = 0;
            i11++;
        }
        int i12 = 0;
        while (true) {
            byte[][] bArr5 = this.C;
            if (i12 >= bArr5[3].length) {
                break;
            }
            bArr5[3][i12] = 0;
            i12++;
        }
        int i13 = 0;
        while (true) {
            byte[] bArr6 = this.Sum;
            if (i13 >= bArr6.length) {
                break;
            }
            bArr6[i13] = 0;
            i13++;
        }
        int i14 = 0;
        while (true) {
            byte[] bArr7 = this.xBuf;
            if (i14 < bArr7.length) {
                bArr7[i14] = 0;
                i14++;
            } else {
                byte[] bArr8 = C2;
                System.arraycopy(bArr8, 0, this.C[2], 0, bArr8.length);
                return;
            }
        }
    }

    @Override // v6.e
    public void reset(e eVar) {
        GOST3411Digest gOST3411Digest = (GOST3411Digest) eVar;
        byte[] bArr = gOST3411Digest.sBox;
        this.sBox = bArr;
        this.cipher.init(true, new ParametersWithSBox(null, bArr));
        reset();
        byte[] bArr2 = gOST3411Digest.H;
        System.arraycopy(bArr2, 0, this.H, 0, bArr2.length);
        byte[] bArr3 = gOST3411Digest.L;
        System.arraycopy(bArr3, 0, this.L, 0, bArr3.length);
        byte[] bArr4 = gOST3411Digest.M;
        System.arraycopy(bArr4, 0, this.M, 0, bArr4.length);
        byte[] bArr5 = gOST3411Digest.Sum;
        System.arraycopy(bArr5, 0, this.Sum, 0, bArr5.length);
        byte[][] bArr6 = gOST3411Digest.C;
        System.arraycopy(bArr6[1], 0, this.C[1], 0, bArr6[1].length);
        byte[][] bArr7 = gOST3411Digest.C;
        System.arraycopy(bArr7[2], 0, this.C[2], 0, bArr7[2].length);
        byte[][] bArr8 = gOST3411Digest.C;
        System.arraycopy(bArr8[3], 0, this.C[3], 0, bArr8[3].length);
        byte[] bArr9 = gOST3411Digest.xBuf;
        System.arraycopy(bArr9, 0, this.xBuf, 0, bArr9.length);
        this.xBufOff = gOST3411Digest.xBufOff;
        this.byteCount = gOST3411Digest.byteCount;
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        byte[] bArr = this.xBuf;
        int i8 = this.xBufOff;
        int i9 = i8 + 1;
        this.xBufOff = i9;
        bArr[i8] = b8;
        if (i9 == bArr.length) {
            sumByteArray(bArr);
            processBlock(this.xBuf, 0);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        while (this.xBufOff != 0 && i9 > 0) {
            update(bArr[i8]);
            i8++;
            i9--;
        }
        while (true) {
            byte[] bArr2 = this.xBuf;
            if (i9 > bArr2.length) {
                System.arraycopy(bArr, i8, bArr2, 0, bArr2.length);
                sumByteArray(this.xBuf);
                processBlock(this.xBuf, 0);
                byte[] bArr3 = this.xBuf;
                i8 += bArr3.length;
                i9 -= bArr3.length;
                this.byteCount += bArr3.length;
            }
        }
        while (i9 > 0) {
            update(bArr[i8]);
            i8++;
            i9--;
        }
    }
}
