package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.Xof;

/* loaded from: classes.dex */
public class SHAKEDigest extends KeccakDigest implements Xof {
    public SHAKEDigest() {
        this(128);
    }

    public SHAKEDigest(int i8) {
        super(checkBitLength(i8));
    }

    public SHAKEDigest(SHAKEDigest sHAKEDigest) {
        super(sHAKEDigest);
    }

    private static int checkBitLength(int i8) {
        if (i8 == 128 || i8 == 256) {
            return i8;
        }
        throw new IllegalArgumentException("'bitLength' " + i8 + " not supported for SHAKE");
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest, org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        return doFinal(bArr, i8, getDigestSize());
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // org.spongycastle.crypto.digests.KeccakDigest
    public int doFinal(byte[] bArr, int i8, byte b8, int i9) {
        return doFinal(bArr, i8, getDigestSize(), b8, i9);
    }

    @Override // org.spongycastle.crypto.Xof
    public int doFinal(byte[] bArr, int i8, int i9) {
        int doOutput = doOutput(bArr, i8, i9);
        reset();
        return doOutput;
    }

    protected int doFinal(byte[] bArr, int i8, int i9, byte b8, int i10) {
        if (i10 < 0 || i10 > 7) {
            throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
        }
        int i11 = (b8 & ((1 << i10) - 1)) | (15 << i10);
        int i12 = i10 + 4;
        if (i12 >= 8) {
            absorb(new byte[]{(byte) i11}, 0, 1);
            i12 -= 8;
            i11 >>>= 8;
        }
        if (i12 > 0) {
            absorbBits(i11, i12);
        }
        squeeze(bArr, i8, i9 * 8);
        reset();
        return i9;
    }

    @Override // org.spongycastle.crypto.Xof
    public int doOutput(byte[] bArr, int i8, int i9) {
        if (!this.squeezing) {
            absorbBits(15, 4);
        }
        squeeze(bArr, i8, i9 * 8);
        return i9;
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest, org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHAKE" + this.fixedOutputLength;
    }
}
