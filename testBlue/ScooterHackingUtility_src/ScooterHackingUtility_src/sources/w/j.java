package w;

/* loaded from: classes.dex */
final class j {

    /* renamed from: k  reason: collision with root package name */
    static final j f10873k = k(b.f10840c, (float) ((b.h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a  reason: collision with root package name */
    private final float f10874a;

    /* renamed from: b  reason: collision with root package name */
    private final float f10875b;

    /* renamed from: c  reason: collision with root package name */
    private final float f10876c;

    /* renamed from: d  reason: collision with root package name */
    private final float f10877d;

    /* renamed from: e  reason: collision with root package name */
    private final float f10878e;

    /* renamed from: f  reason: collision with root package name */
    private final float f10879f;

    /* renamed from: g  reason: collision with root package name */
    private final float[] f10880g;

    /* renamed from: h  reason: collision with root package name */
    private final float f10881h;

    /* renamed from: i  reason: collision with root package name */
    private final float f10882i;

    /* renamed from: j  reason: collision with root package name */
    private final float f10883j;

    private j(float f8, float f9, float f10, float f11, float f12, float f13, float[] fArr, float f14, float f15, float f16) {
        this.f10879f = f8;
        this.f10874a = f9;
        this.f10875b = f10;
        this.f10876c = f11;
        this.f10877d = f12;
        this.f10878e = f13;
        this.f10880g = fArr;
        this.f10881h = f14;
        this.f10882i = f15;
        this.f10883j = f16;
    }

    static j k(float[] fArr, float f8, float f9, float f10, boolean z7) {
        float[][] fArr2 = b.f10838a;
        float f11 = (fArr[0] * fArr2[0][0]) + (fArr[1] * fArr2[0][1]) + (fArr[2] * fArr2[0][2]);
        float f12 = (fArr[0] * fArr2[1][0]) + (fArr[1] * fArr2[1][1]) + (fArr[2] * fArr2[1][2]);
        float f13 = (fArr[0] * fArr2[2][0]) + (fArr[1] * fArr2[2][1]) + (fArr[2] * fArr2[2][2]);
        float f14 = (f10 / 10.0f) + 0.8f;
        float d8 = ((double) f14) >= 0.9d ? b.d(0.59f, 0.69f, (f14 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f14 - 0.8f) * 10.0f);
        float exp = z7 ? 1.0f : (1.0f - (((float) Math.exp(((-f8) - 42.0f) / 92.0f)) * 0.2777778f)) * f14;
        double d9 = exp;
        if (d9 > 1.0d) {
            exp = 1.0f;
        } else if (d9 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr3 = {(((100.0f / f11) * exp) + 1.0f) - exp, (((100.0f / f12) * exp) + 1.0f) - exp, (((100.0f / f13) * exp) + 1.0f) - exp};
        float f15 = 1.0f / ((5.0f * f8) + 1.0f);
        float f16 = f15 * f15 * f15 * f15;
        float f17 = 1.0f - f16;
        float cbrt = (f16 * f8) + (0.1f * f17 * f17 * ((float) Math.cbrt(f8 * 5.0d)));
        float h8 = b.h(f9) / fArr[1];
        double d10 = h8;
        float sqrt = ((float) Math.sqrt(d10)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d10, 0.2d));
        float[] fArr4 = {(float) Math.pow(((fArr3[0] * cbrt) * f11) / 100.0d, 0.42d), (float) Math.pow(((fArr3[1] * cbrt) * f12) / 100.0d, 0.42d), (float) Math.pow(((fArr3[2] * cbrt) * f13) / 100.0d, 0.42d)};
        float[] fArr5 = {(fArr4[0] * 400.0f) / (fArr4[0] + 27.13f), (fArr4[1] * 400.0f) / (fArr4[1] + 27.13f), (fArr4[2] * 400.0f) / (fArr4[2] + 27.13f)};
        return new j(h8, ((fArr5[0] * 2.0f) + fArr5[1] + (fArr5[2] * 0.05f)) * pow, pow, pow, d8, f14, fArr3, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float a() {
        return this.f10874a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float b() {
        return this.f10877d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f10881h;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float d() {
        return this.f10882i;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float e() {
        return this.f10879f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float f() {
        return this.f10875b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float g() {
        return this.f10878e;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float h() {
        return this.f10876c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float[] i() {
        return this.f10880g;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f10883j;
    }
}
