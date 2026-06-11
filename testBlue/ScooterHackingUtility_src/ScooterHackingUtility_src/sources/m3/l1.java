package m3;

import e3.l;
import e3.p;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineExceptionHandler;
import u2.r;
import x2.g;

/* loaded from: classes.dex */
public interface l1 extends g.b {

    /* renamed from: i  reason: collision with root package name */
    public static final b f8282i = b.f8283a;

    /* loaded from: classes.dex */
    public static final class a {
        public static <R> R a(l1 l1Var, R r8, p<? super R, ? super g.b, ? extends R> pVar) {
            return (R) g.b.a.a(l1Var, r8, pVar);
        }

        public static <E extends g.b> E b(l1 l1Var, g.c<E> cVar) {
            return (E) g.b.a.b(l1Var, cVar);
        }

        public static /* synthetic */ v0 c(l1 l1Var, boolean z7, boolean z8, l lVar, int i8, Object obj) {
            if (obj == null) {
                if ((i8 & 1) != 0) {
                    z7 = false;
                }
                if ((i8 & 2) != 0) {
                    z8 = true;
                }
                return l1Var.t(z7, z8, lVar);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }

        public static g d(l1 l1Var, g.c<?> cVar) {
            return g.b.a.c(l1Var, cVar);
        }

        public static g e(l1 l1Var, g gVar) {
            return g.b.a.d(l1Var, gVar);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements g.c<l1> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f8283a = new b();

        static {
            CoroutineExceptionHandler.a aVar = CoroutineExceptionHandler.f7389f;
        }

        private b() {
        }
    }

    boolean a();

    o e(q qVar);

    CancellationException k();

    v0 m(l<? super Throwable, r> lVar);

    boolean start();

    v0 t(boolean z7, boolean z8, l<? super Throwable, r> lVar);
}
