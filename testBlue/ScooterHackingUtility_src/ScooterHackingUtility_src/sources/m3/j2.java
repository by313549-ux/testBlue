package m3;

import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.w;
import u2.r;
import x2.d;
import x2.g;

/* loaded from: classes.dex */
public final class j2<T> extends w<T> {

    /* renamed from: g  reason: collision with root package name */
    private g f8273g;

    /* renamed from: h  reason: collision with root package name */
    private Object f8274h;

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j2(x2.g r3, x2.d<? super T> r4) {
        /*
            r2 = this;
            m3.k2 r0 = m3.k2.f8277a
            x2.g$b r1 = r3.get(r0)
            if (r1 != 0) goto L_0x000c
            x2.g r3 = r3.plus(r0)
        L_0x000c:
            r2.<init>(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.j2.<init>(x2.g, x2.d):void");
    }

    public final boolean B0() {
        if (this.f8273g == null) {
            return false;
        }
        this.f8273g = null;
        this.f8274h = null;
        return true;
    }

    public final void C0(g gVar, Object obj) {
        this.f8273g = gVar;
        this.f8274h = obj;
    }

    @Override // kotlinx.coroutines.internal.w, m3.a
    protected void v0(Object obj) {
        g gVar = this.f8273g;
        j2<?> j2Var = null;
        if (gVar != null) {
            c0.a(gVar, this.f8274h);
            this.f8273g = null;
            this.f8274h = null;
        }
        Object a8 = y.a(obj, this.f7456e);
        d<T> dVar = this.f7456e;
        g d8 = dVar.d();
        Object c8 = c0.c(d8, null);
        if (c8 != c0.f7397a) {
            j2Var = a0.e(dVar, d8, c8);
        }
        try {
            this.f7456e.l(a8);
            r rVar = r.f10475a;
        } finally {
            if (j2Var == null || j2Var.B0()) {
                c0.a(d8, c8);
            }
        }
    }
}
