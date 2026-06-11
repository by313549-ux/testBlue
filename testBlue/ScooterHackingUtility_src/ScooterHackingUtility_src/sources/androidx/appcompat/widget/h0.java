package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.f0;
import androidx.core.widget.g;
import g.c;
import java.lang.reflect.Field;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class h0 extends ListView {

    /* renamed from: a  reason: collision with root package name */
    private final Rect f986a = new Rect();

    /* renamed from: c  reason: collision with root package name */
    private int f987c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f988d = 0;

    /* renamed from: e  reason: collision with root package name */
    private int f989e = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f990g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f991h;

    /* renamed from: j  reason: collision with root package name */
    private Field f992j;

    /* renamed from: l  reason: collision with root package name */
    private a f993l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f994m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f995n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f996p;

    /* renamed from: q  reason: collision with root package name */
    private f0 f997q;

    /* renamed from: x  reason: collision with root package name */
    private g f998x;

    /* renamed from: y  reason: collision with root package name */
    b f999y;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a extends c {

        /* renamed from: c  reason: collision with root package name */
        private boolean f1000c = true;

        a(Drawable drawable) {
            super(drawable);
        }

        void c(boolean z7) {
            this.f1000c = z7;
        }

        @Override // g.c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f1000c) {
                super.draw(canvas);
            }
        }

        @Override // g.c, android.graphics.drawable.Drawable
        public void setHotspot(float f8, float f9) {
            if (this.f1000c) {
                super.setHotspot(f8, f9);
            }
        }

        @Override // g.c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i8, int i9, int i10, int i11) {
            if (this.f1000c) {
                super.setHotspotBounds(i8, i9, i10, i11);
            }
        }

        @Override // g.c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f1000c) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // g.c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z7, boolean z8) {
            if (this.f1000c) {
                return super.setVisible(z7, z8);
            }
            return false;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        public void a() {
            h0 h0Var = h0.this;
            h0Var.f999y = null;
            h0Var.removeCallbacks(this);
        }

        public void b() {
            h0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            h0 h0Var = h0.this;
            h0Var.f999y = null;
            h0Var.drawableStateChanged();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public h0(Context context, boolean z7) {
        super(context, null, d.a.A_res_0x7f040163);
        this.f995n = z7;
        setCacheColorHint(0);
        try {
            Field declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            this.f992j = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e8) {
            e8.printStackTrace();
        }
    }

    private void a() {
        this.f996p = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f991h - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        f0 f0Var = this.f997q;
        if (f0Var != null) {
            f0Var.b();
            this.f997q = null;
        }
    }

    private void b(View view, int i8) {
        performItemClick(view, i8, getItemIdAtPosition(i8));
    }

    private void c(Canvas canvas) {
        Drawable selector;
        if (!this.f986a.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(this.f986a);
            selector.draw(canvas);
        }
    }

    private void f(int i8, View view) {
        Rect rect = this.f986a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f987c;
        rect.top -= this.f988d;
        rect.right += this.f989e;
        rect.bottom += this.f990g;
        try {
            boolean z7 = this.f992j.getBoolean(this);
            if (view.isEnabled() != z7) {
                this.f992j.set(this, Boolean.valueOf(!z7));
                if (i8 != -1) {
                    refreshDrawableState();
                }
            }
        } catch (IllegalAccessException e8) {
            e8.printStackTrace();
        }
    }

    private void g(int i8, View view) {
        Drawable selector = getSelector();
        boolean z7 = true;
        boolean z8 = (selector == null || i8 == -1) ? false : true;
        if (z8) {
            selector.setVisible(false, false);
        }
        f(i8, view);
        if (z8) {
            Rect rect = this.f986a;
            float exactCenterX = rect.exactCenterX();
            float exactCenterY = rect.exactCenterY();
            if (getVisibility() != 0) {
                z7 = false;
            }
            selector.setVisible(z7, false);
            y.a.k(selector, exactCenterX, exactCenterY);
        }
    }

    private void h(int i8, View view, float f8, float f9) {
        g(i8, view);
        Drawable selector = getSelector();
        if (selector != null && i8 != -1) {
            y.a.k(selector, f8, f9);
        }
    }

    private void i(View view, int i8, float f8, float f9) {
        View childAt;
        this.f996p = true;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 21) {
            drawableHotspotChanged(f8, f9);
        }
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i10 = this.f991h;
        if (!(i10 == -1 || (childAt = getChildAt(i10 - getFirstVisiblePosition())) == null || childAt == view || !childAt.isPressed())) {
            childAt.setPressed(false);
        }
        this.f991h = i8;
        float left = f8 - view.getLeft();
        float top = f9 - view.getTop();
        if (i9 >= 21) {
            view.drawableHotspotChanged(left, top);
        }
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        h(i8, view, f8, f9);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    private boolean j() {
        return this.f996p;
    }

    private void k() {
        Drawable selector = getSelector();
        if (selector != null && j() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    private void setSelectorEnabled(boolean z7) {
        a aVar = this.f993l;
        if (aVar != null) {
            aVar.c(z7);
        }
    }

    public int d(int i8, int i9, int i10, int i11, int i12) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int i13 = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return i13;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < count) {
            int itemViewType = adapter.getItemViewType(i14);
            if (itemViewType != i15) {
                view = null;
                i15 = itemViewType;
            }
            view = adapter.getView(i14, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i17 = layoutParams.height;
            view.measure(i8, i17 > 0 ? View.MeasureSpec.makeMeasureSpec(i17, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i14 > 0) {
                i13 += dividerHeight;
            }
            i13 += view.getMeasuredHeight();
            if (i13 >= i11) {
                return (i12 < 0 || i14 <= i12 || i16 <= 0 || i13 == i11) ? i11 : i16;
            }
            if (i12 >= 0 && i14 >= i12) {
                i16 = i13;
            }
            i14++;
        }
        return i13;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f999y == null) {
            super.drawableStateChanged();
            setSelectorEnabled(true);
            k();
        }
    }

    /* WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        if (r0 != 3) goto L_0x000e;
     */
    /* WARN: Removed duplicated region for block: B:21:0x0048 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:24:0x004f  */
    /* WARN: Removed duplicated region for block: B:28:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(android.view.MotionEvent r8, int r9) {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x0014
            r9 = 3
            if (r0 == r9) goto L_0x0011
        L_0x000e:
            r9 = 0
            r3 = 1
            goto L_0x0046
        L_0x0011:
            r9 = 0
            r3 = 0
            goto L_0x0046
        L_0x0014:
            r3 = 1
            goto L_0x0017
        L_0x0016:
            r3 = 0
        L_0x0017:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L_0x001e
            goto L_0x0011
        L_0x001e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L_0x0031
            r9 = 1
            goto L_0x0046
        L_0x0031:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.i(r3, r5, r4, r9)
            if (r0 != r2) goto L_0x000e
            r7.b(r3, r5)
            goto L_0x000e
        L_0x0046:
            if (r3 == 0) goto L_0x004a
            if (r9 == 0) goto L_0x004d
        L_0x004a:
            r7.a()
        L_0x004d:
            if (r3 == 0) goto L_0x0065
            androidx.core.widget.g r9 = r7.f998x
            if (r9 != 0) goto L_0x005a
            androidx.core.widget.g r9 = new androidx.core.widget.g
            r9.<init>(r7)
            r7.f998x = r9
        L_0x005a:
            androidx.core.widget.g r9 = r7.f998x
            r9.m(r2)
            androidx.core.widget.g r9 = r7.f998x
            r9.onTouch(r7, r8)
            goto L_0x006c
        L_0x0065:
            androidx.core.widget.g r8 = r7.f998x
            if (r8 == 0) goto L_0x006c
            r8.m(r1)
        L_0x006c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.h0.e(android.view.MotionEvent, int):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f995n || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f995n || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f995n || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f995n && this.f994m) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f999y = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        if (Build.VERSION.SDK_INT < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f999y == null) {
            b bVar = new b();
            this.f999y = bVar;
            bVar.b();
        }
        boolean onHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (!(pointToPosition == -1 || pointToPosition == getSelectedItemPosition())) {
                View childAt = getChildAt(pointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    setSelectionFromTop(pointToPosition, childAt.getTop() - getTop());
                }
                k();
            }
        } else {
            setSelection(-1);
        }
        return onHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f991h = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        b bVar = this.f999y;
        if (bVar != null) {
            bVar.a();
        }
        return super.onTouchEvent(motionEvent);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void setListSelectionHidden(boolean z7) {
        this.f994m = z7;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        a aVar = drawable != null ? new a(drawable) : null;
        this.f993l = aVar;
        super.setSelector(aVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f987c = rect.left;
        this.f988d = rect.top;
        this.f989e = rect.right;
        this.f990g = rect.bottom;
    }
}
