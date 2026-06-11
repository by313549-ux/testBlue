package m3;

import e3.p;
import p3.a;
import u2.r;
import x2.d;
import x2.g;
import y2.c;

/* loaded from: classes.dex */
final class u1 extends a2 {

    /* renamed from: e  reason: collision with root package name */
    private final d<r> f8329e;

    public u1(g gVar, p<? super g0, ? super d<? super r>, ? extends Object> pVar) {
        super(gVar, false);
        d<r> a8;
        a8 = c.a(pVar, this, this);
        this.f8329e = a8;
    }

    @Override // m3.a
    protected void z0() {
        a.b(this.f8329e, this);
    }
}
