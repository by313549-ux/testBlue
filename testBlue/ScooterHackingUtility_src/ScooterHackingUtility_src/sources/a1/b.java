package a1;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private String f16a;

    /* renamed from: b  reason: collision with root package name */
    private String f17b;

    public String a() {
        return this.f16a;
    }

    public String b() {
        return this.f17b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.f16a.equals(bVar.f16a)) {
            return false;
        }
        return this.f17b.equals(bVar.f17b);
    }

    public int hashCode() {
        return (this.f16a.hashCode() * 31) + this.f17b.hashCode();
    }

    public String toString() {
        return this.f16a;
    }
}
