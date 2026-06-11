package m3;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class y0 implements g1 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8335a;

    public y0(boolean z7) {
        this.f8335a = z7;
    }

    @Override // m3.g1
    public boolean a() {
        return this.f8335a;
    }

    @Override // m3.g1
    public w1 h() {
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(a() ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
