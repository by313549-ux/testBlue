package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.a0;
import androidx.core.view.j0;
import androidx.core.view.t;

/* loaded from: classes.dex */
public class p {

    /* loaded from: classes.dex */
    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f4890a;

        a(View view) {
            this.f4890a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f4890a.getContext().getSystemService("input_method")).showSoftInput(this.f4890a, 1);
        }
    }

    /* loaded from: classes.dex */
    static class b implements t {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f4891a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f4892b;

        b(d dVar, e eVar) {
            this.f4891a = dVar;
            this.f4892b = eVar;
        }

        @Override // androidx.core.view.t
        public j0 a(View view, j0 j0Var) {
            return this.f4891a.a(view, j0Var, new e(this.f4892b));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            a0.p0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        j0 a(View view, j0 j0Var, e eVar);
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public int f4893a;

        /* renamed from: b  reason: collision with root package name */
        public int f4894b;

        /* renamed from: c  reason: collision with root package name */
        public int f4895c;

        /* renamed from: d  reason: collision with root package name */
        public int f4896d;

        public e(int i8, int i9, int i10, int i11) {
            this.f4893a = i8;
            this.f4894b = i9;
            this.f4895c = i10;
            this.f4896d = i11;
        }

        public e(e eVar) {
            this.f4893a = eVar.f4893a;
            this.f4894b = eVar.f4894b;
            this.f4895c = eVar.f4895c;
            this.f4896d = eVar.f4896d;
        }
    }

    public static void a(View view, d dVar) {
        a0.F0(view, new b(dVar, new e(a0.L(view), view.getPaddingTop(), a0.K(view), view.getPaddingBottom())));
        i(view);
    }

    public static float b(Context context, int i8) {
        return TypedValue.applyDimension(1, i8, context.getResources().getDisplayMetrics());
    }

    public static ViewGroup c(View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(16908290);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static o d(View view) {
        return e(c(view));
    }

    public static o e(View view) {
        if (view == null) {
            return null;
        }
        return Build.VERSION.SDK_INT >= 18 ? new n(view) : m.c(view);
    }

    public static float f(View view) {
        float f8 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f8 += a0.z((View) parent);
        }
        return f8;
    }

    public static boolean g(View view) {
        return a0.F(view) == 1;
    }

    public static PorterDuff.Mode h(int i8, PorterDuff.Mode mode) {
        if (i8 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i8 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i8 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i8) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void i(View view) {
        if (a0.V(view)) {
            a0.p0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void j(View view) {
        view.requestFocus();
        view.post(new a(view));
    }
}
