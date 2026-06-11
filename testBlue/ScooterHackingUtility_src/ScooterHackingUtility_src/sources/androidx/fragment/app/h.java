package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.a0;
import androidx.core.view.j0;
import java.util.ArrayList;
import n0.c;

/* loaded from: classes.dex */
public final class h extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<View> f2448a;

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<View> f2449c;

    /* renamed from: d  reason: collision with root package name */
    private View.OnApplyWindowInsetsListener f2450d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2451e = true;

    /* INFO: Access modifiers changed from: package-private */
    public h(Context context, AttributeSet attributeSet, n nVar) {
        super(context, attributeSet);
        String str;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.f8604h);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(c.f8605i) : classAttribute;
        String string = obtainStyledAttributes.getString(c.f8606j);
        obtainStyledAttributes.recycle();
        int id = getId();
        Fragment h02 = nVar.h0(id);
        if (classAttribute != null && h02 == null) {
            if (id <= 0) {
                if (string != null) {
                    str = " with tag " + string;
                } else {
                    str = "";
                }
                throw new IllegalStateException("FragmentContainerView must have an android:id to add Fragment " + classAttribute + str);
            }
            Fragment a8 = nVar.r0().a(context.getClassLoader(), classAttribute);
            a8.C0(context, attributeSet, null);
            nVar.m().q(true).c(this, a8, string).i();
        }
        nVar.T0(this);
    }

    private void a(View view) {
        ArrayList<View> arrayList = this.f2449c;
        if (arrayList != null && arrayList.contains(view)) {
            if (this.f2448a == null) {
                this.f2448a = new ArrayList<>();
            }
            this.f2448a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (n.A0(view) != null) {
            super.addView(view, i8, layoutParams);
            return;
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i8, ViewGroup.LayoutParams layoutParams, boolean z7) {
        if (n.A0(view) != null) {
            return super.addViewInLayout(view, i8, layoutParams, z7);
        }
        throw new IllegalStateException("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        j0 v7 = j0.v(windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f2450d;
        j0 v8 = onApplyWindowInsetsListener != null ? j0.v(onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets)) : a0.e0(this, v7);
        if (!v8.o()) {
            int childCount = getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                a0.j(getChildAt(i8), v8);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.f2451e && this.f2448a != null) {
            for (int i8 = 0; i8 < this.f2448a.size(); i8++) {
                super.drawChild(canvas, this.f2448a.get(i8), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j8) {
        ArrayList<View> arrayList;
        if (!this.f2451e || (arrayList = this.f2448a) == null || arrayList.size() <= 0 || !this.f2448a.contains(view)) {
            return super.drawChild(canvas, view, j8);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        ArrayList<View> arrayList = this.f2449c;
        if (arrayList != null) {
            arrayList.remove(view);
            ArrayList<View> arrayList2 = this.f2448a;
            if (arrayList2 != null && arrayList2.remove(view)) {
                this.f2451e = true;
            }
        }
        super.endViewTransition(view);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            a(getChildAt(childCount));
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z7) {
        if (z7) {
            a(view);
        }
        super.removeDetachedView(view, z7);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i8) {
        a(getChildAt(i8));
        super.removeViewAt(i8);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i8, int i9) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            a(getChildAt(i10));
        }
        super.removeViews(i8, i9);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i8, int i9) {
        for (int i10 = i8; i10 < i8 + i9; i10++) {
            a(getChildAt(i10));
        }
        super.removeViewsInLayout(i8, i9);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setDrawDisappearingViewsLast(boolean z7) {
        this.f2451e = z7;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            super.setLayoutTransition(layoutTransition);
            return;
        }
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.f2450d = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        if (view.getParent() == this) {
            if (this.f2449c == null) {
                this.f2449c = new ArrayList<>();
            }
            this.f2449c.add(view);
        }
        super.startViewTransition(view);
    }
}
