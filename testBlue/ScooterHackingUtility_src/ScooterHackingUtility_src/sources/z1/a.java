package z1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.h;
import e1.b;
import e1.d;
import e1.k;
import e1.l;
import t1.c;
import w1.f;
import w1.g;
import w1.h;
import w1.j;

/* loaded from: classes.dex */
public class a extends h implements h.b {

    /* renamed from: j1  reason: collision with root package name */
    private static final int f11428j1 = k.A;

    /* renamed from: k1  reason: collision with root package name */
    private static final int f11429k1 = b.R;
    private CharSequence S0;
    private final Context T0;
    private final com.google.android.material.internal.h V0;
    private int Y0;
    private int Z0;

    /* renamed from: a1  reason: collision with root package name */
    private int f11430a1;

    /* renamed from: b1  reason: collision with root package name */
    private int f11431b1;

    /* renamed from: c1  reason: collision with root package name */
    private int f11432c1;

    /* renamed from: d1  reason: collision with root package name */
    private int f11433d1;
    private final Paint.FontMetrics U0 = new Paint.FontMetrics();
    private final View.OnLayoutChangeListener W0 = new View$OnLayoutChangeListenerC0164a();
    private final Rect X0 = new Rect();

    /* renamed from: e1  reason: collision with root package name */
    private float f11434e1 = 1.0f;

    /* renamed from: f1  reason: collision with root package name */
    private float f11435f1 = 1.0f;

    /* renamed from: g1  reason: collision with root package name */
    private final float f11436g1 = 0.5f;

    /* renamed from: h1  reason: collision with root package name */
    private float f11437h1 = 0.5f;

    /* renamed from: i1  reason: collision with root package name */
    private float f11438i1 = 1.0f;

    /* renamed from: z1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnLayoutChangeListenerC0164a implements View.OnLayoutChangeListener {
        View$OnLayoutChangeListenerC0164a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            a.this.E0(view);
        }
    }

    private a(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        com.google.android.material.internal.h hVar = new com.google.android.material.internal.h(this);
        this.V0 = hVar;
        this.T0 = context;
        hVar.e().density = context.getResources().getDisplayMetrics().density;
        hVar.e().setTextAlign(Paint.Align.CENTER);
    }

    /* INFO: Access modifiers changed from: private */
    public void E0(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.f11433d1 = iArr[0];
        view.getWindowVisibleDisplayFrame(this.X0);
    }

    private float r0() {
        int i8;
        if (((this.X0.right - getBounds().right) - this.f11433d1) - this.f11431b1 < 0) {
            i8 = ((this.X0.right - getBounds().right) - this.f11433d1) - this.f11431b1;
        } else if (((this.X0.left - getBounds().left) - this.f11433d1) + this.f11431b1 <= 0) {
            return 0.0f;
        } else {
            i8 = ((this.X0.left - getBounds().left) - this.f11433d1) + this.f11431b1;
        }
        return i8;
    }

    private float s0() {
        this.V0.e().getFontMetrics(this.U0);
        Paint.FontMetrics fontMetrics = this.U0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float t0(Rect rect) {
        return rect.centerY() - s0();
    }

    public static a u0(Context context, AttributeSet attributeSet, int i8, int i9) {
        a aVar = new a(context, attributeSet, i8, i9);
        aVar.z0(attributeSet, i8, i9);
        return aVar;
    }

    private f v0() {
        float width = ((float) (getBounds().width() - (this.f11432c1 * Math.sqrt(2.0d)))) / 2.0f;
        return new j(new g(this.f11432c1), Math.min(Math.max(-r0(), -width), width));
    }

    private void x0(Canvas canvas) {
        if (this.S0 != null) {
            Rect bounds = getBounds();
            int t02 = (int) t0(bounds);
            if (this.V0.d() != null) {
                this.V0.e().drawableState = getState();
                this.V0.j(this.T0);
                this.V0.e().setAlpha((int) (this.f11438i1 * 255.0f));
            }
            CharSequence charSequence = this.S0;
            canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), t02, this.V0.e());
        }
    }

    private float y0() {
        CharSequence charSequence = this.S0;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.V0.f(charSequence.toString());
    }

    private void z0(AttributeSet attributeSet, int i8, int i9) {
        TypedArray h8 = com.google.android.material.internal.j.h(this.T0, attributeSet, l.R7, i8, i9, new int[0]);
        this.f11432c1 = this.T0.getResources().getDimensionPixelSize(d.f6016l0);
        setShapeAppearanceModel(E().v().s(v0()).m());
        C0(h8.getText(l.Y7));
        t1.d f8 = c.f(this.T0, h8, l.S7);
        if (f8 != null) {
            int i10 = l.T7;
            if (h8.hasValue(i10)) {
                f8.k(c.a(this.T0, h8, i10));
            }
        }
        D0(f8);
        b0(ColorStateList.valueOf(h8.getColor(l.Z7, l1.a.e(x.a.f(l1.a.b(this.T0, 16842801, a.class.getCanonicalName()), 229), x.a.f(l1.a.b(this.T0, b.k_res_0x7f0400e3, a.class.getCanonicalName()), 153)))));
        l0(ColorStateList.valueOf(l1.a.b(this.T0, b.o_res_0x7f0400fb, a.class.getCanonicalName())));
        this.Y0 = h8.getDimensionPixelSize(l.U7, 0);
        this.Z0 = h8.getDimensionPixelSize(l.W7, 0);
        this.f11430a1 = h8.getDimensionPixelSize(l.X7, 0);
        this.f11431b1 = h8.getDimensionPixelSize(l.V7, 0);
        h8.recycle();
    }

    public void A0(View view) {
        if (view != null) {
            E0(view);
            view.addOnLayoutChangeListener(this.W0);
        }
    }

    public void B0(float f8) {
        this.f11437h1 = 1.2f;
        this.f11434e1 = f8;
        this.f11435f1 = f8;
        this.f11438i1 = f1.a.b(0.0f, 1.0f, 0.19f, 1.0f, f8);
        invalidateSelf();
    }

    public void C0(CharSequence charSequence) {
        if (!TextUtils.equals(this.S0, charSequence)) {
            this.S0 = charSequence;
            this.V0.i(true);
            invalidateSelf();
        }
    }

    public void D0(t1.d dVar) {
        this.V0.h(dVar, this.T0);
    }

    @Override // com.google.android.material.internal.h.b
    public void a() {
        invalidateSelf();
    }

    @Override // w1.h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.scale(this.f11434e1, this.f11435f1, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.f11437h1));
        canvas.translate(r0(), (float) (-((this.f11432c1 * Math.sqrt(2.0d)) - this.f11432c1)));
        super.draw(canvas);
        x0(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.V0.e().getTextSize(), this.f11430a1);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.Y0 * 2) + y0(), this.Z0);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // w1.h, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(E().v().s(v0()).m());
    }

    @Override // w1.h, android.graphics.drawable.Drawable, com.google.android.material.internal.h.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void w0(View view) {
        if (view != null) {
            view.removeOnLayoutChangeListener(this.W0);
        }
    }
}
