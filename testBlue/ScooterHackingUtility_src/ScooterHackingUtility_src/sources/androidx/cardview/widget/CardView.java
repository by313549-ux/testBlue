package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import m.b;
import m.d;
import m.e;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: l  reason: collision with root package name */
    private static final int[] f1210l = {16842801};

    /* renamed from: m  reason: collision with root package name */
    private static final e f1211m;

    /* renamed from: a  reason: collision with root package name */
    private boolean f1212a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f1213c;

    /* renamed from: d  reason: collision with root package name */
    int f1214d;

    /* renamed from: e  reason: collision with root package name */
    int f1215e;

    /* renamed from: g  reason: collision with root package name */
    final Rect f1216g;

    /* renamed from: h  reason: collision with root package name */
    final Rect f1217h;

    /* renamed from: j  reason: collision with root package name */
    private final d f1218j;

    /* loaded from: classes.dex */
    class a implements d {

        /* renamed from: a  reason: collision with root package name */
        private Drawable f1219a;

        a() {
        }

        @Override // androidx.cardview.widget.d
        public void a(int i8, int i9, int i10, int i11) {
            CardView.this.f1217h.set(i8, i9, i10, i11);
            CardView cardView = CardView.this;
            Rect rect = cardView.f1216g;
            CardView.super.setPadding(i8 + rect.left, i9 + rect.top, i10 + rect.right, i11 + rect.bottom);
        }

        @Override // androidx.cardview.widget.d
        public View b() {
            return CardView.this;
        }

        @Override // androidx.cardview.widget.d
        public boolean c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // androidx.cardview.widget.d
        public Drawable d() {
            return this.f1219a;
        }

        @Override // androidx.cardview.widget.d
        public void e(int i8, int i9) {
            CardView cardView = CardView.this;
            if (i8 > cardView.f1214d) {
                CardView.super.setMinimumWidth(i8);
            }
            CardView cardView2 = CardView.this;
            if (i9 > cardView2.f1215e) {
                CardView.super.setMinimumHeight(i9);
            }
        }

        @Override // androidx.cardview.widget.d
        public void f(Drawable drawable) {
            this.f1219a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // androidx.cardview.widget.d
        public boolean g() {
            return CardView.this.getPreventCornerOverlap();
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        f1211m = i8 >= 21 ? new b() : i8 >= 17 ? new a() : new c();
        f1211m.o();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, m.a.a_res_0x7f04008c);
    }

    public CardView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        Resources resources;
        int i9;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f1216g = rect;
        this.f1217h = new Rect();
        a aVar = new a();
        this.f1218j = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f8155a, i8, d.f8154a);
        int i10 = e.f8158d;
        if (obtainStyledAttributes.hasValue(i10)) {
            valueOf = obtainStyledAttributes.getColorStateList(i10);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f1210l);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i9 = b.b_res_0x7f060030;
            } else {
                resources = getResources();
                i9 = b.a_res_0x7f06002f;
            }
            valueOf = ColorStateList.valueOf(resources.getColor(i9));
        }
        float dimension = obtainStyledAttributes.getDimension(e.f8159e, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(e.f8160f, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(e.f8161g, 0.0f);
        this.f1212a = obtainStyledAttributes.getBoolean(e.f8163i, false);
        this.f1213c = obtainStyledAttributes.getBoolean(e.f8162h, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(e.f8164j, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(e.f8166l, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(e.f8168n, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(e.f8167m, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(e.f8165k, dimensionPixelSize);
        float f8 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1214d = obtainStyledAttributes.getDimensionPixelSize(e.f8156b, 0);
        this.f1215e = obtainStyledAttributes.getDimensionPixelSize(e.f8157c, 0);
        obtainStyledAttributes.recycle();
        f1211m.h(aVar, context, valueOf, dimension, dimension2, f8);
    }

    public void f(int i8, int i9, int i10, int i11) {
        this.f1216g.set(i8, i9, i10, i11);
        f1211m.n(this.f1218j);
    }

    public ColorStateList getCardBackgroundColor() {
        return f1211m.f(this.f1218j);
    }

    public float getCardElevation() {
        return f1211m.l(this.f1218j);
    }

    public int getContentPaddingBottom() {
        return this.f1216g.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f1216g.left;
    }

    public int getContentPaddingRight() {
        return this.f1216g.right;
    }

    public int getContentPaddingTop() {
        return this.f1216g.top;
    }

    public float getMaxCardElevation() {
        return f1211m.a(this.f1218j);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1213c;
    }

    public float getRadius() {
        return f1211m.b(this.f1218j);
    }

    public boolean getUseCompatPadding() {
        return this.f1212a;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i8, int i9) {
        e eVar = f1211m;
        if (!(eVar instanceof b)) {
            int mode = View.MeasureSpec.getMode(i8);
            if (mode == Integer.MIN_VALUE || mode == 1073741824) {
                i8 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(eVar.d(this.f1218j)), View.MeasureSpec.getSize(i8)), mode);
            }
            int mode2 = View.MeasureSpec.getMode(i9);
            if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
                i9 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(eVar.c(this.f1218j)), View.MeasureSpec.getSize(i9)), mode2);
            }
        }
        super.onMeasure(i8, i9);
    }

    public void setCardBackgroundColor(int i8) {
        f1211m.k(this.f1218j, ColorStateList.valueOf(i8));
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f1211m.k(this.f1218j, colorStateList);
    }

    public void setCardElevation(float f8) {
        f1211m.g(this.f1218j, f8);
    }

    public void setMaxCardElevation(float f8) {
        f1211m.m(this.f1218j, f8);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i8) {
        this.f1215e = i8;
        super.setMinimumHeight(i8);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i8) {
        this.f1214d = i8;
        super.setMinimumWidth(i8);
    }

    @Override // android.view.View
    public void setPadding(int i8, int i9, int i10, int i11) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i8, int i9, int i10, int i11) {
    }

    public void setPreventCornerOverlap(boolean z7) {
        if (z7 != this.f1213c) {
            this.f1213c = z7;
            f1211m.j(this.f1218j);
        }
    }

    public void setRadius(float f8) {
        f1211m.i(this.f1218j, f8);
    }

    public void setUseCompatPadding(boolean z7) {
        if (this.f1212a != z7) {
            this.f1212a = z7;
            f1211m.e(this.f1218j);
        }
    }
}
