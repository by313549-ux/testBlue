package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.core.view.a0;
import com.google.android.material.internal.g;
import d0.e;
import e0.h;
import t1.a;
import t1.d;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: l0  reason: collision with root package name */
    private static final boolean f4803l0;

    /* renamed from: m0  reason: collision with root package name */
    private static final Paint f4804m0;
    private t1.a A;
    private t1.a B;
    private CharSequence C;
    private CharSequence D;
    private boolean E;
    private boolean G;
    private Bitmap H;
    private Paint I;
    private float J;
    private float K;
    private int[] L;
    private boolean M;
    private final TextPaint N;
    private final TextPaint O;
    private TimeInterpolator P;
    private TimeInterpolator Q;
    private float R;
    private float S;
    private float T;
    private ColorStateList U;
    private float V;
    private float W;
    private float X;
    private ColorStateList Y;
    private float Z;

    /* renamed from: a  reason: collision with root package name */
    private final View f4805a;

    /* renamed from: a0  reason: collision with root package name */
    private float f4806a0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4807b;

    /* renamed from: b0  reason: collision with root package name */
    private StaticLayout f4808b0;

    /* renamed from: c  reason: collision with root package name */
    private float f4809c;

    /* renamed from: c0  reason: collision with root package name */
    private float f4810c0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f4811d;

    /* renamed from: d0  reason: collision with root package name */
    private float f4812d0;

    /* renamed from: e  reason: collision with root package name */
    private float f4813e;

    /* renamed from: e0  reason: collision with root package name */
    private float f4814e0;

    /* renamed from: f0  reason: collision with root package name */
    private float f4816f0;

    /* renamed from: g  reason: collision with root package name */
    private int f4817g;

    /* renamed from: g0  reason: collision with root package name */
    private CharSequence f4818g0;

    /* renamed from: o  reason: collision with root package name */
    private ColorStateList f4830o;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f4831p;

    /* renamed from: q  reason: collision with root package name */
    private int f4832q;

    /* renamed from: r  reason: collision with root package name */
    private float f4833r;

    /* renamed from: s  reason: collision with root package name */
    private float f4834s;

    /* renamed from: t  reason: collision with root package name */
    private float f4835t;

    /* renamed from: u  reason: collision with root package name */
    private float f4836u;

    /* renamed from: v  reason: collision with root package name */
    private float f4837v;

    /* renamed from: w  reason: collision with root package name */
    private float f4838w;

    /* renamed from: x  reason: collision with root package name */
    private Typeface f4839x;

    /* renamed from: y  reason: collision with root package name */
    private Typeface f4840y;

    /* renamed from: z  reason: collision with root package name */
    private Typeface f4841z;

    /* renamed from: k  reason: collision with root package name */
    private int f4825k = 16;

    /* renamed from: l  reason: collision with root package name */
    private int f4827l = 16;

    /* renamed from: m  reason: collision with root package name */
    private float f4828m = 15.0f;

    /* renamed from: n  reason: collision with root package name */
    private float f4829n = 15.0f;
    private boolean F = true;

    /* renamed from: h0  reason: collision with root package name */
    private int f4820h0 = 1;

    /* renamed from: i0  reason: collision with root package name */
    private float f4822i0 = 0.0f;

    /* renamed from: j0  reason: collision with root package name */
    private float f4824j0 = 1.0f;

    /* renamed from: k0  reason: collision with root package name */
    private int f4826k0 = g.f4856n;

    /* renamed from: i  reason: collision with root package name */
    private final Rect f4821i = new Rect();

    /* renamed from: h  reason: collision with root package name */
    private final Rect f4819h = new Rect();

    /* renamed from: j  reason: collision with root package name */
    private final RectF f4823j = new RectF();

    /* renamed from: f  reason: collision with root package name */
    private float f4815f = e();

    /* renamed from: com.google.android.material.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0071a implements a.AbstractC0140a {
        C0071a() {
        }

        @Override // t1.a.AbstractC0140a
        public void a(Typeface typeface) {
            a.this.Q(typeface);
        }
    }

    static {
        f4803l0 = Build.VERSION.SDK_INT < 18;
        f4804m0 = null;
    }

    public a(View view) {
        this.f4805a = view;
        TextPaint textPaint = new TextPaint(129);
        this.N = textPaint;
        this.O = new TextPaint(textPaint);
    }

    private void A(float f8) {
        if (this.f4811d) {
            this.f4823j.set(f8 < this.f4815f ? this.f4819h : this.f4821i);
            return;
        }
        this.f4823j.left = F(this.f4819h.left, this.f4821i.left, f8, this.P);
        this.f4823j.top = F(this.f4833r, this.f4834s, f8, this.P);
        this.f4823j.right = F(this.f4819h.right, this.f4821i.right, f8, this.P);
        this.f4823j.bottom = F(this.f4819h.bottom, this.f4821i.bottom, f8, this.P);
    }

    private static boolean B(float f8, float f9) {
        return Math.abs(f8 - f9) < 0.001f;
    }

    private boolean C() {
        return a0.F(this.f4805a) == 1;
    }

    private boolean E(CharSequence charSequence, boolean z7) {
        return (z7 ? e.f5628d : e.f5627c).a(charSequence, 0, charSequence.length());
    }

    private static float F(float f8, float f9, float f10, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f10 = timeInterpolator.getInterpolation(f10);
        }
        return f1.a.a(f8, f9, f10);
    }

    private static boolean J(Rect rect, int i8, int i9, int i10, int i11) {
        return rect.left == i8 && rect.top == i9 && rect.right == i10 && rect.bottom == i11;
    }

    private void N(float f8) {
        this.f4812d0 = f8;
        a0.j0(this.f4805a);
    }

    private boolean R(Typeface typeface) {
        t1.a aVar = this.B;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f4839x == typeface) {
            return false;
        }
        this.f4839x = typeface;
        return true;
    }

    private void U(float f8) {
        this.f4814e0 = f8;
        a0.j0(this.f4805a);
    }

    private boolean Y(Typeface typeface) {
        t1.a aVar = this.A;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f4840y == typeface) {
            return false;
        }
        this.f4840y = typeface;
        return true;
    }

    private static int a(int i8, int i9, float f8) {
        float f9 = 1.0f - f8;
        return Color.argb((int) ((Color.alpha(i8) * f9) + (Color.alpha(i9) * f8)), (int) ((Color.red(i8) * f9) + (Color.red(i9) * f8)), (int) ((Color.green(i8) * f9) + (Color.green(i9) * f8)), (int) ((Color.blue(i8) * f9) + (Color.blue(i9) * f8)));
    }

    private void a0(float f8) {
        h(f8);
        boolean z7 = f4803l0 && this.J != 1.0f;
        this.G = z7;
        if (z7) {
            n();
        }
        a0.j0(this.f4805a);
    }

    /* WARN: Removed duplicated region for block: B:23:0x008e  */
    /* WARN: Removed duplicated region for block: B:26:0x009e  */
    /* WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* WARN: Removed duplicated region for block: B:31:0x00ba  */
    /* WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* WARN: Removed duplicated region for block: B:38:0x00cb  */
    /* WARN: Removed duplicated region for block: B:39:0x00d6  */
    /* WARN: Removed duplicated region for block: B:42:0x00db  */
    /* WARN: Removed duplicated region for block: B:47:0x00e8  */
    /* WARN: Removed duplicated region for block: B:53:0x0104  */
    /* WARN: Removed duplicated region for block: B:57:0x0120  */
    /* WARN: Removed duplicated region for block: B:60:0x012b  */
    /* WARN: Removed duplicated region for block: B:63:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(boolean r13) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.a.b(boolean):void");
    }

    private void c() {
        g(this.f4809c);
    }

    private float d(float f8) {
        float f9 = this.f4815f;
        return f8 <= f9 ? f1.a.b(1.0f, 0.0f, this.f4813e, f9, f8) : f1.a.b(0.0f, 1.0f, f9, 1.0f, f8);
    }

    private float e() {
        float f8 = this.f4813e;
        return f8 + ((1.0f - f8) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean C = C();
        return this.F ? E(charSequence, C) : C;
    }

    private void g(float f8) {
        float f9;
        A(f8);
        if (!this.f4811d) {
            this.f4837v = F(this.f4835t, this.f4836u, f8, this.P);
            this.f4838w = F(this.f4833r, this.f4834s, f8, this.P);
            a0(F(this.f4828m, this.f4829n, f8, this.Q));
            f9 = f8;
        } else if (f8 < this.f4815f) {
            this.f4837v = this.f4835t;
            this.f4838w = this.f4833r;
            a0(this.f4828m);
            f9 = 0.0f;
        } else {
            this.f4837v = this.f4836u;
            this.f4838w = this.f4834s - Math.max(0, this.f4817g);
            a0(this.f4829n);
            f9 = 1.0f;
        }
        TimeInterpolator timeInterpolator = f1.a.f6490b;
        N(1.0f - F(0.0f, 1.0f, 1.0f - f8, timeInterpolator));
        U(F(1.0f, 0.0f, f8, timeInterpolator));
        if (this.f4831p != this.f4830o) {
            this.N.setColor(a(v(), t(), f9));
        } else {
            this.N.setColor(t());
        }
        if (Build.VERSION.SDK_INT >= 21) {
            float f10 = this.Z;
            float f11 = this.f4806a0;
            if (f10 != f11) {
                this.N.setLetterSpacing(F(f11, f10, f8, timeInterpolator));
            } else {
                this.N.setLetterSpacing(f10);
            }
        }
        this.N.setShadowLayer(F(this.V, this.R, f8, null), F(this.W, this.S, f8, null), F(this.X, this.T, f8, null), a(u(this.Y), u(this.U), f8));
        if (this.f4811d) {
            int alpha = this.N.getAlpha();
            this.N.setAlpha((int) (d(f8) * alpha));
        }
        a0.j0(this.f4805a);
    }

    private boolean g0() {
        return this.f4820h0 > 1 && (!this.E || this.f4811d) && !this.G;
    }

    private void h(float f8) {
        i(f8, false);
    }

    private void i(float f8, boolean z7) {
        boolean z8;
        float f9;
        if (this.C != null) {
            float width = this.f4821i.width();
            float width2 = this.f4819h.width();
            boolean z9 = false;
            int i8 = 1;
            if (B(f8, this.f4829n)) {
                f9 = this.f4829n;
                this.J = 1.0f;
                Typeface typeface = this.f4841z;
                Typeface typeface2 = this.f4839x;
                if (typeface != typeface2) {
                    this.f4841z = typeface2;
                    z8 = true;
                } else {
                    z8 = false;
                }
            } else {
                float f10 = this.f4828m;
                Typeface typeface3 = this.f4841z;
                Typeface typeface4 = this.f4840y;
                if (typeface3 != typeface4) {
                    this.f4841z = typeface4;
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (B(f8, f10)) {
                    this.J = 1.0f;
                } else {
                    this.J = f8 / this.f4828m;
                }
                float f11 = this.f4829n / this.f4828m;
                width = (!z7 && width2 * f11 > width) ? Math.min(width / f11, width2) : width2;
                f9 = f10;
            }
            if (width > 0.0f) {
                z8 = this.K != f9 || this.M || z8;
                this.K = f9;
                this.M = false;
            }
            if (this.D == null || z8) {
                this.N.setTextSize(this.K);
                this.N.setTypeface(this.f4841z);
                TextPaint textPaint = this.N;
                if (this.J != 1.0f) {
                    z9 = true;
                }
                textPaint.setLinearText(z9);
                this.E = f(this.C);
                if (g0()) {
                    i8 = this.f4820h0;
                }
                StaticLayout k8 = k(i8, width, this.E);
                this.f4808b0 = k8;
                this.D = k8.getText();
            }
        }
    }

    private void j() {
        Bitmap bitmap = this.H;
        if (bitmap != null) {
            bitmap.recycle();
            this.H = null;
        }
    }

    private StaticLayout k(int i8, float f8, boolean z7) {
        StaticLayout staticLayout;
        try {
            staticLayout = g.c(this.C, this.N, (int) f8).e(TextUtils.TruncateAt.END).h(z7).d(Layout.Alignment.ALIGN_NORMAL).g(false).j(i8).i(this.f4822i0, this.f4824j0).f(this.f4826k0).a();
        } catch (g.a e8) {
            Log.e("CollapsingTextHelper", e8.getCause().getMessage(), e8);
            staticLayout = null;
        }
        return (StaticLayout) h.g(staticLayout);
    }

    private void m(Canvas canvas, float f8, float f9) {
        int alpha = this.N.getAlpha();
        canvas.translate(f8, f9);
        float f10 = alpha;
        this.N.setAlpha((int) (this.f4814e0 * f10));
        this.f4808b0.draw(canvas);
        this.N.setAlpha((int) (this.f4812d0 * f10));
        int lineBaseline = this.f4808b0.getLineBaseline(0);
        CharSequence charSequence = this.f4818g0;
        float f11 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, this.N);
        if (!this.f4811d) {
            String trim = this.f4818g0.toString().trim();
            if (trim.endsWith("…")) {
                trim = trim.substring(0, trim.length() - 1);
            }
            this.N.setAlpha(alpha);
            canvas.drawText(trim, 0, Math.min(this.f4808b0.getLineEnd(0), trim.length()), 0.0f, f11, (Paint) this.N);
        }
    }

    private void n() {
        if (this.H == null && !this.f4819h.isEmpty() && !TextUtils.isEmpty(this.D)) {
            g(0.0f);
            int width = this.f4808b0.getWidth();
            int height = this.f4808b0.getHeight();
            if (width > 0 && height > 0) {
                this.H = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                this.f4808b0.draw(new Canvas(this.H));
                if (this.I == null) {
                    this.I = new Paint(3);
                }
            }
        }
    }

    private float r(int i8, int i9) {
        return (i9 == 17 || (i9 & 7) == 1) ? (i8 / 2.0f) - (this.f4810c0 / 2.0f) : ((i9 & 8388613) == 8388613 || (i9 & 5) == 5) ? this.E ? this.f4821i.left : this.f4821i.right - this.f4810c0 : this.E ? this.f4821i.right - this.f4810c0 : this.f4821i.left;
    }

    private float s(RectF rectF, int i8, int i9) {
        return (i9 == 17 || (i9 & 7) == 1) ? (i8 / 2.0f) + (this.f4810c0 / 2.0f) : ((i9 & 8388613) == 8388613 || (i9 & 5) == 5) ? this.E ? rectF.left + this.f4810c0 : this.f4821i.right : this.E ? this.f4821i.right : rectF.left + this.f4810c0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.L;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f4830o);
    }

    private void y(TextPaint textPaint) {
        textPaint.setTextSize(this.f4829n);
        textPaint.setTypeface(this.f4839x);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.Z);
        }
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f4828m);
        textPaint.setTypeface(this.f4840y);
        if (Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(this.f4806a0);
        }
    }

    public final boolean D() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f4831p;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f4830o) != null && colorStateList.isStateful());
    }

    void G() {
        this.f4807b = this.f4821i.width() > 0 && this.f4821i.height() > 0 && this.f4819h.width() > 0 && this.f4819h.height() > 0;
    }

    public void H() {
        I(false);
    }

    public void I(boolean z7) {
        if ((this.f4805a.getHeight() > 0 && this.f4805a.getWidth() > 0) || z7) {
            b(z7);
            c();
        }
    }

    public void K(int i8, int i9, int i10, int i11) {
        if (!J(this.f4821i, i8, i9, i10, i11)) {
            this.f4821i.set(i8, i9, i10, i11);
            this.M = true;
            G();
        }
    }

    public void L(Rect rect) {
        K(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void M(int i8) {
        d dVar = new d(this.f4805a.getContext(), i8);
        if (dVar.i() != null) {
            this.f4831p = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f4829n = dVar.j();
        }
        ColorStateList colorStateList = dVar.f10060c;
        if (colorStateList != null) {
            this.U = colorStateList;
        }
        this.S = dVar.f10065h;
        this.T = dVar.f10066i;
        this.R = dVar.f10067j;
        this.Z = dVar.f10069l;
        t1.a aVar = this.B;
        if (aVar != null) {
            aVar.c();
        }
        this.B = new t1.a(new C0071a(), dVar.e());
        dVar.h(this.f4805a.getContext(), this.B);
        H();
    }

    public void O(ColorStateList colorStateList) {
        if (this.f4831p != colorStateList) {
            this.f4831p = colorStateList;
            H();
        }
    }

    public void P(int i8) {
        if (this.f4827l != i8) {
            this.f4827l = i8;
            H();
        }
    }

    public void Q(Typeface typeface) {
        if (R(typeface)) {
            H();
        }
    }

    public void S(int i8, int i9, int i10, int i11) {
        if (!J(this.f4819h, i8, i9, i10, i11)) {
            this.f4819h.set(i8, i9, i10, i11);
            this.M = true;
            G();
        }
    }

    public void T(Rect rect) {
        S(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void V(ColorStateList colorStateList) {
        if (this.f4830o != colorStateList) {
            this.f4830o = colorStateList;
            H();
        }
    }

    public void W(int i8) {
        if (this.f4825k != i8) {
            this.f4825k = i8;
            H();
        }
    }

    public void X(float f8) {
        if (this.f4828m != f8) {
            this.f4828m = f8;
            H();
        }
    }

    public void Z(float f8) {
        float a8 = a0.a.a(f8, 0.0f, 1.0f);
        if (a8 != this.f4809c) {
            this.f4809c = a8;
            c();
        }
    }

    public void b0(TimeInterpolator timeInterpolator) {
        this.P = timeInterpolator;
        H();
    }

    public final boolean c0(int[] iArr) {
        this.L = iArr;
        if (!D()) {
            return false;
        }
        H();
        return true;
    }

    public void d0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.C, charSequence)) {
            this.C = charSequence;
            this.D = null;
            j();
            H();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.Q = timeInterpolator;
        H();
    }

    public void f0(Typeface typeface) {
        boolean R = R(typeface);
        boolean Y = Y(typeface);
        if (R || Y) {
            H();
        }
    }

    public void l(Canvas canvas) {
        int save = canvas.save();
        if (this.D != null && this.f4807b) {
            boolean z7 = true;
            float lineStart = (this.f4837v + (this.f4820h0 > 1 ? this.f4808b0.getLineStart(0) : this.f4808b0.getLineLeft(0))) - (this.f4816f0 * 2.0f);
            this.N.setTextSize(this.K);
            float f8 = this.f4837v;
            float f9 = this.f4838w;
            if (!this.G || this.H == null) {
                z7 = false;
            }
            float f10 = this.J;
            if (f10 != 1.0f && !this.f4811d) {
                canvas.scale(f10, f10, f8, f9);
            }
            if (z7) {
                canvas.drawBitmap(this.H, f8, f9, this.I);
                canvas.restoreToCount(save);
                return;
            }
            if (!g0() || (this.f4811d && this.f4809c <= this.f4815f)) {
                canvas.translate(f8, f9);
                this.f4808b0.draw(canvas);
            } else {
                m(canvas, lineStart, f9);
            }
            canvas.restoreToCount(save);
        }
    }

    public void o(RectF rectF, int i8, int i9) {
        this.E = f(this.C);
        rectF.left = r(i8, i9);
        rectF.top = this.f4821i.top;
        rectF.right = s(rectF, i8, i9);
        rectF.bottom = this.f4821i.top + q();
    }

    public ColorStateList p() {
        return this.f4831p;
    }

    public float q() {
        y(this.O);
        return -this.O.ascent();
    }

    public int t() {
        return u(this.f4831p);
    }

    public float w() {
        z(this.O);
        return -this.O.ascent();
    }

    public float x() {
        return this.f4809c;
    }
}
