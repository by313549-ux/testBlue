package y4;

import java.math.BigInteger;
import java.util.Enumeration;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class d extends m {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f11349a;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f11350c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f11351d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f11352e;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f11353g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f11354h;

    /* renamed from: j  reason: collision with root package name */
    private BigInteger f11355j;

    /* renamed from: l  reason: collision with root package name */
    private BigInteger f11356l;

    /* renamed from: m  reason: collision with root package name */
    private BigInteger f11357m;

    /* renamed from: n  reason: collision with root package name */
    private t f11358n;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5, BigInteger bigInteger6, BigInteger bigInteger7, BigInteger bigInteger8) {
        this.f11358n = null;
        this.f11349a = BigInteger.valueOf(0L);
        this.f11350c = bigInteger;
        this.f11351d = bigInteger2;
        this.f11352e = bigInteger3;
        this.f11353g = bigInteger4;
        this.f11354h = bigInteger5;
        this.f11355j = bigInteger6;
        this.f11356l = bigInteger7;
        this.f11357m = bigInteger8;
    }

    private d(t tVar) {
        this.f11358n = null;
        Enumeration p8 = tVar.p();
        BigInteger o8 = ((k) p8.nextElement()).o();
        if (o8.intValue() == 0 || o8.intValue() == 1) {
            this.f11349a = o8;
            this.f11350c = ((k) p8.nextElement()).o();
            this.f11351d = ((k) p8.nextElement()).o();
            this.f11352e = ((k) p8.nextElement()).o();
            this.f11353g = ((k) p8.nextElement()).o();
            this.f11354h = ((k) p8.nextElement()).o();
            this.f11355j = ((k) p8.nextElement()).o();
            this.f11356l = ((k) p8.nextElement()).o();
            this.f11357m = ((k) p8.nextElement()).o();
            if (p8.hasMoreElements()) {
                this.f11358n = (t) p8.nextElement();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong version for RSA private key");
    }

    public static d i(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(this.f11349a));
        fVar.a(new k(j()));
        fVar.a(new k(n()));
        fVar.a(new k(m()));
        fVar.a(new k(k()));
        fVar.a(new k(l()));
        fVar.a(new k(g()));
        fVar.a(new k(h()));
        fVar.a(new k(f()));
        t tVar = this.f11358n;
        if (tVar != null) {
            fVar.a(tVar);
        }
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f11357m;
    }

    public BigInteger g() {
        return this.f11355j;
    }

    public BigInteger h() {
        return this.f11356l;
    }

    public BigInteger j() {
        return this.f11350c;
    }

    public BigInteger k() {
        return this.f11353g;
    }

    public BigInteger l() {
        return this.f11354h;
    }

    public BigInteger m() {
        return this.f11352e;
    }

    public BigInteger n() {
        return this.f11351d;
    }
}
