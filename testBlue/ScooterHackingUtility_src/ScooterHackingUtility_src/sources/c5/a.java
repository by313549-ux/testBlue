package c5;

import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class a extends m {

    /* renamed from: a  reason: collision with root package name */
    private int f4053a;

    /* renamed from: c  reason: collision with root package name */
    private int f4054c;

    /* renamed from: d  reason: collision with root package name */
    private int f4055d;

    /* renamed from: e  reason: collision with root package name */
    private int f4056e;

    private a(t tVar) {
        this.f4053a = k.m(tVar.o(0)).n().intValue();
        if (tVar.o(1) instanceof k) {
            this.f4054c = ((k) tVar.o(1)).n().intValue();
        } else if (tVar.o(1) instanceof t) {
            t m8 = t.m(tVar.o(1));
            this.f4054c = k.m(m8.o(0)).n().intValue();
            this.f4055d = k.m(m8.o(1)).n().intValue();
            this.f4056e = k.m(m8.o(2)).n().intValue();
        } else {
            throw new IllegalArgumentException("object parse error");
        }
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

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(this.f4053a));
        if (this.f4055d == 0) {
            fVar.a(new k(this.f4054c));
        } else {
            f fVar2 = new f();
            fVar2.a(new k(this.f4054c));
            fVar2.a(new k(this.f4055d));
            fVar2.a(new k(this.f4056e));
            fVar.a(new a1(fVar2));
        }
        return new a1(fVar);
    }

    public int g() {
        return this.f4054c;
    }

    public int h() {
        return this.f4055d;
    }

    public int i() {
        return this.f4056e;
    }

    public int j() {
        return this.f4053a;
    }
}
