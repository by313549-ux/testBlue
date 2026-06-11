package kotlinx.coroutines.internal;

import e3.p;
import f3.j;
import f3.k;
import java.util.Objects;
import m3.b2;
import x2.g;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static final y f7397a = new y("NO_THREAD_ELEMENTS");

    /* renamed from: b  reason: collision with root package name */
    private static final p<Object, g.b, Object> f7398b = a.f7401c;

    /* renamed from: c  reason: collision with root package name */
    private static final p<b2<?>, g.b, b2<?>> f7399c = b.f7402c;

    /* renamed from: d  reason: collision with root package name */
    private static final p<f0, g.b, f0> f7400d = c.f7403c;

    /* loaded from: classes.dex */
    static final class a extends k implements p<Object, g.b, Object> {

        /* renamed from: c  reason: collision with root package name */
        public static final a f7401c = new a();

        a() {
            super(2);
        }

        /* renamed from: a */
        public final Object k(Object obj, g.b bVar) {
            if (!(bVar instanceof b2)) {
                return obj;
            }
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? bVar : Integer.valueOf(intValue + 1);
        }
    }

    /* loaded from: classes.dex */
    static final class b extends k implements p<b2<?>, g.b, b2<?>> {

        /* renamed from: c  reason: collision with root package name */
        public static final b f7402c = new b();

        b() {
            super(2);
        }

        /* renamed from: a */
        public final b2<?> k(b2<?> b2Var, g.b bVar) {
            if (b2Var != null) {
                return b2Var;
            }
            if (!(bVar instanceof b2)) {
                bVar = null;
            }
            return (b2) bVar;
        }
    }

    /* loaded from: classes.dex */
    static final class c extends k implements p<f0, g.b, f0> {

        /* renamed from: c  reason: collision with root package name */
        public static final c f7403c = new c();

        c() {
            super(2);
        }

        /* renamed from: a */
        public final f0 k(f0 f0Var, g.b bVar) {
            if (bVar instanceof b2) {
                b2<?> b2Var = (b2) bVar;
                f0Var.a(b2Var, b2Var.F(f0Var.f7415d));
            }
            return f0Var;
        }
    }

    public static final void a(g gVar, Object obj) {
        if (obj != f7397a) {
            if (obj instanceof f0) {
                ((f0) obj).b(gVar);
                return;
            }
            Object fold = gVar.fold(null, f7399c);
            Objects.requireNonNull(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((b2) fold).w(gVar, obj);
        }
    }

    public static final Object b(g gVar) {
        Object fold = gVar.fold(0, f7398b);
        j.b(fold);
        return fold;
    }

    public static final Object c(g gVar, Object obj) {
        if (obj == null) {
            obj = b(gVar);
        }
        if (obj == 0) {
            return f7397a;
        }
        if (obj instanceof Integer) {
            return gVar.fold(new f0(gVar, ((Number) obj).intValue()), f7400d);
        }
        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((b2) obj).F(gVar);
    }
}
