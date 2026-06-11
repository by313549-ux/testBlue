package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.ExtendedDigest;
import v6.a;

/* loaded from: classes.dex */
public class Blake2bDigest implements ExtendedDigest {
    private static final int BLOCK_LENGTH_BYTES = 128;
    private static final long[] blake2b_IV = {7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    private static final byte[][] blake2b_sigma = {new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}, new byte[]{11, 8, 12, 0, 5, 2, 15, 13, 10, 14, 3, 6, 7, 1, 9, 4}, new byte[]{7, 9, 3, 1, 13, 12, 11, 14, 2, 6, 5, 10, 4, 0, 15, 8}, new byte[]{9, 0, 5, 7, 2, 4, 10, 15, 14, 1, 11, 12, 6, 8, 3, 13}, new byte[]{2, 12, 6, 10, 0, 11, 8, 3, 4, 13, 7, 5, 15, 14, 1, 9}, new byte[]{12, 5, 1, 15, 14, 13, 4, 10, 0, 7, 6, 3, 9, 2, 8, 11}, new byte[]{13, 11, 7, 14, 12, 1, 3, 9, 5, 0, 15, 4, 8, 6, 2, 10}, new byte[]{6, 15, 14, 9, 11, 3, 0, 8, 12, 2, 13, 7, 1, 4, 10, 5}, new byte[]{10, 2, 8, 4, 7, 6, 1, 5, 15, 11, 9, 14, 3, 12, 13, 0}, new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}, new byte[]{14, 10, 4, 8, 9, 15, 13, 6, 1, 12, 0, 2, 11, 7, 5, 3}};
    private static int rOUNDS = 12;
    private byte[] buffer;
    private int bufferPos;
    private long[] chainValue;
    private int digestLength;

    /* renamed from: f0  reason: collision with root package name */
    private long f9146f0;
    private long[] internalState;
    private byte[] key;
    private int keyLength;
    private byte[] personalization;
    private byte[] salt;

    /* renamed from: t0  reason: collision with root package name */
    private long f9147t0;

    /* renamed from: t1  reason: collision with root package name */
    private long f9148t1;

    public Blake2bDigest() {
        this(512);
    }

    public Blake2bDigest(int i8) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f9147t0 = 0L;
        this.f9148t1 = 0L;
        this.f9146f0 = 0L;
        if (i8 == 160 || i8 == 256 || i8 == 384 || i8 == 512) {
            this.buffer = new byte[BLOCK_LENGTH_BYTES];
            this.keyLength = 0;
            this.digestLength = i8 / 8;
            init();
            return;
        }
        throw new IllegalArgumentException("Blake2b digest restricted to one of [160, 256, 384, 512]");
    }

    public Blake2bDigest(Blake2bDigest blake2bDigest) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f9147t0 = 0L;
        this.f9148t1 = 0L;
        this.f9146f0 = 0L;
        this.bufferPos = blake2bDigest.bufferPos;
        this.buffer = a.e(blake2bDigest.buffer);
        this.keyLength = blake2bDigest.keyLength;
        this.key = a.e(blake2bDigest.key);
        this.digestLength = blake2bDigest.digestLength;
        this.chainValue = a.h(blake2bDigest.chainValue);
        this.personalization = a.e(blake2bDigest.personalization);
        this.salt = a.e(blake2bDigest.salt);
        this.f9147t0 = blake2bDigest.f9147t0;
        this.f9148t1 = blake2bDigest.f9148t1;
        this.f9146f0 = blake2bDigest.f9146f0;
    }

    public Blake2bDigest(byte[] bArr) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f9147t0 = 0L;
        this.f9148t1 = 0L;
        this.f9146f0 = 0L;
        this.buffer = new byte[BLOCK_LENGTH_BYTES];
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.key = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            if (bArr.length <= 64) {
                this.keyLength = bArr.length;
                System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
                this.bufferPos = BLOCK_LENGTH_BYTES;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        this.digestLength = 64;
        init();
    }

    public Blake2bDigest(byte[] bArr, int i8, byte[] bArr2, byte[] bArr3) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.f9147t0 = 0L;
        this.f9148t1 = 0L;
        this.f9146f0 = 0L;
        this.buffer = new byte[BLOCK_LENGTH_BYTES];
        if (i8 < 1 || i8 > 64) {
            throw new IllegalArgumentException("Invalid digest length (required: 1 - 64)");
        }
        this.digestLength = i8;
        if (bArr2 != null) {
            if (bArr2.length == 16) {
                byte[] bArr4 = new byte[16];
                this.salt = bArr4;
                System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length);
            } else {
                throw new IllegalArgumentException("salt length must be exactly 16 bytes");
            }
        }
        if (bArr3 != null) {
            if (bArr3.length == 16) {
                byte[] bArr5 = new byte[16];
                this.personalization = bArr5;
                System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
            } else {
                throw new IllegalArgumentException("personalization length must be exactly 16 bytes");
            }
        }
        if (bArr != null) {
            byte[] bArr6 = new byte[bArr.length];
            this.key = bArr6;
            System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
            if (bArr.length <= 64) {
                this.keyLength = bArr.length;
                System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
                this.bufferPos = BLOCK_LENGTH_BYTES;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        init();
    }

    private void G(long j8, long j9, int i8, int i9, int i10, int i11) {
        long[] jArr = this.internalState;
        jArr[i8] = jArr[i8] + jArr[i9] + j8;
        jArr[i11] = rotr64(jArr[i11] ^ jArr[i8], 32);
        long[] jArr2 = this.internalState;
        jArr2[i10] = jArr2[i10] + jArr2[i11];
        jArr2[i9] = rotr64(jArr2[i9] ^ jArr2[i10], 24);
        long[] jArr3 = this.internalState;
        jArr3[i8] = jArr3[i8] + jArr3[i9] + j9;
        jArr3[i11] = rotr64(jArr3[i11] ^ jArr3[i8], 16);
        long[] jArr4 = this.internalState;
        jArr4[i10] = jArr4[i10] + jArr4[i11];
        jArr4[i9] = rotr64(jArr4[i9] ^ jArr4[i10], 63);
    }

    private final long bytes2long(byte[] bArr, int i8) {
        return ((bArr[i8 + 7] & 255) << 56) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16) | ((bArr[i8 + 3] & 255) << 24) | ((bArr[i8 + 4] & 255) << 32) | ((bArr[i8 + 5] & 255) << 40) | ((bArr[i8 + 6] & 255) << 48);
    }

    private void compress(byte[] bArr, int i8) {
        initializeInternalState();
        long[] jArr = new long[16];
        int i9 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            jArr[i10] = bytes2long(bArr, (i10 * 8) + i8);
        }
        for (int i11 = 0; i11 < rOUNDS; i11++) {
            byte[][] bArr2 = blake2b_sigma;
            G(jArr[bArr2[i11][0]], jArr[bArr2[i11][1]], 0, 4, 8, 12);
            G(jArr[bArr2[i11][2]], jArr[bArr2[i11][3]], 1, 5, 9, 13);
            G(jArr[bArr2[i11][4]], jArr[bArr2[i11][5]], 2, 6, 10, 14);
            G(jArr[bArr2[i11][6]], jArr[bArr2[i11][7]], 3, 7, 11, 15);
            G(jArr[bArr2[i11][8]], jArr[bArr2[i11][9]], 0, 5, 10, 15);
            G(jArr[bArr2[i11][10]], jArr[bArr2[i11][11]], 1, 6, 11, 12);
            G(jArr[bArr2[i11][12]], jArr[bArr2[i11][13]], 2, 7, 8, 13);
            G(jArr[bArr2[i11][14]], jArr[bArr2[i11][15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.chainValue;
            if (i9 < jArr2.length) {
                long j8 = jArr2[i9];
                long[] jArr3 = this.internalState;
                jArr2[i9] = (j8 ^ jArr3[i9]) ^ jArr3[i9 + 8];
                i9++;
            } else {
                return;
            }
        }
    }

    private void init() {
        if (this.chainValue == null) {
            long[] jArr = new long[8];
            this.chainValue = jArr;
            long[] jArr2 = blake2b_IV;
            jArr[0] = jArr2[0] ^ ((this.digestLength | (this.keyLength << 8)) | 16842752);
            jArr[1] = jArr2[1];
            jArr[2] = jArr2[2];
            jArr[3] = jArr2[3];
            jArr[4] = jArr2[4];
            jArr[5] = jArr2[5];
            byte[] bArr = this.salt;
            if (bArr != null) {
                jArr[4] = jArr[4] ^ bytes2long(bArr, 0);
                long[] jArr3 = this.chainValue;
                jArr3[5] = jArr3[5] ^ bytes2long(this.salt, 8);
            }
            long[] jArr4 = this.chainValue;
            jArr4[6] = jArr2[6];
            jArr4[7] = jArr2[7];
            byte[] bArr2 = this.personalization;
            if (bArr2 != null) {
                jArr4[6] = bytes2long(bArr2, 0) ^ jArr4[6];
                long[] jArr5 = this.chainValue;
                jArr5[7] = jArr5[7] ^ bytes2long(this.personalization, 8);
            }
        }
    }

    private void initializeInternalState() {
        long[] jArr = this.chainValue;
        System.arraycopy(jArr, 0, this.internalState, 0, jArr.length);
        long[] jArr2 = blake2b_IV;
        System.arraycopy(jArr2, 0, this.internalState, this.chainValue.length, 4);
        long[] jArr3 = this.internalState;
        jArr3[12] = this.f9147t0 ^ jArr2[4];
        jArr3[13] = this.f9148t1 ^ jArr2[5];
        jArr3[14] = this.f9146f0 ^ jArr2[6];
        jArr3[15] = jArr2[7];
    }

    private final byte[] long2bytes(long j8) {
        return new byte[]{(byte) j8, (byte) (j8 >> 8), (byte) (j8 >> 16), (byte) (j8 >> 24), (byte) (j8 >> 32), (byte) (j8 >> 40), (byte) (j8 >> 48), (byte) (j8 >> 56)};
    }

    private long rotr64(long j8, int i8) {
        return (j8 << (64 - i8)) | (j8 >>> i8);
    }

    public void clearKey() {
        byte[] bArr = this.key;
        if (bArr != null) {
            a.s(bArr, (byte) 0);
            a.s(this.buffer, (byte) 0);
        }
    }

    public void clearSalt() {
        byte[] bArr = this.salt;
        if (bArr != null) {
            a.s(bArr, (byte) 0);
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i8) {
        long[] jArr;
        int i9;
        this.f9146f0 = -1L;
        long j8 = this.f9147t0;
        int i10 = this.bufferPos;
        long j9 = j8 + i10;
        this.f9147t0 = j9;
        if (j9 < 0 && i10 > (-j9)) {
            this.f9148t1++;
        }
        compress(this.buffer, 0);
        a.s(this.buffer, (byte) 0);
        a.t(this.internalState, 0L);
        int i11 = 0;
        while (true) {
            jArr = this.chainValue;
            if (i11 >= jArr.length || (i9 = i11 * 8) >= this.digestLength) {
                break;
            }
            byte[] long2bytes = long2bytes(jArr[i11]);
            int i12 = this.digestLength;
            if (i9 < i12 - 8) {
                System.arraycopy(long2bytes, 0, bArr, i9 + i8, 8);
            } else {
                System.arraycopy(long2bytes, 0, bArr, i8 + i9, i12 - i9);
            }
            i11++;
        }
        a.t(jArr, 0L);
        reset();
        return this.digestLength;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Blake2b";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return BLOCK_LENGTH_BYTES;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.bufferPos = 0;
        this.f9146f0 = 0L;
        this.f9147t0 = 0L;
        this.f9148t1 = 0L;
        this.chainValue = null;
        a.s(this.buffer, (byte) 0);
        byte[] bArr = this.key;
        if (bArr != null) {
            System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
            this.bufferPos = BLOCK_LENGTH_BYTES;
        }
        init();
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b8) {
        int i8 = this.bufferPos;
        if (128 - i8 == 0) {
            long j8 = this.f9147t0 + 128;
            this.f9147t0 = j8;
            if (j8 == 0) {
                this.f9148t1++;
            }
            compress(this.buffer, 0);
            a.s(this.buffer, (byte) 0);
            this.buffer[0] = b8;
            this.bufferPos = 1;
            return;
        }
        this.buffer[i8] = b8;
        this.bufferPos = i8 + 1;
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i8, int i9) {
        int i10;
        if (bArr != null && i9 != 0) {
            int i11 = this.bufferPos;
            if (i11 != 0) {
                i10 = 128 - i11;
                if (i10 < i9) {
                    System.arraycopy(bArr, i8, this.buffer, i11, i10);
                    long j8 = this.f9147t0 + 128;
                    this.f9147t0 = j8;
                    if (j8 == 0) {
                        this.f9148t1++;
                    }
                    compress(this.buffer, 0);
                    this.bufferPos = 0;
                    a.s(this.buffer, (byte) 0);
                } else {
                    System.arraycopy(bArr, i8, this.buffer, i11, i9);
                    this.bufferPos += i9;
                }
            } else {
                i10 = 0;
            }
            int i12 = i9 + i8;
            int i13 = i12 - 128;
            int i14 = i8 + i10;
            while (i14 < i13) {
                long j9 = this.f9147t0 + 128;
                this.f9147t0 = j9;
                if (j9 == 0) {
                    this.f9148t1++;
                }
                compress(bArr, i14);
                i14 += BLOCK_LENGTH_BYTES;
            }
            i9 = i12 - i14;
            System.arraycopy(bArr, i14, this.buffer, 0, i9);
            this.bufferPos += i9;
        }
    }
}
