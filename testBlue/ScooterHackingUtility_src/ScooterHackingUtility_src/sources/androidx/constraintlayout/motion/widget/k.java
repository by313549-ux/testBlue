package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.a;
import java.util.Arrays;
import java.util.LinkedHashMap;
import p.b;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k implements Comparable<k> {
    static String[] L0 = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: a  reason: collision with root package name */
    b f1334a;

    /* renamed from: d  reason: collision with root package name */
    float f1336d;

    /* renamed from: e  reason: collision with root package name */
    float f1337e;

    /* renamed from: g  reason: collision with root package name */
    float f1338g;

    /* renamed from: h  reason: collision with root package name */
    float f1339h;

    /* renamed from: j  reason: collision with root package name */
    float f1340j;

    /* renamed from: l  reason: collision with root package name */
    float f1341l;

    /* renamed from: p  reason: collision with root package name */
    int f1344p;

    /* renamed from: q  reason: collision with root package name */
    int f1345q;

    /* renamed from: c  reason: collision with root package name */
    int f1335c = 0;

    /* renamed from: m  reason: collision with root package name */
    float f1342m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    float f1343n = Float.NaN;

    /* renamed from: x  reason: collision with root package name */
    float f1346x = Float.NaN;

    /* renamed from: y  reason: collision with root package name */
    g f1347y = null;

    /* renamed from: z  reason: collision with root package name */
    LinkedHashMap<String, a> f1348z = new LinkedHashMap<>();
    int H = 0;
    double[] Q = new double[18];
    double[] K0 = new double[18];

    public k() {
        int i8 = d.f1260a;
        this.f1344p = i8;
        this.f1345q = i8;
    }

    /* renamed from: a */
    public int compareTo(k kVar) {
        return Float.compare(this.f1337e, kVar.f1337e);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(double d8, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f8;
        float f9 = this.f1338g;
        float f10 = this.f1339h;
        float f11 = this.f1340j;
        float f12 = this.f1341l;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f17 = (float) dArr[i8];
            float f18 = (float) dArr2[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                f9 = f17;
                f13 = f18;
            } else if (i9 == 2) {
                f10 = f17;
                f15 = f18;
            } else if (i9 == 3) {
                f11 = f17;
                f14 = f18;
            } else if (i9 == 4) {
                f12 = f17;
                f16 = f18;
            }
        }
        float f19 = 2.0f;
        float f20 = (f14 / 2.0f) + f13;
        float f21 = (f16 / 2.0f) + f15;
        g gVar = this.f1347y;
        if (gVar != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            gVar.b(d8, fArr3, fArr4);
            float f22 = fArr3[0];
            float f23 = fArr3[1];
            float f24 = fArr4[0];
            float f25 = fArr4[1];
            double d9 = f9;
            double d10 = f10;
            f8 = f11;
            f9 = (float) ((f22 + (Math.sin(d10) * d9)) - (f11 / 2.0f));
            f10 = (float) ((f23 - (d9 * Math.cos(d10))) - (f12 / 2.0f));
            double d11 = f13;
            double d12 = f15;
            f20 = (float) (f24 + (Math.sin(d10) * d11) + (Math.cos(d10) * d12));
            f21 = (float) ((f25 - (d11 * Math.cos(d10))) + (Math.sin(d10) * d12));
            f19 = 2.0f;
        } else {
            f8 = f11;
        }
        fArr[0] = f9 + (f8 / f19) + 0.0f;
        fArr[1] = f10 + (f12 / f19) + 0.0f;
        fArr2[0] = f20;
        fArr2[1] = f21;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(float f8, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3, boolean z7) {
        float f9;
        boolean z8;
        float f10 = this.f1338g;
        float f11 = this.f1339h;
        float f12 = this.f1340j;
        float f13 = this.f1341l;
        if (iArr.length != 0 && this.Q.length <= iArr[iArr.length - 1]) {
            int i8 = iArr[iArr.length - 1] + 1;
            this.Q = new double[i8];
            this.K0 = new double[i8];
        }
        Arrays.fill(this.Q, Double.NaN);
        for (int i9 = 0; i9 < iArr.length; i9++) {
            this.Q[iArr[i9]] = dArr[i9];
            this.K0[iArr[i9]] = dArr2[i9];
        }
        float f14 = Float.NaN;
        int i10 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            double[] dArr4 = this.Q;
            if (i10 >= dArr4.length) {
                break;
            }
            double d8 = 0.0d;
            if (!Double.isNaN(dArr4[i10]) || !(dArr3 == null || dArr3[i10] == 0.0d)) {
                if (dArr3 != null) {
                    d8 = dArr3[i10];
                }
                if (!Double.isNaN(this.Q[i10])) {
                    d8 = this.Q[i10] + d8;
                }
                f14 = f14;
                float f19 = (float) d8;
                float f20 = (float) this.K0[i10];
                if (i10 == 1) {
                    f14 = f14;
                    f15 = f20;
                    f10 = f19;
                } else if (i10 == 2) {
                    f14 = f14;
                    f16 = f20;
                    f11 = f19;
                } else if (i10 == 3) {
                    f14 = f14;
                    f17 = f20;
                    f12 = f19;
                } else if (i10 == 4) {
                    f14 = f14;
                    f18 = f20;
                    f13 = f19;
                } else if (i10 == 5) {
                    f14 = f19;
                }
                i10++;
            } else {
                f14 = f14;
            }
            i10++;
        }
        g gVar = this.f1347y;
        if (gVar != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            gVar.b(f8, fArr, fArr2);
            float f21 = fArr[0];
            float f22 = fArr[1];
            float f23 = fArr2[0];
            float f24 = fArr2[1];
            double d9 = f10;
            double d10 = f11;
            f10 = (float) ((f21 + (Math.sin(d10) * d9)) - (f12 / 2.0f));
            f9 = f13;
            f11 = (float) ((f22 - (Math.cos(d10) * d9)) - (f13 / 2.0f));
            double d11 = f15;
            double d12 = f16;
            float sin = (float) (f23 + (Math.sin(d10) * d11) + (Math.cos(d10) * d9 * d12));
            float cos = (float) ((f24 - (d11 * Math.cos(d10))) + (d9 * Math.sin(d10) * d12));
            if (dArr2.length >= 2) {
                z8 = false;
                dArr2[0] = sin;
                dArr2[1] = cos;
            } else {
                z8 = false;
            }
            if (!Float.isNaN(f14)) {
                view.setRotation((float) (f14 + Math.toDegrees(Math.atan2(cos, sin))));
            }
        } else {
            f9 = f13;
            z8 = false;
            if (!Float.isNaN(f14)) {
                view.setRotation((float) (0.0f + f14 + Math.toDegrees(Math.atan2(f16 + (f18 / 2.0f), f15 + (f17 / 2.0f)))));
            }
        }
        if (view instanceof c) {
            ((c) view).a(f10, f11, f12 + f10, f11 + f9);
            return;
        }
        float f25 = f10 + 0.5f;
        int i11 = (int) f25;
        float f26 = f11 + 0.5f;
        int i12 = (int) f26;
        int i13 = (int) (f25 + f12);
        int i14 = (int) (f26 + f9);
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        if (!(i15 == view.getMeasuredWidth() && i16 == view.getMeasuredHeight())) {
            z8 = true;
        }
        if (z8 || z7) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i15, 1073741824), View.MeasureSpec.makeMeasureSpec(i16, 1073741824));
        }
        view.layout(i11, i12, i13, i14);
    }
}
