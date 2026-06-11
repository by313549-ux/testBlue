package org.spongycastle.crypto.digests;

import v6.e;
import v6.g;

/* loaded from: classes.dex */
public class SHA512Digest extends LongDigest {
    private static final int DIGEST_LENGTH = 64;

    public SHA512Digest() {
    }

    public SHA512Digest(SHA512Digest sHA512Digest) {
        super(sHA512Digest);
    }

    public SHA512Digest(byte[] bArr) {
        restoreState(bArr);
    }

    @Override // org.spongycastle.crypto.digests.LongDigest, v6.e
    public e copy() {
        return new SHA512Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        finish();
        g.p(this.H1, bArr, i8);
        g.p(this.H2, bArr, i8 + 8);
        g.p(this.H3, bArr, i8 + 16);
        g.p(this.H4, bArr, i8 + 24);
        g.p(this.H5, bArr, i8 + 32);
        g.p(this.H6, bArr, i8 + 40);
        g.p(this.H7, bArr, i8 + 48);
        g.p(this.H8, bArr, i8 + 56);
        reset();
        return 64;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-512";
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 64;
    }

    @Override // org.spongycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[getEncodedStateSize()];
        super.populateState(bArr);
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.LongDigest, org.spongycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 7640891576956012808L;
        this.H2 = -4942790177534073029L;
        this.H3 = 4354685564936845355L;
        this.H4 = -6534734903238641935L;
        this.H5 = 5840696475078001361L;
        this.H6 = -7276294671716946913L;
        this.H7 = 2270897969802886507L;
        this.H8 = 6620516959819538809L;
    }

    @Override // org.spongycastle.crypto.digests.LongDigest, v6.e
    public void reset(e eVar) {
        copyIn((SHA512Digest) eVar);
    }
}
