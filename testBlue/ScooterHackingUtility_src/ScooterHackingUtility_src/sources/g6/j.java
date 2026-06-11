package g6;

import d5.a;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class j extends m {

    /* renamed from: a  reason: collision with root package name */
    private final k f6805a;

    /* renamed from: c  reason: collision with root package name */
    private final int f6806c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6807d;

    /* renamed from: e  reason: collision with root package name */
    private final a f6808e;

    public j(int i8, int i9, a aVar) {
        this.f6805a = new k(0L);
        this.f6806c = i8;
        this.f6807d = i9;
        this.f6808e = aVar;
    }

    private j(t tVar) {
        this.f6805a = k.m(tVar.o(0));
        this.f6806c = k.m(tVar.o(1)).o().intValue();
        this.f6807d = k.m(tVar.o(2)).o().intValue();
        this.f6808e = a.g(tVar.o(3));
    }

    public static j g(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f6805a);
        fVar.a(new k(this.f6806c));
        fVar.a(new k(this.f6807d));
        fVar.a(this.f6808e);
        return new a1(fVar);
    }

    public int f() {
        return this.f6806c;
    }

    public int h() {
        return this.f6807d;
    }

    public a i() {
        return this.f6808e;
    }
}
