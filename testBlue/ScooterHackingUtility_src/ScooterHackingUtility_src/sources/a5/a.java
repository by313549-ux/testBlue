package a5;

import java.math.BigInteger;
import java.util.Enumeration;
import l4.a1;
import l4.e;
import l4.f;
import l4.f1;
import l4.k;
import l4.m;
import l4.n0;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import l4.x;
import v6.b;

/* loaded from: classes.dex */
public class a extends m {

    /* renamed from: a  reason: collision with root package name */
    private t f50a;

    public a(int i8, BigInteger bigInteger, e eVar) {
        this(i8, bigInteger, null, eVar);
    }

    public a(int i8, BigInteger bigInteger, n0 n0Var, e eVar) {
        byte[] a8 = b.a((i8 + 7) / 8, bigInteger);
        f fVar = new f();
        fVar.a(new k(1L));
        fVar.a(new w0(a8));
        if (eVar != null) {
            fVar.a(new f1(true, 0, eVar));
        }
        if (n0Var != null) {
            fVar.a(new f1(true, 1, n0Var));
        }
        this.f50a = new a1(fVar);
    }

    private a(t tVar) {
        this.f50a = tVar;
    }

    public static a f(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(t.m(obj));
        }
        return null;
    }

    private s h(int i8) {
        Enumeration p8 = this.f50a.p();
        while (p8.hasMoreElements()) {
            e eVar = (e) p8.nextElement();
            if (eVar instanceof x) {
                x xVar = (x) eVar;
                if (xVar.o() == i8) {
                    return xVar.n().c();
                }
            }
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        return this.f50a;
    }

    public BigInteger g() {
        return new BigInteger(1, ((o) this.f50a.o(1)).o());
    }

    public n0 i() {
        return (n0) h(1);
    }
}
