package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;
import androidx.core.view.f0;
import androidx.core.view.g0;
import d.j;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    protected final C0017a f844a;

    /* renamed from: c  reason: collision with root package name */
    protected final Context f845c;

    /* renamed from: d  reason: collision with root package name */
    protected ActionMenuView f846d;

    /* renamed from: e  reason: collision with root package name */
    protected c f847e;

    /* renamed from: g  reason: collision with root package name */
    protected int f848g;

    /* renamed from: h  reason: collision with root package name */
    protected f0 f849h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f850j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f851l;

    /* renamed from: androidx.appcompat.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    protected class C0017a implements g0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f852a = false;

        /* renamed from: b  reason: collision with root package name */
        int f853b;

        protected C0017a() {
        }

        @Override // androidx.core.view.g0
        public void a(View view) {
            if (!this.f852a) {
                a aVar = a.this;
                aVar.f849h = null;
                a.super.setVisibility(this.f853b);
            }
        }

        @Override // androidx.core.view.g0
        public void b(View view) {
            a.super.setVisibility(0);
            this.f852a = false;
        }

        @Override // androidx.core.view.g0
        public void c(View view) {
            this.f852a = true;
        }

        public C0017a d(f0 f0Var, int i8) {
            a.this.f849h = f0Var;
            this.f853b = i8;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f844a = new C0017a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(d.a.a_res_0x7f040004, typedValue, true) || typedValue.resourceId == 0) {
            this.f845c = context;
        } else {
            this.f845c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public static int d(int i8, int i9, boolean z7) {
        return z7 ? i8 - i9 : i8 + i9;
    }

    /* INFO: Access modifiers changed from: protected */
    public int c(View view, int i8, int i9, int i10) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i8, Integer.MIN_VALUE), i9);
        return Math.max(0, (i8 - view.getMeasuredWidth()) - i10);
    }

    /* INFO: Access modifiers changed from: protected */
    public int e(View view, int i8, int i9, int i10, boolean z7) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i9 + ((i10 - measuredHeight) / 2);
        if (z7) {
            view.layout(i8 - measuredWidth, i11, i8, measuredHeight + i11);
        } else {
            view.layout(i8, i11, i8 + measuredWidth, measuredHeight + i11);
        }
        return z7 ? -measuredWidth : measuredWidth;
    }

    public f0 f(int i8, long j8) {
        f0 a8;
        f0 f0Var = this.f849h;
        if (f0Var != null) {
            f0Var.b();
        }
        if (i8 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            a8 = a0.e(this).a(1.0f);
        } else {
            a8 = a0.e(this).a(0.0f);
        }
        a8.d(j8);
        a8.f(this.f844a.d(a8, i8));
        return a8;
    }

    public int getAnimatedVisibility() {
        return this.f849h != null ? this.f844a.f853b : getVisibility();
    }

    public int getContentHeight() {
        return this.f848g;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, j.f5463a, d.a.c_res_0x7f040007, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(j.f5508j, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f847e;
        if (cVar != null) {
            cVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f851l = false;
        }
        if (!this.f851l) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f851l = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f851l = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f850j = false;
        }
        if (!this.f850j) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f850j = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f850j = false;
        }
        return true;
    }

    public void setContentHeight(int i8) {
        this.f848g = i8;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        if (i8 != getVisibility()) {
            f0 f0Var = this.f849h;
            if (f0Var != null) {
                f0Var.b();
            }
            super.setVisibility(i8);
        }
    }
}
