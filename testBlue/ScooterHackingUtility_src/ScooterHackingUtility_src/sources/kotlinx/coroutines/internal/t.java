package kotlinx.coroutines.internal;

import e3.l;
import f3.k;
import m3.d0;
import u2.b;
import u2.r;
import x2.g;

/* loaded from: classes.dex */
public final class t {

    /* loaded from: classes.dex */
    static final class a extends k implements l<Throwable, r> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ l f7452c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Object f7453d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g f7454e;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar, Object obj, g gVar) {
            super(1);
            this.f7452c = lVar;
            this.f7453d = obj;
            this.f7454e = gVar;
        }

        public final void a(Throwable th) {
            t.b(this.f7452c, this.f7453d, this.f7454e);
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ r t(Throwable th) {
            a(th);
            return r.f10475a;
        }
    }

    public static final <E> l<Throwable, r> a(l<? super E, r> lVar, E e8, g gVar) {
        return new a(lVar, e8, gVar);
    }

    public static final <E> void b(l<? super E, r> lVar, E e8, g gVar) {
        g0 c8 = c(lVar, e8, null);
        if (c8 != null) {
            d0.a(gVar, c8);
        }
    }

    /* WARN: Multi-variable type inference failed */
    public static final <E> g0 c(l<? super E, r> lVar, E e8, g0 g0Var) {
        try {
            lVar.t(e8);
        } catch (Throwable th) {
            if (g0Var == null || g0Var.getCause() == th) {
                return new g0("Exception in undelivered element handler for " + e8, th);
            }
            b.a(g0Var, th);
        }
        return g0Var;
    }

    public static /* synthetic */ g0 d(l lVar, Object obj, g0 g0Var, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            g0Var = null;
        }
        return c(lVar, obj, g0Var);
    }
}
