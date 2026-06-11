package d5;

import java.math.BigInteger;
import java.util.Enumeration;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class b extends m {

    /* renamed from: a  reason: collision with root package name */
    k f5777a;

    /* renamed from: c  reason: collision with root package name */
    k f5778c;

    /* renamed from: d  reason: collision with root package name */
    k f5779d;

    public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f5777a = new k(bigInteger);
        this.f5778c = new k(bigInteger2);
        this.f5779d = new k(bigInteger3);
    }

    private b(t tVar) {
        if (tVar.size() == 3) {
            Enumeration p8 = tVar.p();
            this.f5777a = k.m(p8.nextElement());
            this.f5778c = k.m(p8.nextElement());
            this.f5779d = k.m(p8.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
    }

    public static b g(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f5777a);
        fVar.a(this.f5778c);
        fVar.a(this.f5779d);
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f5779d.n();
    }

    public BigInteger h() {
        return this.f5777a.n();
    }

    public BigInteger i() {
        return this.f5778c.n();
    }
}
