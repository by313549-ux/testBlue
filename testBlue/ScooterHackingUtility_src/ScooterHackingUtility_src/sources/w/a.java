package w;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final float f10829a;

    /* renamed from: b  reason: collision with root package name */
    private final float f10830b;

    /* renamed from: c  reason: collision with root package name */
    private final float f10831c;

    /* renamed from: d  reason: collision with root package name */
    private final float f10832d;

    /* renamed from: e  reason: collision with root package name */
    private final float f10833e;

    /* renamed from: f  reason: collision with root package name */
    private final float f10834f;

    /* renamed from: g  reason: collision with root package name */
    private final float f10835g;

    /* renamed from: h  reason: collision with root package name */
    private final float f10836h;

    /* renamed from: i  reason: collision with root package name */
    private final float f10837i;

    a(float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f10829a = f8;
        this.f10830b = f9;
        this.f10831c = f10;
        this.f10832d = f11;
        this.f10833e = f12;
        this.f10834f = f13;
        this.f10835g = f14;
        this.f10836h = f15;
        this.f10837i = f16;
    }

    private static a b(float f8, float f9, float f10) {
        float f11 = 1000.0f;
        a aVar = null;
        float f12 = 1000.0f;
        float f13 = 100.0f;
        float f14 = 0.0f;
        while (Math.abs(f14 - f13) > 0.01f) {
            float f15 = ((f13 - f14) / 2.0f) + f14;
            int p8 = e(f15, f9, f8).p();
            float b8 = b.b(p8);
            float abs = Math.abs(f10 - b8);
            if (abs < 0.2f) {
                a c8 = c(p8);
                float a8 = c8.a(e(c8.k(), c8.i(), f8));
                if (a8 <= 1.0f) {
                    aVar = c8;
                    f11 = abs;
                    f12 = a8;
                }
            }
            if (f11 == 0.0f && f12 == 0.0f) {
                break;
            } else if (b8 < f10) {
                f14 = f15;
            } else {
                f13 = f15;
            }
        }
        return aVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static a c(int i8) {
        return d(i8, j.f10873k);
    }

    static a d(int i8, j jVar) {
        float pow;
        float[] f8 = b.f(i8);
        float[][] fArr = b.f10838a;
        float f9 = (f8[0] * fArr[0][0]) + (f8[1] * fArr[0][1]) + (f8[2] * fArr[0][2]);
        float f10 = (f8[0] * fArr[1][0]) + (f8[1] * fArr[1][1]) + (f8[2] * fArr[1][2]);
        float f11 = (f8[0] * fArr[2][0]) + (f8[1] * fArr[2][1]) + (f8[2] * fArr[2][2]);
        float f12 = jVar.i()[0] * f9;
        float f13 = jVar.i()[1] * f10;
        float f14 = jVar.i()[2] * f11;
        float pow2 = (float) Math.pow((jVar.c() * Math.abs(f12)) / 100.0d, 0.42d);
        float pow3 = (float) Math.pow((jVar.c() * Math.abs(f13)) / 100.0d, 0.42d);
        float pow4 = (float) Math.pow((jVar.c() * Math.abs(f14)) / 100.0d, 0.42d);
        float signum = ((Math.signum(f12) * 400.0f) * pow2) / (pow2 + 27.13f);
        float signum2 = ((Math.signum(f13) * 400.0f) * pow3) / (pow3 + 27.13f);
        float signum3 = ((Math.signum(f14) * 400.0f) * pow4) / (pow4 + 27.13f);
        double d8 = signum3;
        float f15 = ((float) (((signum * 11.0d) + (signum2 * (-12.0d))) + d8)) / 11.0f;
        float f16 = ((float) ((signum + signum2) - (d8 * 2.0d))) / 9.0f;
        float f17 = signum2 * 20.0f;
        float f18 = (((signum * 20.0f) + f17) + (21.0f * signum3)) / 20.0f;
        float f19 = (((signum * 40.0f) + f17) + signum3) / 20.0f;
        float atan2 = (((float) Math.atan2(f16, f15)) * 180.0f) / 3.1415927f;
        if (atan2 < 0.0f) {
            atan2 += 360.0f;
        } else if (atan2 >= 360.0f) {
            atan2 -= 360.0f;
        }
        float f20 = (3.1415927f * atan2) / 180.0f;
        float pow5 = ((float) Math.pow((f19 * jVar.f()) / jVar.a(), jVar.b() * jVar.j())) * 100.0f;
        float d9 = jVar.d() * (4.0f / jVar.b()) * ((float) Math.sqrt(pow5 / 100.0f)) * (jVar.a() + 4.0f);
        float pow6 = ((float) Math.pow(1.64d - Math.pow(0.29d, jVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) atan2) < 20.14d ? 360.0f + atan2 : atan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * jVar.g()) * jVar.h()) * ((float) Math.sqrt((f15 * f15) + (f16 * f16)))) / (f18 + 0.305f), 0.9d)) * ((float) Math.sqrt(pow5 / 100.0d));
        float d10 = pow6 * jVar.d();
        float sqrt = ((float) Math.sqrt((pow * jVar.b()) / (jVar.a() + 4.0f))) * 50.0f;
        float f21 = (1.7f * pow5) / ((0.007f * pow5) + 1.0f);
        float log = ((float) Math.log((0.0228f * d10) + 1.0f)) * 43.85965f;
        double d11 = f20;
        return new a(atan2, pow6, pow5, d9, d10, sqrt, f21, log * ((float) Math.cos(d11)), log * ((float) Math.sin(d11)));
    }

    private static a e(float f8, float f9, float f10) {
        return f(f8, f9, f10, j.f10873k);
    }

    private static a f(float f8, float f9, float f10, j jVar) {
        double d8;
        float b8 = (4.0f / jVar.b()) * ((float) Math.sqrt(f8 / 100.0d)) * (jVar.a() + 4.0f) * jVar.d();
        float d9 = f9 * jVar.d();
        float sqrt = ((float) Math.sqrt(((f9 / ((float) Math.sqrt(d8))) * jVar.b()) / (jVar.a() + 4.0f))) * 50.0f;
        float f11 = (1.7f * f8) / ((0.007f * f8) + 1.0f);
        float log = ((float) Math.log((d9 * 0.0228d) + 1.0d)) * 43.85965f;
        double d10 = (3.1415927f * f10) / 180.0f;
        return new a(f10, f9, f8, b8, d9, sqrt, f11, log * ((float) Math.cos(d10)), log * ((float) Math.sin(d10)));
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int m(float f8, float f9, float f10) {
        return n(f8, f9, f10, j.f10873k);
    }

    static int n(float f8, float f9, float f10, j jVar) {
        if (f9 < 1.0d || Math.round(f10) <= 0.0d || Math.round(f10) >= 100.0d) {
            return b.a(f10);
        }
        float min = f8 < 0.0f ? 0.0f : Math.min(360.0f, f8);
        a aVar = null;
        float f11 = f9;
        float f12 = 0.0f;
        boolean z7 = true;
        while (Math.abs(f12 - f9) >= 0.4f) {
            a b8 = b(min, f11, f10);
            if (z7) {
                if (b8 != null) {
                    return b8.o(jVar);
                }
                z7 = false;
            } else if (b8 == null) {
                f9 = f11;
            } else {
                f12 = f11;
                aVar = b8;
            }
            f11 = ((f9 - f12) / 2.0f) + f12;
        }
        return aVar == null ? b.a(f10) : aVar.o(jVar);
    }

    float a(a aVar) {
        float l8 = l() - aVar.l();
        float g8 = g() - aVar.g();
        float h8 = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((l8 * l8) + (g8 * g8) + (h8 * h8)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f10836h;
    }

    float h() {
        return this.f10837i;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f10830b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f10829a;
    }

    float k() {
        return this.f10831c;
    }

    float l() {
        return this.f10835g;
    }

    int o(j jVar) {
        float f8;
        float pow = (float) Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, jVar.e()), 0.73d), 1.1111111111111112d);
        double j8 = (j() * 3.1415927f) / 180.0f;
        float a8 = jVar.a() * ((float) Math.pow(k() / 100.0d, (1.0d / jVar.b()) / jVar.j()));
        float cos = ((float) (Math.cos(2.0d + j8) + 3.8d)) * 0.25f * 3846.1538f * jVar.g() * jVar.h();
        float f9 = a8 / jVar.f();
        float sin = (float) Math.sin(j8);
        float cos2 = (float) Math.cos(j8);
        float f10 = (((0.305f + f9) * 23.0f) * pow) / (((cos * 23.0f) + ((11.0f * pow) * cos2)) + ((pow * 108.0f) * sin));
        float f11 = cos2 * f10;
        float f12 = f10 * sin;
        float f13 = f9 * 460.0f;
        float f14 = (((451.0f * f11) + f13) + (288.0f * f12)) / 1403.0f;
        float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
        float signum = Math.signum(f14) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f14) * 27.13d) / (400.0d - Math.abs(f14))), 2.380952380952381d));
        float signum2 = Math.signum(f15) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f15) * 27.13d) / (400.0d - Math.abs(f15))), 2.380952380952381d));
        float signum3 = Math.signum(((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f) * (100.0f / jVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f8) * 27.13d) / (400.0d - Math.abs(f8))), 2.380952380952381d));
        float f16 = signum / jVar.i()[0];
        float f17 = signum2 / jVar.i()[1];
        float f18 = signum3 / jVar.i()[2];
        float[][] fArr = b.f10839b;
        return x.a.a((fArr[0][0] * f16) + (fArr[0][1] * f17) + (fArr[0][2] * f18), (fArr[1][0] * f16) + (fArr[1][1] * f17) + (fArr[1][2] * f18), (f16 * fArr[2][0]) + (f17 * fArr[2][1]) + (f18 * fArr[2][2]));
    }

    int p() {
        return o(j.f10873k);
    }
}
