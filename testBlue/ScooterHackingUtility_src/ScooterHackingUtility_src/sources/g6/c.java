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
import u6.b;
import u6.h;
import u6.i;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: a  reason: collision with root package name */
    private int f6750a;

    /* renamed from: c  reason: collision with root package name */
    private int f6751c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f6752d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f6753e;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f6754g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f6755h;

    /* renamed from: j  reason: collision with root package name */
    private byte[] f6756j;

    public c(int i8, int i9, b bVar, i iVar, h hVar, h hVar2, a aVar) {
        this.f6750a = i8;
        this.f6751c = i9;
        this.f6752d = bVar.e();
        this.f6753e = iVar.h();
        this.f6754g = aVar.c();
        this.f6755h = hVar.a();
        this.f6756j = hVar2.a();
    }

    private c(t tVar) {
        this.f6750a = ((k) tVar.o(0)).o().intValue();
        this.f6751c = ((k) tVar.o(1)).o().intValue();
        this.f6752d = ((o) tVar.o(2)).o();
        this.f6753e = ((o) tVar.o(3)).o();
        this.f6755h = ((o) tVar.o(4)).o();
        this.f6756j = ((o) tVar.o(5)).o();
        this.f6754g = ((o) tVar.o(6)).o();
    }

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(new k(this.f6750a));
        fVar.a(new k(this.f6751c));
        fVar.a(new w0(this.f6752d));
        fVar.a(new w0(this.f6753e));
        fVar.a(new w0(this.f6755h));
        fVar.a(new w0(this.f6756j));
        fVar.a(new w0(this.f6754g));
        return new a1(fVar);
    }

    public b f() {
        return new b(this.f6752d);
    }

    public i g() {
        return new i(f(), this.f6753e);
    }

    public int i() {
        return this.f6751c;
    }

    public int j() {
        return this.f6750a;
    }

    public h k() {
        return new h(this.f6755h);
    }

    public h l() {
        return new h(this.f6756j);
    }

    public a m() {
        return new a(this.f6754g);
    }
}
