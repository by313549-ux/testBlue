package org.spongycastle.crypto.digests;

import v6.e;
import v6.g;

/* loaded from: classes.dex */
public class SM3Digest extends GeneralDigest {
    private static final int BLOCK_SIZE = 16;
    private static final int DIGEST_LENGTH = 32;
    private static final int[] T = new int[64];
    private int[] V;
    private int[] W;
    private int[] W1;
    private int[] inwords;
    private int xOff;

    static {
        int i8;
        int i9 = 0;
        while (true) {
            if (i9 < 16) {
                T[i9] = (2043430169 >>> (32 - i9)) | (2043430169 << i9);
                i9++;
            }
        }
        for (i8 = 16; i8 < 64; i8++) {
            int i10 = i8 % 32;
            T[i8] = (2055708042 >>> (32 - i10)) | (2055708042 << i10);
        }
    }

    public SM3Digest() {
        this.V = new int[8];
        this.inwords = new int[16];
        this.W = new int[68];
        this.W1 = new int[64];
        reset();
    }

    public SM3Digest(SM3Digest sM3Digest) {
        super(sM3Digest);
        this.V = new int[8];
        this.inwords = new int[16];
        this.W = new int[68];
        this.W1 = new int[64];
        copyIn(sM3Digest);
    }

    private int FF0(int i8, int i9, int i10) {
        return (i8 ^ i9) ^ i10;
    }

    private int FF1(int i8, int i9, int i10) {
        return (i8 & i10) | (i8 & i9) | (i9 & i10);
    }

    private int GG0(int i8, int i9, int i10) {
        return (i8 ^ i9) ^ i10;
    }

    private int GG1(int i8, int i9, int i10) {
        return ((~i8) & i10) | (i9 & i8);
    }

    private int P0(int i8) {
        return (i8 ^ ((i8 << 9) | (i8 >>> 23))) ^ ((i8 << 17) | (i8 >>> 15));
    }

    private int P1(int i8) {
        return (i8 ^ ((i8 << 15) | (i8 >>> 17))) ^ ((i8 << 23) | (i8 >>> 9));
    }

    private void copyIn(SM3Digest sM3Digest) {
        int[] iArr = sM3Digest.V;
        int[] iArr2 = this.V;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = sM3Digest.inwords;
        int[] iArr4 = this.inwords;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.xOff = sM3Digest.xOff;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, v6.e
    public e copy() {
        return new SM3Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        finish();
        g.d(this.V[0], bArr, i8 + 0);
        g.d(this.V[1], bArr, i8 + 4);
        g.d(this.V[2], bArr, i8 + 8);
        g.d(this.V[3], bArr, i8 + 12);
        g.d(this.V[4], bArr, i8 + 16);
        g.d(this.V[5], bArr, i8 + 20);
        g.d(this.V[6], bArr, i8 + 24);
        g.d(this.V[7], bArr, i8 + 28);
        reset();
        return 32;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SM3";
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i8 = 0; i8 < 16; i8++) {
            this.W[i8] = this.inwords[i8];
        }
        for (int i9 = 16; i9 < 68; i9++) {
            int[] iArr = this.W;
            int i10 = iArr[i9 - 3];
            int i11 = (i10 >>> 17) | (i10 << 15);
            int i12 = iArr[i9 - 13];
            iArr[i9] = (P1(i11 ^ (iArr[i9 - 16] ^ iArr[i9 - 9])) ^ ((i12 >>> 25) | (i12 << 7))) ^ this.W[i9 - 6];
        }
        for (int i13 = 0; i13 < 64; i13++) {
            int[] iArr2 = this.W1;
            int[] iArr3 = this.W;
            iArr2[i13] = iArr3[i13 + 4] ^ iArr3[i13];
        }
        int[] iArr4 = this.V;
        int i14 = iArr4[0];
        int i15 = iArr4[1];
        int i16 = iArr4[2];
        int i17 = iArr4[3];
        int i18 = iArr4[4];
        int i19 = iArr4[5];
        int i20 = iArr4[6];
        int i21 = iArr4[7];
        int i22 = 0;
        while (i22 < 16) {
            int i23 = (i14 << 12) | (i14 >>> 20);
            int i24 = i23 + i18 + T[i22];
            int i25 = (i24 << 7) | (i24 >>> 25);
            i14 = FF0(i14, i15, i16) + i17 + (i25 ^ i23) + this.W1[i22];
            int GG0 = GG0(i18, i19, i20) + i21 + i25 + this.W[i22];
            i16 = (i15 << 9) | (i15 >>> 23);
            i20 = (i19 << 19) | (i19 >>> 13);
            i18 = P0(GG0);
            i22++;
            i21 = i20;
            i19 = i18;
            i15 = i14;
            i17 = i16;
        }
        int i26 = i21;
        int i27 = i17;
        int i28 = i20;
        int i29 = i16;
        int i30 = i15;
        int i31 = i14;
        int i32 = 16;
        while (i32 < 64) {
            int i33 = (i31 << 12) | (i31 >>> 20);
            int i34 = i33 + i18 + T[i32];
            int i35 = (i34 << 7) | (i34 >>> 25);
            i31 = FF1(i31, i30, i29) + i27 + (i35 ^ i33) + this.W1[i32];
            int GG1 = GG1(i18, i19, i28) + i26 + i35 + this.W[i32];
            i29 = (i30 >>> 23) | (i30 << 9);
            i28 = (i19 << 19) | (i19 >>> 13);
            i18 = P0(GG1);
            i32++;
            i19 = i18;
            i26 = i28;
            i30 = i31;
            i27 = i29;
        }
        int[] iArr5 = this.V;
        iArr5[0] = iArr5[0] ^ i31;
        iArr5[1] = iArr5[1] ^ i30;
        iArr5[2] = iArr5[2] ^ i29;
        iArr5[3] = iArr5[3] ^ i27;
        iArr5[4] = iArr5[4] ^ i18;
        iArr5[5] = iArr5[5] ^ i19;
        iArr5[6] = i28 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i26;
        this.xOff = 0;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processLength(long j8) {
        int i8 = this.xOff;
        if (i8 > 14) {
            this.inwords[i8] = 0;
            this.xOff = i8 + 1;
            processBlock();
        }
        while (true) {
            int i9 = this.xOff;
            if (i9 < 14) {
                this.inwords[i9] = 0;
                this.xOff = i9 + 1;
            } else {
                int[] iArr = this.inwords;
                int i10 = i9 + 1;
                this.xOff = i10;
                iArr[i9] = (int) (j8 >>> 32);
                this.xOff = i10 + 1;
                iArr[i10] = (int) j8;
                return;
            }
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        int i11 = (bArr[i10 + 1] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i9] & 255) << 16) | ((bArr[i10] & 255) << 8);
        int[] iArr = this.inwords;
        int i12 = this.xOff;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.xOff = i13;
        if (i13 >= 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, org.spongycastle.crypto.Digest
    public void reset() {
        super.reset();
        int[] iArr = this.V;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.xOff = 0;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, v6.e
    public void reset(e eVar) {
        SM3Digest sM3Digest = (SM3Digest) eVar;
        super.copyIn((GeneralDigest) sM3Digest);
        copyIn(sM3Digest);
    }
}
