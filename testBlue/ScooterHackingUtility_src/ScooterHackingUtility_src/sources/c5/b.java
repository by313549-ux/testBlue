package c5;

import java.math.BigInteger;
import l4.a1;
import l4.f;
import l4.f1;
import l4.k;
import l4.m;
import l4.o;
import l4.s;
import l4.t;
import l4.x;
import v6.a;

/* loaded from: classes.dex */
public class b extends m {

    /* renamed from: a  reason: collision with root package name */
    BigInteger f4057a;

    /* renamed from: c  reason: collision with root package name */
    a f4058c;

    /* renamed from: d  reason: collision with root package name */
    k f4059d;

    /* renamed from: e  reason: collision with root package name */
    o f4060e;

    /* renamed from: g  reason: collision with root package name */
    k f4061g;

    /* renamed from: h  reason: collision with root package name */
    o f4062h;

    private b(t tVar) {
        this.f4057a = BigInteger.valueOf(0L);
        int i8 = 0;
        if (tVar.o(0) instanceof x) {
            x xVar = (x) tVar.o(0);
            if (!xVar.p() || xVar.o() != 0) {
                throw new IllegalArgumentException("object parse error");
            }
            this.f4057a = k.m(xVar.a()).o();
            i8 = 1;
        }
        this.f4058c = a.f(tVar.o(i8));
        int i9 = i8 + 1;
        this.f4059d = k.m(tVar.o(i9));
        int i10 = i9 + 1;
        this.f4060e = o.m(tVar.o(i10));
        int i11 = i10 + 1;
        this.f4061g = k.m(tVar.o(i11));
        this.f4062h = o.m(tVar.o(i11 + 1));
    }

    public static b j(Object obj) {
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
        if (this.f4057a.compareTo(BigInteger.valueOf(0L)) != 0) {
            fVar.a(new f1(true, 0, new k(this.f4057a)));
        }
        fVar.a(this.f4058c);
        fVar.a(this.f4059d);
        fVar.a(this.f4060e);
        fVar.a(this.f4061g);
        fVar.a(this.f4062h);
        return new a1(fVar);
    }

    public BigInteger f() {
        return this.f4059d.o();
    }

    public byte[] g() {
        return a.e(this.f4060e.o());
    }

    public a h() {
        return this.f4058c;
    }

    public byte[] i() {
        return a.e(this.f4062h.o());
    }

    public BigInteger k() {
        return this.f4061g.o();
    }
}
