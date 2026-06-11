package x4;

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
    k f11100a;

    /* renamed from: c  reason: collision with root package name */
    k f11101c;

    public a(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f11100a = new k(bigInteger);
        this.f11101c = new k(bigInteger2);
    }

    private a(t tVar) {
        Enumeration p8 = tVar.p();
        this.f11100a = (k) p8.nextElement();
        this.f11101c = (k) p8.nextElement();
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
        fVar.a(this.f11100a);
        fVar.a(this.f11101c);
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f11101c.n();
    }

    public BigInteger h() {
        return this.f11100a.n();
    }
}
