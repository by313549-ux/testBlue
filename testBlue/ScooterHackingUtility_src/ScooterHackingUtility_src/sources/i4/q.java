package i4;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    final Object f7090a;

    /* renamed from: b  reason: collision with root package name */
    final o f7091b;

    /* renamed from: c  reason: collision with root package name */
    volatile boolean f7092c = true;

    /* INFO: Access modifiers changed from: package-private */
    public q(Object obj, o oVar) {
        this.f7090a = obj;
        this.f7091b = oVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f7090a == qVar.f7090a && this.f7091b.equals(qVar.f7091b);
    }

    public int hashCode() {
        return this.f7090a.hashCode() + this.f7091b.f7076f.hashCode();
    }
}
