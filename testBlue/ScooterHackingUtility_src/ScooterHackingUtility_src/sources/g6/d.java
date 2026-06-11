package g6;

import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import u6.a;

/* loaded from: classes.dex */
public class d extends m {

    /* renamed from: a  reason: collision with root package name */
    private final int f6757a;

    /* renamed from: c  reason: collision with root package name */
    private final int f6758c;

    /* renamed from: d  reason: collision with root package name */
    private final a f6759d;

    public d(int i8, int i9, a aVar) {
        this.f6757a = i8;
        this.f6758c = i9;
        this.f6759d = new a(aVar);
    }

    private d(t tVar) {
        this.f6757a = ((k) tVar.o(0)).o().intValue();
        this.f6758c = ((k) tVar.o(1)).o().intValue();
        this.f6759d = new a(((o) tVar.o(2)).o());
    }

    public static d g(Object obj) {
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
        fVar.a(new k(this.f6757a));
        fVar.a(new k(this.f6758c));
        fVar.a(new w0(this.f6759d.c()));
        return new a1(fVar);
    }

    public a f() {
        return new a(this.f6759d);
    }

    public int h() {
        return this.f6757a;
    }

    public int i() {
        return this.f6758c;
    }
}
