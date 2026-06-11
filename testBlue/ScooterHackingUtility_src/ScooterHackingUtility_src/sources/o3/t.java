package o3;

import f3.h;
import f3.j;

/* loaded from: classes.dex */
public final class t<T> {

    /* renamed from: b  reason: collision with root package name */
    public static final b f9016b = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final Object f9017a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f9018a;

        public a(Throwable th) {
            this.f9018a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && j.a(this.f9018a, ((a) obj).f9018a);
        }

        public int hashCode() {
            Throwable th = this.f9018a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Closed(" + this.f9018a + ')';
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }
    }

    private /* synthetic */ t(Object obj) {
        this.f9017a = obj;
    }

    public static final /* synthetic */ t a(Object obj) {
        return new t(obj);
    }

    public static Object b(Object obj) {
        return obj;
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof t) && j.a(obj, ((t) obj2).f());
    }

    public static int d(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static String e(Object obj) {
        if (obj instanceof a) {
            return obj.toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.f9017a, obj);
    }

    public final /* synthetic */ Object f() {
        return this.f9017a;
    }

    public int hashCode() {
        return d(this.f9017a);
    }

    public String toString() {
        return e(this.f9017a);
    }
}
