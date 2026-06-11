package j5;

import java.util.Hashtable;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.prng.EntropySource;
import v6.a;
import v6.d;

/* loaded from: classes.dex */
public class c implements d {

    /* renamed from: h  reason: collision with root package name */
    private static final byte[] f7210h = {1};

    /* renamed from: i  reason: collision with root package name */
    private static final Hashtable f7211i;

    /* renamed from: a  reason: collision with root package name */
    private Digest f7212a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f7213b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f7214c;

    /* renamed from: d  reason: collision with root package name */
    private long f7215d;

    /* renamed from: e  reason: collision with root package name */
    private EntropySource f7216e;

    /* renamed from: f  reason: collision with root package name */
    private int f7217f;

    /* renamed from: g  reason: collision with root package name */
    private int f7218g;

    static {
        Hashtable hashtable = new Hashtable();
        f7211i = hashtable;
        hashtable.put("SHA-1", d.b(440));
        hashtable.put("SHA-224", d.b(440));
        hashtable.put("SHA-256", d.b(440));
        hashtable.put("SHA-512/256", d.b(440));
        hashtable.put("SHA-512/224", d.b(440));
        hashtable.put("SHA-384", d.b(888));
        hashtable.put("SHA-512", d.b(888));
    }

    public c(Digest digest, int i8, EntropySource entropySource, byte[] bArr, byte[] bArr2) {
        if (i8 > e.a(digest)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (entropySource.entropySize() >= i8) {
            this.f7212a = digest;
            this.f7216e = entropySource;
            this.f7217f = i8;
            this.f7218g = ((Integer) f7211i.get(digest.getAlgorithmName())).intValue();
            byte[] c8 = e.c(this.f7212a, a.m(e(), bArr2, bArr), this.f7218g);
            this.f7213b = c8;
            byte[] bArr3 = new byte[c8.length + 1];
            System.arraycopy(c8, 0, bArr3, 1, c8.length);
            this.f7214c = e.c(this.f7212a, bArr3, this.f7218g);
            this.f7215d = 1L;
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    private void c(byte[] bArr, byte[] bArr2) {
        int i8 = 0;
        for (int i9 = 1; i9 <= bArr2.length; i9++) {
            int i10 = (bArr[bArr.length - i9] & 255) + (bArr2[bArr2.length - i9] & 255) + i8;
            i8 = i10 > 255 ? 1 : 0;
            bArr[bArr.length - i9] = (byte) i10;
        }
        for (int length = bArr2.length + 1; length <= bArr.length; length++) {
            int i11 = (bArr[bArr.length - length] & 255) + i8;
            i8 = i11 > 255 ? 1 : 0;
            bArr[bArr.length - length] = (byte) i11;
        }
    }

    private void d(byte[] bArr, byte[] bArr2) {
        this.f7212a.update(bArr, 0, bArr.length);
        this.f7212a.doFinal(bArr2, 0);
    }

    private byte[] e() {
        byte[] entropy = this.f7216e.getEntropy();
        if (entropy.length >= (this.f7217f + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private byte[] f(byte[] bArr) {
        byte[] bArr2 = new byte[this.f7212a.getDigestSize()];
        d(bArr, bArr2);
        return bArr2;
    }

    private byte[] g(byte[] bArr, int i8) {
        int i9 = i8 / 8;
        int digestSize = i9 / this.f7212a.getDigestSize();
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        byte[] bArr3 = new byte[i9];
        int digestSize2 = this.f7212a.getDigestSize();
        byte[] bArr4 = new byte[digestSize2];
        for (int i10 = 0; i10 <= digestSize; i10++) {
            d(bArr2, bArr4);
            int i11 = i10 * digestSize2;
            int i12 = i9 - i11;
            if (i12 > digestSize2) {
                i12 = digestSize2;
            }
            System.arraycopy(bArr4, 0, bArr3, i11, i12);
            c(bArr2, f7210h);
        }
        return bArr3;
    }

    @Override // j5.d
    public int a(byte[] bArr, byte[] bArr2, boolean z7) {
        long j8;
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        } else if (this.f7215d > 140737488355328L) {
            return -1;
        } else {
            if (z7) {
                b(bArr2);
                bArr2 = null;
            }
            if (bArr2 != null) {
                byte[] bArr3 = this.f7213b;
                byte[] bArr4 = new byte[bArr3.length + 1 + bArr2.length];
                bArr4[0] = 2;
                System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
                System.arraycopy(bArr2, 0, bArr4, this.f7213b.length + 1, bArr2.length);
                c(this.f7213b, f(bArr4));
            }
            byte[] g8 = g(this.f7213b, length);
            byte[] bArr5 = this.f7213b;
            byte[] bArr6 = new byte[bArr5.length + 1];
            System.arraycopy(bArr5, 0, bArr6, 1, bArr5.length);
            bArr6[0] = 3;
            c(this.f7213b, f(bArr6));
            c(this.f7213b, this.f7214c);
            c(this.f7213b, new byte[]{(byte) (j8 >> 24), (byte) (j8 >> 16), (byte) (j8 >> 8), (byte) this.f7215d});
            this.f7215d++;
            System.arraycopy(g8, 0, bArr, 0, bArr.length);
            return length;
        }
    }

    @Override // j5.d
    public void b(byte[] bArr) {
        byte[] c8 = e.c(this.f7212a, a.n(f7210h, this.f7213b, e(), bArr), this.f7218g);
        this.f7213b = c8;
        byte[] bArr2 = new byte[c8.length + 1];
        bArr2[0] = 0;
        System.arraycopy(c8, 0, bArr2, 1, c8.length);
        this.f7214c = e.c(this.f7212a, bArr2, this.f7218g);
        this.f7215d = 1L;
    }
}
