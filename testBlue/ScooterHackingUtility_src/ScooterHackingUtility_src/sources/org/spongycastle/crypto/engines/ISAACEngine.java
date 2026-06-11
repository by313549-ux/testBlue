package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;
import v6.g;

/* loaded from: classes.dex */
public class ISAACEngine implements StreamCipher {
    private final int sizeL = 8;
    private final int stateArraySize = 256;
    private int[] engineState = null;
    private int[] results = null;

    /* renamed from: a  reason: collision with root package name */
    private int f9187a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f9188b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f9189c = 0;
    private int index = 0;
    private byte[] keyStream = new byte[1024];
    private byte[] workingKey = null;
    private boolean initialised = false;

    private void isaac() {
        int i8;
        int i9;
        int i10 = this.f9188b;
        int i11 = this.f9189c + 1;
        this.f9189c = i11;
        this.f9188b = i10 + i11;
        for (int i12 = 0; i12 < 256; i12++) {
            int[] iArr = this.engineState;
            int i13 = iArr[i12];
            int i14 = i12 & 3;
            if (i14 == 0) {
                i9 = this.f9187a;
                i8 = i9 << 13;
            } else if (i14 == 1) {
                i9 = this.f9187a;
                i8 = i9 >>> 6;
            } else if (i14 == 2) {
                i9 = this.f9187a;
                i8 = i9 << 2;
            } else if (i14 != 3) {
                int i15 = this.f9187a + iArr[(i12 + 128) & 255];
                this.f9187a = i15;
                int i16 = iArr[(i13 >>> 2) & 255] + i15 + this.f9188b;
                iArr[i12] = i16;
                int[] iArr2 = this.results;
                int i17 = iArr[(i16 >>> 10) & 255] + i13;
                this.f9188b = i17;
                iArr2[i12] = i17;
            } else {
                i9 = this.f9187a;
                i8 = i9 >>> 16;
            }
            this.f9187a = i9 ^ i8;
            int i152 = this.f9187a + iArr[(i12 + 128) & 255];
            this.f9187a = i152;
            int i162 = iArr[(i13 >>> 2) & 255] + i152 + this.f9188b;
            iArr[i12] = i162;
            int[] iArr22 = this.results;
            int i172 = iArr[(i162 >>> 10) & 255] + i13;
            this.f9188b = i172;
            iArr22[i12] = i172;
        }
    }

    private void mix(int[] iArr) {
        iArr[0] = iArr[0] ^ (iArr[1] << 11);
        iArr[3] = iArr[3] + iArr[0];
        iArr[1] = iArr[1] + iArr[2];
        iArr[1] = iArr[1] ^ (iArr[2] >>> 2);
        iArr[4] = iArr[4] + iArr[1];
        iArr[2] = iArr[2] + iArr[3];
        iArr[2] = iArr[2] ^ (iArr[3] << 8);
        iArr[5] = iArr[5] + iArr[2];
        iArr[3] = iArr[3] + iArr[4];
        iArr[3] = iArr[3] ^ (iArr[4] >>> 16);
        iArr[6] = iArr[6] + iArr[3];
        iArr[4] = iArr[4] + iArr[5];
        iArr[4] = iArr[4] ^ (iArr[5] << 10);
        iArr[7] = iArr[7] + iArr[4];
        iArr[5] = iArr[5] + iArr[6];
        iArr[5] = (iArr[6] >>> 4) ^ iArr[5];
        iArr[0] = iArr[0] + iArr[5];
        iArr[6] = iArr[6] + iArr[7];
        iArr[6] = iArr[6] ^ (iArr[7] << 8);
        iArr[1] = iArr[1] + iArr[6];
        iArr[7] = iArr[7] + iArr[0];
        iArr[7] = iArr[7] ^ (iArr[0] >>> 9);
        iArr[2] = iArr[2] + iArr[7];
        iArr[0] = iArr[0] + iArr[1];
    }

    private void setKey(byte[] bArr) {
        this.workingKey = bArr;
        if (this.engineState == null) {
            this.engineState = new int[256];
        }
        if (this.results == null) {
            this.results = new int[256];
        }
        for (int i8 = 0; i8 < 256; i8++) {
            int[] iArr = this.engineState;
            this.results[i8] = 0;
            iArr[i8] = 0;
        }
        this.f9189c = 0;
        this.f9188b = 0;
        this.f9187a = 0;
        this.index = 0;
        int length = bArr.length + (bArr.length & 3);
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        for (int i9 = 0; i9 < length; i9 += 4) {
            this.results[i9 >>> 2] = g.j(bArr2, i9);
        }
        int[] iArr2 = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr2[i10] = -1640531527;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            mix(iArr2);
        }
        int i12 = 0;
        while (i12 < 2) {
            for (int i13 = 0; i13 < 256; i13 += 8) {
                for (int i14 = 0; i14 < 8; i14++) {
                    iArr2[i14] = iArr2[i14] + (i12 < 1 ? this.results[i13 + i14] : this.engineState[i13 + i14]);
                }
                mix(iArr2);
                for (int i15 = 0; i15 < 8; i15++) {
                    this.engineState[i13 + i15] = iArr2[i15];
                }
            }
            i12++;
        }
        isaac();
        this.initialised = true;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "ISAAC";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            setKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to ISAAC init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i8, int i9, byte[] bArr2, int i10) {
        if (!this.initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        } else if (i8 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i10 + i9 <= bArr2.length) {
            for (int i11 = 0; i11 < i9; i11++) {
                if (this.index == 0) {
                    isaac();
                    this.keyStream = g.g(this.results);
                }
                byte[] bArr3 = this.keyStream;
                int i12 = this.index;
                bArr2[i11 + i10] = (byte) (bArr3[i12] ^ bArr[i11 + i8]);
                this.index = (i12 + 1) & 1023;
            }
            return i9;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        setKey(this.workingKey);
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b8) {
        if (this.index == 0) {
            isaac();
            this.keyStream = g.g(this.results);
        }
        byte[] bArr = this.keyStream;
        int i8 = this.index;
        byte b9 = (byte) (b8 ^ bArr[i8]);
        this.index = (i8 + 1) & 1023;
        return b9;
    }
}
