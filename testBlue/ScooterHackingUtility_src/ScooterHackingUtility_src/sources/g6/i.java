package g6;

import d5.a;
import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class i extends m {

    /* renamed from: a  reason: collision with root package name */
    private final k f6802a;

    /* renamed from: c  reason: collision with root package name */
    private final int f6803c;

    /* renamed from: d  reason: collision with root package name */
    private final a f6804d;

    public i(int i8, a aVar) {
        this.f6802a = new k(0L);
        this.f6803c = i8;
        this.f6804d = aVar;
    }

    private i(t tVar) {
        this.f6802a = k.m(tVar.o(0));
        this.f6803c = k.m(tVar.o(1)).o().intValue();
        this.f6804d = a.g(tVar.o(2));
    }

    public static i g(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f6802a);
        fVar.a(new k(this.f6803c));
        fVar.a(this.f6804d);
        return new a1(fVar);
    }

    public int f() {
        return this.f6803c;
    }

    public a h() {
        return this.f6804d;
    }
}
