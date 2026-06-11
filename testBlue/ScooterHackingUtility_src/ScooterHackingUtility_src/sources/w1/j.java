package w1;

/* loaded from: classes.dex */
public final class j extends f {

    /* renamed from: a  reason: collision with root package name */
    private final f f10929a;

    /* renamed from: b  reason: collision with root package name */
    private final float f10930b;

    public j(f fVar, float f8) {
        this.f10929a = fVar;
        this.f10930b = f8;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // w1.f
    public boolean a() {
        return this.f10929a.a();
    }

    @Override // w1.f
    public void b(float f8, float f9, float f10, o oVar) {
        this.f10929a.b(f8, f9 - this.f10930b, f10, oVar);
    }
}
