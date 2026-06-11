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
public class b extends m {

    /* renamed from: a  reason: collision with root package name */
    private final int f6746a;

    /* renamed from: c  reason: collision with root package name */
    private final int f6747c;

    /* renamed from: d  reason: collision with root package name */
    private final a f6748d;

    /* renamed from: e  reason: collision with root package name */
    private final d5.a f6749e;

    public b(int i8, int i9, a aVar, d5.a aVar2) {
        this.f6746a = i8;
        this.f6747c = i9;
        this.f6748d = new a(aVar.c());
        this.f6749e = aVar2;
    }

    private b(t tVar) {
        this.f6746a = ((k) tVar.o(0)).o().intValue();
        this.f6747c = ((k) tVar.o(1)).o().intValue();
        this.f6748d = new a(((o) tVar.o(2)).o());
        this.f6749e = d5.a.g(tVar.o(3));
    }

    public static b h(Object obj) {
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
        fVar.a(new k(this.f6746a));
        fVar.a(new k(this.f6747c));
        fVar.a(new w0(this.f6748d.c()));
        fVar.a(this.f6749e);
        return new a1(fVar);
    }

    public d5.a f() {
        return this.f6749e;
    }

    public a g() {
        return this.f6748d;
    }

    public int i() {
        return this.f6746a;
    }

    public int j() {
        return this.f6747c;
    }
}
