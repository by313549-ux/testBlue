package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.ExtendedDigest;
import v6.a;
import v6.g;

/* loaded from: classes.dex */
public class KeccakDigest implements ExtendedDigest {
    protected int bitsInQueue;
    protected byte[] dataQueue;
    protected int fixedOutputLength;
    protected int rate;
    protected boolean squeezing;
    protected long[] state;
    private static long[] KeccakRoundConstants = keccakInitializeRoundConstants();
    private static int[] KeccakRhoOffsets = keccakInitializeRhoOffsets();

    public KeccakDigest() {
        this(288);
    }

    public KeccakDigest(int i8) {
        this.state = new long[25];
        this.dataQueue = new byte[192];
        init(i8);
    }

    public KeccakDigest(KeccakDigest keccakDigest) {
        long[] jArr = new long[25];
        this.state = jArr;
        this.dataQueue = new byte[192];
        long[] jArr2 = keccakDigest.state;
        System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
        byte[] bArr = keccakDigest.dataQueue;
        System.arraycopy(bArr, 0, this.dataQueue, 0, bArr.length);
        this.rate = keccakDigest.rate;
        this.bitsInQueue = keccakDigest.bitsInQueue;
        this.fixedOutputLength = keccakDigest.fixedOutputLength;
        this.squeezing = keccakDigest.squeezing;
    }

    private void KeccakAbsorb(byte[] bArr, int i8) {
        int i9 = this.rate >> 6;
        for (int i10 = 0; i10 < i9; i10++) {
            long[] jArr = this.state;
            jArr[i10] = jArr[i10] ^ g.m(bArr, i8);
            i8 += 8;
        }
        KeccakPermutation();
    }

    private void KeccakExtract() {
        g.s(this.state, 0, this.rate >> 6, this.dataQueue, 0);
    }

    private void KeccakPermutation() {
        for (int i8 = 0; i8 < 24; i8++) {
            theta(this.state);
            rho(this.state);
            pi(this.state);
            chi(this.state);
            iota(this.state, i8);
        }
    }

    private static boolean LFSR86540(byte[] bArr) {
        boolean z7 = (bArr[0] & 1) != 0;
        if ((bArr[0] & 128) != 0) {
            bArr[0] = (byte) ((bArr[0] << 1) ^ 113);
        } else {
            bArr[0] = (byte) (bArr[0] << 1);
        }
        return z7;
    }

    private static void chi(long[] jArr) {
        for (int i8 = 0; i8 < 25; i8 += 5) {
            int i9 = i8 + 0;
            int i10 = i8 + 1;
            int i11 = i8 + 2;
            long j8 = jArr[i9] ^ ((~jArr[i10]) & jArr[i11]);
            int i12 = i8 + 3;
            long j9 = jArr[i10] ^ ((~jArr[i11]) & jArr[i12]);
            int i13 = i8 + 4;
            long j10 = jArr[i11] ^ ((~jArr[i12]) & jArr[i13]);
            long j11 = jArr[i12] ^ ((~jArr[i13]) & jArr[i9]);
            long j12 = jArr[i13];
            jArr[i9] = j8;
            jArr[i10] = j9;
            jArr[i11] = j10;
            jArr[i12] = j11;
            jArr[i13] = ((~jArr[i9]) & jArr[i10]) ^ j12;
        }
    }

    private void init(int i8) {
        if (i8 == 128 || i8 == 224 || i8 == 256 || i8 == 288 || i8 == 384 || i8 == 512) {
            initSponge(1600 - (i8 << 1));
            return;
        }
        throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
    }

    private void initSponge(int i8) {
        if (i8 <= 0 || i8 >= 1600 || i8 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.rate = i8;
        int i9 = 0;
        while (true) {
            long[] jArr = this.state;
            if (i9 < jArr.length) {
                jArr[i9] = 0;
                i9++;
            } else {
                a.s(this.dataQueue, (byte) 0);
                this.bitsInQueue = 0;
                this.squeezing = false;
                this.fixedOutputLength = (1600 - i8) / 2;
                return;
            }
        }
    }

    private static void iota(long[] jArr, int i8) {
        jArr[0] = jArr[0] ^ KeccakRoundConstants[i8];
    }

    private static int[] keccakInitializeRhoOffsets() {
        int[] iArr = new int[25];
        int i8 = 0;
        iArr[0] = 0;
        int i9 = 0;
        int i10 = 1;
        while (i8 < 24) {
            int i11 = i8 + 1;
            iArr[(i10 % 5) + ((i9 % 5) * 5)] = (((i8 + 2) * i11) / 2) % 64;
            i10 = ((i10 * 0) + (i9 * 1)) % 5;
            i9 = ((i10 * 2) + (i9 * 3)) % 5;
            i8 = i11;
        }
        return iArr;
    }

    private static long[] keccakInitializeRoundConstants() {
        long[] jArr = new long[24];
        byte[] bArr = {1};
        for (int i8 = 0; i8 < 24; i8++) {
            jArr[i8] = 0;
            for (int i9 = 0; i9 < 7; i9++) {
                int i10 = (1 << i9) - 1;
                if (LFSR86540(bArr)) {
                    jArr[i8] = jArr[i8] ^ (1 << i10);
                }
            }
        }
        return jArr;
    }

    private static long leftRotate(long j8, int i8) {
        return (j8 >>> (-i8)) | (j8 << i8);
    }

    private void padAndSwitchToSqueezingPhase() {
        byte[] bArr = this.dataQueue;
        int i8 = this.bitsInQueue;
        int i9 = i8 >> 3;
        bArr[i9] = (byte) (bArr[i9] | ((byte) (1 << (i8 & 7))));
        int i10 = i8 + 1;
        this.bitsInQueue = i10;
        if (i10 == this.rate) {
            KeccakAbsorb(bArr, 0);
            this.bitsInQueue = 0;
        }
        int i11 = this.bitsInQueue;
        int i12 = i11 >> 6;
        int i13 = i11 & 63;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            long[] jArr = this.state;
            jArr[i15] = jArr[i15] ^ g.m(this.dataQueue, i14);
            i14 += 8;
        }
        if (i13 > 0) {
            long[] jArr2 = this.state;
            jArr2[i12] = jArr2[i12] ^ (g.m(this.dataQueue, i14) & ((1 << i13) - 1));
        }
        long[] jArr3 = this.state;
        int i16 = (this.rate - 1) >> 6;
        jArr3[i16] = jArr3[i16] ^ Long.MIN_VALUE;
        KeccakPermutation();
        KeccakExtract();
        this.bitsInQueue = this.rate;
        this.squeezing = true;
    }

    private static void pi(long[] jArr) {
        long j8 = jArr[1];
        jArr[1] = jArr[6];
        jArr[6] = jArr[9];
        jArr[9] = jArr[22];
        jArr[22] = jArr[14];
        jArr[14] = jArr[20];
        jArr[20] = jArr[2];
        jArr[2] = jArr[12];
        jArr[12] = jArr[13];
        jArr[13] = jArr[19];
        jArr[19] = jArr[23];
        jArr[23] = jArr[15];
        jArr[15] = jArr[4];
        jArr[4] = jArr[24];
        jArr[24] = jArr[21];
        jArr[21] = jArr[8];
        jArr[8] = jArr[16];
        jArr[16] = jArr[5];
        jArr[5] = jArr[3];
        jArr[3] = jArr[18];
        jArr[18] = jArr[17];
        jArr[17] = jArr[11];
        jArr[11] = jArr[7];
        jArr[7] = jArr[10];
        jArr[10] = j8;
    }

    private static void rho(long[] jArr) {
        for (int i8 = 1; i8 < 25; i8++) {
            jArr[i8] = leftRotate(jArr[i8], KeccakRhoOffsets[i8]);
        }
    }

    private static void theta(long[] jArr) {
        long j8 = (((jArr[0] ^ jArr[5]) ^ jArr[10]) ^ jArr[15]) ^ jArr[20];
        long j9 = (((jArr[1] ^ jArr[6]) ^ jArr[11]) ^ jArr[16]) ^ jArr[21];
        long j10 = (((jArr[2] ^ jArr[7]) ^ jArr[12]) ^ jArr[17]) ^ jArr[22];
        long j11 = (((jArr[3] ^ jArr[8]) ^ jArr[13]) ^ jArr[18]) ^ jArr[23];
        long j12 = (((jArr[4] ^ jArr[9]) ^ jArr[14]) ^ jArr[19]) ^ jArr[24];
        long leftRotate = leftRotate(j9, 1) ^ j12;
        jArr[0] = jArr[0] ^ leftRotate;
        jArr[5] = jArr[5] ^ leftRotate;
        jArr[10] = jArr[10] ^ leftRotate;
        jArr[15] = jArr[15] ^ leftRotate;
        jArr[20] = jArr[20] ^ leftRotate;
        long leftRotate2 = leftRotate(j10, 1) ^ j8;
        jArr[1] = jArr[1] ^ leftRotate2;
        jArr[6] = jArr[6] ^ leftRotate2;
        jArr[11] = jArr[11] ^ leftRotate2;
        jArr[16] = jArr[16] ^ leftRotate2;
        jArr[21] = leftRotate2 ^ jArr[21];
        long leftRotate3 = leftRotate(j11, 1) ^ j9;
        jArr[2] = jArr[2] ^ leftRotate3;
        jArr[7] = jArr[7] ^ leftRotate3;
        jArr[12] = jArr[12] ^ leftRotate3;
        jArr[17] = jArr[17] ^ leftRotate3;
        jArr[22] = leftRotate3 ^ jArr[22];
        long leftRotate4 = leftRotate(j12, 1) ^ j10;
        jArr[3] = jArr[3] ^ leftRotate4;
        jArr[8] = jArr[8] ^ leftRotate4;
        jArr[13] = jArr[13] ^ leftRotate4;
        jArr[18] = jArr[18] ^ leftRotate4;
        jArr[23] = leftRotate4 ^ jArr[23];
        long leftRotate5 = leftRotate(j8, 1) ^ j11;
        jArr[4] = jArr[4] ^ leftRotate5;
        jArr[9] = jArr[9] ^ leftRotate5;
        jArr[14] = jArr[14] ^ leftRotate5;
        jArr[19] = jArr[19] ^ leftRotate5;
        jArr[24] = leftRotate5 ^ jArr[24];
    }

    /* INFO: Access modifiers changed from: protected */
    public void absorb(byte[] bArr, int i8, int i9) {
        int i10;
        int i11 = this.bitsInQueue;
        if (i11 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        } else if (!this.squeezing) {
            int i12 = i11 >> 3;
            int i13 = this.rate >> 3;
            int i14 = 0;
            while (i14 < i9) {
                if (i12 != 0 || i14 > (i10 = i9 - i13)) {
                    int min = Math.min(i13 - i12, i9 - i14);
                    System.arraycopy(bArr, i8 + i14, this.dataQueue, i12, min);
                    i12 += min;
                    i14 += min;
                    if (i12 == i13) {
                        KeccakAbsorb(this.dataQueue, 0);
                        i12 = 0;
                    }
                } else {
                    do {
                        KeccakAbsorb(bArr, i8 + i14);
                        i14 += i13;
                    } while (i14 <= i10);
                }
            }
            this.bitsInQueue = i12 << 3;
        } else {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void absorbBits(int i8, int i9) {
        if (i9 < 1 || i9 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i10 = this.bitsInQueue;
        if (i10 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        } else if (!this.squeezing) {
            this.dataQueue[i10 >> 3] = (byte) (i8 & ((1 << i9) - 1));
            this.bitsInQueue = i10 + i9;
        } else {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        squeeze(bArr, i8, this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    /* INFO: Access modifiers changed from: protected */
    public int doFinal(byte[] bArr, int i8, byte b8, int i9) {
        if (i9 > 0) {
            absorbBits(b8, i9);
        }
        squeeze(bArr, i8, this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Keccak-" + this.fixedOutputLength;
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.rate / 8;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.fixedOutputLength / 8;
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        init(this.fixedOutputLength);
    }

    /* INFO: Access modifiers changed from: protected */
    public void squeeze(byte[] bArr, int i8, long j8) {
        if (!this.squeezing) {
            padAndSwitchToSqueezingPhase();
        }
        long j9 = 0;
        if (j8 % 8 == 0) {
            while (j9 < j8) {
                if (this.bitsInQueue == 0) {
                    KeccakPermutation();
                    KeccakExtract();
                    this.bitsInQueue = this.rate;
                }
                int min = (int) Math.min(this.bitsInQueue, j8 - j9);
                System.arraycopy(this.dataQueue, (this.rate - this.bitsInQueue) / 8, bArr, ((int) (j9 / 8)) + i8, min / 8);
                this.bitsInQueue -= min;
                j9 += min;
            }
            return;
        }
        throw new IllegalStateException("outputLength not a multiple of 8");
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        absorb(new byte[]{b8}, 0, 1);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        absorb(bArr, i8, i9);
    }
}
