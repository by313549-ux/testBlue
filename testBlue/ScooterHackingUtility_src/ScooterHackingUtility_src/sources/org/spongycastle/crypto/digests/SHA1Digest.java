package org.spongycastle.crypto.digests;

import v6.e;
import v6.g;

/* loaded from: classes.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;
    private static final int Y1 = 1518500249;
    private static final int Y2 = 1859775393;
    private static final int Y3 = -1894007588;
    private static final int Y4 = -899497514;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int[] X;
    private int xOff;

    public SHA1Digest() {
        this.X = new int[80];
        reset();
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.X = new int[80];
        this.H1 = g.a(bArr, 16);
        this.H2 = g.a(bArr, 20);
        this.H3 = g.a(bArr, 24);
        this.H4 = g.a(bArr, 28);
        this.H5 = g.a(bArr, 32);
        this.xOff = g.a(bArr, 36);
        for (int i8 = 0; i8 != this.xOff; i8++) {
            this.X[i8] = g.a(bArr, (i8 * 4) + 40);
        }
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.H1 = sHA1Digest.H1;
        this.H2 = sHA1Digest.H2;
        this.H3 = sHA1Digest.H3;
        this.H4 = sHA1Digest.H4;
        this.H5 = sHA1Digest.H5;
        int[] iArr = sHA1Digest.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    private int f(int i8, int i9, int i10) {
        return ((~i8) & i10) | (i9 & i8);
    }

    private int g(int i8, int i9, int i10) {
        return (i8 & i10) | (i8 & i9) | (i9 & i10);
    }

    private int h(int i8, int i9, int i10) {
        return (i8 ^ i9) ^ i10;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, v6.e
    public e copy() {
        return new SHA1Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        finish();
        g.d(this.H1, bArr, i8);
        g.d(this.H2, bArr, i8 + 4);
        g.d(this.H3, bArr, i8 + 8);
        g.d(this.H4, bArr, i8 + 12);
        g.d(this.H5, bArr, i8 + 16);
        reset();
        return 20;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.spongycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        g.d(this.H1, bArr, 16);
        g.d(this.H2, bArr, 20);
        g.d(this.H3, bArr, 24);
        g.d(this.H4, bArr, 28);
        g.d(this.H5, bArr, 32);
        g.d(this.xOff, bArr, 36);
        for (int i8 = 0; i8 != this.xOff; i8++) {
            g.d(this.X[i8], bArr, (i8 * 4) + 40);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i8 = 16; i8 < 80; i8++) {
            int[] iArr = this.X;
            int i9 = ((iArr[i8 - 3] ^ iArr[i8 - 8]) ^ iArr[i8 - 14]) ^ iArr[i8 - 16];
            iArr[i8] = (i9 >>> 31) | (i9 << 1);
        }
        int i10 = this.H1;
        int i11 = this.H2;
        int i12 = this.H3;
        int i13 = this.H4;
        int i14 = this.H5;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int i17 = i15 + 1;
            int f8 = i14 + ((i10 << 5) | (i10 >>> 27)) + f(i11, i12, i13) + this.X[i15] + Y1;
            int i18 = (i11 >>> 2) | (i11 << 30);
            int i19 = i17 + 1;
            int f9 = i13 + ((f8 << 5) | (f8 >>> 27)) + f(i10, i18, i12) + this.X[i17] + Y1;
            int i20 = (i10 >>> 2) | (i10 << 30);
            int i21 = i19 + 1;
            int f10 = i12 + ((f9 << 5) | (f9 >>> 27)) + f(f8, i20, i18) + this.X[i19] + Y1;
            i14 = (f8 >>> 2) | (f8 << 30);
            int i22 = i21 + 1;
            i11 = i18 + ((f10 << 5) | (f10 >>> 27)) + f(f9, i14, i20) + this.X[i21] + Y1;
            i13 = (f9 >>> 2) | (f9 << 30);
            i15 = i22 + 1;
            i10 = i20 + ((i11 << 5) | (i11 >>> 27)) + f(f10, i13, i14) + this.X[i22] + Y1;
            i12 = (f10 >>> 2) | (f10 << 30);
        }
        for (int i23 = 0; i23 < 4; i23++) {
            int i24 = i15 + 1;
            int h8 = i14 + ((i10 << 5) | (i10 >>> 27)) + h(i11, i12, i13) + this.X[i15] + Y2;
            int i25 = (i11 >>> 2) | (i11 << 30);
            int i26 = i24 + 1;
            int h9 = i13 + ((h8 << 5) | (h8 >>> 27)) + h(i10, i25, i12) + this.X[i24] + Y2;
            int i27 = (i10 >>> 2) | (i10 << 30);
            int i28 = i26 + 1;
            int h10 = i12 + ((h9 << 5) | (h9 >>> 27)) + h(h8, i27, i25) + this.X[i26] + Y2;
            i14 = (h8 >>> 2) | (h8 << 30);
            int i29 = i28 + 1;
            i11 = i25 + ((h10 << 5) | (h10 >>> 27)) + h(h9, i14, i27) + this.X[i28] + Y2;
            i13 = (h9 >>> 2) | (h9 << 30);
            i15 = i29 + 1;
            i10 = i27 + ((i11 << 5) | (i11 >>> 27)) + h(h10, i13, i14) + this.X[i29] + Y2;
            i12 = (h10 >>> 2) | (h10 << 30);
        }
        for (int i30 = 0; i30 < 4; i30++) {
            int i31 = i15 + 1;
            int g8 = i14 + ((i10 << 5) | (i10 >>> 27)) + g(i11, i12, i13) + this.X[i15] + Y3;
            int i32 = (i11 >>> 2) | (i11 << 30);
            int i33 = i31 + 1;
            int g9 = i13 + ((g8 << 5) | (g8 >>> 27)) + g(i10, i32, i12) + this.X[i31] + Y3;
            int i34 = (i10 >>> 2) | (i10 << 30);
            int i35 = i33 + 1;
            int g10 = i12 + ((g9 << 5) | (g9 >>> 27)) + g(g8, i34, i32) + this.X[i33] + Y3;
            i14 = (g8 >>> 2) | (g8 << 30);
            int i36 = i35 + 1;
            i11 = i32 + ((g10 << 5) | (g10 >>> 27)) + g(g9, i14, i34) + this.X[i35] + Y3;
            i13 = (g9 >>> 2) | (g9 << 30);
            i15 = i36 + 1;
            i10 = i34 + ((i11 << 5) | (i11 >>> 27)) + g(g10, i13, i14) + this.X[i36] + Y3;
            i12 = (g10 >>> 2) | (g10 << 30);
        }
        for (int i37 = 0; i37 <= 3; i37++) {
            int i38 = i15 + 1;
            int h11 = i14 + ((i10 << 5) | (i10 >>> 27)) + h(i11, i12, i13) + this.X[i15] + Y4;
            int i39 = (i11 >>> 2) | (i11 << 30);
            int i40 = i38 + 1;
            int h12 = i13 + ((h11 << 5) | (h11 >>> 27)) + h(i10, i39, i12) + this.X[i38] + Y4;
            int i41 = (i10 >>> 2) | (i10 << 30);
            int i42 = i40 + 1;
            int h13 = i12 + ((h12 << 5) | (h12 >>> 27)) + h(h11, i41, i39) + this.X[i40] + Y4;
            i14 = (h11 >>> 2) | (h11 << 30);
            int i43 = i42 + 1;
            i11 = i39 + ((h13 << 5) | (h13 >>> 27)) + h(h12, i14, i41) + this.X[i42] + Y4;
            i13 = (h12 >>> 2) | (h12 << 30);
            i15 = i43 + 1;
            i10 = i41 + ((i11 << 5) | (i11 >>> 27)) + h(h13, i13, i14) + this.X[i43] + Y4;
            i12 = (h13 >>> 2) | (h13 << 30);
        }
        this.H1 += i10;
        this.H2 += i11;
        this.H3 += i12;
        this.H4 += i13;
        this.H5 += i14;
        this.xOff = 0;
        for (int i44 = 0; i44 < 16; i44++) {
            this.X[i44] = 0;
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processLength(long j8) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.X;
        iArr[14] = (int) (j8 >>> 32);
        iArr[15] = (int) (j8 & (-1));
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i8) {
        int i9 = i8 + 1;
        int i10 = i9 + 1;
        int i11 = (bArr[i10 + 1] & 255) | (bArr[i8] << 24) | ((bArr[i9] & 255) << 16) | ((bArr[i10] & 255) << 8);
        int[] iArr = this.X;
        int i12 = this.xOff;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.xOff = i13;
        if (i13 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, org.spongycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i8 = 0;
        while (true) {
            int[] iArr = this.X;
            if (i8 != iArr.length) {
                iArr[i8] = 0;
                i8++;
            } else {
                return;
            }
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, v6.e
    public void reset(e eVar) {
        SHA1Digest sHA1Digest = (SHA1Digest) eVar;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
