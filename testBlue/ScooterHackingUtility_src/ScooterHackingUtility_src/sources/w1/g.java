package w1;

/* loaded from: classes.dex */
public final class g extends f {

    /* renamed from: a  reason: collision with root package name */
    private final float f10888a;

    public g(float f8) {
        this.f10888a = f8 - 0.001f;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // w1.f
    public boolean a() {
        return true;
    }

    @Override // w1.f
    public void b(float f8, float f9, float f10, o oVar) {
        float sqrt = (float) ((this.f10888a * Math.sqrt(2.0d)) / 2.0d);
        float sqrt2 = (float) Math.sqrt(Math.pow(this.f10888a, 2.0d) - Math.pow(sqrt, 2.0d));
        oVar.n(f9 - sqrt, ((float) (-((this.f10888a * Math.sqrt(2.0d)) - this.f10888a))) + sqrt2);
        oVar.m(f9, (float) (-((this.f10888a * Math.sqrt(2.0d)) - this.f10888a)));
        oVar.m(f9 + sqrt, ((float) (-((this.f10888a * Math.sqrt(2.0d)) - this.f10888a))) + sqrt2);
    }
}
