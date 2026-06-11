package e0;

/* loaded from: classes.dex */
public class d<F, S> {

    /* renamed from: a  reason: collision with root package name */
    public final F f5990a;

    /* renamed from: b  reason: collision with root package name */
    public final S f5991b;

    public d(F f8, S s8) {
        this.f5990a = f8;
        this.f5991b = s8;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return c.a(dVar.f5990a, this.f5990a) && c.a(dVar.f5991b, this.f5991b);
    }

    public int hashCode() {
        F f8 = this.f5990a;
        int i8 = 0;
        int hashCode = f8 == null ? 0 : f8.hashCode();
        S s8 = this.f5991b;
        if (s8 != null) {
            i8 = s8.hashCode();
        }
        return hashCode ^ i8;
    }

    public String toString() {
        return "Pair{" + this.f5990a + " " + this.f5991b + "}";
    }
}
