package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m implements o {

    /* renamed from: a  reason: collision with root package name */
    protected a f4882a;

    /* INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ViewConstructor", "PrivateApi"})
    /* loaded from: classes.dex */
    public static class a extends ViewGroup {

        /* renamed from: h  reason: collision with root package name */
        static Method f4883h;

        /* renamed from: a  reason: collision with root package name */
        ViewGroup f4884a;

        /* renamed from: c  reason: collision with root package name */
        View f4885c;

        /* renamed from: d  reason: collision with root package name */
        ArrayList<Drawable> f4886d = null;

        /* renamed from: e  reason: collision with root package name */
        m f4887e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f4888g;

        static {
            try {
                Class cls = Integer.TYPE;
                f4883h = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        a(Context context, ViewGroup viewGroup, View view, m mVar) {
            super(context);
            this.f4884a = viewGroup;
            this.f4885c = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f4887e = mVar;
        }

        private void b() {
            if (this.f4888g) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        private void c() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f4886d;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f4888g = true;
                    this.f4884a.removeView(this);
                }
            }
        }

        private void d(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f4884a.getLocationOnScreen(iArr2);
            this.f4885c.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        public void a(Drawable drawable) {
            b();
            if (this.f4886d == null) {
                this.f4886d = new ArrayList<>();
            }
            if (!this.f4886d.contains(drawable)) {
                this.f4886d.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f4884a.getLocationOnScreen(iArr);
            this.f4885c.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.f4885c.getWidth(), this.f4885c.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f4886d;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f4886d.get(i8).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        public void e(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f4886d;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                c();
            }
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f4884a == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f4884a != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                d(iArr2);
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
            return super.verifyDrawable(drawable) || ((arrayList = this.f4886d) != null && arrayList.contains(drawable));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public m(Context context, ViewGroup viewGroup, View view) {
        this.f4882a = new a(context, viewGroup, view, this);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static m c(View view) {
        ViewGroup c8 = p.c(view);
        if (c8 == null) {
            return null;
        }
        int childCount = c8.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = c8.getChildAt(i8);
            if (childAt instanceof a) {
                return ((a) childAt).f4887e;
            }
        }
        return new l(c8.getContext(), c8, view);
    }

    @Override // com.google.android.material.internal.o
    public void a(Drawable drawable) {
        this.f4882a.a(drawable);
    }

    @Override // com.google.android.material.internal.o
    public void b(Drawable drawable) {
        this.f4882a.e(drawable);
    }
}
