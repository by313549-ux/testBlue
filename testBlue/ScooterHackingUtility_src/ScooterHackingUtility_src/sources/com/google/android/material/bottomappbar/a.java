package com.google.android.material.bottomappbar;

import w1.f;
import w1.o;

/* loaded from: classes.dex */
public class a extends f implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private float f4396a;

    /* renamed from: c  reason: collision with root package name */
    private float f4397c;

    /* renamed from: d  reason: collision with root package name */
    private float f4398d;

    /* renamed from: e  reason: collision with root package name */
    private float f4399e;

    /* renamed from: g  reason: collision with root package name */
    private float f4400g;

    /* renamed from: h  reason: collision with root package name */
    private float f4401h;

    @Override // w1.f
    public void b(float f8, float f9, float f10, o oVar) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19 = this.f4398d;
        if (f19 == 0.0f) {
            oVar.m(f8, 0.0f);
            return;
        }
        float f20 = ((this.f4397c * 2.0f) + f19) / 2.0f;
        float f21 = f10 * this.f4396a;
        float f22 = f9 + this.f4400g;
        float f23 = (this.f4399e * f10) + ((1.0f - f10) * f20);
        if (f23 / f20 >= 1.0f) {
            oVar.m(f8, 0.0f);
            return;
        }
        float f24 = this.f4401h;
        float f25 = f24 * f10;
        boolean z7 = f24 == -1.0f || Math.abs((f24 * 2.0f) - f19) < 0.1f;
        if (!z7) {
            f12 = 1.75f;
            f11 = 0.0f;
        } else {
            f11 = f23;
            f12 = 0.0f;
        }
        float f26 = f20 + f21;
        float f27 = f11 + f21;
        float sqrt = (float) Math.sqrt((f26 * f26) - (f27 * f27));
        float f28 = f22 - sqrt;
        float f29 = f22 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f27));
        float f30 = (90.0f - degrees) + f12;
        oVar.m(f28, 0.0f);
        float f31 = f21 * 2.0f;
        oVar.a(f28 - f21, 0.0f, f28 + f21, f31, 270.0f, degrees);
        if (z7) {
            f18 = f22 - f20;
            f17 = (-f20) - f11;
            f16 = f22 + f20;
            f15 = f20 - f11;
            f14 = 180.0f - f30;
            f13 = (f30 * 2.0f) - 180.0f;
        } else {
            float f32 = this.f4397c;
            float f33 = f25 * 2.0f;
            float f34 = f22 - f20;
            oVar.a(f34, -(f25 + f32), f34 + f32 + f33, f32 + f25, 180.0f - f30, ((f30 * 2.0f) - 180.0f) / 2.0f);
            f16 = f22 + f20;
            float f35 = this.f4397c;
            oVar.m(f16 - ((f35 / 2.0f) + f25), f35 + f25);
            float f36 = this.f4397c;
            f18 = f16 - (f33 + f36);
            f17 = -(f25 + f36);
            f15 = f36 + f25;
            f14 = 90.0f;
            f13 = f30 - 90.0f;
        }
        oVar.a(f18, f17, f16, f15, f14, f13);
        oVar.a(f29 - f21, 0.0f, f29 + f21, f31, 270.0f - degrees, degrees);
        oVar.m(f8, 0.0f);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float c() {
        return this.f4399e;
    }

    public float d() {
        return this.f4401h;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float e() {
        return this.f4397c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float f() {
        return this.f4396a;
    }

    public float h() {
        return this.f4398d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(float f8) {
        if (f8 >= 0.0f) {
            this.f4399e = f8;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }

    public void j(float f8) {
        this.f4401h = f8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(float f8) {
        this.f4397c = f8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void l(float f8) {
        this.f4396a = f8;
    }

    public void m(float f8) {
        this.f4398d = f8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n(float f8) {
        this.f4400g = f8;
    }
}
