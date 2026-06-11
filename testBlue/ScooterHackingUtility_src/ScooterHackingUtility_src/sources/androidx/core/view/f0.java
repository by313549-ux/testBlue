package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<View> f2027a;

    /* renamed from: b  reason: collision with root package name */
    Runnable f2028b = null;

    /* renamed from: c  reason: collision with root package name */
    Runnable f2029c = null;

    /* renamed from: d  reason: collision with root package name */
    int f2030d = -1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g0 f2031a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f2032b;

        a(g0 g0Var, View view) {
            this.f2031a = g0Var;
            this.f2032b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f2031a.c(this.f2032b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f2031a.a(this.f2032b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f2031a.b(this.f2032b);
        }
    }

    /* loaded from: classes.dex */
    class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i0 f2034a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f2035b;

        b(i0 i0Var, View view) {
            this.f2034a = i0Var;
            this.f2035b = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f2034a.a(this.f2035b);
        }
    }

    /* loaded from: classes.dex */
    static class c implements g0 {

        /* renamed from: a  reason: collision with root package name */
        f0 f2037a;

        /* renamed from: b  reason: collision with root package name */
        boolean f2038b;

        c(f0 f0Var) {
            this.f2037a = f0Var;
        }

        @Override // androidx.core.view.g0
        @SuppressLint({"WrongConstant"})
        public void a(View view) {
            int i8 = this.f2037a.f2030d;
            g0 g0Var = null;
            if (i8 > -1) {
                view.setLayerType(i8, null);
                this.f2037a.f2030d = -1;
            }
            if (Build.VERSION.SDK_INT >= 16 || !this.f2038b) {
                f0 f0Var = this.f2037a;
                Runnable runnable = f0Var.f2029c;
                if (runnable != null) {
                    f0Var.f2029c = null;
                    runnable.run();
                }
                Object tag = view.getTag(2113929216);
                if (tag instanceof g0) {
                    g0Var = (g0) tag;
                }
                if (g0Var != null) {
                    g0Var.a(view);
                }
                this.f2038b = true;
            }
        }

        @Override // androidx.core.view.g0
        public void b(View view) {
            this.f2038b = false;
            g0 g0Var = null;
            if (this.f2037a.f2030d > -1) {
                view.setLayerType(2, null);
            }
            f0 f0Var = this.f2037a;
            Runnable runnable = f0Var.f2028b;
            if (runnable != null) {
                f0Var.f2028b = null;
                runnable.run();
            }
            Object tag = view.getTag(2113929216);
            if (tag instanceof g0) {
                g0Var = (g0) tag;
            }
            if (g0Var != null) {
                g0Var.b(view);
            }
        }

        @Override // androidx.core.view.g0
        public void c(View view) {
            Object tag = view.getTag(2113929216);
            g0 g0Var = tag instanceof g0 ? (g0) tag : null;
            if (g0Var != null) {
                g0Var.c(view);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public f0(View view) {
        this.f2027a = new WeakReference<>(view);
    }

    private void g(View view, g0 g0Var) {
        if (g0Var != null) {
            view.animate().setListener(new a(g0Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public f0 a(float f8) {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().alpha(f8);
        }
        return this;
    }

    public void b() {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long c() {
        View view = this.f2027a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public f0 d(long j8) {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().setDuration(j8);
        }
        return this;
    }

    public f0 e(Interpolator interpolator) {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public f0 f(g0 g0Var) {
        View view = this.f2027a.get();
        if (view != null) {
            if (Build.VERSION.SDK_INT < 16) {
                view.setTag(2113929216, g0Var);
                g0Var = new c(this);
            }
            g(view, g0Var);
        }
        return this;
    }

    public f0 h(long j8) {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().setStartDelay(j8);
        }
        return this;
    }

    public f0 i(i0 i0Var) {
        View view = this.f2027a.get();
        if (view != null && Build.VERSION.SDK_INT >= 19) {
            b bVar = null;
            if (i0Var != null) {
                bVar = new b(i0Var, view);
            }
            view.animate().setUpdateListener(bVar);
        }
        return this;
    }

    public void j() {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public f0 k(float f8) {
        View view = this.f2027a.get();
        if (view != null) {
            view.animate().translationY(f8);
        }
        return this;
    }
}
