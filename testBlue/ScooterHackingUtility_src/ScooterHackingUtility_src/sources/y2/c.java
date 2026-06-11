package y2;

import e3.p;
import f3.r;
import java.util.Objects;
import u2.l;
import x2.d;
import x2.g;
import z2.h;
import z2.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c {

    /* loaded from: classes.dex */
    public static final class a extends j {

        /* renamed from: c  reason: collision with root package name */
        private int f11169c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f11170d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ p f11171e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ Object f11172g;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, d dVar2, p pVar, Object obj) {
            super(dVar2);
            this.f11170d = dVar;
            this.f11171e = pVar;
            this.f11172g = obj;
        }

        @Override // z2.a
        protected Object h(Object obj) {
            int i8 = this.f11169c;
            if (i8 == 0) {
                this.f11169c = 1;
                l.b(obj);
                p pVar = this.f11171e;
                Objects.requireNonNull(pVar, "null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                return ((p) r.b(pVar, 2)).k(this.f11172g, this);
            } else if (i8 == 1) {
                this.f11169c = 2;
                l.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b extends z2.d {

        /* renamed from: e  reason: collision with root package name */
        private int f11173e;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ d f11174g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ g f11175h;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ p f11176j;

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Object f11177l;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar, g gVar, d dVar2, g gVar2, p pVar, Object obj) {
            super(dVar2, gVar2);
            this.f11174g = dVar;
            this.f11175h = gVar;
            this.f11176j = pVar;
            this.f11177l = obj;
        }

        @Override // z2.a
        protected Object h(Object obj) {
            int i8 = this.f11173e;
            if (i8 == 0) {
                this.f11173e = 1;
                l.b(obj);
                p pVar = this.f11176j;
                Objects.requireNonNull(pVar, "null cannot be cast to non-null type (R, kotlin.coroutines.Continuation<T>) -> kotlin.Any?");
                return ((p) r.b(pVar, 2)).k(this.f11177l, this);
            } else if (i8 == 1) {
                this.f11173e = 2;
                l.b(obj);
                return obj;
            } else {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
        }
    }

    public static <R, T> d<u2.r> a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> dVar) {
        f3.j.d(pVar, "$this$createCoroutineUnintercepted");
        f3.j.d(dVar, "completion");
        d<?> a8 = h.a(dVar);
        if (pVar instanceof z2.a) {
            return ((z2.a) pVar).a(r8, a8);
        }
        g d8 = a8.d();
        return d8 == x2.h.f11074a ? new a(a8, a8, pVar, r8) : new b(a8, d8, a8, d8, pVar, r8);
    }

    /* WARN: Multi-variable type inference failed */
    public static <T> d<T> b(d<? super T> dVar) {
        d<T> dVar2;
        f3.j.d(dVar, "$this$intercepted");
        z2.d dVar3 = !(dVar instanceof z2.d) ? null : dVar;
        return (dVar3 == null || (dVar2 = (d<T>) dVar3.w()) == null) ? dVar : dVar2;
    }
}
