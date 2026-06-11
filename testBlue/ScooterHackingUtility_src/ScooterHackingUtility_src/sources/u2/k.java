package u2;

import f3.h;
import f3.j;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class k<T> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public static final a f10468a = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        public final Throwable f10469a;

        public b(Throwable th) {
            j.d(th, "exception");
            this.f10469a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && j.a(this.f10469a, ((b) obj).f10469a);
        }

        public int hashCode() {
            return this.f10469a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f10469a + ')';
        }
    }

    public static Object a(Object obj) {
        return obj;
    }

    public static final Throwable c(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f10469a;
        }
        return null;
    }

    public static final boolean d(Object obj) {
        return obj instanceof b;
    }

    public static final boolean e(Object obj) {
        return !(obj instanceof b);
    }
}
