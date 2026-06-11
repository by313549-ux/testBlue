package f5;

import org.spongycastle.crypto.DerivationFunction;
import org.spongycastle.crypto.DerivationParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KDFParameters;

/* loaded from: classes.dex */
public class a implements DerivationFunction {

    /* renamed from: a  reason: collision with root package name */
    private Digest f6537a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f6538b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f6539c;

    /* renamed from: d  reason: collision with root package name */
    private int f6540d;

    public a(Digest digest) {
        this.f6537a = digest;
        this.f6540d = digest.getDigestSize();
    }

    private void a(int i8, byte[] bArr) {
        bArr[0] = (byte) (i8 >>> 24);
        bArr[1] = (byte) (i8 >>> 16);
        bArr[2] = (byte) (i8 >>> 8);
        bArr[3] = (byte) (i8 >>> 0);
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i8, int i9) {
        int i10;
        int i11;
        if (bArr.length - i9 >= i8) {
            byte[] bArr2 = new byte[this.f6540d];
            byte[] bArr3 = new byte[4];
            this.f6537a.reset();
            int i12 = 1;
            if (i9 > this.f6540d) {
                i10 = 0;
                while (true) {
                    a(i12, bArr3);
                    this.f6537a.update(bArr3, 0, 4);
                    Digest digest = this.f6537a;
                    byte[] bArr4 = this.f6538b;
                    digest.update(bArr4, 0, bArr4.length);
                    Digest digest2 = this.f6537a;
                    byte[] bArr5 = this.f6539c;
                    digest2.update(bArr5, 0, bArr5.length);
                    this.f6537a.doFinal(bArr2, 0);
                    System.arraycopy(bArr2, 0, bArr, i8 + i10, this.f6540d);
                    int i13 = this.f6540d;
                    i10 += i13;
                    i11 = i12 + 1;
                    if (i12 >= i9 / i13) {
                        break;
                    }
                    i12 = i11;
                }
                i12 = i11;
            } else {
                i10 = 0;
            }
            if (i10 < i9) {
                a(i12, bArr3);
                this.f6537a.update(bArr3, 0, 4);
                Digest digest3 = this.f6537a;
                byte[] bArr6 = this.f6538b;
                digest3.update(bArr6, 0, bArr6.length);
                Digest digest4 = this.f6537a;
                byte[] bArr7 = this.f6539c;
                digest4.update(bArr7, 0, bArr7.length);
                this.f6537a.doFinal(bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i8 + i10, i9 - i10);
            }
            return i9;
        }
        throw new OutputLengthException("output buffer too small");
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        if (derivationParameters instanceof KDFParameters) {
            KDFParameters kDFParameters = (KDFParameters) derivationParameters;
            this.f6538b = kDFParameters.getSharedSecret();
            this.f6539c = kDFParameters.getIV();
            return;
        }
        throw new IllegalArgumentException("KDF parameters required for generator");
    }
}
