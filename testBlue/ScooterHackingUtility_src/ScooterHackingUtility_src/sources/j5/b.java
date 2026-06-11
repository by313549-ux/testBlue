package j5;

import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.prng.EntropySource;
import v6.a;

/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f7204a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f7205b;

    /* renamed from: c  reason: collision with root package name */
    private long f7206c;

    /* renamed from: d  reason: collision with root package name */
    private EntropySource f7207d;

    /* renamed from: e  reason: collision with root package name */
    private Mac f7208e;

    /* renamed from: f  reason: collision with root package name */
    private int f7209f;

    public b(Mac mac, int i8, EntropySource entropySource, byte[] bArr, byte[] bArr2) {
        if (i8 > e.b(mac)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        } else if (entropySource.entropySize() >= i8) {
            this.f7209f = i8;
            this.f7207d = entropySource;
            this.f7208e = mac;
            byte[] m8 = a.m(c(), bArr2, bArr);
            byte[] bArr3 = new byte[mac.getMacSize()];
            this.f7204a = bArr3;
            byte[] bArr4 = new byte[bArr3.length];
            this.f7205b = bArr4;
            a.s(bArr4, (byte) 1);
            d(m8);
            this.f7206c = 1L;
        } else {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
    }

    private byte[] c() {
        byte[] entropy = this.f7207d.getEntropy();
        if (entropy.length >= (this.f7209f + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    private void d(byte[] bArr) {
        e(bArr, (byte) 0);
        if (bArr != null) {
            e(bArr, (byte) 1);
        }
    }

    private void e(byte[] bArr, byte b8) {
        this.f7208e.init(new KeyParameter(this.f7204a));
        Mac mac = this.f7208e;
        byte[] bArr2 = this.f7205b;
        mac.update(bArr2, 0, bArr2.length);
        this.f7208e.update(b8);
        if (bArr != null) {
            this.f7208e.update(bArr, 0, bArr.length);
        }
        this.f7208e.doFinal(this.f7204a, 0);
        this.f7208e.init(new KeyParameter(this.f7204a));
        Mac mac2 = this.f7208e;
        byte[] bArr3 = this.f7205b;
        mac2.update(bArr3, 0, bArr3.length);
        this.f7208e.doFinal(this.f7205b, 0);
    }

    @Override // j5.d
    public int a(byte[] bArr, byte[] bArr2, boolean z7) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        } else if (this.f7206c > 140737488355328L) {
            return -1;
        } else {
            if (z7) {
                b(bArr2);
                bArr2 = null;
            }
            if (bArr2 != null) {
                d(bArr2);
            }
            int length2 = bArr.length;
            byte[] bArr3 = new byte[length2];
            int length3 = bArr.length / this.f7205b.length;
            this.f7208e.init(new KeyParameter(this.f7204a));
            for (int i8 = 0; i8 < length3; i8++) {
                Mac mac = this.f7208e;
                byte[] bArr4 = this.f7205b;
                mac.update(bArr4, 0, bArr4.length);
                this.f7208e.doFinal(this.f7205b, 0);
                byte[] bArr5 = this.f7205b;
                System.arraycopy(bArr5, 0, bArr3, bArr5.length * i8, bArr5.length);
            }
            byte[] bArr6 = this.f7205b;
            if (bArr6.length * length3 < length2) {
                this.f7208e.update(bArr6, 0, bArr6.length);
                this.f7208e.doFinal(this.f7205b, 0);
                byte[] bArr7 = this.f7205b;
                System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
            }
            d(bArr2);
            this.f7206c++;
            System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
            return length;
        }
    }

    @Override // j5.d
    public void b(byte[] bArr) {
        d(a.l(c(), bArr));
        this.f7206c = 1L;
    }
}
