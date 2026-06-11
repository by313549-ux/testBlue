package com.mikepenz.materialize.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import androidx.core.view.j0;
import androidx.core.view.t;
import r2.b;
import r2.c;

/* loaded from: classes.dex */
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private Drawable f5425a;

    /* renamed from: c  reason: collision with root package name */
    private Rect f5426c;

    /* renamed from: e  reason: collision with root package name */
    private t2.a f5428e;

    /* renamed from: d  reason: collision with root package name */
    private Rect f5427d = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private boolean f5429g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f5430h = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f5431j = true;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements t {
        a() {
        }

        @Override // androidx.core.view.t
        public j0 a(View view, j0 j0Var) {
            if (ScrimInsetsFrameLayout.this.f5426c == null) {
                ScrimInsetsFrameLayout.this.f5426c = new Rect();
            }
            ScrimInsetsFrameLayout.this.f5426c.set(j0Var.j(), j0Var.l(), j0Var.k(), j0Var.i());
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            scrimInsetsFrameLayout.setWillNotDraw(scrimInsetsFrameLayout.f5425a == null);
            a0.j0(ScrimInsetsFrameLayout.this);
            if (ScrimInsetsFrameLayout.this.f5428e != null) {
                ScrimInsetsFrameLayout.this.f5428e.a(j0Var);
            }
            return j0Var.c();
        }
    }

    public ScrimInsetsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, attributeSet, 0);
    }

    private void e(Context context, AttributeSet attributeSet, int i8) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f9665e0, i8, b.a_res_0x7f130433);
        this.f5425a = obtainStyledAttributes.getDrawable(c.f9667f0);
        obtainStyledAttributes.recycle();
        setWillNotDraw(true);
        a0.F0(this, new a());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f5426c != null && this.f5425a != null) {
            int save = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            if (!this.f5431j) {
                Rect rect = this.f5426c;
                rect.top = 0;
                rect.right = 0;
                rect.bottom = 0;
                rect.left = 0;
            }
            if (this.f5429g) {
                this.f5427d.set(0, 0, width, this.f5426c.top);
                this.f5425a.setBounds(this.f5427d);
                this.f5425a.draw(canvas);
            }
            if (this.f5430h) {
                this.f5427d.set(0, height - this.f5426c.bottom, width, height);
                this.f5425a.setBounds(this.f5427d);
                this.f5425a.draw(canvas);
            }
            Rect rect2 = this.f5427d;
            Rect rect3 = this.f5426c;
            rect2.set(0, rect3.top, rect3.left, height - rect3.bottom);
            this.f5425a.setBounds(this.f5427d);
            this.f5425a.draw(canvas);
            Rect rect4 = this.f5427d;
            Rect rect5 = this.f5426c;
            rect4.set(width - rect5.right, rect5.top, width, height - rect5.bottom);
            this.f5425a.setBounds(this.f5427d);
            this.f5425a.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    public Drawable getInsetForeground() {
        return this.f5425a;
    }

    public t2.a getOnInsetsCallback() {
        return this.f5428e;
    }

    public ViewGroup getView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f5425a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f5425a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setInsetForeground(int i8) {
        this.f5425a = new ColorDrawable(i8);
    }

    public void setInsetForeground(Drawable drawable) {
        this.f5425a = drawable;
    }

    public void setOnInsetsCallback(t2.a aVar) {
        this.f5428e = aVar;
    }

    public void setSystemUIVisible(boolean z7) {
        this.f5431j = z7;
    }

    public void setTintNavigationBar(boolean z7) {
        this.f5430h = z7;
    }

    public void setTintStatusBar(boolean z7) {
        this.f5429g = z7;
    }
}
