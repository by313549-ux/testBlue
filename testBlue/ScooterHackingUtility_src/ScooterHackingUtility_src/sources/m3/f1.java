package m3;

/* loaded from: classes.dex */
public final class f1 implements g1 {

    /* renamed from: a  reason: collision with root package name */
    private final w1 f8249a;

    public f1(w1 w1Var) {
        this.f8249a = w1Var;
    }

    @Override // m3.g1
    public boolean a() {
        return false;
    }

    @Override // m3.g1
    public w1 h() {
        return this.f8249a;
    }

    public String toString() {
        return l0.c() ? h().B("New") : super.toString();
    }
}
