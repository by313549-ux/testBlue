package g5;

import org.spongycastle.crypto.DerivationParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.DigestDerivationFunction;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.ISO18033KDFParameters;
import org.spongycastle.crypto.params.KDFParameters;
import v6.g;

/* loaded from: classes.dex */
public class a implements DigestDerivationFunction {

    /* renamed from: a  reason: collision with root package name */
    private int f6716a;

    /* renamed from: b  reason: collision with root package name */
    private Digest f6717b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f6718c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f6719d;

    /* INFO: Access modifiers changed from: protected */
    public a(int i8, Digest digest) {
        this.f6716a = i8;
        this.f6717b = digest;
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i8, int i9) {
        int i10 = i9;
        int i11 = i8;
        if (bArr.length - i10 >= i11) {
            long j8 = i10;
            int digestSize = this.f6717b.getDigestSize();
            if (j8 <= 8589934591L) {
                long j9 = digestSize;
                int i12 = (int) (((j8 + j9) - 1) / j9);
                byte[] bArr2 = new byte[this.f6717b.getDigestSize()];
                byte[] bArr3 = new byte[4];
                g.d(this.f6716a, bArr3, 0);
                int i13 = this.f6716a & (-256);
                for (int i14 = 0; i14 < i12; i14++) {
                    Digest digest = this.f6717b;
                    byte[] bArr4 = this.f6718c;
                    digest.update(bArr4, 0, bArr4.length);
                    this.f6717b.update(bArr3, 0, 4);
                    byte[] bArr5 = this.f6719d;
                    if (bArr5 != null) {
                        this.f6717b.update(bArr5, 0, bArr5.length);
                    }
                    this.f6717b.doFinal(bArr2, 0);
                    if (i10 > digestSize) {
                        System.arraycopy(bArr2, 0, bArr, i11, digestSize);
                        i11 += digestSize;
                        i10 -= digestSize;
                    } else {
                        System.arraycopy(bArr2, 0, bArr, i11, i10);
                    }
                    byte b8 = (byte) (bArr3[3] + 1);
                    bArr3[3] = b8;
                    if (b8 == 0) {
                        i13 += 256;
                        g.d(i13, bArr3, 0);
                    }
                }
                this.f6717b.reset();
                return (int) j8;
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    @Override // org.spongycastle.crypto.DigestDerivationFunction
    public Digest getDigest() {
        return this.f6717b;
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        if (derivationParameters instanceof KDFParameters) {
            KDFParameters kDFParameters = (KDFParameters) derivationParameters;
            this.f6718c = kDFParameters.getSharedSecret();
            this.f6719d = kDFParameters.getIV();
        } else if (derivationParameters instanceof ISO18033KDFParameters) {
            this.f6718c = ((ISO18033KDFParameters) derivationParameters).getSeed();
            this.f6719d = null;
        } else {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
    }
}
