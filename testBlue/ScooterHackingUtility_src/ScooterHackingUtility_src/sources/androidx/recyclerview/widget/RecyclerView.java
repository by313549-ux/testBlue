package androidx.recyclerview.widget;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.j;
import androidx.recyclerview.widget.r;
import androidx.recyclerview.widget.v;
import androidx.recyclerview.widget.w;
import f0.c;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements androidx.core.view.n {
    private static final int[] S1 = {16843830};
    static final boolean T1;
    static final boolean U1;
    static final boolean V1;
    static final boolean W1;
    private static final boolean X1;
    private static final boolean Y1;
    private static final Class<?>[] Z1;

    /* renamed from: a2  reason: collision with root package name */
    static final Interpolator f2809a2;
    private List<u> A1;
    boolean B1;
    boolean C1;
    private m.b D1;
    boolean E1;
    r F1;
    private k G1;
    final ArrayList<o> H;
    private final int[] H1;
    private androidx.core.view.o I1;
    private final int[] J1;
    private t K0;
    private final int[] K1;
    boolean L0;
    final int[] L1;
    boolean M0;
    final List<e0> M1;
    boolean N0;
    private Runnable N1;
    boolean O0;
    private boolean O1;
    private int P0;
    private int P1;
    private final ArrayList<t> Q;
    boolean Q0;
    private int Q1;
    boolean R0;
    private final w.b R1;
    private boolean S0;
    private int T0;
    boolean U0;
    private final AccessibilityManager V0;
    private List<r> W0;
    boolean X0;
    boolean Y0;
    private int Z0;

    /* renamed from: a  reason: collision with root package name */
    private final y f2810a;

    /* renamed from: a1  reason: collision with root package name */
    private int f2811a1;

    /* renamed from: b1  reason: collision with root package name */
    private l f2812b1;

    /* renamed from: c  reason: collision with root package name */
    final w f2813c;

    /* renamed from: c1  reason: collision with root package name */
    private EdgeEffect f2814c1;

    /* renamed from: d  reason: collision with root package name */
    z f2815d;

    /* renamed from: d1  reason: collision with root package name */
    private EdgeEffect f2816d1;

    /* renamed from: e  reason: collision with root package name */
    a f2817e;

    /* renamed from: e1  reason: collision with root package name */
    private EdgeEffect f2818e1;

    /* renamed from: f1  reason: collision with root package name */
    private EdgeEffect f2819f1;

    /* renamed from: g  reason: collision with root package name */
    f f2820g;

    /* renamed from: g1  reason: collision with root package name */
    m f2821g1;

    /* renamed from: h  reason: collision with root package name */
    final w f2822h;

    /* renamed from: h1  reason: collision with root package name */
    private int f2823h1;

    /* renamed from: i1  reason: collision with root package name */
    private int f2824i1;

    /* renamed from: j  reason: collision with root package name */
    boolean f2825j;

    /* renamed from: j1  reason: collision with root package name */
    private VelocityTracker f2826j1;

    /* renamed from: k1  reason: collision with root package name */
    private int f2827k1;

    /* renamed from: l  reason: collision with root package name */
    final Runnable f2828l;

    /* renamed from: l1  reason: collision with root package name */
    private int f2829l1;

    /* renamed from: m  reason: collision with root package name */
    final Rect f2830m;

    /* renamed from: m1  reason: collision with root package name */
    private int f2831m1;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f2832n;

    /* renamed from: n1  reason: collision with root package name */
    private int f2833n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f2834o1;

    /* renamed from: p  reason: collision with root package name */
    final RectF f2835p;

    /* renamed from: p1  reason: collision with root package name */
    private s f2836p1;

    /* renamed from: q  reason: collision with root package name */
    h f2837q;

    /* renamed from: q1  reason: collision with root package name */
    private final int f2838q1;

    /* renamed from: r1  reason: collision with root package name */
    private final int f2839r1;

    /* renamed from: s1  reason: collision with root package name */
    private float f2840s1;

    /* renamed from: t1  reason: collision with root package name */
    private float f2841t1;

    /* renamed from: u1  reason: collision with root package name */
    private boolean f2842u1;

    /* renamed from: v1  reason: collision with root package name */
    final d0 f2843v1;

    /* renamed from: w1  reason: collision with root package name */
    j f2844w1;

    /* renamed from: x  reason: collision with root package name */
    p f2845x;

    /* renamed from: x1  reason: collision with root package name */
    j.b f2846x1;

    /* renamed from: y  reason: collision with root package name */
    x f2847y;

    /* renamed from: y1  reason: collision with root package name */
    final b0 f2848y1;

    /* renamed from: z  reason: collision with root package name */
    final List<x> f2849z;

    /* renamed from: z1  reason: collision with root package name */
    private u f2850z1;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.O0 && !recyclerView.isLayoutRequested()) {
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.L0) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.R0) {
                    recyclerView2.Q0 = true;
                } else {
                    recyclerView2.v();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class a0 {

        /* renamed from: b  reason: collision with root package name */
        private RecyclerView f2853b;

        /* renamed from: c  reason: collision with root package name */
        private p f2854c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2855d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f2856e;

        /* renamed from: f  reason: collision with root package name */
        private View f2857f;

        /* renamed from: h  reason: collision with root package name */
        private boolean f2859h;

        /* renamed from: a  reason: collision with root package name */
        private int f2852a = -1;

        /* renamed from: g  reason: collision with root package name */
        private final a f2858g = new a(0, 0);

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private int f2860a;

            /* renamed from: b  reason: collision with root package name */
            private int f2861b;

            /* renamed from: c  reason: collision with root package name */
            private int f2862c;

            /* renamed from: d  reason: collision with root package name */
            private int f2863d;

            /* renamed from: e  reason: collision with root package name */
            private Interpolator f2864e;

            /* renamed from: f  reason: collision with root package name */
            private boolean f2865f;

            /* renamed from: g  reason: collision with root package name */
            private int f2866g;

            public a(int i8, int i9) {
                this(i8, i9, Integer.MIN_VALUE, null);
            }

            public a(int i8, int i9, int i10, Interpolator interpolator) {
                this.f2863d = -1;
                this.f2865f = false;
                this.f2866g = 0;
                this.f2860a = i8;
                this.f2861b = i9;
                this.f2862c = i10;
                this.f2864e = interpolator;
            }

            private void e() {
                if (this.f2864e != null && this.f2862c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                } else if (this.f2862c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f2863d >= 0;
            }

            public void b(int i8) {
                this.f2863d = i8;
            }

            void c(RecyclerView recyclerView) {
                int i8 = this.f2863d;
                if (i8 >= 0) {
                    this.f2863d = -1;
                    recyclerView.w0(i8);
                    this.f2865f = false;
                } else if (this.f2865f) {
                    e();
                    recyclerView.f2843v1.e(this.f2860a, this.f2861b, this.f2862c, this.f2864e);
                    int i9 = this.f2866g + 1;
                    this.f2866g = i9;
                    if (i9 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f2865f = false;
                } else {
                    this.f2866g = 0;
                }
            }

            public void d(int i8, int i9, int i10, Interpolator interpolator) {
                this.f2860a = i8;
                this.f2861b = i9;
                this.f2862c = i10;
                this.f2864e = interpolator;
                this.f2865f = true;
            }
        }

        /* loaded from: classes.dex */
        public interface b {
            PointF a(int i8);
        }

        public PointF a(int i8) {
            p e8 = e();
            if (e8 instanceof b) {
                return ((b) e8).a(i8);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i8) {
            return this.f2853b.f2845x.C(i8);
        }

        public int c() {
            return this.f2853b.f2845x.J();
        }

        public int d(View view) {
            return this.f2853b.e0(view);
        }

        public p e() {
            return this.f2854c;
        }

        public int f() {
            return this.f2852a;
        }

        public boolean g() {
            return this.f2855d;
        }

        public boolean h() {
            return this.f2856e;
        }

        /* INFO: Access modifiers changed from: protected */
        public void i(PointF pointF) {
            float f8 = pointF.x;
            float f9 = pointF.y;
            float sqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9));
            pointF.x /= sqrt;
            pointF.y /= sqrt;
        }

        void j(int i8, int i9) {
            PointF a8;
            RecyclerView recyclerView = this.f2853b;
            if (this.f2852a == -1 || recyclerView == null) {
                r();
            }
            if (this.f2855d && this.f2857f == null && this.f2854c != null && (a8 = a(this.f2852a)) != null) {
                float f8 = a8.x;
                if (!(f8 == 0.0f && a8.y == 0.0f)) {
                    recyclerView.h1((int) Math.signum(f8), (int) Math.signum(a8.y), null);
                }
            }
            this.f2855d = false;
            View view = this.f2857f;
            if (view != null) {
                if (d(view) == this.f2852a) {
                    o(this.f2857f, recyclerView.f2848y1, this.f2858g);
                    this.f2858g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f2857f = null;
                }
            }
            if (this.f2856e) {
                l(i8, i9, recyclerView.f2848y1, this.f2858g);
                boolean a9 = this.f2858g.a();
                this.f2858g.c(recyclerView);
                if (a9 && this.f2856e) {
                    this.f2855d = true;
                    recyclerView.f2843v1.d();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f2857f = view;
            }
        }

        protected abstract void l(int i8, int i9, b0 b0Var, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, b0 b0Var, a aVar);

        public void p(int i8) {
            this.f2852a = i8;
        }

        void q(RecyclerView recyclerView, p pVar) {
            recyclerView.f2843v1.f();
            if (this.f2859h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f2853b = recyclerView;
            this.f2854c = pVar;
            int i8 = this.f2852a;
            if (i8 != -1) {
                recyclerView.f2848y1.f2868a = i8;
                this.f2856e = true;
                this.f2855d = true;
                this.f2857f = b(f());
                m();
                this.f2853b.f2843v1.d();
                this.f2859h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        /* INFO: Access modifiers changed from: protected */
        public final void r() {
            if (this.f2856e) {
                this.f2856e = false;
                n();
                this.f2853b.f2848y1.f2868a = -1;
                this.f2857f = null;
                this.f2852a = -1;
                this.f2855d = false;
                this.f2854c.f1(this);
                this.f2854c = null;
                this.f2853b = null;
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m mVar = RecyclerView.this.f2821g1;
            if (mVar != null) {
                mVar.u();
            }
            RecyclerView.this.E1 = false;
        }
    }

    /* loaded from: classes.dex */
    public static class b0 {

        /* renamed from: b  reason: collision with root package name */
        private SparseArray<Object> f2869b;

        /* renamed from: m  reason: collision with root package name */
        int f2880m;

        /* renamed from: n  reason: collision with root package name */
        long f2881n;

        /* renamed from: o  reason: collision with root package name */
        int f2882o;

        /* renamed from: p  reason: collision with root package name */
        int f2883p;

        /* renamed from: q  reason: collision with root package name */
        int f2884q;

        /* renamed from: a  reason: collision with root package name */
        int f2868a = -1;

        /* renamed from: c  reason: collision with root package name */
        int f2870c = 0;

        /* renamed from: d  reason: collision with root package name */
        int f2871d = 0;

        /* renamed from: e  reason: collision with root package name */
        int f2872e = 1;

        /* renamed from: f  reason: collision with root package name */
        int f2873f = 0;

        /* renamed from: g  reason: collision with root package name */
        boolean f2874g = false;

        /* renamed from: h  reason: collision with root package name */
        boolean f2875h = false;

        /* renamed from: i  reason: collision with root package name */
        boolean f2876i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f2877j = false;

        /* renamed from: k  reason: collision with root package name */
        boolean f2878k = false;

        /* renamed from: l  reason: collision with root package name */
        boolean f2879l = false;

        void a(int i8) {
            if ((this.f2872e & i8) == 0) {
                throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i8) + " but it is " + Integer.toBinaryString(this.f2872e));
            }
        }

        public int b() {
            return this.f2875h ? this.f2870c - this.f2871d : this.f2873f;
        }

        public int c() {
            return this.f2868a;
        }

        public boolean d() {
            return this.f2868a != -1;
        }

        public boolean e() {
            return this.f2875h;
        }

        /* INFO: Access modifiers changed from: package-private */
        public void f(h hVar) {
            this.f2872e = 1;
            this.f2873f = hVar.g();
            this.f2875h = false;
            this.f2876i = false;
            this.f2877j = false;
        }

        public boolean g() {
            return this.f2879l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f2868a + ", mData=" + this.f2869b + ", mItemCount=" + this.f2873f + ", mIsMeasuring=" + this.f2877j + ", mPreviousLayoutItemCount=" + this.f2870c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f2871d + ", mStructureChanged=" + this.f2874g + ", mInPreLayout=" + this.f2875h + ", mRunSimpleAnimations=" + this.f2878k + ", mRunPredictiveAnimations=" + this.f2879l + '}';
        }
    }

    /* loaded from: classes.dex */
    class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f8) {
            float f9 = f8 - 1.0f;
            return (f9 * f9 * f9 * f9 * f9) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c0 {
    }

    /* loaded from: classes.dex */
    class d implements w.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.w.b
        public void a(e0 e0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2845x.m1(e0Var.f2895a, recyclerView.f2813c);
        }

        @Override // androidx.recyclerview.widget.w.b
        public void b(e0 e0Var, m.c cVar, m.c cVar2) {
            RecyclerView.this.m(e0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.w.b
        public void c(e0 e0Var, m.c cVar, m.c cVar2) {
            RecyclerView.this.f2813c.J(e0Var);
            RecyclerView.this.o(e0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.w.b
        public void d(e0 e0Var, m.c cVar, m.c cVar2) {
            e0Var.I(false);
            RecyclerView recyclerView = RecyclerView.this;
            boolean z7 = recyclerView.X0;
            m mVar = recyclerView.f2821g1;
            if (z7) {
                if (!mVar.b(e0Var, e0Var, cVar, cVar2)) {
                    return;
                }
            } else if (!mVar.d(e0Var, cVar, cVar2)) {
                return;
            }
            RecyclerView.this.N0();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d0 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private int f2886a;

        /* renamed from: c  reason: collision with root package name */
        private int f2887c;

        /* renamed from: d  reason: collision with root package name */
        OverScroller f2888d;

        /* renamed from: e  reason: collision with root package name */
        Interpolator f2889e;

        /* renamed from: g  reason: collision with root package name */
        private boolean f2890g = false;

        /* renamed from: h  reason: collision with root package name */
        private boolean f2891h = false;

        d0() {
            Interpolator interpolator = RecyclerView.f2809a2;
            this.f2889e = interpolator;
            this.f2888d = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i8, int i9) {
            int abs = Math.abs(i8);
            int abs2 = Math.abs(i9);
            boolean z7 = abs > abs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z7 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z7) {
                abs = abs2;
            }
            return Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }

        private void c() {
            RecyclerView.this.removeCallbacks(this);
            androidx.core.view.a0.k0(RecyclerView.this, this);
        }

        public void b(int i8, int i9) {
            RecyclerView.this.setScrollState(2);
            this.f2887c = 0;
            this.f2886a = 0;
            Interpolator interpolator = this.f2889e;
            Interpolator interpolator2 = RecyclerView.f2809a2;
            if (interpolator != interpolator2) {
                this.f2889e = interpolator2;
                this.f2888d = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f2888d.fling(0, 0, i8, i9, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            d();
        }

        void d() {
            if (this.f2890g) {
                this.f2891h = true;
            } else {
                c();
            }
        }

        public void e(int i8, int i9, int i10, Interpolator interpolator) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = a(i8, i9);
            }
            if (interpolator == null) {
                interpolator = RecyclerView.f2809a2;
            }
            if (this.f2889e != interpolator) {
                this.f2889e = interpolator;
                this.f2888d = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f2887c = 0;
            this.f2886a = 0;
            RecyclerView.this.setScrollState(2);
            this.f2888d.startScroll(0, 0, i8, i9, i10);
            if (Build.VERSION.SDK_INT < 23) {
                this.f2888d.computeScrollOffset();
            }
            d();
        }

        public void f() {
            RecyclerView.this.removeCallbacks(this);
            this.f2888d.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i8;
            int i9;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2845x == null) {
                f();
                return;
            }
            this.f2891h = false;
            this.f2890g = true;
            recyclerView.v();
            OverScroller overScroller = this.f2888d;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i10 = currX - this.f2886a;
                int i11 = currY - this.f2887c;
                this.f2886a = currX;
                this.f2887c = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.L1;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.G(i10, i11, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.L1;
                    i10 -= iArr2[0];
                    i11 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.u(i10, i11);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f2837q != null) {
                    int[] iArr3 = recyclerView3.L1;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.h1(i10, i11, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.L1;
                    i8 = iArr4[0];
                    i9 = iArr4[1];
                    i10 -= i8;
                    i11 -= i9;
                    a0 a0Var = recyclerView4.f2845x.f2940g;
                    if (a0Var != null && !a0Var.g() && a0Var.h()) {
                        int b8 = RecyclerView.this.f2848y1.b();
                        if (b8 == 0) {
                            a0Var.r();
                        } else {
                            if (a0Var.f() >= b8) {
                                a0Var.p(b8 - 1);
                            }
                            a0Var.j(i8, i9);
                        }
                    }
                } else {
                    i9 = 0;
                    i8 = 0;
                }
                if (!RecyclerView.this.H.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.L1;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.H(i8, i9, i10, i11, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.L1;
                int i12 = i10 - iArr6[0];
                int i13 = i11 - iArr6[1];
                if (!(i8 == 0 && i9 == 0)) {
                    recyclerView6.J(i8, i9);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z7 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
                a0 a0Var2 = RecyclerView.this.f2845x.f2940g;
                if ((a0Var2 != null && a0Var2.g()) || !z7) {
                    d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    j jVar = recyclerView7.f2844w1;
                    if (jVar != null) {
                        jVar.f(recyclerView7, i8, i9);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i14 = i12 < 0 ? -currVelocity : i12 > 0 ? currVelocity : 0;
                        if (i13 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i13 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i14, currVelocity);
                    }
                    if (RecyclerView.W1) {
                        RecyclerView.this.f2846x1.b();
                    }
                }
            }
            a0 a0Var3 = RecyclerView.this.f2845x.f2940g;
            if (a0Var3 != null && a0Var3.g()) {
                a0Var3.j(0, 0);
            }
            this.f2890g = false;
            if (this.f2891h) {
                c();
                return;
            }
            RecyclerView.this.setScrollState(0);
            RecyclerView.this.u1(1);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements f.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.f.b
        public View a(int i8) {
            return RecyclerView.this.getChildAt(i8);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void b(View view) {
            e0 g02 = RecyclerView.g0(view);
            if (g02 != null) {
                g02.D(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void c(int i8) {
            View childAt = RecyclerView.this.getChildAt(i8);
            if (childAt != null) {
                RecyclerView.this.A(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i8);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void d() {
            int k8 = k();
            for (int i8 = 0; i8 < k8; i8++) {
                View a8 = a(i8);
                RecyclerView.this.A(a8);
                a8.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.f.b
        public e0 e(View view) {
            return RecyclerView.g0(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void f(int i8) {
            e0 g02;
            View a8 = a(i8);
            if (!(a8 == null || (g02 = RecyclerView.g0(a8)) == null)) {
                if (!g02.z() || g02.L()) {
                    g02.b(256);
                } else {
                    throw new IllegalArgumentException("called detach on an already detached child " + g02 + RecyclerView.this.Q());
                }
            }
            RecyclerView.this.detachViewFromParent(i8);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void g(View view) {
            e0 g02 = RecyclerView.g0(view);
            if (g02 != null) {
                g02.E(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void h(View view, int i8, ViewGroup.LayoutParams layoutParams) {
            e0 g02 = RecyclerView.g0(view);
            if (g02 != null) {
                if (g02.z() || g02.L()) {
                    g02.f();
                } else {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + g02 + RecyclerView.this.Q());
                }
            }
            RecyclerView.this.attachViewToParent(view, i8, layoutParams);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void i(View view, int i8) {
            RecyclerView.this.addView(view, i8);
            RecyclerView.this.z(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public int j(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public int k() {
            return RecyclerView.this.getChildCount();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e0 {

        /* renamed from: t  reason: collision with root package name */
        private static final List<Object> f2894t = Collections.emptyList();

        /* renamed from: a  reason: collision with root package name */
        public final View f2895a;

        /* renamed from: b  reason: collision with root package name */
        WeakReference<RecyclerView> f2896b;

        /* renamed from: j  reason: collision with root package name */
        int f2904j;

        /* renamed from: r  reason: collision with root package name */
        RecyclerView f2912r;

        /* renamed from: s  reason: collision with root package name */
        h<? extends e0> f2913s;

        /* renamed from: c  reason: collision with root package name */
        int f2897c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f2898d = -1;

        /* renamed from: e  reason: collision with root package name */
        long f2899e = -1;

        /* renamed from: f  reason: collision with root package name */
        int f2900f = -1;

        /* renamed from: g  reason: collision with root package name */
        int f2901g = -1;

        /* renamed from: h  reason: collision with root package name */
        e0 f2902h = null;

        /* renamed from: i  reason: collision with root package name */
        e0 f2903i = null;

        /* renamed from: k  reason: collision with root package name */
        List<Object> f2905k = null;

        /* renamed from: l  reason: collision with root package name */
        List<Object> f2906l = null;

        /* renamed from: m  reason: collision with root package name */
        private int f2907m = 0;

        /* renamed from: n  reason: collision with root package name */
        w f2908n = null;

        /* renamed from: o  reason: collision with root package name */
        boolean f2909o = false;

        /* renamed from: p  reason: collision with root package name */
        private int f2910p = 0;

        /* renamed from: q  reason: collision with root package name */
        int f2911q = -1;

        public e0(View view) {
            if (view != null) {
                this.f2895a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        private void g() {
            if (this.f2905k == null) {
                ArrayList arrayList = new ArrayList();
                this.f2905k = arrayList;
                this.f2906l = Collections.unmodifiableList(arrayList);
            }
        }

        boolean A() {
            return (this.f2904j & 2) != 0;
        }

        boolean B() {
            return (this.f2904j & 2) != 0;
        }

        void C(int i8, boolean z7) {
            if (this.f2898d == -1) {
                this.f2898d = this.f2897c;
            }
            if (this.f2901g == -1) {
                this.f2901g = this.f2897c;
            }
            if (z7) {
                this.f2901g += i8;
            }
            this.f2897c += i8;
            if (this.f2895a.getLayoutParams() != null) {
                ((q) this.f2895a.getLayoutParams()).f2960c = true;
            }
        }

        void D(RecyclerView recyclerView) {
            int i8 = this.f2911q;
            if (i8 == -1) {
                i8 = androidx.core.view.a0.D(this.f2895a);
            }
            this.f2910p = i8;
            recyclerView.k1(this, 4);
        }

        void E(RecyclerView recyclerView) {
            recyclerView.k1(this, this.f2910p);
            this.f2910p = 0;
        }

        void F() {
            this.f2904j = 0;
            this.f2897c = -1;
            this.f2898d = -1;
            this.f2899e = -1L;
            this.f2901g = -1;
            this.f2907m = 0;
            this.f2902h = null;
            this.f2903i = null;
            d();
            this.f2910p = 0;
            this.f2911q = -1;
            RecyclerView.s(this);
        }

        void G() {
            if (this.f2898d == -1) {
                this.f2898d = this.f2897c;
            }
        }

        void H(int i8, int i9) {
            this.f2904j = (i8 & i9) | (this.f2904j & (~i9));
        }

        public final void I(boolean z7) {
            int i8;
            int i9 = this.f2907m;
            int i10 = z7 ? i9 - 1 : i9 + 1;
            this.f2907m = i10;
            if (i10 < 0) {
                this.f2907m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z7 && i10 == 1) {
                i8 = this.f2904j | 16;
            } else if (z7 && i10 == 0) {
                i8 = this.f2904j & (-17);
            } else {
                return;
            }
            this.f2904j = i8;
        }

        void J(w wVar, boolean z7) {
            this.f2908n = wVar;
            this.f2909o = z7;
        }

        boolean K() {
            return (this.f2904j & 16) != 0;
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean L() {
            return (this.f2904j & 128) != 0;
        }

        void M() {
            this.f2908n.J(this);
        }

        boolean N() {
            return (this.f2904j & 32) != 0;
        }

        void a(Object obj) {
            if (obj == null) {
                b(1024);
            } else if ((1024 & this.f2904j) == 0) {
                g();
                this.f2905k.add(obj);
            }
        }

        void b(int i8) {
            this.f2904j = i8 | this.f2904j;
        }

        void c() {
            this.f2898d = -1;
            this.f2901g = -1;
        }

        void d() {
            List<Object> list = this.f2905k;
            if (list != null) {
                list.clear();
            }
            this.f2904j &= -1025;
        }

        void e() {
            this.f2904j &= -33;
        }

        void f() {
            this.f2904j &= -257;
        }

        boolean h() {
            return (this.f2904j & 16) == 0 && androidx.core.view.a0.T(this.f2895a);
        }

        void i(int i8, int i9, boolean z7) {
            b(8);
            C(i9, z7);
            this.f2897c = i8;
        }

        public final int j() {
            RecyclerView recyclerView = this.f2912r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.c0(this);
        }

        @Deprecated
        public final int k() {
            return l();
        }

        public final int l() {
            RecyclerView recyclerView;
            h adapter;
            int c02;
            if (this.f2913s == null || (recyclerView = this.f2912r) == null || (adapter = recyclerView.getAdapter()) == null || (c02 = this.f2912r.c0(this)) == -1) {
                return -1;
            }
            return adapter.f(this.f2913s, this, c02);
        }

        public final long m() {
            return this.f2899e;
        }

        public final int n() {
            return this.f2900f;
        }

        public final int o() {
            int i8 = this.f2901g;
            return i8 == -1 ? this.f2897c : i8;
        }

        public final int p() {
            return this.f2898d;
        }

        List<Object> q() {
            if ((this.f2904j & 1024) != 0) {
                return f2894t;
            }
            List<Object> list = this.f2905k;
            return (list == null || list.size() == 0) ? f2894t : this.f2906l;
        }

        boolean r(int i8) {
            return (i8 & this.f2904j) != 0;
        }

        boolean s() {
            return (this.f2904j & 512) != 0 || v();
        }

        boolean t() {
            return (this.f2895a.getParent() == null || this.f2895a.getParent() == this.f2912r) ? false : true;
        }

        public String toString() {
            String simpleName = getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.f2897c + " id=" + this.f2899e + ", oldPos=" + this.f2898d + ", pLpos:" + this.f2901g);
            if (y()) {
                sb.append(" scrap ");
                sb.append(this.f2909o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (v()) {
                sb.append(" invalid");
            }
            if (!u()) {
                sb.append(" unbound");
            }
            if (B()) {
                sb.append(" update");
            }
            if (x()) {
                sb.append(" removed");
            }
            if (L()) {
                sb.append(" ignored");
            }
            if (z()) {
                sb.append(" tmpDetached");
            }
            if (!w()) {
                sb.append(" not recyclable(" + this.f2907m + ")");
            }
            if (s()) {
                sb.append(" undefined adapter position");
            }
            if (this.f2895a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean u() {
            return (this.f2904j & 1) != 0;
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean v() {
            return (this.f2904j & 4) != 0;
        }

        public final boolean w() {
            return (this.f2904j & 16) == 0 && !androidx.core.view.a0.T(this.f2895a);
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean x() {
            return (this.f2904j & 8) != 0;
        }

        boolean y() {
            return this.f2908n != null;
        }

        boolean z() {
            return (this.f2904j & 256) != 0;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements a.AbstractC0042a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void a(int i8, int i9) {
            RecyclerView.this.D0(i8, i9);
            RecyclerView.this.B1 = true;
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void b(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public e0 c(int i8) {
            e0 a02 = RecyclerView.this.a0(i8, true);
            if (a02 != null && !RecyclerView.this.f2820g.n(a02.f2895a)) {
                return a02;
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void d(int i8, int i9) {
            RecyclerView.this.E0(i8, i9, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.B1 = true;
            recyclerView.f2848y1.f2871d += i9;
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void e(int i8, int i9) {
            RecyclerView.this.E0(i8, i9, false);
            RecyclerView.this.B1 = true;
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void f(a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void g(int i8, int i9) {
            RecyclerView.this.C0(i8, i9);
            RecyclerView.this.B1 = true;
        }

        @Override // androidx.recyclerview.widget.a.AbstractC0042a
        public void h(int i8, int i9, Object obj) {
            RecyclerView.this.x1(i8, i9, obj);
            RecyclerView.this.C1 = true;
        }

        void i(a.b bVar) {
            int i8 = bVar.f3026a;
            if (i8 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f2845x.R0(recyclerView, bVar.f3027b, bVar.f3029d);
            } else if (i8 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f2845x.U0(recyclerView2, bVar.f3027b, bVar.f3029d);
            } else if (i8 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f2845x.W0(recyclerView3, bVar.f3027b, bVar.f3029d, bVar.f3028c);
            } else if (i8 == 8) {
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f2845x.T0(recyclerView4, bVar.f3027b, bVar.f3029d, 1);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class g {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f2915a;

        static {
            int[] iArr = new int[h.a.values().length];
            f2915a = iArr;
            try {
                iArr[h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2915a[h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class h<VH extends e0> {

        /* renamed from: a  reason: collision with root package name */
        private final i f2916a = new i();

        /* renamed from: b  reason: collision with root package name */
        private boolean f2917b = false;

        /* renamed from: c  reason: collision with root package name */
        private a f2918c = a.ALLOW;

        /* loaded from: classes.dex */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public void A(VH vh) {
        }

        public void B(j jVar) {
            this.f2916a.registerObserver(jVar);
        }

        public void C(boolean z7) {
            if (!j()) {
                this.f2917b = z7;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public void D(j jVar) {
            this.f2916a.unregisterObserver(jVar);
        }

        public final void c(VH vh, int i8) {
            boolean z7 = vh.f2913s == null;
            if (z7) {
                vh.f2897c = i8;
                if (k()) {
                    vh.f2899e = h(i8);
                }
                vh.H(1, 519);
                b0.c.a("RV OnBindView");
            }
            vh.f2913s = this;
            u(vh, i8, vh.q());
            if (z7) {
                vh.d();
                ViewGroup.LayoutParams layoutParams = vh.f2895a.getLayoutParams();
                if (layoutParams instanceof q) {
                    ((q) layoutParams).f2960c = true;
                }
                b0.c.b();
            }
        }

        boolean d() {
            int i8 = g.f2915a[this.f2918c.ordinal()];
            if (i8 != 1) {
                return i8 != 2 || g() > 0;
            }
            return false;
        }

        public final VH e(ViewGroup viewGroup, int i8) {
            try {
                b0.c.a("RV CreateView");
                VH v7 = v(viewGroup, i8);
                if (v7.f2895a.getParent() == null) {
                    v7.f2900f = i8;
                    return v7;
                }
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            } finally {
                b0.c.b();
            }
        }

        public int f(h<? extends e0> hVar, e0 e0Var, int i8) {
            if (hVar == this) {
                return i8;
            }
            return -1;
        }

        public abstract int g();

        public long h(int i8) {
            return -1L;
        }

        public int i(int i8) {
            return 0;
        }

        public final boolean j() {
            return this.f2916a.a();
        }

        public final boolean k() {
            return this.f2917b;
        }

        public final void l() {
            this.f2916a.b();
        }

        public final void m(int i8) {
            this.f2916a.d(i8, 1);
        }

        public final void n(int i8, int i9) {
            this.f2916a.c(i8, i9);
        }

        public final void o(int i8, int i9, Object obj) {
            this.f2916a.e(i8, i9, obj);
        }

        public final void p(int i8, int i9) {
            this.f2916a.f(i8, i9);
        }

        public final void q(int i8, int i9) {
            this.f2916a.g(i8, i9);
        }

        public final void r(int i8) {
            this.f2916a.g(i8, 1);
        }

        public void s(RecyclerView recyclerView) {
        }

        public abstract void t(VH vh, int i8);

        public void u(VH vh, int i8, List<Object> list) {
            t(vh, i8);
        }

        public abstract VH v(ViewGroup viewGroup, int i8);

        public void w(RecyclerView recyclerView) {
        }

        public boolean x(VH vh) {
            return false;
        }

        public void y(VH vh) {
        }

        public void z(VH vh) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class i extends Observable<j> {
        i() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).e(i8, i9, 1);
            }
        }

        public void d(int i8, int i9) {
            e(i8, i9, null);
        }

        public void e(int i8, int i9, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).c(i8, i9, obj);
            }
        }

        public void f(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).d(i8, i9);
            }
        }

        public void g(int i8, int i9) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((j) ((Observable) this).mObservers.get(size)).f(i8, i9);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class j {
        public void a() {
        }

        public void b(int i8, int i9) {
        }

        public void c(int i8, int i9, Object obj) {
            b(i8, i9);
        }

        public void d(int i8, int i9) {
        }

        public void e(int i8, int i9, int i10) {
        }

        public void f(int i8, int i9) {
        }
    }

    /* loaded from: classes.dex */
    public interface k {
        int a(int i8, int i9);
    }

    /* loaded from: classes.dex */
    public static class l {
        protected EdgeEffect a(RecyclerView recyclerView, int i8) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* loaded from: classes.dex */
    public static abstract class m {

        /* renamed from: a  reason: collision with root package name */
        private b f2923a = null;

        /* renamed from: b  reason: collision with root package name */
        private ArrayList<a> f2924b = new ArrayList<>();

        /* renamed from: c  reason: collision with root package name */
        private long f2925c = 120;

        /* renamed from: d  reason: collision with root package name */
        private long f2926d = 120;

        /* renamed from: e  reason: collision with root package name */
        private long f2927e = 250;

        /* renamed from: f  reason: collision with root package name */
        private long f2928f = 250;

        /* loaded from: classes.dex */
        public interface a {
            void a();
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public interface b {
            void a(e0 e0Var);
        }

        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a  reason: collision with root package name */
            public int f2929a;

            /* renamed from: b  reason: collision with root package name */
            public int f2930b;

            /* renamed from: c  reason: collision with root package name */
            public int f2931c;

            /* renamed from: d  reason: collision with root package name */
            public int f2932d;

            public c a(e0 e0Var) {
                return b(e0Var, 0);
            }

            public c b(e0 e0Var, int i8) {
                View view = e0Var.f2895a;
                this.f2929a = view.getLeft();
                this.f2930b = view.getTop();
                this.f2931c = view.getRight();
                this.f2932d = view.getBottom();
                return this;
            }
        }

        static int e(e0 e0Var) {
            int i8 = e0Var.f2904j & 14;
            if (e0Var.v()) {
                return 4;
            }
            if ((i8 & 4) != 0) {
                return i8;
            }
            int p8 = e0Var.p();
            int j8 = e0Var.j();
            return (p8 == -1 || j8 == -1 || p8 == j8) ? i8 : i8 | 2048;
        }

        public abstract boolean a(e0 e0Var, c cVar, c cVar2);

        public abstract boolean b(e0 e0Var, e0 e0Var2, c cVar, c cVar2);

        public abstract boolean c(e0 e0Var, c cVar, c cVar2);

        public abstract boolean d(e0 e0Var, c cVar, c cVar2);

        public abstract boolean f(e0 e0Var);

        public boolean g(e0 e0Var, List<Object> list) {
            return f(e0Var);
        }

        public final void h(e0 e0Var) {
            r(e0Var);
            b bVar = this.f2923a;
            if (bVar != null) {
                bVar.a(e0Var);
            }
        }

        public final void i() {
            int size = this.f2924b.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f2924b.get(i8).a();
            }
            this.f2924b.clear();
        }

        public abstract void j(e0 e0Var);

        public abstract void k();

        public long l() {
            return this.f2925c;
        }

        public long m() {
            return this.f2928f;
        }

        public long n() {
            return this.f2927e;
        }

        public long o() {
            return this.f2926d;
        }

        public abstract boolean p();

        public c q() {
            return new c();
        }

        public void r(e0 e0Var) {
        }

        public c s(b0 b0Var, e0 e0Var) {
            return q().a(e0Var);
        }

        public c t(b0 b0Var, e0 e0Var, int i8, List<Object> list) {
            return q().a(e0Var);
        }

        public abstract void u();

        void v(b bVar) {
            this.f2923a = bVar;
        }
    }

    /* loaded from: classes.dex */
    private class n implements m.b {
        n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m.b
        public void a(e0 e0Var) {
            e0Var.I(true);
            if (e0Var.f2902h != null && e0Var.f2903i == null) {
                e0Var.f2902h = null;
            }
            e0Var.f2903i = null;
            if (!e0Var.K() && !RecyclerView.this.W0(e0Var.f2895a) && e0Var.z()) {
                RecyclerView.this.removeDetachedView(e0Var.f2895a, false);
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class o {
        @Deprecated
        public void d(Rect rect, int i8, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, b0 b0Var) {
            d(rect, ((q) view.getLayoutParams()).a(), recyclerView);
        }

        @Deprecated
        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, b0 b0Var) {
            f(canvas, recyclerView);
        }

        @Deprecated
        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, b0 b0Var) {
            h(canvas, recyclerView);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class p {

        /* renamed from: a  reason: collision with root package name */
        f f2934a;

        /* renamed from: b  reason: collision with root package name */
        RecyclerView f2935b;

        /* renamed from: c  reason: collision with root package name */
        private final v.b f2936c;

        /* renamed from: d  reason: collision with root package name */
        private final v.b f2937d;

        /* renamed from: e  reason: collision with root package name */
        v f2938e;

        /* renamed from: f  reason: collision with root package name */
        v f2939f;

        /* renamed from: g  reason: collision with root package name */
        a0 f2940g;

        /* renamed from: h  reason: collision with root package name */
        boolean f2941h = false;

        /* renamed from: i  reason: collision with root package name */
        boolean f2942i = false;

        /* renamed from: j  reason: collision with root package name */
        boolean f2943j = false;

        /* renamed from: k  reason: collision with root package name */
        private boolean f2944k = true;

        /* renamed from: l  reason: collision with root package name */
        private boolean f2945l = true;

        /* renamed from: m  reason: collision with root package name */
        int f2946m;

        /* renamed from: n  reason: collision with root package name */
        boolean f2947n;

        /* renamed from: o  reason: collision with root package name */
        private int f2948o;

        /* renamed from: p  reason: collision with root package name */
        private int f2949p;

        /* renamed from: q  reason: collision with root package name */
        private int f2950q;

        /* renamed from: r  reason: collision with root package name */
        private int f2951r;

        /* loaded from: classes.dex */
        class a implements v.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.v.b
            public View a(int i8) {
                return p.this.I(i8);
            }

            @Override // androidx.recyclerview.widget.v.b
            public int b() {
                return p.this.o0() - p.this.f0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int c() {
                return p.this.e0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int d(View view) {
                return p.this.T(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.v.b
            public int e(View view) {
                return p.this.Q(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).leftMargin;
            }
        }

        /* loaded from: classes.dex */
        class b implements v.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.v.b
            public View a(int i8) {
                return p.this.I(i8);
            }

            @Override // androidx.recyclerview.widget.v.b
            public int b() {
                return p.this.W() - p.this.d0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int c() {
                return p.this.g0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int d(View view) {
                return p.this.O(view) + ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.v.b
            public int e(View view) {
                return p.this.U(view) - ((ViewGroup.MarginLayoutParams) ((q) view.getLayoutParams())).topMargin;
            }
        }

        /* loaded from: classes.dex */
        public interface c {
            void a(int i8, int i9);
        }

        /* loaded from: classes.dex */
        public static class d {

            /* renamed from: a  reason: collision with root package name */
            public int f2954a;

            /* renamed from: b  reason: collision with root package name */
            public int f2955b;

            /* renamed from: c  reason: collision with root package name */
            public boolean f2956c;

            /* renamed from: d  reason: collision with root package name */
            public boolean f2957d;
        }

        public p() {
            a aVar = new a();
            this.f2936c = aVar;
            b bVar = new b();
            this.f2937d = bVar;
            this.f2938e = new v(aVar);
            this.f2939f = new v(bVar);
        }

        /* WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
            if (r5 == 1073741824) goto L_0x0021;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static int K(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L_0x001a
                if (r7 < 0) goto L_0x0011
                goto L_0x001c
            L_0x0011:
                if (r7 != r1) goto L_0x002f
                if (r5 == r2) goto L_0x0021
                if (r5 == 0) goto L_0x002f
                if (r5 == r3) goto L_0x0021
                goto L_0x002f
            L_0x001a:
                if (r7 < 0) goto L_0x001f
            L_0x001c:
                r5 = 1073741824(0x40000000, float:2.0)
                goto L_0x0031
            L_0x001f:
                if (r7 != r1) goto L_0x0023
            L_0x0021:
                r7 = r4
                goto L_0x0031
            L_0x0023:
                if (r7 != r0) goto L_0x002f
                if (r5 == r2) goto L_0x002c
                if (r5 != r3) goto L_0x002a
                goto L_0x002c
            L_0x002a:
                r5 = 0
                goto L_0x0021
            L_0x002c:
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                goto L_0x0021
            L_0x002f:
                r5 = 0
                r7 = 0
            L_0x0031:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.p.K(int, int, int, int, boolean):int");
        }

        private int[] L(View view, Rect rect) {
            int[] iArr = new int[2];
            int e02 = e0();
            int g02 = g0();
            int o02 = o0() - f0();
            int W = W() - d0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i8 = left - e02;
            int min = Math.min(0, i8);
            int i9 = top - g02;
            int min2 = Math.min(0, i9);
            int i10 = width - o02;
            min = Math.max(0, i10);
            int max = Math.max(0, height - W);
            if (Z() == 1) {
                if (min == 0) {
                    min = Math.max(min, i10);
                }
            } else if (min == 0) {
                min = Math.min(i8, min);
            }
            if (min2 == 0) {
                min2 = Math.min(i9, max);
            }
            iArr[0] = min;
            iArr[1] = min2;
            return iArr;
        }

        private void f(View view, int i8, boolean z7) {
            e0 g02 = RecyclerView.g0(view);
            if (z7 || g02.x()) {
                this.f2935b.f2822h.b(g02);
            } else {
                this.f2935b.f2822h.p(g02);
            }
            q qVar = (q) view.getLayoutParams();
            if (g02.N() || g02.y()) {
                if (g02.y()) {
                    g02.M();
                } else {
                    g02.e();
                }
                this.f2934a.c(view, i8, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f2935b) {
                int m8 = this.f2934a.m(view);
                if (i8 == -1) {
                    i8 = this.f2934a.g();
                }
                if (m8 == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f2935b.indexOfChild(view) + this.f2935b.Q());
                } else if (m8 != i8) {
                    this.f2935b.f2845x.B0(m8, i8);
                }
            } else {
                this.f2934a.a(view, i8, false);
                qVar.f2960c = true;
                a0 a0Var = this.f2940g;
                if (a0Var != null && a0Var.h()) {
                    this.f2940g.k(view);
                }
            }
            if (qVar.f2961d) {
                g02.f2895a.invalidate();
                qVar.f2961d = false;
            }
        }

        public static d i0(Context context, AttributeSet attributeSet, int i8, int i9) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s0.c.f9875f, i8, i9);
            dVar.f2954a = obtainStyledAttributes.getInt(s0.c.f9876g, 1);
            dVar.f2955b = obtainStyledAttributes.getInt(s0.c.f9886q, 1);
            dVar.f2956c = obtainStyledAttributes.getBoolean(s0.c.f9885p, false);
            dVar.f2957d = obtainStyledAttributes.getBoolean(s0.c.f9887r, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static int n(int i8, int i9, int i10) {
            int mode = View.MeasureSpec.getMode(i8);
            int size = View.MeasureSpec.getSize(i8);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i9, i10) : size : Math.min(size, Math.max(i9, i10));
        }

        private boolean t0(RecyclerView recyclerView, int i8, int i9) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int e02 = e0();
            int g02 = g0();
            int o02 = o0() - f0();
            int W = W() - d0();
            Rect rect = this.f2935b.f2830m;
            P(focusedChild, rect);
            return rect.left - i8 < o02 && rect.right - i8 > e02 && rect.top - i9 < W && rect.bottom - i9 > g02;
        }

        private void v1(w wVar, int i8, View view) {
            e0 g02 = RecyclerView.g0(view);
            if (!g02.L()) {
                if (!g02.v() || g02.x() || this.f2935b.f2837q.k()) {
                    x(i8);
                    wVar.D(view);
                    this.f2935b.f2822h.k(g02);
                    return;
                }
                q1(i8);
                wVar.C(g02);
            }
        }

        private static boolean w0(int i8, int i9, int i10) {
            int mode = View.MeasureSpec.getMode(i9);
            int size = View.MeasureSpec.getSize(i9);
            if (i10 > 0 && i8 != i10) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i8;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i8;
            }
            return true;
        }

        private void y(int i8, View view) {
            this.f2934a.d(i8);
        }

        void A(RecyclerView recyclerView, w wVar) {
            this.f2942i = false;
            I0(recyclerView, wVar);
        }

        public void A0(View view, int i8, int i9) {
            q qVar = (q) view.getLayoutParams();
            Rect k02 = this.f2935b.k0(view);
            int i10 = i8 + k02.left + k02.right;
            int i11 = i9 + k02.top + k02.bottom;
            int K = K(o0(), p0(), e0() + f0() + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin + i10, ((ViewGroup.MarginLayoutParams) qVar).width, k());
            int K2 = K(W(), X(), g0() + d0() + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin + i11, ((ViewGroup.MarginLayoutParams) qVar).height, l());
            if (F1(view, K, K2, qVar)) {
                view.measure(K, K2);
            }
        }

        void A1(int i8, int i9) {
            this.f2950q = View.MeasureSpec.getSize(i8);
            int mode = View.MeasureSpec.getMode(i8);
            this.f2948o = mode;
            if (mode == 0 && !RecyclerView.U1) {
                this.f2950q = 0;
            }
            this.f2951r = View.MeasureSpec.getSize(i9);
            int mode2 = View.MeasureSpec.getMode(i9);
            this.f2949p = mode2;
            if (mode2 == 0 && !RecyclerView.U1) {
                this.f2951r = 0;
            }
        }

        public View B(View view) {
            View S;
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView == null || (S = recyclerView.S(view)) == null || this.f2934a.n(S)) {
                return null;
            }
            return S;
        }

        public void B0(int i8, int i9) {
            View I = I(i8);
            if (I != null) {
                x(i8);
                h(I, i9);
                return;
            }
            throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i8 + this.f2935b.toString());
        }

        public void B1(int i8, int i9) {
            this.f2935b.setMeasuredDimension(i8, i9);
        }

        public View C(int i8) {
            int J = J();
            for (int i9 = 0; i9 < J; i9++) {
                View I = I(i9);
                e0 g02 = RecyclerView.g0(I);
                if (g02 != null && g02.o() == i8 && !g02.L() && (this.f2935b.f2848y1.e() || !g02.x())) {
                    return I;
                }
            }
            return null;
        }

        public void C0(int i8) {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                recyclerView.A0(i8);
            }
        }

        public void C1(Rect rect, int i8, int i9) {
            B1(n(i8, rect.width() + e0() + f0(), c0()), n(i9, rect.height() + g0() + d0(), b0()));
        }

        public abstract q D();

        public void D0(int i8) {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                recyclerView.B0(i8);
            }
        }

        void D1(int i8, int i9) {
            int J = J();
            if (J == 0) {
                this.f2935b.x(i8, i9);
                return;
            }
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MAX_VALUE;
            int i13 = Integer.MAX_VALUE;
            for (int i14 = 0; i14 < J; i14++) {
                View I = I(i14);
                Rect rect = this.f2935b.f2830m;
                P(I, rect);
                int i15 = rect.left;
                if (i15 < i12) {
                    i12 = i15;
                }
                int i16 = rect.right;
                if (i16 > i10) {
                    i10 = i16;
                }
                int i17 = rect.top;
                if (i17 < i13) {
                    i13 = i17;
                }
                int i18 = rect.bottom;
                if (i18 > i11) {
                    i11 = i18;
                }
            }
            this.f2935b.f2830m.set(i12, i13, i10, i11);
            C1(this.f2935b.f2830m, i8, i9);
        }

        public q E(Context context, AttributeSet attributeSet) {
            return new q(context, attributeSet);
        }

        public void E0(h hVar, h hVar2) {
        }

        void E1(RecyclerView recyclerView) {
            int i8;
            if (recyclerView == null) {
                this.f2935b = null;
                this.f2934a = null;
                i8 = 0;
                this.f2950q = 0;
            } else {
                this.f2935b = recyclerView;
                this.f2934a = recyclerView.f2820g;
                this.f2950q = recyclerView.getWidth();
                i8 = recyclerView.getHeight();
            }
            this.f2951r = i8;
            this.f2948o = 1073741824;
            this.f2949p = 1073741824;
        }

        public q F(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof q ? new q((q) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new q((ViewGroup.MarginLayoutParams) layoutParams) : new q(layoutParams);
        }

        public boolean F0(RecyclerView recyclerView, ArrayList<View> arrayList, int i8, int i9) {
            return false;
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean F1(View view, int i8, int i9, q qVar) {
            return view.isLayoutRequested() || !this.f2944k || !w0(view.getWidth(), i8, ((ViewGroup.MarginLayoutParams) qVar).width) || !w0(view.getHeight(), i9, ((ViewGroup.MarginLayoutParams) qVar).height);
        }

        public int G() {
            return -1;
        }

        public void G0(RecyclerView recyclerView) {
        }

        boolean G1() {
            return false;
        }

        public int H(View view) {
            return ((q) view.getLayoutParams()).f2959b.bottom;
        }

        @Deprecated
        public void H0(RecyclerView recyclerView) {
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean H1(View view, int i8, int i9, q qVar) {
            return !this.f2944k || !w0(view.getMeasuredWidth(), i8, ((ViewGroup.MarginLayoutParams) qVar).width) || !w0(view.getMeasuredHeight(), i9, ((ViewGroup.MarginLayoutParams) qVar).height);
        }

        public View I(int i8) {
            f fVar = this.f2934a;
            if (fVar != null) {
                return fVar.f(i8);
            }
            return null;
        }

        public void I0(RecyclerView recyclerView, w wVar) {
            H0(recyclerView);
        }

        public void I1(RecyclerView recyclerView, b0 b0Var, int i8) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int J() {
            f fVar = this.f2934a;
            if (fVar != null) {
                return fVar.g();
            }
            return 0;
        }

        public View J0(View view, int i8, w wVar, b0 b0Var) {
            return null;
        }

        public void J1(a0 a0Var) {
            a0 a0Var2 = this.f2940g;
            if (!(a0Var2 == null || a0Var == a0Var2 || !a0Var2.h())) {
                this.f2940g.r();
            }
            this.f2940g = a0Var;
            a0Var.q(this.f2935b, this);
        }

        public void K0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f2935b;
            L0(recyclerView.f2813c, recyclerView.f2848y1, accessibilityEvent);
        }

        void K1() {
            a0 a0Var = this.f2940g;
            if (a0Var != null) {
                a0Var.r();
            }
        }

        public void L0(w wVar, b0 b0Var, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z7 = true;
                if (!recyclerView.canScrollVertically(1) && !this.f2935b.canScrollVertically(-1) && !this.f2935b.canScrollHorizontally(-1) && !this.f2935b.canScrollHorizontally(1)) {
                    z7 = false;
                }
                accessibilityEvent.setScrollable(z7);
                h hVar = this.f2935b.f2837q;
                if (hVar != null) {
                    accessibilityEvent.setItemCount(hVar.g());
                }
            }
        }

        public boolean L1() {
            return false;
        }

        public boolean M() {
            RecyclerView recyclerView = this.f2935b;
            return recyclerView != null && recyclerView.f2825j;
        }

        public void M0(w wVar, b0 b0Var, f0.c cVar) {
            if (this.f2935b.canScrollVertically(-1) || this.f2935b.canScrollHorizontally(-1)) {
                cVar.a(8192);
                cVar.q0(true);
            }
            if (this.f2935b.canScrollVertically(1) || this.f2935b.canScrollHorizontally(1)) {
                cVar.a(4096);
                cVar.q0(true);
            }
            cVar.Z(c.b.a(k0(wVar, b0Var), N(wVar, b0Var), v0(wVar, b0Var), l0(wVar, b0Var)));
        }

        public int N(w wVar, b0 b0Var) {
            return -1;
        }

        /* INFO: Access modifiers changed from: package-private */
        public void N0(f0.c cVar) {
            RecyclerView recyclerView = this.f2935b;
            M0(recyclerView.f2813c, recyclerView.f2848y1, cVar);
        }

        public int O(View view) {
            return view.getBottom() + H(view);
        }

        /* INFO: Access modifiers changed from: package-private */
        public void O0(View view, f0.c cVar) {
            e0 g02 = RecyclerView.g0(view);
            if (g02 != null && !g02.x() && !this.f2934a.n(g02.f2895a)) {
                RecyclerView recyclerView = this.f2935b;
                P0(recyclerView.f2813c, recyclerView.f2848y1, view, cVar);
            }
        }

        public void P(View view, Rect rect) {
            RecyclerView.h0(view, rect);
        }

        public void P0(w wVar, b0 b0Var, View view, f0.c cVar) {
        }

        public int Q(View view) {
            return view.getLeft() - a0(view);
        }

        public View Q0(View view, int i8) {
            return null;
        }

        public int R(View view) {
            Rect rect = ((q) view.getLayoutParams()).f2959b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void R0(RecyclerView recyclerView, int i8, int i9) {
        }

        public int S(View view) {
            Rect rect = ((q) view.getLayoutParams()).f2959b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void S0(RecyclerView recyclerView) {
        }

        public int T(View view) {
            return view.getRight() + j0(view);
        }

        public void T0(RecyclerView recyclerView, int i8, int i9, int i10) {
        }

        public int U(View view) {
            return view.getTop() - m0(view);
        }

        public void U0(RecyclerView recyclerView, int i8, int i9) {
        }

        public View V() {
            View focusedChild;
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f2934a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void V0(RecyclerView recyclerView, int i8, int i9) {
        }

        public int W() {
            return this.f2951r;
        }

        public void W0(RecyclerView recyclerView, int i8, int i9, Object obj) {
            V0(recyclerView, i8, i9);
        }

        public int X() {
            return this.f2949p;
        }

        public void X0(w wVar, b0 b0Var) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int Y() {
            RecyclerView recyclerView = this.f2935b;
            h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.g();
            }
            return 0;
        }

        public void Y0(b0 b0Var) {
        }

        public int Z() {
            return androidx.core.view.a0.F(this.f2935b);
        }

        public void Z0(w wVar, b0 b0Var, int i8, int i9) {
            this.f2935b.x(i8, i9);
        }

        public int a0(View view) {
            return ((q) view.getLayoutParams()).f2959b.left;
        }

        @Deprecated
        public boolean a1(RecyclerView recyclerView, View view, View view2) {
            return x0() || recyclerView.u0();
        }

        public void b(View view) {
            c(view, -1);
        }

        public int b0() {
            return androidx.core.view.a0.H(this.f2935b);
        }

        public boolean b1(RecyclerView recyclerView, b0 b0Var, View view, View view2) {
            return a1(recyclerView, view, view2);
        }

        public void c(View view, int i8) {
            f(view, i8, true);
        }

        public int c0() {
            return androidx.core.view.a0.I(this.f2935b);
        }

        public void c1(Parcelable parcelable) {
        }

        public void d(View view) {
            e(view, -1);
        }

        public int d0() {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public Parcelable d1() {
            return null;
        }

        public void e(View view, int i8) {
            f(view, i8, false);
        }

        public int e0() {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void e1(int i8) {
        }

        public int f0() {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void f1(a0 a0Var) {
            if (this.f2940g == a0Var) {
                this.f2940g = null;
            }
        }

        public void g(String str) {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                recyclerView.p(str);
            }
        }

        public int g0() {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean g1(int i8, Bundle bundle) {
            RecyclerView recyclerView = this.f2935b;
            return h1(recyclerView.f2813c, recyclerView.f2848y1, i8, bundle);
        }

        public void h(View view, int i8) {
            i(view, i8, (q) view.getLayoutParams());
        }

        public int h0(View view) {
            return ((q) view.getLayoutParams()).a();
        }

        public boolean h1(w wVar, b0 b0Var, int i8, Bundle bundle) {
            int i9;
            int i10;
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView == null) {
                return false;
            }
            if (i8 == 4096) {
                i9 = recyclerView.canScrollVertically(1) ? (W() - g0()) - d0() : 0;
                if (this.f2935b.canScrollHorizontally(1)) {
                    i10 = (o0() - e0()) - f0();
                }
                i10 = 0;
            } else if (i8 != 8192) {
                i10 = 0;
                i9 = 0;
            } else {
                i9 = recyclerView.canScrollVertically(-1) ? -((W() - g0()) - d0()) : 0;
                if (this.f2935b.canScrollHorizontally(-1)) {
                    i10 = -((o0() - e0()) - f0());
                }
                i10 = 0;
            }
            if (i9 == 0 && i10 == 0) {
                return false;
            }
            this.f2935b.p1(i10, i9, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void i(View view, int i8, q qVar) {
            e0 g02 = RecyclerView.g0(view);
            if (g02.x()) {
                this.f2935b.f2822h.b(g02);
            } else {
                this.f2935b.f2822h.p(g02);
            }
            this.f2934a.c(view, i8, qVar, g02.x());
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean i1(View view, int i8, Bundle bundle) {
            RecyclerView recyclerView = this.f2935b;
            return j1(recyclerView.f2813c, recyclerView.f2848y1, view, i8, bundle);
        }

        public void j(View view, Rect rect) {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.k0(view));
            }
        }

        public int j0(View view) {
            return ((q) view.getLayoutParams()).f2959b.right;
        }

        public boolean j1(w wVar, b0 b0Var, View view, int i8, Bundle bundle) {
            return false;
        }

        public boolean k() {
            return false;
        }

        public int k0(w wVar, b0 b0Var) {
            return -1;
        }

        public void k1(w wVar) {
            for (int J = J() - 1; J >= 0; J--) {
                if (!RecyclerView.g0(I(J)).L()) {
                    n1(J, wVar);
                }
            }
        }

        public boolean l() {
            return false;
        }

        public int l0(w wVar, b0 b0Var) {
            return 0;
        }

        void l1(w wVar) {
            int j8 = wVar.j();
            for (int i8 = j8 - 1; i8 >= 0; i8--) {
                View n8 = wVar.n(i8);
                e0 g02 = RecyclerView.g0(n8);
                if (!g02.L()) {
                    g02.I(false);
                    if (g02.z()) {
                        this.f2935b.removeDetachedView(n8, false);
                    }
                    m mVar = this.f2935b.f2821g1;
                    if (mVar != null) {
                        mVar.j(g02);
                    }
                    g02.I(true);
                    wVar.y(n8);
                }
            }
            wVar.e();
            if (j8 > 0) {
                this.f2935b.invalidate();
            }
        }

        public boolean m(q qVar) {
            return qVar != null;
        }

        public int m0(View view) {
            return ((q) view.getLayoutParams()).f2959b.top;
        }

        public void m1(View view, w wVar) {
            p1(view);
            wVar.B(view);
        }

        public void n0(View view, boolean z7, Rect rect) {
            Matrix matrix;
            if (z7) {
                Rect rect2 = ((q) view.getLayoutParams()).f2959b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (!(this.f2935b == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
                RectF rectF = this.f2935b.f2835p;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void n1(int i8, w wVar) {
            View I = I(i8);
            q1(i8);
            wVar.B(I);
        }

        public void o(int i8, int i9, b0 b0Var, c cVar) {
        }

        public int o0() {
            return this.f2950q;
        }

        public boolean o1(Runnable runnable) {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void p(int i8, c cVar) {
        }

        public int p0() {
            return this.f2948o;
        }

        public void p1(View view) {
            this.f2934a.p(view);
        }

        public int q(b0 b0Var) {
            return 0;
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean q0() {
            int J = J();
            for (int i8 = 0; i8 < J; i8++) {
                ViewGroup.LayoutParams layoutParams = I(i8).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void q1(int i8) {
            if (I(i8) != null) {
                this.f2934a.q(i8);
            }
        }

        public int r(b0 b0Var) {
            return 0;
        }

        public boolean r0() {
            return this.f2942i;
        }

        public boolean r1(RecyclerView recyclerView, View view, Rect rect, boolean z7) {
            return s1(recyclerView, view, rect, z7, false);
        }

        public int s(b0 b0Var) {
            return 0;
        }

        public boolean s0() {
            return this.f2943j;
        }

        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z7, boolean z8) {
            int[] L = L(view, rect);
            int i8 = L[0];
            int i9 = L[1];
            if ((z8 && !t0(recyclerView, i8, i9)) || (i8 == 0 && i9 == 0)) {
                return false;
            }
            if (z7) {
                recyclerView.scrollBy(i8, i9);
            } else {
                recyclerView.m1(i8, i9);
            }
            return true;
        }

        public int t(b0 b0Var) {
            return 0;
        }

        public void t1() {
            RecyclerView recyclerView = this.f2935b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int u(b0 b0Var) {
            return 0;
        }

        public final boolean u0() {
            return this.f2945l;
        }

        public void u1() {
            this.f2941h = true;
        }

        public int v(b0 b0Var) {
            return 0;
        }

        public boolean v0(w wVar, b0 b0Var) {
            return false;
        }

        public void w(w wVar) {
            for (int J = J() - 1; J >= 0; J--) {
                v1(wVar, J, I(J));
            }
        }

        public int w1(int i8, w wVar, b0 b0Var) {
            return 0;
        }

        public void x(int i8) {
            y(i8, I(i8));
        }

        public boolean x0() {
            a0 a0Var = this.f2940g;
            return a0Var != null && a0Var.h();
        }

        public void x1(int i8) {
        }

        public boolean y0(View view, boolean z7, boolean z8) {
            boolean z9 = this.f2938e.b(view, 24579) && this.f2939f.b(view, 24579);
            return z7 ? z9 : !z9;
        }

        public int y1(int i8, w wVar, b0 b0Var) {
            return 0;
        }

        void z(RecyclerView recyclerView) {
            this.f2942i = true;
            G0(recyclerView);
        }

        public void z0(View view, int i8, int i9, int i10, int i11) {
            q qVar = (q) view.getLayoutParams();
            Rect rect = qVar.f2959b;
            view.layout(i8 + rect.left + ((ViewGroup.MarginLayoutParams) qVar).leftMargin, i9 + rect.top + ((ViewGroup.MarginLayoutParams) qVar).topMargin, (i10 - rect.right) - ((ViewGroup.MarginLayoutParams) qVar).rightMargin, (i11 - rect.bottom) - ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
        }

        void z1(RecyclerView recyclerView) {
            A1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }
    }

    /* loaded from: classes.dex */
    public static class q extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        e0 f2958a;

        /* renamed from: b  reason: collision with root package name */
        final Rect f2959b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        boolean f2960c = true;

        /* renamed from: d  reason: collision with root package name */
        boolean f2961d = false;

        public q(int i8, int i9) {
            super(i8, i9);
        }

        public q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public q(q qVar) {
            super((ViewGroup.LayoutParams) qVar);
        }

        public int a() {
            return this.f2958a.o();
        }

        public boolean b() {
            return this.f2958a.A();
        }

        public boolean c() {
            return this.f2958a.x();
        }

        public boolean d() {
            return this.f2958a.v();
        }
    }

    /* loaded from: classes.dex */
    public interface r {
        void a(View view);

        void b(View view);
    }

    /* loaded from: classes.dex */
    public static abstract class s {
        public abstract boolean a(int i8, int i9);
    }

    /* loaded from: classes.dex */
    public interface t {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z7);
    }

    /* loaded from: classes.dex */
    public static abstract class u {
        public void a(RecyclerView recyclerView, int i8) {
        }

        public void b(RecyclerView recyclerView, int i8, int i9) {
        }
    }

    /* loaded from: classes.dex */
    public static class v {

        /* renamed from: a  reason: collision with root package name */
        SparseArray<a> f2962a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private int f2963b = 0;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            final ArrayList<e0> f2964a = new ArrayList<>();

            /* renamed from: b  reason: collision with root package name */
            int f2965b = 5;

            /* renamed from: c  reason: collision with root package name */
            long f2966c = 0;

            /* renamed from: d  reason: collision with root package name */
            long f2967d = 0;

            a() {
            }
        }

        private a g(int i8) {
            a aVar = this.f2962a.get(i8);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f2962a.put(i8, aVar2);
            return aVar2;
        }

        void a() {
            this.f2963b++;
        }

        public void b() {
            for (int i8 = 0; i8 < this.f2962a.size(); i8++) {
                this.f2962a.valueAt(i8).f2964a.clear();
            }
        }

        void c() {
            this.f2963b--;
        }

        void d(int i8, long j8) {
            a g8 = g(i8);
            g8.f2967d = j(g8.f2967d, j8);
        }

        void e(int i8, long j8) {
            a g8 = g(i8);
            g8.f2966c = j(g8.f2966c, j8);
        }

        public e0 f(int i8) {
            a aVar = this.f2962a.get(i8);
            if (aVar == null || aVar.f2964a.isEmpty()) {
                return null;
            }
            ArrayList<e0> arrayList = aVar.f2964a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).t()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void h(h hVar, h hVar2, boolean z7) {
            if (hVar != null) {
                c();
            }
            if (!z7 && this.f2963b == 0) {
                b();
            }
            if (hVar2 != null) {
                a();
            }
        }

        public void i(e0 e0Var) {
            int n8 = e0Var.n();
            ArrayList<e0> arrayList = g(n8).f2964a;
            if (this.f2962a.get(n8).f2965b > arrayList.size()) {
                e0Var.F();
                arrayList.add(e0Var);
            }
        }

        long j(long j8, long j9) {
            return j8 == 0 ? j9 : ((j8 / 4) * 3) + (j9 / 4);
        }

        boolean k(int i8, long j8, long j9) {
            long j10 = g(i8).f2967d;
            return j10 == 0 || j8 + j10 < j9;
        }

        boolean l(int i8, long j8, long j9) {
            long j10 = g(i8).f2966c;
            return j10 == 0 || j8 + j10 < j9;
        }
    }

    /* loaded from: classes.dex */
    public final class w {

        /* renamed from: a  reason: collision with root package name */
        final ArrayList<e0> f2968a;

        /* renamed from: d  reason: collision with root package name */
        private final List<e0> f2971d;

        /* renamed from: g  reason: collision with root package name */
        v f2974g;

        /* renamed from: b  reason: collision with root package name */
        ArrayList<e0> f2969b = null;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<e0> f2970c = new ArrayList<>();

        /* renamed from: e  reason: collision with root package name */
        private int f2972e = 2;

        /* renamed from: f  reason: collision with root package name */
        int f2973f = 2;

        public w() {
            ArrayList<e0> arrayList = new ArrayList<>();
            this.f2968a = arrayList;
            this.f2971d = Collections.unmodifiableList(arrayList);
        }

        private boolean H(e0 e0Var, int i8, int i9, long j8) {
            e0Var.f2913s = null;
            e0Var.f2912r = RecyclerView.this;
            int n8 = e0Var.n();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j8 != Long.MAX_VALUE && !this.f2974g.k(n8, nanoTime, j8)) {
                return false;
            }
            RecyclerView.this.f2837q.c(e0Var, i8);
            this.f2974g.d(e0Var.n(), RecyclerView.this.getNanoTime() - nanoTime);
            b(e0Var);
            if (!RecyclerView.this.f2848y1.e()) {
                return true;
            }
            e0Var.f2901g = i9;
            return true;
        }

        private void b(e0 e0Var) {
            if (RecyclerView.this.t0()) {
                View view = e0Var.f2895a;
                if (androidx.core.view.a0.D(view) == 0) {
                    androidx.core.view.a0.D0(view, 1);
                }
                r rVar = RecyclerView.this.F1;
                if (rVar != null) {
                    androidx.core.view.a n8 = rVar.n();
                    if (n8 instanceof r.a) {
                        ((r.a) n8).o(view);
                    }
                    androidx.core.view.a0.t0(view, n8);
                }
            }
        }

        private void q(ViewGroup viewGroup, boolean z7) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z7) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                    return;
                }
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }

        private void r(e0 e0Var) {
            View view = e0Var.f2895a;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i8) {
            a(this.f2970c.get(i8), true);
            this.f2970c.remove(i8);
        }

        public void B(View view) {
            e0 g02 = RecyclerView.g0(view);
            if (g02.z()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (g02.y()) {
                g02.M();
            } else if (g02.N()) {
                g02.e();
            }
            C(g02);
            if (RecyclerView.this.f2821g1 != null && !g02.w()) {
                RecyclerView.this.f2821g1.j(g02);
            }
        }

        void C(e0 e0Var) {
            boolean z7;
            boolean z8 = false;
            boolean z9 = true;
            if (e0Var.y() || e0Var.f2895a.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(e0Var.y());
                sb.append(" isAttached:");
                if (e0Var.f2895a.getParent() != null) {
                    z8 = true;
                }
                sb.append(z8);
                sb.append(RecyclerView.this.Q());
                throw new IllegalArgumentException(sb.toString());
            } else if (e0Var.z()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + e0Var + RecyclerView.this.Q());
            } else if (!e0Var.L()) {
                boolean h8 = e0Var.h();
                h hVar = RecyclerView.this.f2837q;
                if ((hVar != null && h8 && hVar.x(e0Var)) || e0Var.w()) {
                    if (this.f2973f <= 0 || e0Var.r(526)) {
                        z7 = false;
                    } else {
                        int size = this.f2970c.size();
                        if (size >= this.f2973f && size > 0) {
                            A(0);
                            size--;
                        }
                        if (RecyclerView.W1 && size > 0 && !RecyclerView.this.f2846x1.d(e0Var.f2897c)) {
                            int i8 = size - 1;
                            while (i8 >= 0) {
                                if (!RecyclerView.this.f2846x1.d(this.f2970c.get(i8).f2897c)) {
                                    break;
                                }
                                i8--;
                            }
                            size = i8 + 1;
                        }
                        this.f2970c.add(size, e0Var);
                        z7 = true;
                    }
                    if (!z7) {
                        a(e0Var, true);
                        z8 = z7;
                        RecyclerView.this.f2822h.q(e0Var);
                        if (!z8 && !z9 && h8) {
                            e0Var.f2913s = null;
                            e0Var.f2912r = null;
                            return;
                        }
                        return;
                    }
                    z8 = z7;
                }
                z9 = false;
                RecyclerView.this.f2822h.q(e0Var);
                if (!z8) {
                }
            } else {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.Q());
            }
        }

        void D(View view) {
            ArrayList<e0> arrayList;
            e0 g02 = RecyclerView.g0(view);
            if (!g02.r(12) && g02.A() && !RecyclerView.this.q(g02)) {
                if (this.f2969b == null) {
                    this.f2969b = new ArrayList<>();
                }
                g02.J(this, true);
                arrayList = this.f2969b;
            } else if (!g02.v() || g02.x() || RecyclerView.this.f2837q.k()) {
                g02.J(this, false);
                arrayList = this.f2968a;
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.Q());
            }
            arrayList.add(g02);
        }

        void E(v vVar) {
            v vVar2 = this.f2974g;
            if (vVar2 != null) {
                vVar2.c();
            }
            this.f2974g = vVar;
            if (vVar != null && RecyclerView.this.getAdapter() != null) {
                this.f2974g.a();
            }
        }

        void F(c0 c0Var) {
        }

        public void G(int i8) {
            this.f2972e = i8;
            K();
        }

        /* INFO: Access modifiers changed from: package-private */
        /* WARN: Removed duplicated region for block: B:18:0x0037  */
        /* WARN: Removed duplicated region for block: B:27:0x005c  */
        /* WARN: Removed duplicated region for block: B:29:0x005f  */
        /* WARN: Removed duplicated region for block: B:62:0x0130  */
        /* WARN: Removed duplicated region for block: B:68:0x014d  */
        /* WARN: Removed duplicated region for block: B:71:0x0170  */
        /* WARN: Removed duplicated region for block: B:76:0x017f  */
        /* WARN: Removed duplicated region for block: B:84:0x01a9  */
        /* WARN: Removed duplicated region for block: B:86:0x01b7  */
        /* WARN: Removed duplicated region for block: B:92:0x01cc A[ADDED_TO_REGION] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public androidx.recyclerview.widget.RecyclerView.e0 I(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 523
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.w.I(int, boolean, long):androidx.recyclerview.widget.RecyclerView$e0");
        }

        void J(e0 e0Var) {
            (e0Var.f2909o ? this.f2969b : this.f2968a).remove(e0Var);
            e0Var.f2908n = null;
            e0Var.f2909o = false;
            e0Var.e();
        }

        /* INFO: Access modifiers changed from: package-private */
        public void K() {
            p pVar = RecyclerView.this.f2845x;
            this.f2973f = this.f2972e + (pVar != null ? pVar.f2946m : 0);
            for (int size = this.f2970c.size() - 1; size >= 0 && this.f2970c.size() > this.f2973f; size--) {
                A(size);
            }
        }

        boolean L(e0 e0Var) {
            if (e0Var.x()) {
                return RecyclerView.this.f2848y1.e();
            }
            int i8 = e0Var.f2897c;
            if (i8 < 0 || i8 >= RecyclerView.this.f2837q.g()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + e0Var + RecyclerView.this.Q());
            } else if (RecyclerView.this.f2848y1.e() || RecyclerView.this.f2837q.i(e0Var.f2897c) == e0Var.n()) {
                return !RecyclerView.this.f2837q.k() || e0Var.m() == RecyclerView.this.f2837q.h(e0Var.f2897c);
            } else {
                return false;
            }
        }

        void M(int i8, int i9) {
            int i10;
            int i11 = i9 + i8;
            for (int size = this.f2970c.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f2970c.get(size);
                if (e0Var != null && (i10 = e0Var.f2897c) >= i8 && i10 < i11) {
                    e0Var.b(2);
                    A(size);
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public void a(e0 e0Var, boolean z7) {
            RecyclerView.s(e0Var);
            View view = e0Var.f2895a;
            r rVar = RecyclerView.this.F1;
            if (rVar != null) {
                androidx.core.view.a n8 = rVar.n();
                androidx.core.view.a0.t0(view, n8 instanceof r.a ? ((r.a) n8).n(view) : null);
            }
            if (z7) {
                g(e0Var);
            }
            e0Var.f2913s = null;
            e0Var.f2912r = null;
            i().i(e0Var);
        }

        public void c() {
            this.f2968a.clear();
            z();
        }

        void d() {
            int size = this.f2970c.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f2970c.get(i8).c();
            }
            int size2 = this.f2968a.size();
            for (int i9 = 0; i9 < size2; i9++) {
                this.f2968a.get(i9).c();
            }
            ArrayList<e0> arrayList = this.f2969b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    this.f2969b.get(i10).c();
                }
            }
        }

        void e() {
            this.f2968a.clear();
            ArrayList<e0> arrayList = this.f2969b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i8) {
            if (i8 >= 0 && i8 < RecyclerView.this.f2848y1.b()) {
                return !RecyclerView.this.f2848y1.e() ? i8 : RecyclerView.this.f2817e.m(i8);
            }
            throw new IndexOutOfBoundsException("invalid position " + i8 + ". State item count is " + RecyclerView.this.f2848y1.b() + RecyclerView.this.Q());
        }

        void g(e0 e0Var) {
            x xVar = RecyclerView.this.f2847y;
            if (xVar != null) {
                xVar.a(e0Var);
            }
            int size = RecyclerView.this.f2849z.size();
            for (int i8 = 0; i8 < size; i8++) {
                RecyclerView.this.f2849z.get(i8).a(e0Var);
            }
            h hVar = RecyclerView.this.f2837q;
            if (hVar != null) {
                hVar.A(e0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f2848y1 != null) {
                recyclerView.f2822h.q(e0Var);
            }
        }

        e0 h(int i8) {
            int size;
            int m8;
            ArrayList<e0> arrayList = this.f2969b;
            if (!(arrayList == null || (size = arrayList.size()) == 0)) {
                for (int i9 = 0; i9 < size; i9++) {
                    e0 e0Var = this.f2969b.get(i9);
                    if (!e0Var.N() && e0Var.o() == i8) {
                        e0Var.b(32);
                        return e0Var;
                    }
                }
                if (RecyclerView.this.f2837q.k() && (m8 = RecyclerView.this.f2817e.m(i8)) > 0 && m8 < RecyclerView.this.f2837q.g()) {
                    long h8 = RecyclerView.this.f2837q.h(m8);
                    for (int i10 = 0; i10 < size; i10++) {
                        e0 e0Var2 = this.f2969b.get(i10);
                        if (!e0Var2.N() && e0Var2.m() == h8) {
                            e0Var2.b(32);
                            return e0Var2;
                        }
                    }
                }
            }
            return null;
        }

        v i() {
            if (this.f2974g == null) {
                this.f2974g = new v();
            }
            return this.f2974g;
        }

        int j() {
            return this.f2968a.size();
        }

        public List<e0> k() {
            return this.f2971d;
        }

        e0 l(long j8, int i8, boolean z7) {
            for (int size = this.f2968a.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f2968a.get(size);
                if (e0Var.m() == j8 && !e0Var.N()) {
                    if (i8 == e0Var.n()) {
                        e0Var.b(32);
                        if (e0Var.x() && !RecyclerView.this.f2848y1.e()) {
                            e0Var.H(2, 14);
                        }
                        return e0Var;
                    } else if (!z7) {
                        this.f2968a.remove(size);
                        RecyclerView.this.removeDetachedView(e0Var.f2895a, false);
                        y(e0Var.f2895a);
                    }
                }
            }
            int size2 = this.f2970c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                e0 e0Var2 = this.f2970c.get(size2);
                if (e0Var2.m() == j8 && !e0Var2.t()) {
                    if (i8 == e0Var2.n()) {
                        if (!z7) {
                            this.f2970c.remove(size2);
                        }
                        return e0Var2;
                    } else if (!z7) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        e0 m(int i8, boolean z7) {
            View e8;
            int size = this.f2968a.size();
            for (int i9 = 0; i9 < size; i9++) {
                e0 e0Var = this.f2968a.get(i9);
                if (!e0Var.N() && e0Var.o() == i8 && !e0Var.v() && (RecyclerView.this.f2848y1.f2875h || !e0Var.x())) {
                    e0Var.b(32);
                    return e0Var;
                }
            }
            if (z7 || (e8 = RecyclerView.this.f2820g.e(i8)) == null) {
                int size2 = this.f2970c.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    e0 e0Var2 = this.f2970c.get(i10);
                    if (!e0Var2.v() && e0Var2.o() == i8 && !e0Var2.t()) {
                        if (!z7) {
                            this.f2970c.remove(i10);
                        }
                        return e0Var2;
                    }
                }
                return null;
            }
            e0 g02 = RecyclerView.g0(e8);
            RecyclerView.this.f2820g.s(e8);
            int m8 = RecyclerView.this.f2820g.m(e8);
            if (m8 != -1) {
                RecyclerView.this.f2820g.d(m8);
                D(e8);
                g02.b(8224);
                return g02;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + g02 + RecyclerView.this.Q());
        }

        View n(int i8) {
            return this.f2968a.get(i8).f2895a;
        }

        public View o(int i8) {
            return p(i8, false);
        }

        View p(int i8, boolean z7) {
            return I(i8, z7, Long.MAX_VALUE).f2895a;
        }

        void s() {
            int size = this.f2970c.size();
            for (int i8 = 0; i8 < size; i8++) {
                q qVar = (q) this.f2970c.get(i8).f2895a.getLayoutParams();
                if (qVar != null) {
                    qVar.f2960c = true;
                }
            }
        }

        void t() {
            int size = this.f2970c.size();
            for (int i8 = 0; i8 < size; i8++) {
                e0 e0Var = this.f2970c.get(i8);
                if (e0Var != null) {
                    e0Var.b(6);
                    e0Var.a(null);
                }
            }
            h hVar = RecyclerView.this.f2837q;
            if (hVar == null || !hVar.k()) {
                z();
            }
        }

        void u(int i8, int i9) {
            int size = this.f2970c.size();
            for (int i10 = 0; i10 < size; i10++) {
                e0 e0Var = this.f2970c.get(i10);
                if (e0Var != null && e0Var.f2897c >= i8) {
                    e0Var.C(i9, false);
                }
            }
        }

        void v(int i8, int i9) {
            int i10;
            int i11;
            int i12;
            int i13;
            if (i8 < i9) {
                i12 = -1;
                i11 = i8;
                i10 = i9;
            } else {
                i12 = 1;
                i10 = i8;
                i11 = i9;
            }
            int size = this.f2970c.size();
            for (int i14 = 0; i14 < size; i14++) {
                e0 e0Var = this.f2970c.get(i14);
                if (e0Var != null && (i13 = e0Var.f2897c) >= i11 && i13 <= i10) {
                    if (i13 == i8) {
                        e0Var.C(i9 - i8, false);
                    } else {
                        e0Var.C(i12, false);
                    }
                }
            }
        }

        void w(int i8, int i9, boolean z7) {
            int i10 = i8 + i9;
            for (int size = this.f2970c.size() - 1; size >= 0; size--) {
                e0 e0Var = this.f2970c.get(size);
                if (e0Var != null) {
                    int i11 = e0Var.f2897c;
                    if (i11 >= i10) {
                        e0Var.C(-i9, z7);
                    } else if (i11 >= i8) {
                        e0Var.b(8);
                        A(size);
                    }
                }
            }
        }

        void x(h hVar, h hVar2, boolean z7) {
            c();
            i().h(hVar, hVar2, z7);
        }

        void y(View view) {
            e0 g02 = RecyclerView.g0(view);
            g02.f2908n = null;
            g02.f2909o = false;
            g02.e();
            C(g02);
        }

        void z() {
            for (int size = this.f2970c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f2970c.clear();
            if (RecyclerView.W1) {
                RecyclerView.this.f2846x1.b();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface x {
        void a(e0 e0Var);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class y extends j {
        y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            RecyclerView.this.p(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f2848y1.f2874g = true;
            recyclerView.Q0(true);
            if (!RecyclerView.this.f2817e.p()) {
                RecyclerView.this.requestLayout();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i8, int i9, Object obj) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f2817e.r(i8, i9, obj)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i8, int i9) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f2817e.s(i8, i9)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i8, int i9, int i10) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f2817e.t(i8, i9, i10)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i8, int i9) {
            RecyclerView.this.p(null);
            if (RecyclerView.this.f2817e.u(i8, i9)) {
                g();
            }
        }

        void g() {
            if (RecyclerView.V1) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.M0 && recyclerView.L0) {
                    androidx.core.view.a0.k0(recyclerView, recyclerView.f2828l);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.U0 = true;
            recyclerView2.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    public static class z extends j0.a {
        public static final Parcelable.Creator<z> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        Parcelable f2977d;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<z> {
            a() {
            }

            /* renamed from: a */
            public z createFromParcel(Parcel parcel) {
                return new z(parcel, null);
            }

            /* renamed from: b */
            public z createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new z(parcel, classLoader);
            }

            /* renamed from: c */
            public z[] newArray(int i8) {
                return new z[i8];
            }
        }

        z(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2977d = parcel.readParcelable(classLoader == null ? p.class.getClassLoader() : classLoader);
        }

        z(Parcelable parcelable) {
            super(parcelable);
        }

        void s(z zVar) {
            this.f2977d = zVar.f2977d;
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeParcelable(this.f2977d, 0);
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        T1 = i8 == 18 || i8 == 19 || i8 == 20;
        U1 = i8 >= 23;
        V1 = i8 >= 16;
        W1 = i8 >= 21;
        X1 = i8 <= 15;
        Y1 = i8 <= 15;
        Class<?> cls = Integer.TYPE;
        Z1 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f2809a2 = new c();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, s0.a.a_res_0x7f040339);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f2810a = new y();
        this.f2813c = new w();
        this.f2822h = new w();
        this.f2828l = new a();
        this.f2830m = new Rect();
        this.f2832n = new Rect();
        this.f2835p = new RectF();
        this.f2849z = new ArrayList();
        this.H = new ArrayList<>();
        this.Q = new ArrayList<>();
        this.P0 = 0;
        this.X0 = false;
        this.Y0 = false;
        this.Z0 = 0;
        this.f2811a1 = 0;
        this.f2812b1 = new l();
        this.f2821g1 = new g();
        this.f2823h1 = 0;
        this.f2824i1 = -1;
        this.f2840s1 = Float.MIN_VALUE;
        this.f2841t1 = Float.MIN_VALUE;
        boolean z7 = true;
        this.f2842u1 = true;
        this.f2843v1 = new d0();
        this.f2846x1 = W1 ? new j.b() : null;
        this.f2848y1 = new b0();
        this.B1 = false;
        this.C1 = false;
        this.D1 = new n();
        this.E1 = false;
        this.H1 = new int[2];
        this.J1 = new int[2];
        this.K1 = new int[2];
        this.L1 = new int[2];
        this.M1 = new ArrayList();
        this.N1 = new b();
        this.P1 = 0;
        this.Q1 = 0;
        this.R1 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f2834o1 = viewConfiguration.getScaledTouchSlop();
        this.f2840s1 = androidx.core.view.c0.b(viewConfiguration, context);
        this.f2841t1 = androidx.core.view.c0.d(viewConfiguration, context);
        this.f2838q1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2839r1 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f2821g1.v(this.D1);
        o0();
        q0();
        p0();
        if (androidx.core.view.a0.D(this) == 0) {
            androidx.core.view.a0.D0(this, 1);
        }
        this.V0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new r(this));
        int[] iArr = s0.c.f9875f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i8, 0);
        androidx.core.view.a0.r0(this, context, iArr, attributeSet, obtainStyledAttributes, i8, 0);
        String string = obtainStyledAttributes.getString(s0.c.f9884o);
        if (obtainStyledAttributes.getInt(s0.c.f9878i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f2825j = obtainStyledAttributes.getBoolean(s0.c.f9877h, true);
        boolean z8 = obtainStyledAttributes.getBoolean(s0.c.f9879j, false);
        this.N0 = z8;
        if (z8) {
            r0((StateListDrawable) obtainStyledAttributes.getDrawable(s0.c.f9882m), obtainStyledAttributes.getDrawable(s0.c.f9883n), (StateListDrawable) obtainStyledAttributes.getDrawable(s0.c.f9880k), obtainStyledAttributes.getDrawable(s0.c.f9881l));
        }
        obtainStyledAttributes.recycle();
        w(context, string, attributeSet, i8, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            int[] iArr2 = S1;
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i8, 0);
            androidx.core.view.a0.r0(this, context, iArr2, attributeSet, obtainStyledAttributes2, i8, 0);
            z7 = obtainStyledAttributes2.getBoolean(0, true);
            obtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z7);
    }

    private void B() {
        int i8 = this.T0;
        this.T0 = 0;
        if (i8 != 0 && t0()) {
            AccessibilityEvent obtain = AccessibilityEvent.obtain();
            obtain.setEventType(2048);
            f0.b.b(obtain, i8);
            sendAccessibilityEventUnchecked(obtain);
        }
    }

    private void D() {
        boolean z7 = true;
        this.f2848y1.a(1);
        R(this.f2848y1);
        this.f2848y1.f2877j = false;
        r1();
        this.f2822h.f();
        H0();
        P0();
        e1();
        b0 b0Var = this.f2848y1;
        if (!b0Var.f2878k || !this.C1) {
            z7 = false;
        }
        b0Var.f2876i = z7;
        this.C1 = false;
        this.B1 = false;
        b0Var.f2875h = b0Var.f2879l;
        b0Var.f2873f = this.f2837q.g();
        V(this.H1);
        if (this.f2848y1.f2878k) {
            int g8 = this.f2820g.g();
            for (int i8 = 0; i8 < g8; i8++) {
                e0 g02 = g0(this.f2820g.f(i8));
                if (!g02.L() && (!g02.v() || this.f2837q.k())) {
                    this.f2822h.e(g02, this.f2821g1.t(this.f2848y1, g02, m.e(g02), g02.q()));
                    if (this.f2848y1.f2876i && g02.A() && !g02.x() && !g02.L() && !g02.v()) {
                        this.f2822h.c(d0(g02), g02);
                    }
                }
            }
        }
        if (this.f2848y1.f2879l) {
            f1();
            b0 b0Var2 = this.f2848y1;
            boolean z8 = b0Var2.f2874g;
            b0Var2.f2874g = false;
            this.f2845x.X0(this.f2813c, b0Var2);
            this.f2848y1.f2874g = z8;
            for (int i9 = 0; i9 < this.f2820g.g(); i9++) {
                e0 g03 = g0(this.f2820g.f(i9));
                if (!g03.L() && !this.f2822h.i(g03)) {
                    int e8 = m.e(g03);
                    boolean r8 = g03.r(8192);
                    if (!r8) {
                        e8 |= 4096;
                    }
                    m.c t8 = this.f2821g1.t(this.f2848y1, g03, e8, g03.q());
                    if (r8) {
                        S0(g03, t8);
                    } else {
                        this.f2822h.a(g03, t8);
                    }
                }
            }
        }
        t();
        I0();
        t1(false);
        this.f2848y1.f2872e = 2;
    }

    private void E() {
        r1();
        H0();
        this.f2848y1.a(6);
        this.f2817e.j();
        this.f2848y1.f2873f = this.f2837q.g();
        this.f2848y1.f2871d = 0;
        if (this.f2815d != null && this.f2837q.d()) {
            Parcelable parcelable = this.f2815d.f2977d;
            if (parcelable != null) {
                this.f2845x.c1(parcelable);
            }
            this.f2815d = null;
        }
        b0 b0Var = this.f2848y1;
        b0Var.f2875h = false;
        this.f2845x.X0(this.f2813c, b0Var);
        b0 b0Var2 = this.f2848y1;
        b0Var2.f2874g = false;
        b0Var2.f2878k = b0Var2.f2878k && this.f2821g1 != null;
        b0Var2.f2872e = 4;
        I0();
        t1(false);
    }

    private void F() {
        this.f2848y1.a(4);
        r1();
        H0();
        b0 b0Var = this.f2848y1;
        b0Var.f2872e = 1;
        if (b0Var.f2878k) {
            for (int g8 = this.f2820g.g() - 1; g8 >= 0; g8--) {
                e0 g02 = g0(this.f2820g.f(g8));
                if (!g02.L()) {
                    long d02 = d0(g02);
                    m.c s8 = this.f2821g1.s(this.f2848y1, g02);
                    e0 g9 = this.f2822h.g(d02);
                    if (g9 != null && !g9.L()) {
                        boolean h8 = this.f2822h.h(g9);
                        boolean h9 = this.f2822h.h(g02);
                        if (!h8 || g9 != g02) {
                            m.c n8 = this.f2822h.n(g9);
                            this.f2822h.d(g02, s8);
                            m.c m8 = this.f2822h.m(g02);
                            if (n8 == null) {
                                l0(d02, g02, g9);
                            } else {
                                n(g9, g02, n8, m8, h8, h9);
                            }
                        }
                    }
                    this.f2822h.d(g02, s8);
                }
            }
            this.f2822h.o(this.R1);
        }
        this.f2845x.l1(this.f2813c);
        b0 b0Var2 = this.f2848y1;
        b0Var2.f2870c = b0Var2.f2873f;
        this.X0 = false;
        this.Y0 = false;
        b0Var2.f2878k = false;
        b0Var2.f2879l = false;
        this.f2845x.f2941h = false;
        ArrayList<e0> arrayList = this.f2813c.f2969b;
        if (arrayList != null) {
            arrayList.clear();
        }
        p pVar = this.f2845x;
        if (pVar.f2947n) {
            pVar.f2946m = 0;
            pVar.f2947n = false;
            this.f2813c.K();
        }
        this.f2845x.Y0(this.f2848y1);
        I0();
        t1(false);
        this.f2822h.f();
        int[] iArr = this.H1;
        if (y(iArr[0], iArr[1])) {
            J(0, 0);
        }
        T0();
        c1();
    }

    private void K0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f2824i1) {
            int i8 = actionIndex == 0 ? 1 : 0;
            this.f2824i1 = motionEvent.getPointerId(i8);
            int x7 = (int) (motionEvent.getX(i8) + 0.5f);
            this.f2831m1 = x7;
            this.f2827k1 = x7;
            int y7 = (int) (motionEvent.getY(i8) + 0.5f);
            this.f2833n1 = y7;
            this.f2829l1 = y7;
        }
    }

    private boolean L(MotionEvent motionEvent) {
        t tVar = this.K0;
        if (tVar != null) {
            tVar.b(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.K0 = null;
            }
            return true;
        } else if (motionEvent.getAction() == 0) {
            return false;
        } else {
            return U(motionEvent);
        }
    }

    private boolean O0() {
        return this.f2821g1 != null && this.f2845x.L1();
    }

    private void P0() {
        boolean z7;
        if (this.X0) {
            this.f2817e.y();
            if (this.Y0) {
                this.f2845x.S0(this);
            }
        }
        if (O0()) {
            this.f2817e.w();
        } else {
            this.f2817e.j();
        }
        boolean z8 = false;
        boolean z9 = this.B1 || this.C1;
        this.f2848y1.f2878k = this.O0 && this.f2821g1 != null && ((z7 = this.X0) || z9 || this.f2845x.f2941h) && (!z7 || this.f2837q.k());
        b0 b0Var = this.f2848y1;
        if (b0Var.f2878k && z9 && !this.X0 && O0()) {
            z8 = true;
        }
        b0Var.f2879l = z8;
    }

    /* WARN: Removed duplicated region for block: B:12:0x003d  */
    /* WARN: Removed duplicated region for block: B:13:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void R0(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x0021
            r6.N()
            android.widget.EdgeEffect r3 = r6.f2814c1
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r0 - r9
        L_0x001c:
            androidx.core.widget.e.e(r3, r4, r9)
            r9 = 1
            goto L_0x0039
        L_0x0021:
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0038
            r6.O()
            android.widget.EdgeEffect r3 = r6.f2818e1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            goto L_0x001c
        L_0x0038:
            r9 = 0
        L_0x0039:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x0053
            r6.P()
            android.widget.EdgeEffect r9 = r6.f2816d1
            float r0 = -r10
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            int r3 = r6.getWidth()
            float r3 = (float) r3
            float r7 = r7 / r3
            androidx.core.widget.e.e(r9, r0, r7)
            goto L_0x006f
        L_0x0053:
            int r3 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x006e
            r6.M()
            android.widget.EdgeEffect r9 = r6.f2819f1
            int r3 = r6.getHeight()
            float r3 = (float) r3
            float r3 = r10 / r3
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r0 = r0 - r7
            androidx.core.widget.e.e(r9, r3, r0)
            goto L_0x006f
        L_0x006e:
            r1 = r9
        L_0x006f:
            if (r1 != 0) goto L_0x0079
            int r7 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r7 != 0) goto L_0x0079
            int r7 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x007c
        L_0x0079:
            androidx.core.view.a0.j0(r6)
        L_0x007c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.R0(float, float, float, float):void");
    }

    private void T0() {
        View findViewById;
        if (this.f2842u1 && this.f2837q != null && hasFocus() && getDescendantFocusability() != 393216) {
            if (getDescendantFocusability() != 131072 || !isFocused()) {
                if (!isFocused()) {
                    View focusedChild = getFocusedChild();
                    if (!Y1 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                        if (!this.f2820g.n(focusedChild)) {
                            return;
                        }
                    } else if (this.f2820g.g() == 0) {
                        requestFocus();
                        return;
                    }
                }
                View view = null;
                e0 Z = (this.f2848y1.f2881n == -1 || !this.f2837q.k()) ? null : Z(this.f2848y1.f2881n);
                if (Z != null && !this.f2820g.n(Z.f2895a) && Z.f2895a.hasFocusable()) {
                    view = Z.f2895a;
                } else if (this.f2820g.g() > 0) {
                    view = X();
                }
                if (view != null) {
                    int i8 = this.f2848y1.f2882o;
                    if (!(i8 == -1 || (findViewById = view.findViewById(i8)) == null || !findViewById.isFocusable())) {
                        view = findViewById;
                    }
                    view.requestFocus();
                }
            }
        }
    }

    private boolean U(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.Q.size();
        for (int i8 = 0; i8 < size; i8++) {
            t tVar = this.Q.get(i8);
            if (tVar.a(this, motionEvent) && action != 3) {
                this.K0 = tVar;
                return true;
            }
        }
        return false;
    }

    private void U0() {
        boolean z7;
        EdgeEffect edgeEffect = this.f2814c1;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z7 = this.f2814c1.isFinished();
        } else {
            z7 = false;
        }
        EdgeEffect edgeEffect2 = this.f2816d1;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z7 |= this.f2816d1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2818e1;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z7 |= this.f2818e1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2819f1;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z7 |= this.f2819f1.isFinished();
        }
        if (z7) {
            androidx.core.view.a0.j0(this);
        }
    }

    private void V(int[] iArr) {
        int g8 = this.f2820g.g();
        if (g8 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i8 = Integer.MAX_VALUE;
        int i9 = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < g8; i10++) {
            e0 g02 = g0(this.f2820g.f(i10));
            if (!g02.L()) {
                int o8 = g02.o();
                if (o8 < i8) {
                    i8 = o8;
                }
                if (o8 > i9) {
                    i9 = o8;
                }
            }
        }
        iArr[0] = i8;
        iArr[1] = i9;
    }

    static RecyclerView W(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            RecyclerView W = W(viewGroup.getChildAt(i8));
            if (W != null) {
                return W;
            }
        }
        return null;
    }

    private View X() {
        e0 Y;
        b0 b0Var = this.f2848y1;
        int i8 = b0Var.f2880m;
        if (i8 == -1) {
            i8 = 0;
        }
        int b8 = b0Var.b();
        for (int i9 = i8; i9 < b8; i9++) {
            e0 Y2 = Y(i9);
            if (Y2 == null) {
                break;
            } else if (Y2.f2895a.hasFocusable()) {
                return Y2.f2895a;
            }
        }
        int min = Math.min(b8, i8);
        while (true) {
            min--;
            if (min < 0 || (Y = Y(min)) == null) {
                return null;
            }
            if (Y.f2895a.hasFocusable()) {
                return Y.f2895a;
            }
        }
    }

    private void b1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f2830m.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof q) {
            q qVar = (q) layoutParams;
            if (!qVar.f2960c) {
                Rect rect = qVar.f2959b;
                Rect rect2 = this.f2830m;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f2830m);
            offsetRectIntoDescendantCoords(view, this.f2830m);
        }
        this.f2845x.s1(this, view, this.f2830m, !this.O0, view2 == null);
    }

    private void c1() {
        b0 b0Var = this.f2848y1;
        b0Var.f2881n = -1L;
        b0Var.f2880m = -1;
        b0Var.f2882o = -1;
    }

    private void d1() {
        VelocityTracker velocityTracker = this.f2826j1;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        u1(0);
        U0();
    }

    private void e1() {
        e0 e0Var = null;
        View focusedChild = (!this.f2842u1 || !hasFocus() || this.f2837q == null) ? null : getFocusedChild();
        if (focusedChild != null) {
            e0Var = T(focusedChild);
        }
        if (e0Var == null) {
            c1();
            return;
        }
        this.f2848y1.f2881n = this.f2837q.k() ? e0Var.m() : -1L;
        this.f2848y1.f2880m = this.X0 ? -1 : e0Var.x() ? e0Var.f2898d : e0Var.j();
        this.f2848y1.f2882o = i0(e0Var.f2895a);
    }

    private void g(e0 e0Var) {
        View view = e0Var.f2895a;
        boolean z7 = view.getParent() == this;
        this.f2813c.J(f0(view));
        if (e0Var.z()) {
            this.f2820g.c(view, -1, view.getLayoutParams(), true);
            return;
        }
        f fVar = this.f2820g;
        if (!z7) {
            fVar.b(view, true);
        } else {
            fVar.k(view);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static e0 g0(View view) {
        if (view == null) {
            return null;
        }
        return ((q) view.getLayoutParams()).f2958a;
    }

    private androidx.core.view.o getScrollingChildHelper() {
        if (this.I1 == null) {
            this.I1 = new androidx.core.view.o(this);
        }
        return this.I1;
    }

    static void h0(View view, Rect rect) {
        q qVar = (q) view.getLayoutParams();
        Rect rect2 = qVar.f2959b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin);
    }

    private int i0(View view) {
        int id;
        loop0: while (true) {
            id = view.getId();
            while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
                view = ((ViewGroup) view).getFocusedChild();
                if (view.getId() != -1) {
                    break;
                }
            }
        }
        return id;
    }

    private String j0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        } else if (str.contains(".")) {
            return str;
        } else {
            return RecyclerView.class.getPackage().getName() + '.' + str;
        }
    }

    private void j1(h hVar, boolean z7, boolean z8) {
        h hVar2 = this.f2837q;
        if (hVar2 != null) {
            hVar2.D(this.f2810a);
            this.f2837q.w(this);
        }
        if (!z7 || z8) {
            V0();
        }
        this.f2817e.y();
        h hVar3 = this.f2837q;
        this.f2837q = hVar;
        if (hVar != null) {
            hVar.B(this.f2810a);
            hVar.s(this);
        }
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.E0(hVar3, this.f2837q);
        }
        this.f2813c.x(hVar3, this.f2837q, z7);
        this.f2848y1.f2874g = true;
    }

    private void l0(long j8, e0 e0Var, e0 e0Var2) {
        int g8 = this.f2820g.g();
        for (int i8 = 0; i8 < g8; i8++) {
            e0 g02 = g0(this.f2820g.f(i8));
            if (g02 != e0Var && d0(g02) == j8) {
                h hVar = this.f2837q;
                if (hVar == null || !hVar.k()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + g02 + " \n View Holder 2:" + e0Var + Q());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + g02 + " \n View Holder 2:" + e0Var + Q());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + e0Var2 + " cannot be found but it is necessary for " + e0Var + Q());
    }

    private void n(e0 e0Var, e0 e0Var2, m.c cVar, m.c cVar2, boolean z7, boolean z8) {
        e0Var.I(false);
        if (z7) {
            g(e0Var);
        }
        if (e0Var != e0Var2) {
            if (z8) {
                g(e0Var2);
            }
            e0Var.f2902h = e0Var2;
            g(e0Var);
            this.f2813c.J(e0Var);
            e0Var2.I(false);
            e0Var2.f2903i = e0Var;
        }
        if (this.f2821g1.b(e0Var, e0Var2, cVar, cVar2)) {
            N0();
        }
    }

    private boolean n0() {
        int g8 = this.f2820g.g();
        for (int i8 = 0; i8 < g8; i8++) {
            e0 g02 = g0(this.f2820g.f(i8));
            if (!(g02 == null || g02.L() || !g02.A())) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void p0() {
        if (androidx.core.view.a0.E(this) == 0) {
            androidx.core.view.a0.E0(this, 8);
        }
    }

    private void q0() {
        this.f2820g = new f(new e());
    }

    private void r() {
        d1();
        setScrollState(0);
    }

    static void s(e0 e0Var) {
        WeakReference<RecyclerView> weakReference = e0Var.f2896b;
        if (weakReference != null) {
            ViewParent viewParent = weakReference.get();
            while (true) {
                for (View view = (View) viewParent; view != null; view = null) {
                    if (view != e0Var.f2895a) {
                        viewParent = view.getParent();
                        if (viewParent instanceof View) {
                            break;
                        }
                    } else {
                        return;
                    }
                }
                e0Var.f2896b = null;
                return;
            }
        }
    }

    private boolean v0(View view, View view2, int i8) {
        int i9;
        if (view2 == null || view2 == this || view2 == view || S(view2) == null) {
            return false;
        }
        if (view == null || S(view) == null) {
            return true;
        }
        this.f2830m.set(0, 0, view.getWidth(), view.getHeight());
        this.f2832n.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f2830m);
        offsetDescendantRectToMyCoords(view2, this.f2832n);
        char c8 = 65535;
        int i10 = this.f2845x.Z() == 1 ? -1 : 1;
        Rect rect = this.f2830m;
        int i11 = rect.left;
        Rect rect2 = this.f2832n;
        int i12 = rect2.left;
        if ((i11 < i12 || rect.right <= i12) && rect.right < rect2.right) {
            i9 = 1;
        } else {
            int i13 = rect.right;
            int i14 = rect2.right;
            i9 = ((i13 > i14 || i11 >= i14) && i11 > i12) ? -1 : 0;
        }
        int i15 = rect.top;
        int i16 = rect2.top;
        if ((i15 < i16 || rect.bottom <= i16) && rect.bottom < rect2.bottom) {
            c8 = 1;
        } else {
            int i17 = rect.bottom;
            int i18 = rect2.bottom;
            if ((i17 <= i18 && i15 < i18) || i15 <= i16) {
                c8 = 0;
            }
        }
        if (i8 == 1) {
            return c8 < 0 || (c8 == 0 && i9 * i10 < 0);
        }
        if (i8 == 2) {
            return c8 > 0 || (c8 == 0 && i9 * i10 > 0);
        }
        if (i8 == 17) {
            return i9 < 0;
        }
        if (i8 == 33) {
            return c8 < 0;
        }
        if (i8 == 66) {
            return i9 > 0;
        }
        if (i8 == 130) {
            return c8 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i8 + Q());
    }

    private void w(Context context, String str, AttributeSet attributeSet, int i8, int i9) {
        Constructor constructor;
        if (str != null) {
            String trim = str.trim();
            if (!trim.isEmpty()) {
                String j02 = j0(context, trim);
                try {
                    Class<? extends U> asSubclass = Class.forName(j02, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(p.class);
                    Object[] objArr = null;
                    try {
                        constructor = asSubclass.getConstructor(Z1);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i8), Integer.valueOf(i9)};
                    } catch (NoSuchMethodException e8) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                        } catch (NoSuchMethodException e9) {
                            e9.initCause(e8);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + j02, e9);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((p) constructor.newInstance(objArr));
                } catch (ClassCastException e10) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + j02, e10);
                } catch (ClassNotFoundException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + j02, e11);
                } catch (IllegalAccessException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + j02, e12);
                } catch (InstantiationException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + j02, e13);
                } catch (InvocationTargetException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + j02, e14);
                }
            }
        }
    }

    private void w1() {
        this.f2843v1.f();
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.K1();
        }
    }

    private boolean y(int i8, int i9) {
        V(this.H1);
        int[] iArr = this.H1;
        return (iArr[0] == i8 && iArr[1] == i9) ? false : true;
    }

    private void z0(int i8, int i9, MotionEvent motionEvent, int i10) {
        p pVar = this.f2845x;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.R0) {
            int[] iArr = this.L1;
            int i11 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean k8 = pVar.k();
            boolean l8 = this.f2845x.l();
            s1(l8 ? k8 | 2 : k8, i10);
            if (G(k8 ? i8 : 0, l8 ? i9 : 0, this.L1, this.J1, i10)) {
                int[] iArr2 = this.L1;
                i8 -= iArr2[0];
                i9 -= iArr2[1];
            }
            int i12 = k8 ? i8 : 0;
            if (l8) {
                i11 = i9;
            }
            g1(i12, i11, motionEvent, i10);
            j jVar = this.f2844w1;
            if (!(jVar == null || (i8 == 0 && i9 == 0))) {
                jVar.f(this, i8, i9);
            }
            u1(i10);
        }
    }

    void A(View view) {
        e0 g02 = g0(view);
        G0(view);
        h hVar = this.f2837q;
        if (!(hVar == null || g02 == null)) {
            hVar.z(g02);
        }
        List<r> list = this.W0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.W0.get(size).b(view);
            }
        }
    }

    public void A0(int i8) {
        int g8 = this.f2820g.g();
        for (int i9 = 0; i9 < g8; i9++) {
            this.f2820g.f(i9).offsetLeftAndRight(i8);
        }
    }

    public void B0(int i8) {
        int g8 = this.f2820g.g();
        for (int i9 = 0; i9 < g8; i9++) {
            this.f2820g.f(i9).offsetTopAndBottom(i8);
        }
    }

    void C() {
        if (this.f2837q == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
        } else if (this.f2845x == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
        } else {
            this.f2848y1.f2877j = false;
            boolean z7 = this.O1 && !(this.P1 == getWidth() && this.Q1 == getHeight());
            this.P1 = 0;
            this.Q1 = 0;
            this.O1 = false;
            if (this.f2848y1.f2872e == 1) {
                D();
            } else if (!this.f2817e.q() && !z7 && this.f2845x.o0() == getWidth() && this.f2845x.W() == getHeight()) {
                this.f2845x.z1(this);
                F();
            }
            this.f2845x.z1(this);
            E();
            F();
        }
    }

    void C0(int i8, int i9) {
        int j8 = this.f2820g.j();
        for (int i10 = 0; i10 < j8; i10++) {
            e0 g02 = g0(this.f2820g.i(i10));
            if (g02 != null && !g02.L() && g02.f2897c >= i8) {
                g02.C(i9, false);
                this.f2848y1.f2874g = true;
            }
        }
        this.f2813c.u(i8, i9);
        requestLayout();
    }

    void D0(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int j8 = this.f2820g.j();
        if (i8 < i9) {
            i12 = -1;
            i11 = i8;
            i10 = i9;
        } else {
            i10 = i8;
            i11 = i9;
            i12 = 1;
        }
        for (int i14 = 0; i14 < j8; i14++) {
            e0 g02 = g0(this.f2820g.i(i14));
            if (g02 != null && (i13 = g02.f2897c) >= i11 && i13 <= i10) {
                if (i13 == i8) {
                    g02.C(i9 - i8, false);
                } else {
                    g02.C(i12, false);
                }
                this.f2848y1.f2874g = true;
            }
        }
        this.f2813c.v(i8, i9);
        requestLayout();
    }

    void E0(int i8, int i9, boolean z7) {
        int i10 = i8 + i9;
        int j8 = this.f2820g.j();
        for (int i11 = 0; i11 < j8; i11++) {
            e0 g02 = g0(this.f2820g.i(i11));
            if (g02 != null && !g02.L()) {
                int i12 = g02.f2897c;
                if (i12 >= i10) {
                    g02.C(-i9, z7);
                } else if (i12 >= i8) {
                    g02.i(i8 - 1, -i9, z7);
                }
                this.f2848y1.f2874g = true;
            }
        }
        this.f2813c.w(i8, i9, z7);
        requestLayout();
    }

    public void F0(View view) {
    }

    public boolean G(int i8, int i9, int[] iArr, int[] iArr2, int i10) {
        return getScrollingChildHelper().d(i8, i9, iArr, iArr2, i10);
    }

    public void G0(View view) {
    }

    public final void H(int i8, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        getScrollingChildHelper().e(i8, i9, i10, i11, iArr, i12, iArr2);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void H0() {
        this.Z0++;
    }

    void I(int i8) {
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.e1(i8);
        }
        L0(i8);
        u uVar = this.f2850z1;
        if (uVar != null) {
            uVar.a(this, i8);
        }
        List<u> list = this.A1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.A1.get(size).a(this, i8);
            }
        }
    }

    void I0() {
        J0(true);
    }

    void J(int i8, int i9) {
        this.f2811a1++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i8, scrollY - i9);
        M0(i8, i9);
        u uVar = this.f2850z1;
        if (uVar != null) {
            uVar.b(this, i8, i9);
        }
        List<u> list = this.A1;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.A1.get(size).b(this, i8, i9);
            }
        }
        this.f2811a1--;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void J0(boolean z7) {
        int i8 = this.Z0 - 1;
        this.Z0 = i8;
        if (i8 < 1) {
            this.Z0 = 0;
            if (z7) {
                B();
                K();
            }
        }
    }

    void K() {
        int i8;
        for (int size = this.M1.size() - 1; size >= 0; size--) {
            e0 e0Var = this.M1.get(size);
            if (e0Var.f2895a.getParent() == this && !e0Var.L() && (i8 = e0Var.f2911q) != -1) {
                androidx.core.view.a0.D0(e0Var.f2895a, i8);
                e0Var.f2911q = -1;
            }
        }
        this.M1.clear();
    }

    public void L0(int i8) {
    }

    void M() {
        int i8;
        int i9;
        if (this.f2819f1 == null) {
            EdgeEffect a8 = this.f2812b1.a(this, 3);
            this.f2819f1 = a8;
            if (this.f2825j) {
                i9 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                i8 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            } else {
                i9 = getMeasuredWidth();
                i8 = getMeasuredHeight();
            }
            a8.setSize(i9, i8);
        }
    }

    public void M0(int i8, int i9) {
    }

    void N() {
        int i8;
        int i9;
        if (this.f2814c1 == null) {
            EdgeEffect a8 = this.f2812b1.a(this, 0);
            this.f2814c1 = a8;
            if (this.f2825j) {
                i9 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                i8 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            } else {
                i9 = getMeasuredHeight();
                i8 = getMeasuredWidth();
            }
            a8.setSize(i9, i8);
        }
    }

    void N0() {
        if (!this.E1 && this.L0) {
            androidx.core.view.a0.k0(this, this.N1);
            this.E1 = true;
        }
    }

    void O() {
        int i8;
        int i9;
        if (this.f2818e1 == null) {
            EdgeEffect a8 = this.f2812b1.a(this, 2);
            this.f2818e1 = a8;
            if (this.f2825j) {
                i9 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                i8 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            } else {
                i9 = getMeasuredHeight();
                i8 = getMeasuredWidth();
            }
            a8.setSize(i9, i8);
        }
    }

    void P() {
        int i8;
        int i9;
        if (this.f2816d1 == null) {
            EdgeEffect a8 = this.f2812b1.a(this, 1);
            this.f2816d1 = a8;
            if (this.f2825j) {
                i9 = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                i8 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            } else {
                i9 = getMeasuredWidth();
                i8 = getMeasuredHeight();
            }
            a8.setSize(i9, i8);
        }
    }

    String Q() {
        return " " + super.toString() + ", adapter:" + this.f2837q + ", layout:" + this.f2845x + ", context:" + getContext();
    }

    void Q0(boolean z7) {
        this.Y0 = z7 | this.Y0;
        this.X0 = true;
        y0();
    }

    final void R(b0 b0Var) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f2843v1.f2888d;
            b0Var.f2883p = overScroller.getFinalX() - overScroller.getCurrX();
            b0Var.f2884q = overScroller.getFinalY() - overScroller.getCurrY();
            return;
        }
        b0Var.f2883p = 0;
        b0Var.f2884q = 0;
    }

    /* WARN: Code restructure failed: missing block: B:13:?, code lost:
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View S(android.view.View r3) {
        /*
            r2 = this;
        L_0x0000:
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L_0x0010
            if (r0 == r2) goto L_0x0010
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L_0x0010
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            goto L_0x0000
        L_0x0010:
            if (r0 != r2) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r3 = 0
        L_0x0014:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.S(android.view.View):android.view.View");
    }

    void S0(e0 e0Var, m.c cVar) {
        e0Var.H(0, 8192);
        if (this.f2848y1.f2876i && e0Var.A() && !e0Var.x() && !e0Var.L()) {
            this.f2822h.c(d0(e0Var), e0Var);
        }
        this.f2822h.e(e0Var, cVar);
    }

    public e0 T(View view) {
        View S = S(view);
        if (S == null) {
            return null;
        }
        return f0(S);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void V0() {
        m mVar = this.f2821g1;
        if (mVar != null) {
            mVar.k();
        }
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.k1(this.f2813c);
            this.f2845x.l1(this.f2813c);
        }
        this.f2813c.c();
    }

    boolean W0(View view) {
        r1();
        boolean r8 = this.f2820g.r(view);
        if (r8) {
            e0 g02 = g0(view);
            this.f2813c.J(g02);
            this.f2813c.C(g02);
        }
        t1(!r8);
        return r8;
    }

    public void X0(o oVar) {
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.g("Cannot remove item decoration during a scroll  or layout");
        }
        this.H.remove(oVar);
        if (this.H.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        x0();
        requestLayout();
    }

    public e0 Y(int i8) {
        e0 e0Var = null;
        if (this.X0) {
            return null;
        }
        int j8 = this.f2820g.j();
        for (int i9 = 0; i9 < j8; i9++) {
            e0 g02 = g0(this.f2820g.i(i9));
            if (g02 != null && !g02.x() && c0(g02) == i8) {
                if (!this.f2820g.n(g02.f2895a)) {
                    return g02;
                }
                e0Var = g02;
            }
        }
        return e0Var;
    }

    public void Y0(t tVar) {
        this.Q.remove(tVar);
        if (this.K0 == tVar) {
            this.K0 = null;
        }
    }

    public e0 Z(long j8) {
        h hVar = this.f2837q;
        e0 e0Var = null;
        if (hVar != null && hVar.k()) {
            int j9 = this.f2820g.j();
            for (int i8 = 0; i8 < j9; i8++) {
                e0 g02 = g0(this.f2820g.i(i8));
                if (g02 != null && !g02.x() && g02.m() == j8) {
                    if (!this.f2820g.n(g02.f2895a)) {
                        return g02;
                    }
                    e0Var = g02;
                }
            }
        }
        return e0Var;
    }

    public void Z0(u uVar) {
        List<u> list = this.A1;
        if (list != null) {
            list.remove(uVar);
        }
    }

    void a(int i8, int i9) {
        if (i8 < 0) {
            N();
            if (this.f2814c1.isFinished()) {
                this.f2814c1.onAbsorb(-i8);
            }
        } else if (i8 > 0) {
            O();
            if (this.f2818e1.isFinished()) {
                this.f2818e1.onAbsorb(i8);
            }
        }
        if (i9 < 0) {
            P();
            if (this.f2816d1.isFinished()) {
                this.f2816d1.onAbsorb(-i9);
            }
        } else if (i9 > 0) {
            M();
            if (this.f2819f1.isFinished()) {
                this.f2819f1.onAbsorb(i9);
            }
        }
        if (i8 != 0 || i9 != 0) {
            androidx.core.view.a0.j0(this);
        }
    }

    /* WARN: Removed duplicated region for block: B:15:0x0034  */
    /* WARN: Removed duplicated region for block: B:20:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    androidx.recyclerview.widget.RecyclerView.e0 a0(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.f r0 = r5.f2820g
            int r0 = r0.j()
            r1 = 0
            r2 = 0
        L_0x0008:
            if (r2 >= r0) goto L_0x003a
            androidx.recyclerview.widget.f r3 = r5.f2820g
            android.view.View r3 = r3.i(r2)
            androidx.recyclerview.widget.RecyclerView$e0 r3 = g0(r3)
            if (r3 == 0) goto L_0x0037
            boolean r4 = r3.x()
            if (r4 != 0) goto L_0x0037
            if (r7 == 0) goto L_0x0023
            int r4 = r3.f2897c
            if (r4 == r6) goto L_0x002a
            goto L_0x0037
        L_0x0023:
            int r4 = r3.o()
            if (r4 == r6) goto L_0x002a
            goto L_0x0037
        L_0x002a:
            androidx.recyclerview.widget.f r1 = r5.f2820g
            android.view.View r4 = r3.f2895a
            boolean r1 = r1.n(r4)
            if (r1 == 0) goto L_0x0036
            r1 = r3
            goto L_0x0037
        L_0x0036:
            return r3
        L_0x0037:
            int r2 = r2 + 1
            goto L_0x0008
        L_0x003a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.a0(int, boolean):androidx.recyclerview.widget.RecyclerView$e0");
    }

    void a1() {
        e0 e0Var;
        int g8 = this.f2820g.g();
        for (int i8 = 0; i8 < g8; i8++) {
            View f8 = this.f2820g.f(i8);
            e0 f02 = f0(f8);
            if (!(f02 == null || (e0Var = f02.f2903i) == null)) {
                View view = e0Var.f2895a;
                int left = f8.getLeft();
                int top = f8.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i8, int i9) {
        p pVar = this.f2845x;
        if (pVar == null || !pVar.F0(this, arrayList, i8, i9)) {
            super.addFocusables(arrayList, i8, i9);
        }
    }

    public boolean b0(int i8, int i9) {
        p pVar = this.f2845x;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        } else if (this.R0) {
            return false;
        } else {
            boolean k8 = pVar.k();
            boolean l8 = this.f2845x.l();
            if (!k8 || Math.abs(i8) < this.f2838q1) {
                i8 = 0;
            }
            if (!l8 || Math.abs(i9) < this.f2838q1) {
                i9 = 0;
            }
            if (i8 == 0 && i9 == 0) {
                return false;
            }
            float f8 = i8;
            float f9 = i9;
            if (!dispatchNestedPreFling(f8, f9)) {
                boolean z7 = k8 || l8;
                dispatchNestedFling(f8, f9, z7);
                s sVar = this.f2836p1;
                if (sVar != null && sVar.a(i8, i9)) {
                    return true;
                }
                if (z7) {
                    if (l8) {
                        boolean z8 = k8 ? 1 : 0;
                        char c8 = k8 ? 1 : 0;
                        k8 = z8 | true;
                    }
                    int i10 = k8 ? 1 : 0;
                    int i11 = k8 ? 1 : 0;
                    int i12 = k8 ? 1 : 0;
                    s1(i10, 1);
                    int i13 = this.f2839r1;
                    int max = Math.max(-i13, Math.min(i8, i13));
                    int i14 = this.f2839r1;
                    this.f2843v1.b(max, Math.max(-i14, Math.min(i9, i14)));
                    return true;
                }
            }
            return false;
        }
    }

    int c0(e0 e0Var) {
        if (e0Var.r(524) || !e0Var.u()) {
            return -1;
        }
        return this.f2817e.e(e0Var.f2897c);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof q) && this.f2845x.m((q) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        p pVar = this.f2845x;
        if (pVar != null && pVar.k()) {
            return this.f2845x.q(this.f2848y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        p pVar = this.f2845x;
        if (pVar != null && pVar.k()) {
            return this.f2845x.r(this.f2848y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        p pVar = this.f2845x;
        if (pVar != null && pVar.k()) {
            return this.f2845x.s(this.f2848y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        p pVar = this.f2845x;
        if (pVar != null && pVar.l()) {
            return this.f2845x.t(this.f2848y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        p pVar = this.f2845x;
        if (pVar != null && pVar.l()) {
            return this.f2845x.u(this.f2848y1);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        p pVar = this.f2845x;
        if (pVar != null && pVar.l()) {
            return this.f2845x.v(this.f2848y1);
        }
        return 0;
    }

    long d0(e0 e0Var) {
        return this.f2837q.k() ? e0Var.m() : e0Var.f2897c;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f8, float f9, boolean z7) {
        return getScrollingChildHelper().a(f8, f9, z7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f8, float f9) {
        return getScrollingChildHelper().b(f8, f9);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i8, int i9, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i8, i9, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i8, int i9, int i10, int i11, int[] iArr) {
        return getScrollingChildHelper().f(i8, i9, i10, i11, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z7;
        int i8;
        float f8;
        super.draw(canvas);
        int size = this.H.size();
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            this.H.get(i9).i(canvas, this, this.f2848y1);
        }
        EdgeEffect edgeEffect = this.f2814c1;
        boolean z9 = true;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z7 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.f2825j ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f2814c1;
            z7 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.f2816d1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f2825j) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f2816d1;
            z7 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.f2818e1;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f2825j ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f2818e1;
            z7 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.f2819f1;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f2825j) {
                f8 = (-getWidth()) + getPaddingRight();
                i8 = (-getHeight()) + getPaddingBottom();
            } else {
                f8 = -getWidth();
                i8 = -getHeight();
            }
            canvas.translate(f8, i8);
            EdgeEffect edgeEffect8 = this.f2819f1;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z8 = true;
            }
            z7 |= z8;
            canvas.restoreToCount(save4);
        }
        if (z7 || this.f2821g1 == null || this.H.size() <= 0 || !this.f2821g1.p()) {
            z9 = z7;
        }
        if (z9) {
            androidx.core.view.a0.j0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j8) {
        return super.drawChild(canvas, view, j8);
    }

    public int e0(View view) {
        e0 g02 = g0(view);
        if (g02 != null) {
            return g02.o();
        }
        return -1;
    }

    public e0 f0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return g0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    void f1() {
        int j8 = this.f2820g.j();
        for (int i8 = 0; i8 < j8; i8++) {
            e0 g02 = g0(this.f2820g.i(i8));
            if (!g02.L()) {
                g02.G();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i8) {
        View view2;
        View Q0 = this.f2845x.Q0(view, i8);
        if (Q0 != null) {
            return Q0;
        }
        boolean z7 = true;
        boolean z8 = this.f2837q != null && this.f2845x != null && !u0() && !this.R0;
        FocusFinder instance = FocusFinder.getInstance();
        if (!z8 || !(i8 == 2 || i8 == 1)) {
            View findNextFocus = instance.findNextFocus(this, view, i8);
            if (findNextFocus != null || !z8) {
                view2 = findNextFocus;
            } else {
                v();
                if (S(view) == null) {
                    return null;
                }
                r1();
                view2 = this.f2845x.J0(view, i8, this.f2813c, this.f2848y1);
                t1(false);
            }
        } else {
            if (this.f2845x.l()) {
                int i9 = i8 == 2 ? 130 : 33;
                z7 = instance.findNextFocus(this, view, i9) == null;
                if (X1) {
                    i8 = i9;
                }
            } else {
                z7 = false;
            }
            if (!z7 && this.f2845x.k()) {
                int i10 = (this.f2845x.Z() == 1) ^ (i8 == 2) ? 66 : 17;
                if (instance.findNextFocus(this, view, i10) != null) {
                    z7 = false;
                }
                if (X1) {
                    i8 = i10;
                }
            }
            if (z7) {
                v();
                if (S(view) == null) {
                    return null;
                }
                r1();
                this.f2845x.J0(view, i8, this.f2813c, this.f2848y1);
                t1(false);
            }
            view2 = instance.findNextFocus(this, view, i8);
        }
        if (view2 == null || view2.hasFocusable()) {
            return v0(view, view2, i8) ? view2 : super.focusSearch(view, i8);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i8);
        }
        b1(view2, null);
        return view;
    }

    boolean g1(int i8, int i9, MotionEvent motionEvent, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        v();
        if (this.f2837q != null) {
            int[] iArr = this.L1;
            iArr[0] = 0;
            iArr[1] = 0;
            h1(i8, i9, iArr);
            int[] iArr2 = this.L1;
            int i15 = iArr2[0];
            int i16 = iArr2[1];
            i12 = i8 - i15;
            i11 = i9 - i16;
            i14 = i16;
            i13 = i15;
        } else {
            i14 = 0;
            i13 = 0;
            i12 = 0;
            i11 = 0;
        }
        if (!this.H.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.L1;
        iArr3[0] = 0;
        iArr3[1] = 0;
        H(i13, i14, i12, i11, this.J1, i10, iArr3);
        int[] iArr4 = this.L1;
        int i17 = i12 - iArr4[0];
        int i18 = i11 - iArr4[1];
        boolean z7 = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i19 = this.f2831m1;
        int[] iArr5 = this.J1;
        this.f2831m1 = i19 - iArr5[0];
        this.f2833n1 -= iArr5[1];
        int[] iArr6 = this.K1;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !androidx.core.view.m.a(motionEvent, 8194)) {
                R0(motionEvent.getX(), i17, motionEvent.getY(), i18);
            }
            u(i8, i9);
        }
        if (!(i13 == 0 && i14 == 0)) {
            J(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z7 && i13 == 0 && i14 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        p pVar = this.f2845x;
        if (pVar != null) {
            return pVar.D();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        p pVar = this.f2845x;
        if (pVar != null) {
            return pVar.E(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        p pVar = this.f2845x;
        if (pVar != null) {
            return pVar.F(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + Q());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public h getAdapter() {
        return this.f2837q;
    }

    @Override // android.view.View
    public int getBaseline() {
        p pVar = this.f2845x;
        return pVar != null ? pVar.G() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i8, int i9) {
        k kVar = this.G1;
        return kVar == null ? super.getChildDrawingOrder(i8, i9) : kVar.a(i8, i9);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f2825j;
    }

    public r getCompatAccessibilityDelegate() {
        return this.F1;
    }

    public l getEdgeEffectFactory() {
        return this.f2812b1;
    }

    public m getItemAnimator() {
        return this.f2821g1;
    }

    public int getItemDecorationCount() {
        return this.H.size();
    }

    public p getLayoutManager() {
        return this.f2845x;
    }

    public int getMaxFlingVelocity() {
        return this.f2839r1;
    }

    public int getMinFlingVelocity() {
        return this.f2838q1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        if (W1) {
            return System.nanoTime();
        }
        return 0L;
    }

    public s getOnFlingListener() {
        return this.f2836p1;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f2842u1;
    }

    public v getRecycledViewPool() {
        return this.f2813c.i();
    }

    public int getScrollState() {
        return this.f2823h1;
    }

    public void h(o oVar) {
        i(oVar, -1);
    }

    void h1(int i8, int i9, int[] iArr) {
        r1();
        H0();
        b0.c.a("RV Scroll");
        R(this.f2848y1);
        int w12 = i8 != 0 ? this.f2845x.w1(i8, this.f2813c, this.f2848y1) : 0;
        int y12 = i9 != 0 ? this.f2845x.y1(i9, this.f2813c, this.f2848y1) : 0;
        b0.c.b();
        a1();
        I0();
        t1(false);
        if (iArr != null) {
            iArr[0] = w12;
            iArr[1] = y12;
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(o oVar, int i8) {
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.g("Cannot add item decoration during a scroll  or layout");
        }
        if (this.H.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i8 < 0) {
            this.H.add(oVar);
        } else {
            this.H.add(i8, oVar);
        }
        x0();
        requestLayout();
    }

    public void i1(int i8) {
        if (!this.R0) {
            v1();
            p pVar = this.f2845x;
            if (pVar == null) {
                Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            pVar.x1(i8);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.L0;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.R0;
    }

    @Override // android.view.View, androidx.core.view.n
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(r rVar) {
        if (this.W0 == null) {
            this.W0 = new ArrayList();
        }
        this.W0.add(rVar);
    }

    public void k(t tVar) {
        this.Q.add(tVar);
    }

    Rect k0(View view) {
        q qVar = (q) view.getLayoutParams();
        if (!qVar.f2960c) {
            return qVar.f2959b;
        }
        if (this.f2848y1.e() && (qVar.b() || qVar.d())) {
            return qVar.f2959b;
        }
        Rect rect = qVar.f2959b;
        rect.set(0, 0, 0, 0);
        int size = this.H.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f2830m.set(0, 0, 0, 0);
            this.H.get(i8).e(this.f2830m, view, this, this.f2848y1);
            int i9 = rect.left;
            Rect rect2 = this.f2830m;
            rect.left = i9 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        qVar.f2960c = false;
        return rect;
    }

    boolean k1(e0 e0Var, int i8) {
        if (u0()) {
            e0Var.f2911q = i8;
            this.M1.add(e0Var);
            return false;
        }
        androidx.core.view.a0.D0(e0Var.f2895a, i8);
        return true;
    }

    public void l(u uVar) {
        if (this.A1 == null) {
            this.A1 = new ArrayList();
        }
        this.A1.add(uVar);
    }

    boolean l1(AccessibilityEvent accessibilityEvent) {
        int i8 = 0;
        if (!u0()) {
            return false;
        }
        int a8 = accessibilityEvent != null ? f0.b.a(accessibilityEvent) : 0;
        if (a8 != 0) {
            i8 = a8;
        }
        this.T0 |= i8;
        return true;
    }

    void m(e0 e0Var, m.c cVar, m.c cVar2) {
        e0Var.I(false);
        if (this.f2821g1.a(e0Var, cVar, cVar2)) {
            N0();
        }
    }

    public boolean m0() {
        return !this.O0 || this.X0 || this.f2817e.p();
    }

    public void m1(int i8, int i9) {
        n1(i8, i9, null);
    }

    public void n1(int i8, int i9, Interpolator interpolator) {
        o1(i8, i9, interpolator, Integer.MIN_VALUE);
    }

    void o(e0 e0Var, m.c cVar, m.c cVar2) {
        g(e0Var);
        e0Var.I(false);
        if (this.f2821g1.c(e0Var, cVar, cVar2)) {
            N0();
        }
    }

    void o0() {
        this.f2817e = new a(new f());
    }

    public void o1(int i8, int i9, Interpolator interpolator, int i10) {
        p1(i8, i9, interpolator, i10, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Z0 = 0;
        boolean z7 = true;
        this.L0 = true;
        if (!this.O0 || isLayoutRequested()) {
            z7 = false;
        }
        this.O0 = z7;
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.z(this);
        }
        this.E1 = false;
        if (W1) {
            ThreadLocal<j> threadLocal = j.f3173g;
            j jVar = threadLocal.get();
            this.f2844w1 = jVar;
            if (jVar == null) {
                this.f2844w1 = new j();
                Display y7 = androidx.core.view.a0.y(this);
                float f8 = 60.0f;
                if (!isInEditMode() && y7 != null) {
                    float refreshRate = y7.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f8 = refreshRate;
                    }
                }
                j jVar2 = this.f2844w1;
                jVar2.f3177d = 1.0E9f / f8;
                threadLocal.set(jVar2);
            }
            this.f2844w1.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        j jVar;
        super.onDetachedFromWindow();
        m mVar = this.f2821g1;
        if (mVar != null) {
            mVar.k();
        }
        v1();
        this.L0 = false;
        p pVar = this.f2845x;
        if (pVar != null) {
            pVar.A(this, this.f2813c);
        }
        this.M1.clear();
        removeCallbacks(this.N1);
        this.f2822h.j();
        if (W1 && (jVar = this.f2844w1) != null) {
            jVar.j(this);
            this.f2844w1 = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.H.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.H.get(i8).g(canvas, this, this.f2848y1);
        }
    }

    /* WARN: Removed duplicated region for block: B:31:0x0066  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$p r0 = r5.f2845x
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r0 = r5.R0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L_0x0078
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L_0x003c
            androidx.recyclerview.widget.RecyclerView$p r0 = r5.f2845x
            boolean r0 = r0.l()
            if (r0 == 0) goto L_0x002c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L_0x002d
        L_0x002c:
            r0 = 0
        L_0x002d:
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.f2845x
            boolean r3 = r3.k()
            if (r3 == 0) goto L_0x0061
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L_0x0062
        L_0x003c:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L_0x0060
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.f2845x
            boolean r3 = r3.l()
            if (r3 == 0) goto L_0x0055
            float r0 = -r0
            goto L_0x0061
        L_0x0055:
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.f2845x
            boolean r3 = r3.k()
            if (r3 == 0) goto L_0x0060
            r3 = r0
            r0 = 0
            goto L_0x0062
        L_0x0060:
            r0 = 0
        L_0x0061:
            r3 = 0
        L_0x0062:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x006a
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0078
        L_0x006a:
            float r2 = r5.f2840s1
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f2841t1
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.z0(r2, r0, r6, r3)
        L_0x0078:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z7;
        if (this.R0) {
            return false;
        }
        this.K0 = null;
        if (U(motionEvent)) {
            r();
            return true;
        }
        p pVar = this.f2845x;
        if (pVar == null) {
            return false;
        }
        boolean k8 = pVar.k();
        boolean l8 = this.f2845x.l();
        if (this.f2826j1 == null) {
            this.f2826j1 = VelocityTracker.obtain();
        }
        this.f2826j1.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.S0) {
                this.S0 = false;
            }
            this.f2824i1 = motionEvent.getPointerId(0);
            int x7 = (int) (motionEvent.getX() + 0.5f);
            this.f2831m1 = x7;
            this.f2827k1 = x7;
            int y7 = (int) (motionEvent.getY() + 0.5f);
            this.f2833n1 = y7;
            this.f2829l1 = y7;
            if (this.f2823h1 == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                u1(1);
            }
            int[] iArr = this.K1;
            iArr[1] = 0;
            iArr[0] = 0;
            if (l8) {
                boolean z8 = k8 ? 1 : 0;
                char c8 = k8 ? 1 : 0;
                k8 = z8 | true;
            }
            int i8 = k8 ? 1 : 0;
            int i9 = k8 ? 1 : 0;
            int i10 = k8 ? 1 : 0;
            s1(i8, 0);
        } else if (actionMasked == 1) {
            this.f2826j1.clear();
            u1(0);
        } else if (actionMasked == 2) {
            int findPointerIndex = motionEvent.findPointerIndex(this.f2824i1);
            if (findPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f2824i1 + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x8 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
            int y8 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
            if (this.f2823h1 != 1) {
                int i11 = x8 - this.f2827k1;
                int i12 = y8 - this.f2829l1;
                if (!k8 || Math.abs(i11) <= this.f2834o1) {
                    z7 = false;
                } else {
                    this.f2831m1 = x8;
                    z7 = true;
                }
                if (l8 && Math.abs(i12) > this.f2834o1) {
                    this.f2833n1 = y8;
                    z7 = true;
                }
                if (z7) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            r();
        } else if (actionMasked == 5) {
            this.f2824i1 = motionEvent.getPointerId(actionIndex);
            int x9 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f2831m1 = x9;
            this.f2827k1 = x9;
            int y9 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f2833n1 = y9;
            this.f2829l1 = y9;
        } else if (actionMasked == 6) {
            K0(motionEvent);
        }
        return this.f2823h1 == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        b0.c.a("RV OnLayout");
        C();
        b0.c.b();
        this.O0 = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        p pVar = this.f2845x;
        if (pVar == null) {
            x(i8, i9);
            return;
        }
        boolean z7 = false;
        if (pVar.s0()) {
            int mode = View.MeasureSpec.getMode(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            this.f2845x.Z0(this.f2813c, this.f2848y1, i8, i9);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z7 = true;
            }
            this.O1 = z7;
            if (!z7 && this.f2837q != null) {
                if (this.f2848y1.f2872e == 1) {
                    D();
                }
                this.f2845x.A1(i8, i9);
                this.f2848y1.f2877j = true;
                E();
                this.f2845x.D1(i8, i9);
                if (this.f2845x.G1()) {
                    this.f2845x.A1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    this.f2848y1.f2877j = true;
                    E();
                    this.f2845x.D1(i8, i9);
                }
                this.P1 = getMeasuredWidth();
                this.Q1 = getMeasuredHeight();
            }
        } else if (this.M0) {
            this.f2845x.Z0(this.f2813c, this.f2848y1, i8, i9);
        } else {
            if (this.U0) {
                r1();
                H0();
                P0();
                I0();
                b0 b0Var = this.f2848y1;
                if (b0Var.f2879l) {
                    b0Var.f2875h = true;
                } else {
                    this.f2817e.j();
                    this.f2848y1.f2875h = false;
                }
                this.U0 = false;
                t1(false);
            } else if (this.f2848y1.f2879l) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            h hVar = this.f2837q;
            if (hVar != null) {
                this.f2848y1.f2873f = hVar.g();
            } else {
                this.f2848y1.f2873f = 0;
            }
            r1();
            this.f2845x.Z0(this.f2813c, this.f2848y1, i8, i9);
            t1(false);
            this.f2848y1.f2875h = false;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if (u0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i8, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof z)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        z zVar = (z) parcelable;
        this.f2815d = zVar;
        super.onRestoreInstanceState(zVar.r());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        z zVar = new z(super.onSaveInstanceState());
        z zVar2 = this.f2815d;
        if (zVar2 != null) {
            zVar.s(zVar2);
        } else {
            p pVar = this.f2845x;
            zVar.f2977d = pVar != null ? pVar.d1() : null;
        }
        return zVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        if (i8 != i10 || i9 != i11) {
            s0();
        }
    }

    /* WARN: Removed duplicated region for block: B:48:0x00e0  */
    /* WARN: Removed duplicated region for block: B:55:0x00f4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    void p(String str) {
        if (u0()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + Q());
            }
            throw new IllegalStateException(str);
        } else if (this.f2811a1 > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + Q()));
        }
    }

    void p1(int i8, int i9, Interpolator interpolator, int i10, boolean z7) {
        p pVar = this.f2845x;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.R0) {
            int i11 = 0;
            if (!pVar.k()) {
                i8 = 0;
            }
            if (!this.f2845x.l()) {
                i9 = 0;
            }
            if (i8 != 0 || i9 != 0) {
                if (i10 == Integer.MIN_VALUE || i10 > 0) {
                    if (z7) {
                        if (i8 != 0) {
                            i11 = 1;
                        }
                        if (i9 != 0) {
                            i11 |= 2;
                        }
                        s1(i11, 1);
                    }
                    this.f2843v1.e(i8, i9, i10, interpolator);
                    return;
                }
                scrollBy(i8, i9);
            }
        }
    }

    boolean q(e0 e0Var) {
        m mVar = this.f2821g1;
        return mVar == null || mVar.g(e0Var, e0Var.q());
    }

    public void q1(int i8) {
        if (!this.R0) {
            p pVar = this.f2845x;
            if (pVar == null) {
                Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                pVar.I1(this, this.f2848y1, i8);
            }
        }
    }

    void r0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + Q());
        }
        Resources resources = getContext().getResources();
        new i(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(s0.b.a_res_0x7f070097), resources.getDimensionPixelSize(s0.b.c_res_0x7f070099), resources.getDimensionPixelOffset(s0.b.b_res_0x7f070098));
    }

    void r1() {
        int i8 = this.P0 + 1;
        this.P0 = i8;
        if (i8 == 1 && !this.R0) {
            this.Q0 = false;
        }
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z7) {
        e0 g02 = g0(view);
        if (g02 != null) {
            if (g02.z()) {
                g02.f();
            } else if (!g02.L()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + g02 + Q());
            }
        }
        view.clearAnimation();
        A(view);
        super.removeDetachedView(view, z7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f2845x.b1(this, this.f2848y1, view, view2) && view2 != null) {
            b1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z7) {
        return this.f2845x.r1(this, view, rect, z7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z7) {
        int size = this.Q.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.Q.get(i8).c(z7);
        }
        super.requestDisallowInterceptTouchEvent(z7);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.P0 != 0 || this.R0) {
            this.Q0 = true;
        } else {
            super.requestLayout();
        }
    }

    void s0() {
        this.f2819f1 = null;
        this.f2816d1 = null;
        this.f2818e1 = null;
        this.f2814c1 = null;
    }

    public boolean s1(int i8, int i9) {
        return getScrollingChildHelper().p(i8, i9);
    }

    @Override // android.view.View
    public void scrollBy(int i8, int i9) {
        p pVar = this.f2845x;
        if (pVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.R0) {
            boolean k8 = pVar.k();
            boolean l8 = this.f2845x.l();
            if (k8 || l8) {
                if (!k8) {
                    i8 = 0;
                }
                if (!l8) {
                    i9 = 0;
                }
                g1(i8, i9, null, 0);
            }
        }
    }

    @Override // android.view.View
    public void scrollTo(int i8, int i9) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!l1(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    public void setAccessibilityDelegateCompat(r rVar) {
        this.F1 = rVar;
        androidx.core.view.a0.t0(this, rVar);
    }

    public void setAdapter(h hVar) {
        setLayoutFrozen(false);
        j1(hVar, false, true);
        Q0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(k kVar) {
        if (kVar != this.G1) {
            this.G1 = kVar;
            setChildrenDrawingOrderEnabled(kVar != null);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z7) {
        if (z7 != this.f2825j) {
            s0();
        }
        this.f2825j = z7;
        super.setClipToPadding(z7);
        if (this.O0) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(l lVar) {
        e0.h.g(lVar);
        this.f2812b1 = lVar;
        s0();
    }

    public void setHasFixedSize(boolean z7) {
        this.M0 = z7;
    }

    public void setItemAnimator(m mVar) {
        m mVar2 = this.f2821g1;
        if (mVar2 != null) {
            mVar2.k();
            this.f2821g1.v(null);
        }
        this.f2821g1 = mVar;
        if (mVar != null) {
            mVar.v(this.D1);
        }
    }

    public void setItemViewCacheSize(int i8) {
        this.f2813c.G(i8);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z7) {
        suppressLayout(z7);
    }

    public void setLayoutManager(p pVar) {
        if (pVar != this.f2845x) {
            v1();
            if (this.f2845x != null) {
                m mVar = this.f2821g1;
                if (mVar != null) {
                    mVar.k();
                }
                this.f2845x.k1(this.f2813c);
                this.f2845x.l1(this.f2813c);
                this.f2813c.c();
                if (this.L0) {
                    this.f2845x.A(this, this.f2813c);
                }
                this.f2845x.E1(null);
                this.f2845x = null;
            } else {
                this.f2813c.c();
            }
            this.f2820g.o();
            this.f2845x = pVar;
            if (pVar != null) {
                if (pVar.f2935b == null) {
                    pVar.E1(this);
                    if (this.L0) {
                        this.f2845x.z(this);
                    }
                } else {
                    throw new IllegalArgumentException("LayoutManager " + pVar + " is already attached to a RecyclerView:" + pVar.f2935b.Q());
                }
            }
            this.f2813c.K();
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z7) {
        getScrollingChildHelper().m(z7);
    }

    public void setOnFlingListener(s sVar) {
        this.f2836p1 = sVar;
    }

    @Deprecated
    public void setOnScrollListener(u uVar) {
        this.f2850z1 = uVar;
    }

    public void setPreserveFocusAfterLayout(boolean z7) {
        this.f2842u1 = z7;
    }

    public void setRecycledViewPool(v vVar) {
        this.f2813c.E(vVar);
    }

    @Deprecated
    public void setRecyclerListener(x xVar) {
        this.f2847y = xVar;
    }

    void setScrollState(int i8) {
        if (i8 != this.f2823h1) {
            this.f2823h1 = i8;
            if (i8 != 2) {
                w1();
            }
            I(i8);
        }
    }

    public void setScrollingTouchSlop(int i8) {
        int i9;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i8 != 0) {
            if (i8 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i8 + "; using default value");
            } else {
                i9 = viewConfiguration.getScaledPagingTouchSlop();
                this.f2834o1 = i9;
            }
        }
        i9 = viewConfiguration.getScaledTouchSlop();
        this.f2834o1 = i9;
    }

    public void setViewCacheExtension(c0 c0Var) {
        this.f2813c.F(c0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i8) {
        return getScrollingChildHelper().o(i8);
    }

    @Override // android.view.View, androidx.core.view.n
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z7) {
        if (z7 != this.R0) {
            p("Do not suppressLayout in layout or scroll");
            if (!z7) {
                this.R0 = false;
                if (!(!this.Q0 || this.f2845x == null || this.f2837q == null)) {
                    requestLayout();
                }
                this.Q0 = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.R0 = true;
            this.S0 = true;
            v1();
        }
    }

    void t() {
        int j8 = this.f2820g.j();
        for (int i8 = 0; i8 < j8; i8++) {
            e0 g02 = g0(this.f2820g.i(i8));
            if (!g02.L()) {
                g02.c();
            }
        }
        this.f2813c.d();
    }

    boolean t0() {
        AccessibilityManager accessibilityManager = this.V0;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    void t1(boolean z7) {
        if (this.P0 < 1) {
            this.P0 = 1;
        }
        if (!z7 && !this.R0) {
            this.Q0 = false;
        }
        if (this.P0 == 1) {
            if (z7 && this.Q0 && !this.R0 && this.f2845x != null && this.f2837q != null) {
                C();
            }
            if (!this.R0) {
                this.Q0 = false;
            }
        }
        this.P0--;
    }

    void u(int i8, int i9) {
        boolean z7;
        EdgeEffect edgeEffect = this.f2814c1;
        if (edgeEffect == null || edgeEffect.isFinished() || i8 <= 0) {
            z7 = false;
        } else {
            this.f2814c1.onRelease();
            z7 = this.f2814c1.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f2818e1;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i8 < 0) {
            this.f2818e1.onRelease();
            z7 |= this.f2818e1.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f2816d1;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i9 > 0) {
            this.f2816d1.onRelease();
            z7 |= this.f2816d1.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f2819f1;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i9 < 0) {
            this.f2819f1.onRelease();
            z7 |= this.f2819f1.isFinished();
        }
        if (z7) {
            androidx.core.view.a0.j0(this);
        }
    }

    public boolean u0() {
        return this.Z0 > 0;
    }

    public void u1(int i8) {
        getScrollingChildHelper().r(i8);
    }

    void v() {
        if (!this.O0 || this.X0) {
            b0.c.a("RV FullInvalidate");
            C();
            b0.c.b();
        } else if (this.f2817e.p()) {
            if (this.f2817e.o(4) && !this.f2817e.o(11)) {
                b0.c.a("RV PartialInvalidate");
                r1();
                H0();
                this.f2817e.w();
                if (!this.Q0) {
                    if (n0()) {
                        C();
                    } else {
                        this.f2817e.i();
                    }
                }
                t1(true);
                I0();
            } else if (this.f2817e.p()) {
                b0.c.a("RV FullInvalidate");
                C();
            } else {
                return;
            }
            b0.c.b();
        }
    }

    public void v1() {
        setScrollState(0);
        w1();
    }

    void w0(int i8) {
        if (this.f2845x != null) {
            setScrollState(2);
            this.f2845x.x1(i8);
            awakenScrollBars();
        }
    }

    void x(int i8, int i9) {
        setMeasuredDimension(p.n(i8, getPaddingLeft() + getPaddingRight(), androidx.core.view.a0.I(this)), p.n(i9, getPaddingTop() + getPaddingBottom(), androidx.core.view.a0.H(this)));
    }

    void x0() {
        int j8 = this.f2820g.j();
        for (int i8 = 0; i8 < j8; i8++) {
            ((q) this.f2820g.i(i8).getLayoutParams()).f2960c = true;
        }
        this.f2813c.s();
    }

    void x1(int i8, int i9, Object obj) {
        int i10;
        int j8 = this.f2820g.j();
        int i11 = i8 + i9;
        for (int i12 = 0; i12 < j8; i12++) {
            View i13 = this.f2820g.i(i12);
            e0 g02 = g0(i13);
            if (g02 != null && !g02.L() && (i10 = g02.f2897c) >= i8 && i10 < i11) {
                g02.b(2);
                g02.a(obj);
                ((q) i13.getLayoutParams()).f2960c = true;
            }
        }
        this.f2813c.M(i8, i9);
    }

    void y0() {
        int j8 = this.f2820g.j();
        for (int i8 = 0; i8 < j8; i8++) {
            e0 g02 = g0(this.f2820g.i(i8));
            if (g02 != null && !g02.L()) {
                g02.b(6);
            }
        }
        x0();
        this.f2813c.t();
    }

    void z(View view) {
        e0 g02 = g0(view);
        F0(view);
        h hVar = this.f2837q;
        if (!(hVar == null || g02 == null)) {
            hVar.y(g02);
        }
        List<r> list = this.W0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.W0.get(size).a(view);
            }
        }
    }
}
