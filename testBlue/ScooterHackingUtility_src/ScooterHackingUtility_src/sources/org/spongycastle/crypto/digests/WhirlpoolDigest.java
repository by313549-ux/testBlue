package org.spongycastle.crypto.digests;

import androidx.constraintlayout.widget.i;
import d.j;
import org.spongycastle.crypto.ExtendedDigest;
import v6.a;
import v6.e;

/* loaded from: classes.dex */
public final class WhirlpoolDigest implements ExtendedDigest, e {
    private static final int BITCOUNT_ARRAY_SIZE = 32;
    private static final int BYTE_LENGTH = 64;
    private static final int DIGEST_LENGTH_BYTES = 64;
    private static final short[] EIGHT;
    private static final int REDUCTION_POLYNOMIAL = 285;
    private static final int ROUNDS = 10;
    private long[] _K;
    private long[] _L;
    private short[] _bitCount;
    private long[] _block;
    private byte[] _buffer;
    private int _bufferPos;
    private long[] _hash;
    private final long[] _rc;
    private long[] _state;
    private static final int[] SBOX = {24, 35, 198, 232, 135, 184, 1, 79, 54, 166, 210, 245, 121, 111, 145, 82, 96, 188, 155, 142, 163, 12, 123, 53, 29, 224, 215, 194, 46, 75, 254, 87, 21, 119, 55, 229, 159, 240, 74, 218, 88, 201, 41, 10, 177, 160, 107, 133, 189, 93, 16, 244, 203, 62, 5, 103, 228, 39, 65, 139, 167, j.L0, 149, 216, 251, 238, j.K0, 102, 221, 23, 71, 158, 202, 45, 191, 7, 173, 90, 131, 51, 99, 2, 170, 113, 200, 25, 73, 217, 242, 227, 91, 136, 154, 38, 50, 176, 233, 15, 213, 128, 190, 205, 52, 72, 255, 122, 144, 95, 32, 104, 26, 174, 180, 84, 147, 34, 100, 241, 115, 18, 64, 8, 195, 236, 219, 161, 141, 61, 151, 0, 207, 43, 118, 130, 214, 27, 181, 175, 106, 80, 69, 243, 48, 239, 63, 85, 162, 234, 101, 186, 47, 192, 222, 28, 253, 77, 146, 117, 6, 138, 178, 230, 14, 31, 98, 212, 168, 150, 249, 197, 37, 89, 132, 114, 57, 76, 94, 120, 56, 140, 209, 165, 226, 97, 179, 33, 156, 30, 67, 199, 252, 4, 81, 153, 109, 13, 250, 223, j.M0, 36, 59, 171, 206, 17, 143, 78, 183, 235, 60, 129, 148, 247, 185, 19, 44, 211, 231, i.E2, 196, 3, 86, 68, 127, 169, 42, 187, 193, 83, 220, 11, 157, 108, 49, 116, 246, 70, 172, 137, 20, 225, 22, 58, 105, 9, 112, 182, 208, 237, 204, 66, 152, 164, 40, 92, 248, 134};
    private static final long[] C0 = new long[256];
    private static final long[] C1 = new long[256];
    private static final long[] C2 = new long[256];
    private static final long[] C3 = new long[256];
    private static final long[] C4 = new long[256];
    private static final long[] C5 = new long[256];
    private static final long[] C6 = new long[256];
    private static final long[] C7 = new long[256];

    static {
        short[] sArr = new short[32];
        EIGHT = sArr;
        sArr[31] = 8;
    }

    public WhirlpoolDigest() {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        for (int i8 = 0; i8 < 256; i8++) {
            int i9 = SBOX[i8];
            int maskWithReductionPolynomial = maskWithReductionPolynomial(i9 << 1);
            int maskWithReductionPolynomial2 = maskWithReductionPolynomial(maskWithReductionPolynomial << 1);
            int i10 = maskWithReductionPolynomial2 ^ i9;
            int maskWithReductionPolynomial3 = maskWithReductionPolynomial(maskWithReductionPolynomial2 << 1);
            int i11 = maskWithReductionPolynomial3 ^ i9;
            C0[i8] = packIntoLong(i9, i9, maskWithReductionPolynomial2, i9, maskWithReductionPolynomial3, i10, maskWithReductionPolynomial, i11);
            C1[i8] = packIntoLong(i11, i9, i9, maskWithReductionPolynomial2, i9, maskWithReductionPolynomial3, i10, maskWithReductionPolynomial);
            C2[i8] = packIntoLong(maskWithReductionPolynomial, i11, i9, i9, maskWithReductionPolynomial2, i9, maskWithReductionPolynomial3, i10);
            C3[i8] = packIntoLong(i10, maskWithReductionPolynomial, i11, i9, i9, maskWithReductionPolynomial2, i9, maskWithReductionPolynomial3);
            C4[i8] = packIntoLong(maskWithReductionPolynomial3, i10, maskWithReductionPolynomial, i11, i9, i9, maskWithReductionPolynomial2, i9);
            C5[i8] = packIntoLong(i9, maskWithReductionPolynomial3, i10, maskWithReductionPolynomial, i11, i9, i9, maskWithReductionPolynomial2);
            C6[i8] = packIntoLong(maskWithReductionPolynomial2, i9, maskWithReductionPolynomial3, i10, maskWithReductionPolynomial, i11, i9, i9);
            C7[i8] = packIntoLong(i9, maskWithReductionPolynomial2, i9, maskWithReductionPolynomial3, i10, maskWithReductionPolynomial, i11, i9);
        }
        this._rc[0] = 0;
        for (int i12 = 1; i12 <= 10; i12++) {
            int i13 = (i12 - 1) * 8;
            this._rc[i12] = (((((((C0[i13] & (-72057594037927936L)) ^ (C1[i13 + 1] & 71776119061217280L)) ^ (C2[i13 + 2] & 280375465082880L)) ^ (C3[i13 + 3] & 1095216660480L)) ^ (C4[i13 + 4] & 4278190080L)) ^ (C5[i13 + 5] & 16711680)) ^ (C6[i13 + 6] & 65280)) ^ (C7[i13 + 7] & 255);
        }
    }

    public WhirlpoolDigest(WhirlpoolDigest whirlpoolDigest) {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        reset(whirlpoolDigest);
    }

    private long bytesToLongFromBuffer(byte[] bArr, int i8) {
        return (bArr[i8 + 7] & 255) | ((bArr[i8 + 0] & 255) << 56) | ((bArr[i8 + 1] & 255) << 48) | ((bArr[i8 + 2] & 255) << 40) | ((bArr[i8 + 3] & 255) << 32) | ((bArr[i8 + 4] & 255) << 24) | ((bArr[i8 + 5] & 255) << 16) | ((bArr[i8 + 6] & 255) << 8);
    }

    private void convertLongToByteArray(long j8, byte[] bArr, int i8) {
        for (int i9 = 0; i9 < 8; i9++) {
            bArr[i8 + i9] = (byte) ((j8 >> (56 - (i9 * 8))) & 255);
        }
    }

    private byte[] copyBitLength() {
        byte[] bArr = new byte[32];
        for (int i8 = 0; i8 < 32; i8++) {
            bArr[i8] = (byte) (this._bitCount[i8] & 255);
        }
        return bArr;
    }

    private void finish() {
        byte[] copyBitLength = copyBitLength();
        byte[] bArr = this._buffer;
        int i8 = this._bufferPos;
        int i9 = i8 + 1;
        this._bufferPos = i9;
        bArr[i8] = (byte) (bArr[i8] | 128);
        if (i9 == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        if (this._bufferPos > 32) {
            while (this._bufferPos != 0) {
                update((byte) 0);
            }
        }
        while (this._bufferPos <= 32) {
            update((byte) 0);
        }
        System.arraycopy(copyBitLength, 0, this._buffer, 32, copyBitLength.length);
        processFilledBuffer(this._buffer, 0);
    }

    private void increment() {
        int i8 = 0;
        for (int length = this._bitCount.length - 1; length >= 0; length--) {
            short[] sArr = this._bitCount;
            int i9 = (sArr[length] & 255) + EIGHT[length] + i8;
            i8 = i9 >>> 8;
            sArr[length] = (short) (i9 & 255);
        }
    }

    private int maskWithReductionPolynomial(int i8) {
        return ((long) i8) >= 256 ? i8 ^ REDUCTION_POLYNOMIAL : i8;
    }

    private long packIntoLong(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        return (((((((i9 << 48) ^ (i8 << 56)) ^ (i10 << 40)) ^ (i11 << 32)) ^ (i12 << 24)) ^ (i13 << 16)) ^ (i14 << 8)) ^ i15;
    }

    private void processFilledBuffer(byte[] bArr, int i8) {
        for (int i9 = 0; i9 < this._state.length; i9++) {
            this._block[i9] = bytesToLongFromBuffer(this._buffer, i9 * 8);
        }
        processBlock();
        this._bufferPos = 0;
        a.s(this._buffer, (byte) 0);
    }

    @Override // v6.e
    public e copy() {
        return new WhirlpoolDigest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        finish();
        for (int i9 = 0; i9 < 8; i9++) {
            convertLongToByteArray(this._hash[i9], bArr, (i9 * 8) + i8);
        }
        reset();
        return getDigestSize();
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Whirlpool";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 64;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 64;
    }

    protected void processBlock() {
        long[] jArr;
        for (int i8 = 0; i8 < 8; i8++) {
            long[] jArr2 = this._state;
            long j8 = this._block[i8];
            long[] jArr3 = this._K;
            long j9 = this._hash[i8];
            jArr3[i8] = j9;
            jArr2[i8] = j8 ^ j9;
        }
        int i9 = 1;
        while (i9 <= 10) {
            int i10 = 0;
            while (i10 < 8) {
                long[] jArr4 = this._L;
                jArr4[i10] = 0;
                long j10 = jArr4[i10];
                long[] jArr5 = C0;
                long[] jArr6 = this._K;
                jArr4[i10] = jArr5[((int) (jArr6[(i10 + 0) & 7] >>> 56)) & 255] ^ j10;
                jArr4[i10] = jArr4[i10] ^ C1[((int) (jArr6[(i10 - 1) & 7] >>> 48)) & 255];
                jArr4[i10] = jArr4[i10] ^ C2[((int) (jArr6[(i10 - 2) & 7] >>> 40)) & 255];
                jArr4[i10] = jArr4[i10] ^ C3[((int) (jArr6[(i10 - 3) & 7] >>> 32)) & 255];
                jArr4[i10] = jArr4[i10] ^ C4[((int) (jArr6[(i10 - 4) & 7] >>> 24)) & 255];
                jArr4[i10] = jArr4[i10] ^ C5[((int) (jArr6[(i10 - 5) & 7] >>> 16)) & 255];
                jArr4[i10] = jArr4[i10] ^ C6[((int) (jArr6[(i10 - 6) & 7] >>> 8)) & 255];
                jArr4[i10] = jArr4[i10] ^ C7[((int) jArr6[(i10 - 7) & 7]) & 255];
                i10++;
                i9 = i9;
            }
            long[] jArr7 = this._L;
            long[] jArr8 = this._K;
            System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
            long[] jArr9 = this._K;
            jArr9[0] = jArr9[0] ^ this._rc[i9];
            int i11 = 0;
            while (true) {
                jArr = this._L;
                if (i11 < 8) {
                    jArr[i11] = this._K[i11];
                    long j11 = jArr[i11];
                    long[] jArr10 = C0;
                    long[] jArr11 = this._state;
                    jArr[i11] = j11 ^ jArr10[((int) (jArr11[(i11 + 0) & 7] >>> 56)) & 255];
                    jArr[i11] = jArr[i11] ^ C1[((int) (jArr11[(i11 - 1) & 7] >>> 48)) & 255];
                    jArr[i11] = jArr[i11] ^ C2[((int) (jArr11[(i11 - 2) & 7] >>> 40)) & 255];
                    jArr[i11] = jArr[i11] ^ C3[((int) (jArr11[(i11 - 3) & 7] >>> 32)) & 255];
                    jArr[i11] = jArr[i11] ^ C4[((int) (jArr11[(i11 - 4) & 7] >>> 24)) & 255];
                    jArr[i11] = jArr[i11] ^ C5[((int) (jArr11[(i11 - 5) & 7] >>> 16)) & 255];
                    jArr[i11] = jArr[i11] ^ C6[((int) (jArr11[(i11 - 6) & 7] >>> 8)) & 255];
                    jArr[i11] = jArr[i11] ^ C7[((int) jArr11[(i11 - 7) & 7]) & 255];
                    i11++;
                }
            }
            long[] jArr12 = this._state;
            System.arraycopy(jArr, 0, jArr12, 0, jArr12.length);
            i9++;
        }
        for (int i12 = 0; i12 < 8; i12++) {
            long[] jArr13 = this._hash;
            jArr13[i12] = jArr13[i12] ^ (this._state[i12] ^ this._block[i12]);
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this._bufferPos = 0;
        a.u(this._bitCount, (short) 0);
        a.s(this._buffer, (byte) 0);
        a.t(this._hash, 0L);
        a.t(this._K, 0L);
        a.t(this._L, 0L);
        a.t(this._block, 0L);
        a.t(this._state, 0L);
    }

    @Override // v6.e
    public void reset(e eVar) {
        WhirlpoolDigest whirlpoolDigest = (WhirlpoolDigest) eVar;
        long[] jArr = whirlpoolDigest._rc;
        long[] jArr2 = this._rc;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        byte[] bArr = whirlpoolDigest._buffer;
        byte[] bArr2 = this._buffer;
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        this._bufferPos = whirlpoolDigest._bufferPos;
        short[] sArr = whirlpoolDigest._bitCount;
        short[] sArr2 = this._bitCount;
        System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
        long[] jArr3 = whirlpoolDigest._hash;
        long[] jArr4 = this._hash;
        System.arraycopy(jArr3, 0, jArr4, 0, jArr4.length);
        long[] jArr5 = whirlpoolDigest._K;
        long[] jArr6 = this._K;
        System.arraycopy(jArr5, 0, jArr6, 0, jArr6.length);
        long[] jArr7 = whirlpoolDigest._L;
        long[] jArr8 = this._L;
        System.arraycopy(jArr7, 0, jArr8, 0, jArr8.length);
        long[] jArr9 = whirlpoolDigest._block;
        long[] jArr10 = this._block;
        System.arraycopy(jArr9, 0, jArr10, 0, jArr10.length);
        long[] jArr11 = whirlpoolDigest._state;
        long[] jArr12 = this._state;
        System.arraycopy(jArr11, 0, jArr12, 0, jArr12.length);
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        byte[] bArr = this._buffer;
        int i8 = this._bufferPos;
        bArr[i8] = b8;
        int i9 = i8 + 1;
        this._bufferPos = i9;
        if (i9 == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        increment();
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        while (i9 > 0) {
            update(bArr[i8]);
            i8++;
            i9--;
        }
    }
}
