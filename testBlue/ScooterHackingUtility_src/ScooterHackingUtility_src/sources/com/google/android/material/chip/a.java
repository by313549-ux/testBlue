package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.internal.h;
import com.google.android.material.internal.p;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import t1.d;
import u1.b;
import w1.h;

/* loaded from: classes.dex */
public class a extends h implements Drawable.Callback, h.b {

    /* renamed from: c2  reason: collision with root package name */
    private static final int[] f4557c2 = {16842910};

    /* renamed from: d2  reason: collision with root package name */
    private static final ShapeDrawable f4558d2 = new ShapeDrawable(new OvalShape());
    private final com.google.android.material.internal.h G1;
    private int H1;
    private int I1;
    private int J1;
    private int K1;
    private int L1;
    private int M1;
    private boolean N1;
    private int O1;
    private ColorFilter Q1;
    private PorterDuffColorFilter R1;
    private ColorStateList S0;
    private ColorStateList S1;
    private ColorStateList T0;
    private float U0;
    private int[] U1;
    private boolean V1;
    private ColorStateList W0;
    private ColorStateList W1;
    private float X0;
    private ColorStateList Y0;
    private TextUtils.TruncateAt Y1;

    /* renamed from: a1  reason: collision with root package name */
    private boolean f4559a1;

    /* renamed from: a2  reason: collision with root package name */
    private int f4560a2;

    /* renamed from: b1  reason: collision with root package name */
    private Drawable f4561b1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f4562b2;

    /* renamed from: c1  reason: collision with root package name */
    private ColorStateList f4563c1;

    /* renamed from: d1  reason: collision with root package name */
    private float f4564d1;

    /* renamed from: e1  reason: collision with root package name */
    private boolean f4565e1;

    /* renamed from: f1  reason: collision with root package name */
    private boolean f4566f1;

    /* renamed from: g1  reason: collision with root package name */
    private Drawable f4567g1;

    /* renamed from: h1  reason: collision with root package name */
    private Drawable f4568h1;

    /* renamed from: i1  reason: collision with root package name */
    private ColorStateList f4569i1;

    /* renamed from: j1  reason: collision with root package name */
    private float f4570j1;

    /* renamed from: k1  reason: collision with root package name */
    private CharSequence f4571k1;

    /* renamed from: l1  reason: collision with root package name */
    private boolean f4572l1;

    /* renamed from: m1  reason: collision with root package name */
    private boolean f4573m1;

    /* renamed from: n1  reason: collision with root package name */
    private Drawable f4574n1;

    /* renamed from: o1  reason: collision with root package name */
    private ColorStateList f4575o1;

    /* renamed from: p1  reason: collision with root package name */
    private f1.h f4576p1;

    /* renamed from: q1  reason: collision with root package name */
    private f1.h f4577q1;

    /* renamed from: r1  reason: collision with root package name */
    private float f4578r1;

    /* renamed from: s1  reason: collision with root package name */
    private float f4579s1;

    /* renamed from: t1  reason: collision with root package name */
    private float f4580t1;

    /* renamed from: u1  reason: collision with root package name */
    private float f4581u1;

    /* renamed from: v1  reason: collision with root package name */
    private float f4582v1;

    /* renamed from: w1  reason: collision with root package name */
    private float f4583w1;

    /* renamed from: x1  reason: collision with root package name */
    private float f4584x1;

    /* renamed from: y1  reason: collision with root package name */
    private float f4585y1;

    /* renamed from: z1  reason: collision with root package name */
    private final Context f4586z1;
    private float V0 = -1.0f;
    private final Paint A1 = new Paint(1);
    private final Paint.FontMetrics C1 = new Paint.FontMetrics();
    private final RectF D1 = new RectF();
    private final PointF E1 = new PointF();
    private final Path F1 = new Path();
    private int P1 = 255;
    private PorterDuff.Mode T1 = PorterDuff.Mode.SRC_IN;
    private WeakReference<AbstractC0066a> X1 = new WeakReference<>(null);
    private CharSequence Z0 = "";
    private final Paint B1 = null;
    private boolean Z1 = true;

    /* renamed from: com.google.android.material.chip.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0066a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        Q(context);
        this.f4586z1 = context;
        com.google.android.material.internal.h hVar = new com.google.android.material.internal.h(this);
        this.G1 = hVar;
        hVar.e().density = context.getResources().getDisplayMetrics().density;
        int[] iArr = f4557c2;
        setState(iArr);
        r2(iArr);
        if (b.f10454a) {
            f4558d2.setTint(-1);
        }
    }

    private boolean A0() {
        return this.f4573m1 && this.f4574n1 != null && this.f4572l1;
    }

    /* WARN: Removed duplicated region for block: B:24:0x00d9  */
    /* WARN: Removed duplicated region for block: B:41:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void A1(android.util.AttributeSet r8, int r9, int r10) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.A1(android.util.AttributeSet, int, int):void");
    }

    public static a B0(Context context, AttributeSet attributeSet, int i8, int i9) {
        a aVar = new a(context, attributeSet, i8, i9);
        aVar.A1(attributeSet, i8, i9);
        return aVar;
    }

    private void C0(Canvas canvas, Rect rect) {
        if (S2()) {
            r0(rect, this.D1);
            RectF rectF = this.D1;
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas.translate(f8, f9);
            this.f4574n1.setBounds(0, 0, (int) this.D1.width(), (int) this.D1.height());
            this.f4574n1.draw(canvas);
            canvas.translate(-f8, -f9);
        }
    }

    /* WARN: Removed duplicated region for block: B:71:0x00e7  */
    /* WARN: Removed duplicated region for block: B:72:0x00ee  */
    /* WARN: Removed duplicated region for block: B:75:0x00f3  */
    /* WARN: Removed duplicated region for block: B:76:0x0100  */
    /* WARN: Removed duplicated region for block: B:79:0x0109  */
    /* WARN: Removed duplicated region for block: B:82:0x0118  */
    /* WARN: Removed duplicated region for block: B:85:0x0127  */
    /* WARN: Removed duplicated region for block: B:92:0x0151  */
    /* WARN: Removed duplicated region for block: B:94:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean C1(int[] r7, int[] r8) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.a.C1(int[], int[]):boolean");
    }

    private void D0(Canvas canvas, Rect rect) {
        if (!this.f4562b2) {
            this.A1.setColor(this.I1);
            this.A1.setStyle(Paint.Style.FILL);
            this.A1.setColorFilter(r1());
            this.D1.set(rect);
            canvas.drawRoundRect(this.D1, O0(), O0(), this.A1);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        if (T2()) {
            r0(rect, this.D1);
            RectF rectF = this.D1;
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas.translate(f8, f9);
            this.f4561b1.setBounds(0, 0, (int) this.D1.width(), (int) this.D1.height());
            this.f4561b1.draw(canvas);
            canvas.translate(-f8, -f9);
        }
    }

    private void F0(Canvas canvas, Rect rect) {
        if (this.X0 > 0.0f && !this.f4562b2) {
            this.A1.setColor(this.K1);
            this.A1.setStyle(Paint.Style.STROKE);
            if (!this.f4562b2) {
                this.A1.setColorFilter(r1());
            }
            RectF rectF = this.D1;
            float f8 = this.X0;
            rectF.set(rect.left + (f8 / 2.0f), rect.top + (f8 / 2.0f), rect.right - (f8 / 2.0f), rect.bottom - (f8 / 2.0f));
            float f9 = this.V0 - (this.X0 / 2.0f);
            canvas.drawRoundRect(this.D1, f9, f9, this.A1);
        }
    }

    private void G0(Canvas canvas, Rect rect) {
        if (!this.f4562b2) {
            this.A1.setColor(this.H1);
            this.A1.setStyle(Paint.Style.FILL);
            this.D1.set(rect);
            canvas.drawRoundRect(this.D1, O0(), O0(), this.A1);
        }
    }

    private void H0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (U2()) {
            u0(rect, this.D1);
            RectF rectF = this.D1;
            float f8 = rectF.left;
            float f9 = rectF.top;
            canvas.translate(f8, f9);
            this.f4567g1.setBounds(0, 0, (int) this.D1.width(), (int) this.D1.height());
            if (b.f10454a) {
                this.f4568h1.setBounds(this.f4567g1.getBounds());
                this.f4568h1.jumpToCurrentState();
                drawable = this.f4568h1;
            } else {
                drawable = this.f4567g1;
            }
            drawable.draw(canvas);
            canvas.translate(-f8, -f9);
        }
    }

    private void I0(Canvas canvas, Rect rect) {
        this.A1.setColor(this.L1);
        this.A1.setStyle(Paint.Style.FILL);
        this.D1.set(rect);
        if (!this.f4562b2) {
            canvas.drawRoundRect(this.D1, O0(), O0(), this.A1);
            return;
        }
        h(new RectF(rect), this.F1);
        super.p(canvas, this.A1, this.F1, u());
    }

    private void J0(Canvas canvas, Rect rect) {
        Paint paint = this.B1;
        if (paint != null) {
            paint.setColor(x.a.f(-16777216, 127));
            canvas.drawRect(rect, this.B1);
            if (T2() || S2()) {
                r0(rect, this.D1);
                canvas.drawRect(this.D1, this.B1);
            }
            if (this.Z0 != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.B1);
            }
            if (U2()) {
                u0(rect, this.D1);
                canvas.drawRect(this.D1, this.B1);
            }
            this.B1.setColor(x.a.f(-65536, 127));
            t0(rect, this.D1);
            canvas.drawRect(this.D1, this.B1);
            this.B1.setColor(x.a.f(-16711936, 127));
            v0(rect, this.D1);
            canvas.drawRect(this.D1, this.B1);
        }
    }

    private void K0(Canvas canvas, Rect rect) {
        if (this.Z0 != null) {
            Paint.Align z02 = z0(rect, this.E1);
            x0(rect, this.D1);
            if (this.G1.d() != null) {
                this.G1.e().drawableState = getState();
                this.G1.j(this.f4586z1);
            }
            this.G1.e().setTextAlign(z02);
            int i8 = 0;
            boolean z7 = Math.round(this.G1.f(n1().toString())) > Math.round(this.D1.width());
            if (z7) {
                i8 = canvas.save();
                canvas.clipRect(this.D1);
            }
            CharSequence charSequence = this.Z0;
            if (z7 && this.Y1 != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.G1.e(), this.D1.width(), this.Y1);
            }
            int length = charSequence.length();
            PointF pointF = this.E1;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.G1.e());
            if (z7) {
                canvas.restoreToCount(i8);
            }
        }
    }

    private boolean S2() {
        return this.f4573m1 && this.f4574n1 != null && this.N1;
    }

    private boolean T2() {
        return this.f4559a1 && this.f4561b1 != null;
    }

    private boolean U2() {
        return this.f4566f1 && this.f4567g1 != null;
    }

    private void V2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void W2() {
        this.W1 = this.V1 ? b.d(this.Y0) : null;
    }

    @TargetApi(21)
    private void X2() {
        this.f4568h1 = new RippleDrawable(b.d(l1()), this.f4567g1, f4558d2);
    }

    private float f1() {
        Drawable drawable = this.N1 ? this.f4574n1 : this.f4561b1;
        float f8 = this.f4564d1;
        if (f8 <= 0.0f && drawable != null) {
            f8 = (float) Math.ceil(p.b(this.f4586z1, 24));
            if (drawable.getIntrinsicHeight() <= f8) {
                return drawable.getIntrinsicHeight();
            }
        }
        return f8;
    }

    private float g1() {
        Drawable drawable = this.N1 ? this.f4574n1 : this.f4561b1;
        float f8 = this.f4564d1;
        return (f8 > 0.0f || drawable == null) ? f8 : drawable.getIntrinsicWidth();
    }

    private void h2(ColorStateList colorStateList) {
        if (this.S0 != colorStateList) {
            this.S0 = colorStateList;
            onStateChange(getState());
        }
    }

    private void q0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            y.a.m(drawable, y.a.f(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.f4567g1) {
                if (drawable.isStateful()) {
                    drawable.setState(c1());
                }
                y.a.o(drawable, this.f4569i1);
                return;
            }
            Drawable drawable2 = this.f4561b1;
            if (drawable == drawable2 && this.f4565e1) {
                y.a.o(drawable2, this.f4563c1);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    private void r0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2() || S2()) {
            float f8 = this.f4578r1 + this.f4579s1;
            float g12 = g1();
            if (y.a.f(this) == 0) {
                float f9 = rect.left + f8;
                rectF.left = f9;
                rectF.right = f9 + g12;
            } else {
                float f10 = rect.right - f8;
                rectF.right = f10;
                rectF.left = f10 - g12;
            }
            float f12 = f1();
            float exactCenterY = rect.exactCenterY() - (f12 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + f12;
        }
    }

    private ColorFilter r1() {
        ColorFilter colorFilter = this.Q1;
        return colorFilter != null ? colorFilter : this.R1;
    }

    private void t0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (U2()) {
            float f8 = this.f4585y1 + this.f4584x1 + this.f4570j1 + this.f4583w1 + this.f4582v1;
            if (y.a.f(this) == 0) {
                rectF.right = rect.right - f8;
            } else {
                rectF.left = rect.left + f8;
            }
        }
    }

    private static boolean t1(int[] iArr, int i8) {
        if (iArr == null) {
            return false;
        }
        for (int i9 : iArr) {
            if (i9 == i8) {
                return true;
            }
        }
        return false;
    }

    private void u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (U2()) {
            float f8 = this.f4585y1 + this.f4584x1;
            if (y.a.f(this) == 0) {
                float f9 = rect.right - f8;
                rectF.right = f9;
                rectF.left = f9 - this.f4570j1;
            } else {
                float f10 = rect.left + f8;
                rectF.left = f10;
                rectF.right = f10 + this.f4570j1;
            }
            float exactCenterY = rect.exactCenterY();
            float f11 = this.f4570j1;
            float f12 = exactCenterY - (f11 / 2.0f);
            rectF.top = f12;
            rectF.bottom = f12 + f11;
        }
    }

    private void v0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (U2()) {
            float f8 = this.f4585y1 + this.f4584x1 + this.f4570j1 + this.f4583w1 + this.f4582v1;
            if (y.a.f(this) == 0) {
                float f9 = rect.right;
                rectF.right = f9;
                rectF.left = f9 - f8;
            } else {
                int i8 = rect.left;
                rectF.left = i8;
                rectF.right = i8 + f8;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void x0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.Z0 != null) {
            float s02 = this.f4578r1 + s0() + this.f4581u1;
            float w02 = this.f4585y1 + w0() + this.f4582v1;
            if (y.a.f(this) == 0) {
                rectF.left = rect.left + s02;
                rectF.right = rect.right - w02;
            } else {
                rectF.left = rect.left + w02;
                rectF.right = rect.right - s02;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean x1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float y0() {
        this.G1.e().getFontMetrics(this.C1);
        Paint.FontMetrics fontMetrics = this.C1;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean y1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean z1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    public void A2(int i8) {
        z2(this.f4586z1.getResources().getDimension(i8));
    }

    protected void B1() {
        AbstractC0066a aVar = this.X1.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void B2(float f8) {
        if (this.f4579s1 != f8) {
            float s02 = s0();
            this.f4579s1 = f8;
            float s03 = s0();
            invalidateSelf();
            if (s02 != s03) {
                B1();
            }
        }
    }

    public void C2(int i8) {
        B2(this.f4586z1.getResources().getDimension(i8));
    }

    public void D1(boolean z7) {
        if (this.f4572l1 != z7) {
            this.f4572l1 = z7;
            float s02 = s0();
            if (!z7 && this.N1) {
                this.N1 = false;
            }
            float s03 = s0();
            invalidateSelf();
            if (s02 != s03) {
                B1();
            }
        }
    }

    public void D2(int i8) {
        this.f4560a2 = i8;
    }

    public void E1(int i8) {
        D1(this.f4586z1.getResources().getBoolean(i8));
    }

    public void E2(ColorStateList colorStateList) {
        if (this.Y0 != colorStateList) {
            this.Y0 = colorStateList;
            W2();
            onStateChange(getState());
        }
    }

    public void F1(Drawable drawable) {
        if (this.f4574n1 != drawable) {
            float s02 = s0();
            this.f4574n1 = drawable;
            float s03 = s0();
            V2(this.f4574n1);
            q0(this.f4574n1);
            invalidateSelf();
            if (s02 != s03) {
                B1();
            }
        }
    }

    public void F2(int i8) {
        E2(f.a.a(this.f4586z1, i8));
    }

    public void G1(int i8) {
        F1(f.a.b(this.f4586z1, i8));
    }

    /* INFO: Access modifiers changed from: package-private */
    public void G2(boolean z7) {
        this.Z1 = z7;
    }

    public void H1(ColorStateList colorStateList) {
        if (this.f4575o1 != colorStateList) {
            this.f4575o1 = colorStateList;
            if (A0()) {
                y.a.o(this.f4574n1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void H2(f1.h hVar) {
        this.f4576p1 = hVar;
    }

    public void I1(int i8) {
        H1(f.a.a(this.f4586z1, i8));
    }

    public void I2(int i8) {
        H2(f1.h.c(this.f4586z1, i8));
    }

    public void J1(int i8) {
        K1(this.f4586z1.getResources().getBoolean(i8));
    }

    public void J2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.Z0, charSequence)) {
            this.Z0 = charSequence;
            this.G1.i(true);
            invalidateSelf();
            B1();
        }
    }

    public void K1(boolean z7) {
        if (this.f4573m1 != z7) {
            boolean S2 = S2();
            this.f4573m1 = z7;
            boolean S22 = S2();
            if (S2 != S22) {
                if (S22) {
                    q0(this.f4574n1);
                } else {
                    V2(this.f4574n1);
                }
                invalidateSelf();
                B1();
            }
        }
    }

    public void K2(d dVar) {
        this.G1.h(dVar, this.f4586z1);
    }

    public Drawable L0() {
        return this.f4574n1;
    }

    public void L1(ColorStateList colorStateList) {
        if (this.T0 != colorStateList) {
            this.T0 = colorStateList;
            onStateChange(getState());
        }
    }

    public void L2(int i8) {
        K2(new d(this.f4586z1, i8));
    }

    public ColorStateList M0() {
        return this.f4575o1;
    }

    public void M1(int i8) {
        L1(f.a.a(this.f4586z1, i8));
    }

    public void M2(float f8) {
        if (this.f4582v1 != f8) {
            this.f4582v1 = f8;
            invalidateSelf();
            B1();
        }
    }

    public ColorStateList N0() {
        return this.T0;
    }

    @Deprecated
    public void N1(float f8) {
        if (this.V0 != f8) {
            this.V0 = f8;
            setShapeAppearanceModel(E().w(f8));
        }
    }

    public void N2(int i8) {
        M2(this.f4586z1.getResources().getDimension(i8));
    }

    public float O0() {
        return this.f4562b2 ? J() : this.V0;
    }

    @Deprecated
    public void O1(int i8) {
        N1(this.f4586z1.getResources().getDimension(i8));
    }

    public void O2(float f8) {
        if (this.f4581u1 != f8) {
            this.f4581u1 = f8;
            invalidateSelf();
            B1();
        }
    }

    public float P0() {
        return this.f4585y1;
    }

    public void P1(float f8) {
        if (this.f4585y1 != f8) {
            this.f4585y1 = f8;
            invalidateSelf();
            B1();
        }
    }

    public void P2(int i8) {
        O2(this.f4586z1.getResources().getDimension(i8));
    }

    public Drawable Q0() {
        Drawable drawable = this.f4561b1;
        if (drawable != null) {
            return y.a.q(drawable);
        }
        return null;
    }

    public void Q1(int i8) {
        P1(this.f4586z1.getResources().getDimension(i8));
    }

    public void Q2(boolean z7) {
        if (this.V1 != z7) {
            this.V1 = z7;
            W2();
            onStateChange(getState());
        }
    }

    public float R0() {
        return this.f4564d1;
    }

    public void R1(Drawable drawable) {
        Drawable Q0 = Q0();
        if (Q0 != drawable) {
            float s02 = s0();
            this.f4561b1 = drawable != null ? y.a.r(drawable).mutate() : null;
            float s03 = s0();
            V2(Q0);
            if (T2()) {
                q0(this.f4561b1);
            }
            invalidateSelf();
            if (s02 != s03) {
                B1();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean R2() {
        return this.Z1;
    }

    public ColorStateList S0() {
        return this.f4563c1;
    }

    public void S1(int i8) {
        R1(f.a.b(this.f4586z1, i8));
    }

    public float T0() {
        return this.U0;
    }

    public void T1(float f8) {
        if (this.f4564d1 != f8) {
            float s02 = s0();
            this.f4564d1 = f8;
            float s03 = s0();
            invalidateSelf();
            if (s02 != s03) {
                B1();
            }
        }
    }

    public float U0() {
        return this.f4578r1;
    }

    public void U1(int i8) {
        T1(this.f4586z1.getResources().getDimension(i8));
    }

    public ColorStateList V0() {
        return this.W0;
    }

    public void V1(ColorStateList colorStateList) {
        this.f4565e1 = true;
        if (this.f4563c1 != colorStateList) {
            this.f4563c1 = colorStateList;
            if (T2()) {
                y.a.o(this.f4561b1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float W0() {
        return this.X0;
    }

    public void W1(int i8) {
        V1(f.a.a(this.f4586z1, i8));
    }

    public Drawable X0() {
        Drawable drawable = this.f4567g1;
        if (drawable != null) {
            return y.a.q(drawable);
        }
        return null;
    }

    public void X1(int i8) {
        Y1(this.f4586z1.getResources().getBoolean(i8));
    }

    public CharSequence Y0() {
        return this.f4571k1;
    }

    public void Y1(boolean z7) {
        if (this.f4559a1 != z7) {
            boolean T2 = T2();
            this.f4559a1 = z7;
            boolean T22 = T2();
            if (T2 != T22) {
                if (T22) {
                    q0(this.f4561b1);
                } else {
                    V2(this.f4561b1);
                }
                invalidateSelf();
                B1();
            }
        }
    }

    public float Z0() {
        return this.f4584x1;
    }

    public void Z1(float f8) {
        if (this.U0 != f8) {
            this.U0 = f8;
            invalidateSelf();
            B1();
        }
    }

    @Override // com.google.android.material.internal.h.b
    public void a() {
        B1();
        invalidateSelf();
    }

    public float a1() {
        return this.f4570j1;
    }

    public void a2(int i8) {
        Z1(this.f4586z1.getResources().getDimension(i8));
    }

    public float b1() {
        return this.f4583w1;
    }

    public void b2(float f8) {
        if (this.f4578r1 != f8) {
            this.f4578r1 = f8;
            invalidateSelf();
            B1();
        }
    }

    public int[] c1() {
        return this.U1;
    }

    public void c2(int i8) {
        b2(this.f4586z1.getResources().getDimension(i8));
    }

    public ColorStateList d1() {
        return this.f4569i1;
    }

    public void d2(ColorStateList colorStateList) {
        if (this.W0 != colorStateList) {
            this.W0 = colorStateList;
            if (this.f4562b2) {
                l0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i8 = 0;
            int i9 = this.P1;
            if (i9 < 255) {
                i8 = h1.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i9);
            }
            G0(canvas, bounds);
            D0(canvas, bounds);
            if (this.f4562b2) {
                super.draw(canvas);
            }
            F0(canvas, bounds);
            I0(canvas, bounds);
            E0(canvas, bounds);
            C0(canvas, bounds);
            if (this.Z1) {
                K0(canvas, bounds);
            }
            H0(canvas, bounds);
            J0(canvas, bounds);
            if (this.P1 < 255) {
                canvas.restoreToCount(i8);
            }
        }
    }

    public void e1(RectF rectF) {
        v0(getBounds(), rectF);
    }

    public void e2(int i8) {
        d2(f.a.a(this.f4586z1, i8));
    }

    public void f2(float f8) {
        if (this.X0 != f8) {
            this.X0 = f8;
            this.A1.setStrokeWidth(f8);
            if (this.f4562b2) {
                super.m0(f8);
            }
            invalidateSelf();
        }
    }

    public void g2(int i8) {
        f2(this.f4586z1.getResources().getDimension(i8));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.P1;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.Q1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.U0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f4578r1 + s0() + this.f4581u1 + this.G1.f(n1().toString()) + this.f4582v1 + w0() + this.f4585y1), this.f4560a2);
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f4562b2) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.V0);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.V0);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public TextUtils.TruncateAt h1() {
        return this.Y1;
    }

    public f1.h i1() {
        return this.f4577q1;
    }

    public void i2(Drawable drawable) {
        Drawable X0 = X0();
        if (X0 != drawable) {
            float w02 = w0();
            this.f4567g1 = drawable != null ? y.a.r(drawable).mutate() : null;
            if (b.f10454a) {
                X2();
            }
            float w03 = w0();
            V2(X0);
            if (U2()) {
                q0(this.f4567g1);
            }
            invalidateSelf();
            if (w02 != w03) {
                B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return x1(this.S0) || x1(this.T0) || x1(this.W0) || (this.V1 && x1(this.W1)) || z1(this.G1.d()) || A0() || y1(this.f4561b1) || y1(this.f4574n1) || x1(this.S1);
    }

    public float j1() {
        return this.f4580t1;
    }

    public void j2(CharSequence charSequence) {
        if (this.f4571k1 != charSequence) {
            this.f4571k1 = d0.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float k1() {
        return this.f4579s1;
    }

    public void k2(float f8) {
        if (this.f4584x1 != f8) {
            this.f4584x1 = f8;
            invalidateSelf();
            if (U2()) {
                B1();
            }
        }
    }

    public ColorStateList l1() {
        return this.Y0;
    }

    public void l2(int i8) {
        k2(this.f4586z1.getResources().getDimension(i8));
    }

    public f1.h m1() {
        return this.f4576p1;
    }

    public void m2(int i8) {
        i2(f.a.b(this.f4586z1, i8));
    }

    public CharSequence n1() {
        return this.Z0;
    }

    public void n2(float f8) {
        if (this.f4570j1 != f8) {
            this.f4570j1 = f8;
            invalidateSelf();
            if (U2()) {
                B1();
            }
        }
    }

    public d o1() {
        return this.G1.d();
    }

    public void o2(int i8) {
        n2(this.f4586z1.getResources().getDimension(i8));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i8);
        if (T2()) {
            onLayoutDirectionChanged |= y.a.m(this.f4561b1, i8);
        }
        if (S2()) {
            onLayoutDirectionChanged |= y.a.m(this.f4574n1, i8);
        }
        if (U2()) {
            onLayoutDirectionChanged |= y.a.m(this.f4567g1, i8);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        boolean onLevelChange = super.onLevelChange(i8);
        if (T2()) {
            onLevelChange |= this.f4561b1.setLevel(i8);
        }
        if (S2()) {
            onLevelChange |= this.f4574n1.setLevel(i8);
        }
        if (U2()) {
            onLevelChange |= this.f4567g1.setLevel(i8);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // w1.h, android.graphics.drawable.Drawable, com.google.android.material.internal.h.b
    public boolean onStateChange(int[] iArr) {
        if (this.f4562b2) {
            super.onStateChange(iArr);
        }
        return C1(iArr, c1());
    }

    public float p1() {
        return this.f4582v1;
    }

    public void p2(float f8) {
        if (this.f4583w1 != f8) {
            this.f4583w1 = f8;
            invalidateSelf();
            if (U2()) {
                B1();
            }
        }
    }

    public float q1() {
        return this.f4581u1;
    }

    public void q2(int i8) {
        p2(this.f4586z1.getResources().getDimension(i8));
    }

    public boolean r2(int[] iArr) {
        if (Arrays.equals(this.U1, iArr)) {
            return false;
        }
        this.U1 = iArr;
        if (U2()) {
            return C1(getState(), iArr);
        }
        return false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float s0() {
        if (T2() || S2()) {
            return this.f4579s1 + g1() + this.f4580t1;
        }
        return 0.0f;
    }

    public boolean s1() {
        return this.V1;
    }

    public void s2(ColorStateList colorStateList) {
        if (this.f4569i1 != colorStateList) {
            this.f4569i1 = colorStateList;
            if (U2()) {
                y.a.o(this.f4567g1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j8);
        }
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (this.P1 != i8) {
            this.P1 = i8;
            invalidateSelf();
        }
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.Q1 != colorFilter) {
            this.Q1 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // w1.h, android.graphics.drawable.Drawable, y.b
    public void setTintList(ColorStateList colorStateList) {
        if (this.S1 != colorStateList) {
            this.S1 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // w1.h, android.graphics.drawable.Drawable, y.b
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.T1 != mode) {
            this.T1 = mode;
            this.R1 = n1.a.b(this, this.S1, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        boolean visible = super.setVisible(z7, z8);
        if (T2()) {
            visible |= this.f4561b1.setVisible(z7, z8);
        }
        if (S2()) {
            visible |= this.f4574n1.setVisible(z7, z8);
        }
        if (U2()) {
            visible |= this.f4567g1.setVisible(z7, z8);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t2(int i8) {
        s2(f.a.a(this.f4586z1, i8));
    }

    public boolean u1() {
        return this.f4572l1;
    }

    public void u2(boolean z7) {
        if (this.f4566f1 != z7) {
            boolean U2 = U2();
            this.f4566f1 = z7;
            boolean U22 = U2();
            if (U2 != U22) {
                if (U22) {
                    q0(this.f4567g1);
                } else {
                    V2(this.f4567g1);
                }
                invalidateSelf();
                B1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public boolean v1() {
        return y1(this.f4567g1);
    }

    public void v2(AbstractC0066a aVar) {
        this.X1 = new WeakReference<>(aVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public float w0() {
        if (U2()) {
            return this.f4583w1 + this.f4570j1 + this.f4584x1;
        }
        return 0.0f;
    }

    public boolean w1() {
        return this.f4566f1;
    }

    public void w2(TextUtils.TruncateAt truncateAt) {
        this.Y1 = truncateAt;
    }

    public void x2(f1.h hVar) {
        this.f4577q1 = hVar;
    }

    public void y2(int i8) {
        x2(f1.h.c(this.f4586z1, i8));
    }

    Paint.Align z0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.Z0 != null) {
            float s02 = this.f4578r1 + s0() + this.f4581u1;
            if (y.a.f(this) == 0) {
                pointF.x = rect.left + s02;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - s02;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - y0();
        }
        return align;
    }

    public void z2(float f8) {
        if (this.f4580t1 != f8) {
            float s02 = s0();
            this.f4580t1 = f8;
            float s03 = s0();
            invalidateSelf();
            if (s02 != s03) {
                B1();
            }
        }
    }
}
