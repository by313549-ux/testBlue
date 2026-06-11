package g6;

import d5.a;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class h extends m {

    /* renamed from: a  reason: collision with root package name */
    private final k f6800a;

    /* renamed from: c  reason: collision with root package name */
    private final a f6801c;

    public h(a aVar) {
        this.f6800a = new k(0L);
        this.f6801c = aVar;
    }

    private h(t tVar) {
        this.f6800a = k.m(tVar.o(0));
        this.f6801c = a.g(tVar.o(1));
    }

    public static final h f(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f6800a);
        fVar.a(this.f6801c);
        return new a1(fVar);
    }

    public a g() {
        return this.f6801c;
    }
}
