package j5;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.prng.EntropySource;
import w6.d;

/* loaded from: classes.dex */
public class a implements d {

    /* renamed from: j  reason: collision with root package name */
    private static final byte[] f7194j = d.a("000102030405060708090A0B0C0D0E0F101112131415161718191A1B1C1D1E1F");

    /* renamed from: a  reason: collision with root package name */
    private EntropySource f7195a;

    /* renamed from: b  reason: collision with root package name */
    private BlockCipher f7196b;

    /* renamed from: c  reason: collision with root package name */
    private int f7197c;

    /* renamed from: d  reason: collision with root package name */
    private int f7198d;

    /* renamed from: e  reason: collision with root package name */
    private int f7199e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f7200f;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f7201g;

    /* renamed from: h  reason: collision with root package name */
    private long f7202h = 0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f7203i;

    public a(BlockCipher blockCipher, int i8, int i9, EntropySource entropySource, byte[] bArr, byte[] bArr2) {
        this.f7203i = false;
        this.f7195a = entropySource;
        this.f7196b = blockCipher;
        this.f7197c = i8;
        this.f7199e = i9;
        this.f7198d = (blockCipher.getBlockSize() * 8) + i8;
        this.f7203i = n(blockCipher);
        if (i9 > 256) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (m(blockCipher, i8) < i9) {
            throw new IllegalArgumentException("Requested security strength is not supported by block cipher and key size");
        } else if (entropySource.entropySize() >= i9) {
            e(l(), bArr2, bArr);
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    private void c(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        int blockSize = this.f7196b.getBlockSize();
        byte[] bArr5 = new byte[blockSize];
        int length = bArr4.length / blockSize;
        byte[] bArr6 = new byte[blockSize];
        this.f7196b.init(true, new KeyParameter(k(bArr2)));
        this.f7196b.processBlock(bArr3, 0, bArr5, 0);
        for (int i8 = 0; i8 < length; i8++) {
            h(bArr6, bArr5, bArr4, i8 * blockSize);
            this.f7196b.processBlock(bArr6, 0, bArr5, 0);
        }
        System.arraycopy(bArr5, 0, bArr, 0, bArr.length);
    }

    private byte[] d(byte[] bArr, int i8) {
        int blockSize = this.f7196b.getBlockSize();
        int length = bArr.length;
        int i9 = length + 8;
        byte[] bArr2 = new byte[((((i9 + 1) + blockSize) - 1) / blockSize) * blockSize];
        j(bArr2, length, 0);
        j(bArr2, i8 / 8, 4);
        System.arraycopy(bArr, 0, bArr2, 8, length);
        bArr2[i9] = Byte.MIN_VALUE;
        int i10 = this.f7197c;
        int i11 = (i10 / 8) + blockSize;
        byte[] bArr3 = new byte[i11];
        byte[] bArr4 = new byte[blockSize];
        byte[] bArr5 = new byte[blockSize];
        int i12 = i10 / 8;
        byte[] bArr6 = new byte[i12];
        System.arraycopy(f7194j, 0, bArr6, 0, i12);
        int i13 = 0;
        while (true) {
            int i14 = i13 * blockSize;
            if (i14 * 8 >= this.f7197c + (blockSize * 8)) {
                break;
            }
            j(bArr5, i13, 0);
            c(bArr4, bArr6, bArr5, bArr2);
            int i15 = i11 - i14;
            if (i15 > blockSize) {
                i15 = blockSize;
            }
            System.arraycopy(bArr4, 0, bArr3, i14, i15);
            i13++;
        }
        byte[] bArr7 = new byte[blockSize];
        System.arraycopy(bArr3, 0, bArr6, 0, i12);
        System.arraycopy(bArr3, i12, bArr7, 0, blockSize);
        int i16 = i8 / 2;
        byte[] bArr8 = new byte[i16];
        this.f7196b.init(true, new KeyParameter(k(bArr6)));
        int i17 = 0;
        while (true) {
            int i18 = i17 * blockSize;
            if (i18 >= i16) {
                return bArr8;
            }
            this.f7196b.processBlock(bArr7, 0, bArr7, 0);
            int i19 = i16 - i18;
            if (i19 > blockSize) {
                i19 = blockSize;
            }
            System.arraycopy(bArr7, 0, bArr8, i18, i19);
            i17++;
        }
    }

    private void e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] d8 = d(v6.a.m(bArr, bArr2, bArr3), this.f7198d);
        int blockSize = this.f7196b.getBlockSize();
        byte[] bArr4 = new byte[(this.f7197c + 7) / 8];
        this.f7200f = bArr4;
        byte[] bArr5 = new byte[blockSize];
        this.f7201g = bArr5;
        g(d8, bArr4, bArr5);
        this.f7202h = 1L;
    }

    private void f(byte[] bArr) {
        g(d(v6.a.l(l(), bArr), this.f7198d), this.f7200f, this.f7201g);
        this.f7202h = 1L;
    }

    private void g(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int length = bArr.length;
        byte[] bArr4 = new byte[length];
        byte[] bArr5 = new byte[this.f7196b.getBlockSize()];
        int blockSize = this.f7196b.getBlockSize();
        this.f7196b.init(true, new KeyParameter(k(bArr2)));
        int i8 = 0;
        while (true) {
            int i9 = i8 * blockSize;
            if (i9 < bArr.length) {
                i(bArr3);
                this.f7196b.processBlock(bArr3, 0, bArr5, 0);
                int i10 = length - i9;
                if (i10 > blockSize) {
                    i10 = blockSize;
                }
                System.arraycopy(bArr5, 0, bArr4, i9, i10);
                i8++;
            } else {
                h(bArr4, bArr, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr2, 0, bArr2.length);
                System.arraycopy(bArr4, bArr2.length, bArr3, 0, bArr3.length);
                return;
            }
        }
    }

    private void h(byte[] bArr, byte[] bArr2, byte[] bArr3, int i8) {
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArr[i9] = (byte) (bArr2[i9] ^ bArr3[i9 + i8]);
        }
    }

    private void i(byte[] bArr) {
        int i8 = 1;
        for (int i9 = 1; i9 <= bArr.length; i9++) {
            int i10 = (bArr[bArr.length - i9] & 255) + i8;
            i8 = i10 > 255 ? 1 : 0;
            bArr[bArr.length - i9] = (byte) i10;
        }
    }

    private void j(byte[] bArr, int i8, int i9) {
        bArr[i9 + 0] = (byte) (i8 >> 24);
        bArr[i9 + 1] = (byte) (i8 >> 16);
        bArr[i9 + 2] = (byte) (i8 >> 8);
        bArr[i9 + 3] = (byte) i8;
    }

    private byte[] l() {
        byte[] entropy = this.f7195a.getEntropy();
        if (entropy.length >= (this.f7199e + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private int m(BlockCipher blockCipher, int i8) {
        if (n(blockCipher) && i8 == 168) {
            return 112;
        }
        if (blockCipher.getAlgorithmName().equals("AES")) {
            return i8;
        }
        return -1;
    }

    private boolean n(BlockCipher blockCipher) {
        return blockCipher.getAlgorithmName().equals("DESede") || blockCipher.getAlgorithmName().equals("TDEA");
    }

    private void o(byte[] bArr, int i8, byte[] bArr2, int i9) {
        int i10 = i8 + 0;
        bArr2[i9 + 0] = (byte) (bArr[i10] & 254);
        int i11 = i8 + 1;
        bArr2[i9 + 1] = (byte) ((bArr[i10] << 7) | ((bArr[i11] & 252) >>> 1));
        int i12 = i8 + 2;
        bArr2[i9 + 2] = (byte) ((bArr[i11] << 6) | ((bArr[i12] & 248) >>> 2));
        int i13 = i8 + 3;
        bArr2[i9 + 3] = (byte) ((bArr[i12] << 5) | ((bArr[i13] & 240) >>> 3));
        int i14 = i8 + 4;
        bArr2[i9 + 4] = (byte) ((bArr[i13] << 4) | ((bArr[i14] & 224) >>> 4));
        int i15 = i8 + 5;
        bArr2[i9 + 5] = (byte) ((bArr[i14] << 3) | ((bArr[i15] & 192) >>> 5));
        int i16 = i8 + 6;
        bArr2[i9 + 6] = (byte) ((bArr[i15] << 2) | ((bArr[i16] & 128) >>> 6));
        int i17 = i9 + 7;
        bArr2[i17] = (byte) (bArr[i16] << 1);
        while (i9 <= i17) {
            byte b8 = bArr2[i9];
            bArr2[i9] = (byte) (((((b8 >> 7) ^ ((((((b8 >> 1) ^ (b8 >> 2)) ^ (b8 >> 3)) ^ (b8 >> 4)) ^ (b8 >> 5)) ^ (b8 >> 6))) ^ 1) & 1) | (b8 & 254));
            i9++;
        }
    }

    @Override // j5.d
    public int a(byte[] bArr, byte[] bArr2, boolean z7) {
        byte[] bArr3;
        boolean z8 = this.f7203i;
        long j8 = this.f7202h;
        if (z8) {
            if (j8 > 2147483648L) {
                return -1;
            }
            if (e.d(bArr, 512)) {
                throw new IllegalArgumentException("Number of bits per request limited to 4096");
            }
        } else if (j8 > 140737488355328L) {
            return -1;
        } else {
            if (e.d(bArr, 32768)) {
                throw new IllegalArgumentException("Number of bits per request limited to 262144");
            }
        }
        if (z7) {
            f(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            bArr3 = d(bArr2, this.f7198d);
            g(bArr3, this.f7200f, this.f7201g);
        } else {
            bArr3 = new byte[this.f7198d];
        }
        int length = this.f7201g.length;
        byte[] bArr4 = new byte[length];
        this.f7196b.init(true, new KeyParameter(k(this.f7200f)));
        for (int i8 = 0; i8 <= bArr.length / length; i8++) {
            int i9 = i8 * length;
            int length2 = bArr.length - i9 > length ? length : bArr.length - (this.f7201g.length * i8);
            if (length2 != 0) {
                i(this.f7201g);
                this.f7196b.processBlock(this.f7201g, 0, bArr4, 0);
                System.arraycopy(bArr4, 0, bArr, i9, length2);
            }
        }
        g(bArr3, this.f7200f, this.f7201g);
        this.f7202h++;
        return bArr.length * 8;
    }

    @Override // j5.d
    public void b(byte[] bArr) {
        f(bArr);
    }

    byte[] k(byte[] bArr) {
        if (!this.f7203i) {
            return bArr;
        }
        byte[] bArr2 = new byte[24];
        o(bArr, 0, bArr2, 0);
        o(bArr, 7, bArr2, 8);
        o(bArr, 14, bArr2, 16);
        return bArr2;
    }
}
