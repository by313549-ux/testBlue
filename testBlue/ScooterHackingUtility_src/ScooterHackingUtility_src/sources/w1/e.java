package w1;

/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    float f10887a = -1.0f;

    @Override // w1.d
    public void a(o oVar, float f8, float f9, float f10) {
        oVar.o(0.0f, f10 * f9, 180.0f, 180.0f - f8);
        double d8 = f10;
        double d9 = f9;
        oVar.m((float) (Math.sin(Math.toRadians(f8)) * d8 * d9), (float) (Math.sin(Math.toRadians(90.0f - f8)) * d8 * d9));
    }
}
