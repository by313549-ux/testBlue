package v0;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.a0;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class z implements b0 {

    /* renamed from: a  reason: collision with root package name */
    protected a f10746a;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a extends ViewGroup {

        /* renamed from: h  reason: collision with root package name */
        static Method f10747h;

        /* renamed from: a  reason: collision with root package name */
        ViewGroup f10748a;

        /* renamed from: c  reason: collision with root package name */
        View f10749c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Drawable> f10750d = null;

        /* renamed from: e  reason: collision with root package name */
        z f10751e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10752g;

        static {
            try {
                Class cls = Integer.TYPE;
                f10747h = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        a(Context context, ViewGroup viewGroup, View view, z zVar) {
            super(context);
            this.f10748a = viewGroup;
            this.f10749c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f10751e = zVar;
        }

        private void c() {
            if (this.f10752g) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        private void d() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f10750d;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f10752g = true;
                    this.f10748a.removeView(this);
                }
            }
        }

        private void e(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f10748a.getLocationOnScreen(iArr2);
            this.f10749c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        public void a(Drawable drawable) {
            c();
            if (this.f10750d == null) {
                this.f10750d = new ArrayList<>();
            }
            if (!this.f10750d.contains(drawable)) {
                this.f10750d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        public void b(View view) {
            c();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f10748a || viewGroup.getParent() == null || !a0.V(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f10748a.getLocationOnScreen(iArr2);
                    a0.c0(view, iArr[0] - iArr2[0]);
                    a0.d0(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f10748a.getLocationOnScreen(iArr);
            this.f10749c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f10749c.getWidth(), this.f10749c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f10750d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f10750d.get(i8).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        public void f(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f10750d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                d();
            }
        }

        public void g(View view) {
            super.removeView(view);
            d();
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f10748a == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f10748a instanceof ViewGroup) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                e(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        }

        @Override // android.view.View
        protected boolean verifyDrawable(Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.f10750d) != null && arrayList.contains(drawable));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public z(Context context, ViewGroup viewGroup, View view) {
        this.f10746a = new a(context, viewGroup, view, this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static z e(View view) {
        ViewGroup f8 = f(view);
        if (f8 == null) {
            return null;
        }
        int childCount = f8.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = f8.getChildAt(i8);
            if (childAt instanceof a) {
                return ((a) childAt).f10751e;
            }
        }
        return new u(f8.getContext(), f8, view);
    }

    static ViewGroup f(View view) {
        while (view != null) {
            if (view.getId() == 16908290 && (view instanceof ViewGroup)) {
                return (ViewGroup) view;
            }
            if (view.getParent() instanceof ViewGroup) {
                view = (ViewGroup) view.getParent();
            }
        }
        return null;
    }

    @Override // v0.b0
    public void a(Drawable drawable) {
        this.f10746a.a(drawable);
    }

    @Override // v0.b0
    public void b(Drawable drawable) {
        this.f10746a.f(drawable);
    }
}
