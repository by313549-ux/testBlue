package d6;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    protected final BigInteger f5808a;

    /* renamed from: b  reason: collision with root package name */
    protected final BigInteger f5809b;

    /* renamed from: c  reason: collision with root package name */
    protected final BigInteger f5810c;

    /* renamed from: d  reason: collision with root package name */
    protected final BigInteger f5811d;

    /* renamed from: e  reason: collision with root package name */
    protected final BigInteger f5812e;

    /* renamed from: f  reason: collision with root package name */
    protected final BigInteger f5813f;

    /* renamed from: g  reason: collision with root package name */
    protected final BigInteger f5814g;

    /* renamed from: h  reason: collision with root package name */
    protected final BigInteger f5815h;

    /* renamed from: i  reason: collision with root package name */
    protected final int f5816i;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger[] bigIntegerArr, BigInteger[] bigIntegerArr2, BigInteger bigInteger3, BigInteger bigInteger4, int i8) {
        a(bigIntegerArr, "v1");
        a(bigIntegerArr2, "v2");
        this.f5808a = bigInteger;
        this.f5809b = bigInteger2;
        this.f5810c = bigIntegerArr[0];
        this.f5811d = bigIntegerArr[1];
        this.f5812e = bigIntegerArr2[0];
        this.f5813f = bigIntegerArr2[1];
        this.f5814g = bigInteger3;
        this.f5815h = bigInteger4;
        this.f5816i = i8;
    }

    private static void a(BigInteger[] bigIntegerArr, String str) {
        if (bigIntegerArr == null || bigIntegerArr.length != 2 || bigIntegerArr[0] == null || bigIntegerArr[1] == null) {
            throw new IllegalArgumentException("'" + str + "' must consist of exactly 2 (non-null) values");
        }
    }

    public BigInteger b() {
        return this.f5808a;
    }

    public int c() {
        return this.f5816i;
    }

    public BigInteger d() {
        return this.f5814g;
    }

    public BigInteger e() {
        return this.f5815h;
    }

    public BigInteger f() {
        return this.f5810c;
    }

    public BigInteger g() {
        return this.f5811d;
    }

    public BigInteger h() {
        return this.f5812e;
    }

    public BigInteger i() {
        return this.f5813f;
    }
}
