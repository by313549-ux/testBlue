package m3;

import e3.p;
import x2.d;
import x2.g;

/* loaded from: classes.dex */
public abstract class a<T> extends s1 implements d<T>, g0 {

    /* renamed from: c  reason: collision with root package name */
    private final g f8221c;

    /* renamed from: d  reason: collision with root package name */
    protected final g f8222d;

    public a(g gVar, boolean z7) {
        super(z7);
        this.f8222d = gVar;
        this.f8221c = gVar.plus(this);
    }

    public final <R> void A0(j0 j0Var, R r8, p<? super R, ? super d<? super T>, ? extends Object> pVar) {
        w0();
        j0Var.a(pVar, r8, this);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // m3.s1
    public String B() {
        return m0.a(this) + " was cancelled";
    }

    @Override // m3.s1
    public final void T(Throwable th) {
        d0.a(this.f8221c, th);
    }

    @Override // m3.s1, m3.l1
    public boolean a() {
        return super.a();
    }

    @Override // m3.s1
    public String a0() {
        String b8 = a0.b(this.f8221c);
        if (b8 == null) {
            return super.a0();
        }
        return '\"' + b8 + "\":" + super.a0();
    }

    @Override // m3.g0
    public g b() {
        return this.f8221c;
    }

    @Override // x2.d
    public final g d() {
        return this.f8221c;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // m3.s1
    protected final void f0(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            x0(uVar.f8324a, uVar.a());
            return;
        }
        y0(obj);
    }

    @Override // m3.s1
    public final void g0() {
        z0();
    }

    @Override // x2.d
    public final void l(Object obj) {
        Object Y = Y(y.d(obj, null, 1, null));
        if (Y != t1.f8317b) {
            v0(Y);
        }
    }

    protected void v0(Object obj) {
        p(obj);
    }

    public final void w0() {
        U((l1) this.f8222d.get(l1.f8282i));
    }

    protected void x0(Throwable th, boolean z7) {
    }

    protected void y0(T t8) {
    }

    protected void z0() {
    }
}
