package u2;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class j<A, B> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final A f10466a;

    /* renamed from: c  reason: collision with root package name */
    private final B f10467c;

    public j(A a8, B b8) {
        this.f10466a = a8;
        this.f10467c = b8;
    }

    public final A a() {
        return this.f10466a;
    }

    public final B c() {
        return this.f10467c;
    }

    public final A d() {
        return this.f10466a;
    }

    public final B e() {
        return this.f10467c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return f3.j.a(this.f10466a, jVar.f10466a) && f3.j.a(this.f10467c, jVar.f10467c);
    }

    public int hashCode() {
        A a8 = this.f10466a;
        int i8 = 0;
        int hashCode = (a8 != null ? a8.hashCode() : 0) * 31;
        B b8 = this.f10467c;
        if (b8 != null) {
            i8 = b8.hashCode();
        }
        return hashCode + i8;
    }

    public String toString() {
        return '(' + this.f10466a + ", " + this.f10467c + ')';
    }
}
