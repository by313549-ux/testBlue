package m3;

import f3.h;
import f3.j;
import x2.g;

/* loaded from: classes.dex */
public final class f0 extends x2.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f8247c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f8248a;

    /* loaded from: classes.dex */
    public static final class a implements g.c<f0> {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    public final String P() {
        return this.f8248a;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof f0) && j.a(this.f8248a, ((f0) obj).f8248a);
        }
        return true;
    }

    public int hashCode() {
        String str = this.f8248a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "CoroutineName(" + this.f8248a + ')';
    }
}
