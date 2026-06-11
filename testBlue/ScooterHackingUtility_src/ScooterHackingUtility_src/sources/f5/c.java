package f5;

import java.io.IOException;
import l4.a1;
import l4.f;
import l4.f1;
import l4.n;
import l4.w0;
import org.spongycastle.crypto.DerivationFunction;
import org.spongycastle.crypto.DerivationParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.OutputLengthException;
import v6.g;

/* loaded from: classes.dex */
public class c implements DerivationFunction {

    /* renamed from: a  reason: collision with root package name */
    private final Digest f6545a;

    /* renamed from: b  reason: collision with root package name */
    private n f6546b;

    /* renamed from: c  reason: collision with root package name */
    private int f6547c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f6548d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f6549e;

    public c(Digest digest) {
        this.f6545a = digest;
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i8, int i9) {
        boolean z7;
        int i10 = i9;
        int i11 = i8;
        if (bArr.length - i10 >= i11) {
            long j8 = i10;
            int digestSize = this.f6545a.getDigestSize();
            if (j8 <= 8589934591L) {
                long j9 = digestSize;
                int i12 = (int) (((j8 + j9) - 1) / j9);
                byte[] bArr2 = new byte[this.f6545a.getDigestSize()];
                int i13 = 0;
                int i14 = 0;
                int i15 = 1;
                while (i14 < i12) {
                    Digest digest = this.f6545a;
                    byte[] bArr3 = this.f6548d;
                    digest.update(bArr3, i13, bArr3.length);
                    f fVar = new f();
                    f fVar2 = new f();
                    fVar2.a(this.f6546b);
                    fVar2.a(new w0(g.f(i15)));
                    fVar.a(new a1(fVar2));
                    if (this.f6549e != null) {
                        z7 = true;
                        fVar.a(new f1(true, i13, new w0(this.f6549e)));
                    } else {
                        z7 = true;
                    }
                    fVar.a(new f1(z7, 2, new w0(g.f(this.f6547c))));
                    try {
                        byte[] e8 = new a1(fVar).e("DER");
                        this.f6545a.update(e8, 0, e8.length);
                        this.f6545a.doFinal(bArr2, 0);
                        if (i10 > digestSize) {
                            System.arraycopy(bArr2, 0, bArr, i11, digestSize);
                            i11 += digestSize;
                            i10 -= digestSize;
                        } else {
                            System.arraycopy(bArr2, 0, bArr, i11, i10);
                        }
                        i15++;
                        i14++;
                        i13 = 0;
                    } catch (IOException e9) {
                        throw new IllegalArgumentException("unable to encode parameter info: " + e9.getMessage());
                    }
                }
                this.f6545a.reset();
                return (int) j8;
            }
            throw new IllegalArgumentException("Output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        b bVar = (b) derivationParameters;
        this.f6546b = bVar.a();
        this.f6547c = bVar.c();
        this.f6548d = bVar.d();
        this.f6549e = bVar.b();
    }
}
