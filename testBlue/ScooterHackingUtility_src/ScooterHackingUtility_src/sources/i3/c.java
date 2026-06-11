package i3;

import f3.h;
import f3.j;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: h  reason: collision with root package name */
    public static final a f6997h = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final c f6996g = new c((char) 1, (char) 0);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public c(char c8, char c9) {
        super(c8, c9, 1);
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (!(a() == cVar.a() && b() == cVar.b())) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    public boolean isEmpty() {
        return j.e(a(), b()) > 0;
    }

    public String toString() {
        return a() + ".." + b();
    }
}
