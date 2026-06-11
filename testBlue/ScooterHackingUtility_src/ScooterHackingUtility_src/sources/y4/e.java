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
public class e extends m {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f11359a;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f11360c;

    public e(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f11359a = bigInteger;
        this.f11360c = bigInteger2;
    }

    private e(t tVar) {
        if (tVar.size() == 2) {
            Enumeration p8 = tVar.p();
            this.f11359a = k.m(p8.nextElement()).n();
            this.f11360c = k.m(p8.nextElement()).n();
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
    }

    public static e f(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(g()));
        fVar.a(new k(h()));
        return new a1(fVar);
    }

    public BigInteger g() {
        return this.f11359a;
    }

    public BigInteger h() {
        return this.f11360c;
    }
}
