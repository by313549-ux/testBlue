package g6;

import l4.a1;
import l4.f;
import l4.k;
import l4.m;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import u6.b;
import u6.h;
import u6.i;

/* loaded from: classes.dex */
public class a extends m {

    /* renamed from: a  reason: collision with root package name */
    private int f6740a;

    /* renamed from: c  reason: collision with root package name */
    private int f6741c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f6742d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f6743e;

    /* renamed from: g  reason: collision with root package name */
    private byte[] f6744g;

    /* renamed from: h  reason: collision with root package name */
    private d5.a f6745h;

    public a(int i8, int i9, b bVar, i iVar, h hVar, d5.a aVar) {
        this.f6740a = i8;
        this.f6741c = i9;
        this.f6742d = bVar.e();
        this.f6743e = iVar.h();
        this.f6744g = hVar.a();
        this.f6745h = aVar;
    }

    private a(t tVar) {
        this.f6740a = ((k) tVar.o(0)).o().intValue();
        this.f6741c = ((k) tVar.o(1)).o().intValue();
        this.f6742d = ((o) tVar.o(2)).o();
        this.f6743e = ((o) tVar.o(3)).o();
        this.f6744g = ((o) tVar.o(4)).o();
        this.f6745h = d5.a.g(tVar.o(5));
    }

    public static a i(Object obj) {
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
        fVar.a(new k(this.f6740a));
        fVar.a(new k(this.f6741c));
        fVar.a(new w0(this.f6742d));
        fVar.a(new w0(this.f6743e));
        fVar.a(new w0(this.f6744g));
        fVar.a(this.f6745h);
        return new a1(fVar);
    }

    public d5.a f() {
        return this.f6745h;
    }

    public b g() {
        return new b(this.f6742d);
    }

    public i h() {
        return new i(g(), this.f6743e);
    }

    public int j() {
        return this.f6741c;
    }

    public int k() {
        return this.f6740a;
    }

    public h l() {
        return new h(this.f6744g);
    }
}
