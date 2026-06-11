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
public class a extends m {

    /* renamed from: a  reason: collision with root package name */
    k f11277a;

    /* renamed from: c  reason: collision with root package name */
    k f11278c;

    /* renamed from: d  reason: collision with root package name */
    k f11279d;

    public a(BigInteger bigInteger, BigInteger bigInteger2, int i8) {
        this.f11277a = new k(bigInteger);
        this.f11278c = new k(bigInteger2);
        this.f11279d = i8 != 0 ? new k(i8) : null;
    }

    private a(t tVar) {
        Enumeration p8 = tVar.p();
        this.f11277a = k.m(p8.nextElement());
        this.f11278c = k.m(p8.nextElement());
        this.f11279d = p8.hasMoreElements() ? (k) p8.nextElement() : null;
    }

    public static a g(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f11277a);
        fVar.a(this.f11278c);
        if (h() != null) {
            fVar.a(this.f11279d);
        }
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f11278c.n();
    }

    public BigInteger h() {
        k kVar = this.f11279d;
        if (kVar == null) {
            return null;
        }
        return kVar.n();
    }

    public BigInteger i() {
        return this.f11277a.n();
    }
}
