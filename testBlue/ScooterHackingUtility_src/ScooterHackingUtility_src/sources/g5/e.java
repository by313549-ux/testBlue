package g5;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.params.DHParameters;
import org.spongycastle.crypto.params.DHValidationParameters;

/* loaded from: classes.dex */
public class e {

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f6725d = BigInteger.valueOf(2);

    /* renamed from: a  reason: collision with root package name */
    private int f6726a;

    /* renamed from: b  reason: collision with root package name */
    private int f6727b;

    /* renamed from: c  reason: collision with root package name */
    private SecureRandom f6728c;

    public DHParameters a() {
        BigInteger[] a8 = f.a(this.f6726a, this.f6727b, this.f6728c);
        BigInteger bigInteger = a8[0];
        BigInteger bigInteger2 = a8[1];
        return new DHParameters(bigInteger, f.b(bigInteger, bigInteger2, this.f6728c), bigInteger2, f6725d, (DHValidationParameters) null);
    }

    public void b(int i8, int i9, SecureRandom secureRandom) {
        this.f6726a = i8;
        this.f6727b = i9;
        this.f6728c = secureRandom;
    }
}
