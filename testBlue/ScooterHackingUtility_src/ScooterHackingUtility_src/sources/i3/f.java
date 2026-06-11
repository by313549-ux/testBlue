package i3;

import f3.h;

/* loaded from: classes.dex */
public final class f extends d {

    /* renamed from: h  reason: collision with root package name */
    public static final a f7007h = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final f f7006g = new f(1, 0);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final f a() {
            return f.f7006g;
        }
    }

    public f(int i8, int i9) {
        super(i8, i9, 1);
    }

    @Override // i3.d
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            if (!isEmpty() || !((f) obj).isEmpty()) {
                f fVar = (f) obj;
                if (!(a() == fVar.a() && b() == fVar.b())) {
                }
            }
            return true;
        }
        return false;
    }

    public Integer f() {
        return Integer.valueOf(b());
    }

    public Integer g() {
        return Integer.valueOf(a());
    }

    @Override // i3.d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    @Override // i3.d
    public boolean isEmpty() {
        return a() > b();
    }

    @Override // i3.d
    public String toString() {
        return a() + ".." + b();
    }
}
