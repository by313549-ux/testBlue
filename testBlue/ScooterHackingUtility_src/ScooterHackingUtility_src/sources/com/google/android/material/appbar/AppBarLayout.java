package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import androidx.core.view.j0;
import androidx.core.view.n;
import androidx.core.view.t;
import e1.k;
import e1.l;
import f0.c;
import f0.f;
import java.lang.ref.WeakReference;
import java.util.List;
import w1.h;
import w1.i;

/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    private static final int L0 = k.f6045g;
    private final List<g> H;
    private Drawable K0;
    private int[] Q;

    /* renamed from: a  reason: collision with root package name */
    private int f4264a;

    /* renamed from: c  reason: collision with root package name */
    private int f4265c;

    /* renamed from: d  reason: collision with root package name */
    private int f4266d;

    /* renamed from: e  reason: collision with root package name */
    private int f4267e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f4268g;

    /* renamed from: h  reason: collision with root package name */
    private int f4269h;

    /* renamed from: j  reason: collision with root package name */
    private j0 f4270j;

    /* renamed from: l  reason: collision with root package name */
    private List<c> f4271l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f4272m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f4273n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f4274p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4275q;

    /* renamed from: x  reason: collision with root package name */
    private int f4276x;

    /* renamed from: y  reason: collision with root package name */
    private WeakReference<View> f4277y;

    /* renamed from: z  reason: collision with root package name */
    private ValueAnimator f4278z;

    /* INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends a<T> {

        /* renamed from: k  reason: collision with root package name */
        private int f4279k;

        /* renamed from: l  reason: collision with root package name */
        private int f4280l;

        /* renamed from: m  reason: collision with root package name */
        private ValueAnimator f4281m;

        /* renamed from: n  reason: collision with root package name */
        private d f4282n;

        /* renamed from: o  reason: collision with root package name */
        private WeakReference<View> f4283o;

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f4284a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f4285b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.f4284a = coordinatorLayout;
                this.f4285b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.P(this.f4284a, this.f4285b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b implements f0.f {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ CoordinatorLayout f4287a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f4288b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ View f4289c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f4290d;

            b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8) {
                this.f4287a = coordinatorLayout;
                this.f4288b = appBarLayout;
                this.f4289c = view;
                this.f4290d = i8;
            }

            /* WARN: Multi-variable type inference failed */
            @Override // f0.f
            public boolean a(View view, f.a aVar) {
                BaseBehavior.this.q(this.f4287a, this.f4288b, this.f4289c, 0, this.f4290d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements f0.f {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AppBarLayout f4292a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f4293b;

            c(AppBarLayout appBarLayout, boolean z7) {
                this.f4292a = appBarLayout;
                this.f4293b = z7;
            }

            @Override // f0.f
            public boolean a(View view, f.a aVar) {
                this.f4292a.setExpanded(this.f4293b);
                return true;
            }
        }

        /* INFO: Access modifiers changed from: protected */
        /* loaded from: classes.dex */
        public static class d extends j0.a {
            public static final Parcelable.Creator<d> CREATOR = new a();

            /* renamed from: d  reason: collision with root package name */
            boolean f4295d;

            /* renamed from: e  reason: collision with root package name */
            int f4296e;

            /* renamed from: g  reason: collision with root package name */
            float f4297g;

            /* renamed from: h  reason: collision with root package name */
            boolean f4298h;

            /* loaded from: classes.dex */
            static class a implements Parcelable.ClassLoaderCreator<d> {
                a() {
                }

                /* renamed from: a */
                public d createFromParcel(Parcel parcel) {
                    return new d(parcel, null);
                }

                /* renamed from: b */
                public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new d(parcel, classLoader);
                }

                /* renamed from: c */
                public d[] newArray(int i8) {
                    return new d[i8];
                }
            }

            public d(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                boolean z7 = true;
                this.f4295d = parcel.readByte() != 0;
                this.f4296e = parcel.readInt();
                this.f4297g = parcel.readFloat();
                this.f4298h = parcel.readByte() == 0 ? false : z7;
            }

            public d(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // j0.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i8) {
                super.writeToParcel(parcel, i8);
                parcel.writeByte(this.f4295d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f4296e);
                parcel.writeFloat(this.f4297g);
                parcel.writeByte(this.f4298h ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        private void S(CoordinatorLayout coordinatorLayout, T t8, View view) {
            if (M() != (-t8.getTotalScrollRange()) && view.canScrollVertically(1)) {
                T(coordinatorLayout, t8, c.a.f6469q, false);
            }
            if (M() == 0) {
                return;
            }
            if (view.canScrollVertically(-1)) {
                int i8 = -t8.getDownNestedPreScrollRange();
                if (i8 != 0) {
                    a0.o0(coordinatorLayout, c.a.f6470r, null, new b(coordinatorLayout, t8, view, i8));
                    return;
                }
                return;
            }
            T(coordinatorLayout, t8, c.a.f6470r, true);
        }

        private void T(CoordinatorLayout coordinatorLayout, T t8, c.a aVar, boolean z7) {
            a0.o0(coordinatorLayout, aVar, null, new c(t8, z7));
        }

        private void U(CoordinatorLayout coordinatorLayout, T t8, int i8, float f8) {
            int abs = Math.abs(M() - i8);
            float abs2 = Math.abs(f8);
            V(coordinatorLayout, t8, i8, abs2 > 0.0f ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / t8.getHeight()) + 1.0f) * 150.0f));
        }

        private void V(CoordinatorLayout coordinatorLayout, T t8, int i8, int i9) {
            int M = M();
            if (M == i8) {
                ValueAnimator valueAnimator = this.f4281m;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f4281m.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f4281m;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f4281m = valueAnimator3;
                valueAnimator3.setInterpolator(f1.a.f6493e);
                this.f4281m.addUpdateListener(new a(coordinatorLayout, t8));
            } else {
                valueAnimator2.cancel();
            }
            this.f4281m.setDuration(Math.min(i9, 600));
            this.f4281m.setIntValues(M, i8);
            this.f4281m.start();
        }

        private boolean X(CoordinatorLayout coordinatorLayout, T t8, View view) {
            return t8.j() && coordinatorLayout.getHeight() - view.getHeight() <= t8.getHeight();
        }

        private static boolean Y(int i8, int i9) {
            return (i8 & i9) == i9;
        }

        private View Z(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = coordinatorLayout.getChildAt(i8);
                if ((childAt instanceof n) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View a0(AppBarLayout appBarLayout, int i8) {
            int abs = Math.abs(i8);
            int childCount = appBarLayout.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = appBarLayout.getChildAt(i9);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int b0(T t8, int i8) {
            int childCount = t8.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = t8.getChildAt(i9);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                f fVar = (f) childAt.getLayoutParams();
                if (Y(fVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) fVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) fVar).bottomMargin;
                }
                int i10 = -i8;
                if (top <= i10 && bottom >= i10) {
                    return i9;
                }
            }
            return -1;
        }

        private int e0(T t8, int i8) {
            int abs = Math.abs(i8);
            int childCount = t8.getChildCount();
            int i9 = 0;
            int i10 = 0;
            while (true) {
                if (i10 >= childCount) {
                    break;
                }
                View childAt = t8.getChildAt(i10);
                f fVar = (f) childAt.getLayoutParams();
                Interpolator d8 = fVar.d();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i10++;
                } else if (d8 != null) {
                    int c8 = fVar.c();
                    if ((c8 & 1) != 0) {
                        i9 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) fVar).topMargin + ((LinearLayout.LayoutParams) fVar).bottomMargin;
                        if ((c8 & 2) != 0) {
                            i9 -= a0.H(childAt);
                        }
                    }
                    if (a0.C(childAt)) {
                        i9 -= t8.getTopInset();
                    }
                    if (i9 > 0) {
                        float f8 = i9;
                        return Integer.signum(i8) * (childAt.getTop() + Math.round(f8 * d8.getInterpolation((abs - childAt.getTop()) / f8)));
                    }
                }
            }
            return i8;
        }

        private boolean p0(CoordinatorLayout coordinatorLayout, T t8) {
            List<View> s8 = coordinatorLayout.s(t8);
            int size = s8.size();
            for (int i8 = 0; i8 < size; i8++) {
                CoordinatorLayout.c f8 = ((CoordinatorLayout.f) s8.get(i8).getLayoutParams()).f();
                if (f8 instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) f8).K() != 0;
                }
            }
            return false;
        }

        private void q0(CoordinatorLayout coordinatorLayout, T t8) {
            int M = M();
            int b02 = b0(t8, M);
            if (b02 >= 0) {
                View childAt = t8.getChildAt(b02);
                f fVar = (f) childAt.getLayoutParams();
                int c8 = fVar.c();
                if ((c8 & 17) == 17) {
                    int i8 = -childAt.getTop();
                    int i9 = -childAt.getBottom();
                    if (b02 == t8.getChildCount() - 1) {
                        i9 += t8.getTopInset() + t8.getPaddingTop();
                    }
                    if (Y(c8, 2)) {
                        i9 += a0.H(childAt);
                    } else if (Y(c8, 5)) {
                        int H = a0.H(childAt) + i9;
                        if (M < H) {
                            i8 = H;
                        } else {
                            i9 = H;
                        }
                    }
                    if (Y(c8, 32)) {
                        i8 += ((LinearLayout.LayoutParams) fVar).topMargin;
                        i9 -= ((LinearLayout.LayoutParams) fVar).bottomMargin;
                    }
                    if (M < (i9 + i8) / 2) {
                        i8 = i9;
                    }
                    U(coordinatorLayout, t8, a0.a.b(i8, -t8.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void r0(CoordinatorLayout coordinatorLayout, T t8) {
            a0.m0(coordinatorLayout, c.a.f6469q.b());
            a0.m0(coordinatorLayout, c.a.f6470r.b());
            View Z = Z(coordinatorLayout);
            if (Z != null && t8.getTotalScrollRange() != 0 && (((CoordinatorLayout.f) Z.getLayoutParams()).f() instanceof ScrollingViewBehavior)) {
                S(coordinatorLayout, t8, Z);
            }
        }

        private void s0(CoordinatorLayout coordinatorLayout, T t8, int i8, int i9, boolean z7) {
            View a02 = a0(t8, i8);
            boolean z8 = false;
            if (a02 != null) {
                int c8 = ((f) a02.getLayoutParams()).c();
                if ((c8 & 1) != 0) {
                    int H = a0.H(a02);
                    if (i9 <= 0 || (c8 & 12) == 0 ? !((c8 & 2) == 0 || (-i8) < (a02.getBottom() - H) - t8.getTopInset()) : (-i8) >= (a02.getBottom() - H) - t8.getTopInset()) {
                        z8 = true;
                    }
                }
            }
            if (t8.l()) {
                z8 = t8.v(Z(coordinatorLayout));
            }
            boolean s8 = t8.s(z8);
            if (z7 || (s8 && p0(coordinatorLayout, t8))) {
                t8.jumpDrawablesToCurrentState();
            }
        }

        @Override // com.google.android.material.appbar.a
        int M() {
            return E() + this.f4279k;
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: W */
        public boolean H(T t8) {
            WeakReference<View> weakReference = this.f4283o;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: c0 */
        public int K(T t8) {
            return -t8.getDownNestedScrollRange();
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: d0 */
        public int L(T t8) {
            return t8.getTotalScrollRange();
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: f0 */
        public void N(CoordinatorLayout coordinatorLayout, T t8) {
            q0(coordinatorLayout, t8);
            if (t8.l()) {
                t8.s(t8.v(Z(coordinatorLayout)));
            }
        }

        /* renamed from: g0 */
        public boolean l(CoordinatorLayout coordinatorLayout, T t8, int i8) {
            int i9;
            boolean l8 = super.l(coordinatorLayout, t8, i8);
            int pendingAction = t8.getPendingAction();
            d dVar = this.f4282n;
            if (dVar == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z7 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        i9 = -t8.getUpNestedPreScrollRange();
                        if (z7) {
                            U(coordinatorLayout, t8, i9, 0.0f);
                        }
                        P(coordinatorLayout, t8, i9);
                    } else if ((pendingAction & 1) != 0) {
                        if (z7) {
                            U(coordinatorLayout, t8, 0, 0.0f);
                        } else {
                            P(coordinatorLayout, t8, 0);
                        }
                    }
                }
            } else if (dVar.f4295d) {
                i9 = -t8.getTotalScrollRange();
                P(coordinatorLayout, t8, i9);
            } else {
                View childAt = t8.getChildAt(dVar.f4296e);
                P(coordinatorLayout, t8, (-childAt.getBottom()) + (this.f4282n.f4298h ? a0.H(childAt) + t8.getTopInset() : Math.round(childAt.getHeight() * this.f4282n.f4297g)));
            }
            t8.o();
            this.f4282n = null;
            G(a0.a.b(E(), -t8.getTotalScrollRange(), 0));
            s0(coordinatorLayout, t8, E(), 0, true);
            t8.m(E());
            r0(coordinatorLayout, t8);
            return l8;
        }

        /* renamed from: h0 */
        public boolean m(CoordinatorLayout coordinatorLayout, T t8, int i8, int i9, int i10, int i11) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t8.getLayoutParams())).height != -2) {
                return super.m(coordinatorLayout, t8, i8, i9, i10, i11);
            }
            coordinatorLayout.J(t8, i8, i9, View.MeasureSpec.makeMeasureSpec(0, 0), i11);
            return true;
        }

        /* renamed from: i0 */
        public void q(CoordinatorLayout coordinatorLayout, T t8, View view, int i8, int i9, int[] iArr, int i10) {
            int i11;
            int i12;
            if (i9 != 0) {
                if (i9 < 0) {
                    int i13 = -t8.getTotalScrollRange();
                    i11 = t8.getDownNestedPreScrollRange() + i13;
                    i12 = i13;
                } else {
                    i12 = -t8.getUpNestedPreScrollRange();
                    i11 = 0;
                }
                if (i12 != i11) {
                    iArr[1] = O(coordinatorLayout, t8, i9, i12, i11);
                }
            }
            if (t8.l()) {
                t8.s(t8.v(view));
            }
        }

        /* renamed from: j0 */
        public void t(CoordinatorLayout coordinatorLayout, T t8, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            if (i11 < 0) {
                iArr[1] = O(coordinatorLayout, t8, i11, -t8.getDownNestedScrollRange(), 0);
            }
            if (i11 == 0) {
                r0(coordinatorLayout, t8);
            }
        }

        /* renamed from: k0 */
        public void x(CoordinatorLayout coordinatorLayout, T t8, Parcelable parcelable) {
            if (parcelable instanceof d) {
                d dVar = (d) parcelable;
                this.f4282n = dVar;
                super.x(coordinatorLayout, t8, dVar.r());
                return;
            }
            super.x(coordinatorLayout, t8, parcelable);
            this.f4282n = null;
        }

        /* renamed from: l0 */
        public Parcelable y(CoordinatorLayout coordinatorLayout, T t8) {
            Parcelable y7 = super.y(coordinatorLayout, t8);
            int E = E();
            int childCount = t8.getChildCount();
            boolean z7 = false;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = t8.getChildAt(i8);
                int bottom = childAt.getBottom() + E;
                if (childAt.getTop() + E <= 0 && bottom >= 0) {
                    d dVar = new d(y7);
                    dVar.f4295d = (-E()) >= t8.getTotalScrollRange();
                    dVar.f4296e = i8;
                    if (bottom == a0.H(childAt) + t8.getTopInset()) {
                        z7 = true;
                    }
                    dVar.f4298h = z7;
                    dVar.f4297g = bottom / childAt.getHeight();
                    return dVar;
                }
            }
            return y7;
        }

        /* renamed from: m0 */
        public boolean A(CoordinatorLayout coordinatorLayout, T t8, View view, View view2, int i8, int i9) {
            ValueAnimator valueAnimator;
            boolean z7 = (i8 & 2) != 0 && (t8.l() || X(coordinatorLayout, t8, view));
            if (z7 && (valueAnimator = this.f4281m) != null) {
                valueAnimator.cancel();
            }
            this.f4283o = null;
            this.f4280l = i9;
            return z7;
        }

        /* renamed from: n0 */
        public void C(CoordinatorLayout coordinatorLayout, T t8, View view, int i8) {
            if (this.f4280l == 0 || i8 == 1) {
                q0(coordinatorLayout, t8);
                if (t8.l()) {
                    t8.s(t8.v(view));
                }
            }
            this.f4283o = new WeakReference<>(view);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: o0 */
        public int Q(CoordinatorLayout coordinatorLayout, T t8, int i8, int i9, int i10) {
            int M = M();
            int i11 = 0;
            if (i9 == 0 || M < i9 || M > i10) {
                this.f4279k = 0;
            } else {
                int b8 = a0.a.b(i8, i9, i10);
                if (M != b8) {
                    int e02 = t8.h() ? e0(t8, b8) : b8;
                    boolean G = G(e02);
                    i11 = M - b8;
                    this.f4279k = b8 - e02;
                    if (G) {
                        while (i11 < t8.getChildCount()) {
                            f fVar = (f) t8.getChildAt(i11).getLayoutParams();
                            d b9 = fVar.b();
                            if (!(b9 == null || (fVar.c() & 1) == 0)) {
                                b9.a(t8, t8.getChildAt(i11), E());
                            }
                            i11++;
                        }
                    }
                    if (!G && t8.h()) {
                        coordinatorLayout.g(t8);
                    }
                    t8.m(E());
                    s0(coordinatorLayout, t8, b8, b8 < M ? -1 : 1, false);
                }
            }
            r0(coordinatorLayout, t8);
            return i11;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ int E() {
            return super.E();
        }

        @Override // com.google.android.material.appbar.c
        public /* bridge */ /* synthetic */ boolean G(int i8) {
            return super.G(i8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean g0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8) {
            return super.l(coordinatorLayout, appBarLayout, i8);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean h0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i8, int i9, int i10, int i11) {
            return super.m(coordinatorLayout, appBarLayout, i8, i9, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void i0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8, int i9, int[] iArr, int i10) {
            super.q(coordinatorLayout, appBarLayout, view, i8, i9, iArr, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void j0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            super.t(coordinatorLayout, appBarLayout, view, i8, i9, i10, i11, i12, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void k0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.x(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable l0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.y(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean m0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i8, int i9) {
            return super.A(coordinatorLayout, appBarLayout, view, view2, i8, i9);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void n0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i8) {
            super.C(coordinatorLayout, appBarLayout, view, i8);
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends b {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.G4);
            O(obtainStyledAttributes.getDimensionPixelSize(l.H4, 0));
            obtainStyledAttributes.recycle();
        }

        private static int R(AppBarLayout appBarLayout) {
            CoordinatorLayout.c f8 = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (f8 instanceof BaseBehavior) {
                return ((BaseBehavior) f8).M();
            }
            return 0;
        }

        private void S(View view, View view2) {
            CoordinatorLayout.c f8 = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (f8 instanceof BaseBehavior) {
                a0.d0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) f8).f4279k) + M()) - I(view2));
            }
        }

        private void T(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.l()) {
                    appBarLayout.s(appBarLayout.v(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.b
        float J(View view) {
            int i8;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int R = R(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + R > downNestedPreScrollRange) && (i8 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (R / i8) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.b
        int L(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.L(view);
        }

        /* INFO: Access modifiers changed from: package-private */
        /* renamed from: Q */
        public AppBarLayout H(List<View> list) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = list.get(i8);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            S(view, view2);
            T(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void i(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                a0.m0(coordinatorLayout, c.a.f6469q.b());
                a0.m0(coordinatorLayout, c.a.f6470r.b());
            }
        }

        @Override // com.google.android.material.appbar.c, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i8) {
            return super.l(coordinatorLayout, view, i8);
        }

        @Override // com.google.android.material.appbar.b, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean m(CoordinatorLayout coordinatorLayout, View view, int i8, int i9, int i10, int i11) {
            return super.m(coordinatorLayout, view, i8, i9, i10, i11);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean w(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z7) {
            AppBarLayout Q = H(coordinatorLayout.r(view));
            if (Q != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f4321d;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    Q.p(false, !z7);
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class a implements t {
        a() {
        }

        @Override // androidx.core.view.t
        public j0 a(View view, j0 j0Var) {
            return AppBarLayout.this.n(j0Var);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h f4300a;

        b(h hVar) {
            this.f4300a = hVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.f4300a.a0(floatValue);
            if (AppBarLayout.this.K0 instanceof h) {
                ((h) AppBarLayout.this.K0).a0(floatValue);
            }
            for (g gVar : AppBarLayout.this.H) {
                gVar.a(floatValue, this.f4300a.A());
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c<T extends AppBarLayout> {
        void a(T t8, int i8);
    }

    /* loaded from: classes.dex */
    public static abstract class d {
        public abstract void a(AppBarLayout appBarLayout, View view, float f8);
    }

    /* loaded from: classes.dex */
    public static class e extends d {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f4302a = new Rect();

        /* renamed from: b  reason: collision with root package name */
        private final Rect f4303b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.d
        public void a(AppBarLayout appBarLayout, View view, float f8) {
            b(this.f4302a, appBarLayout, view);
            float abs = this.f4302a.top - Math.abs(f8);
            if (abs <= 0.0f) {
                float a8 = 1.0f - a0.a.a(Math.abs(abs / this.f4302a.height()), 0.0f, 1.0f);
                float height = (-abs) - ((this.f4302a.height() * 0.3f) * (1.0f - (a8 * a8)));
                view.setTranslationY(height);
                view.getDrawingRect(this.f4303b);
                this.f4303b.offset(0, (int) (-height));
                a0.A0(view, this.f4303b);
                return;
            }
            a0.A0(view, null);
            view.setTranslationY(0.0f);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends LinearLayout.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        int f4304a;

        /* renamed from: b  reason: collision with root package name */
        private d f4305b;

        /* renamed from: c  reason: collision with root package name */
        Interpolator f4306c;

        public f(int i8, int i9) {
            super(i8, i9);
            this.f4304a = 1;
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4304a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.f6245u);
            this.f4304a = obtainStyledAttributes.getInt(l.f6262w, 0);
            f(a(obtainStyledAttributes.getInt(l.f6254v, 0)));
            int i8 = l.f6270x;
            if (obtainStyledAttributes.hasValue(i8)) {
                this.f4306c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i8, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4304a = 1;
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f4304a = 1;
        }

        public f(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f4304a = 1;
        }

        private d a(int i8) {
            if (i8 != 1) {
                return null;
            }
            return new e();
        }

        public d b() {
            return this.f4305b;
        }

        public int c() {
            return this.f4304a;
        }

        public Interpolator d() {
            return this.f4306c;
        }

        boolean e() {
            int i8 = this.f4304a;
            return (i8 & 1) == 1 && (i8 & 10) != 0;
        }

        public void f(d dVar) {
            this.f4305b = dVar;
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(float f8, int i8);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e1.b.b_res_0x7f040034);
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppBarLayout(android.content.Context r11, android.util.AttributeSet r12, int r13) {
        /*
            r10 = this;
            int r4 = com.google.android.material.appbar.AppBarLayout.L0
            android.content.Context r11 = y1.a.c(r11, r12, r13, r4)
            r10.<init>(r11, r12, r13)
            r11 = -1
            r10.f4265c = r11
            r10.f4266d = r11
            r10.f4267e = r11
            r6 = 0
            r10.f4269h = r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r10.H = r0
            android.content.Context r7 = r10.getContext()
            r0 = 1
            r10.setOrientation(r0)
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 21
            if (r8 < r9) goto L_0x0036
            android.view.ViewOutlineProvider r0 = r10.getOutlineProvider()
            android.view.ViewOutlineProvider r1 = android.view.ViewOutlineProvider.BACKGROUND
            if (r0 != r1) goto L_0x0033
            com.google.android.material.appbar.e.a(r10)
        L_0x0033:
            com.google.android.material.appbar.e.c(r10, r12, r13, r4)
        L_0x0036:
            int[] r2 = e1.l.f6155k
            int[] r5 = new int[r6]
            r0 = r7
            r1 = r12
            r3 = r13
            android.content.res.TypedArray r12 = com.google.android.material.internal.j.h(r0, r1, r2, r3, r4, r5)
            int r13 = e1.l.f6164l
            android.graphics.drawable.Drawable r13 = r12.getDrawable(r13)
            androidx.core.view.a0.x0(r10, r13)
            android.graphics.drawable.Drawable r13 = r10.getBackground()
            boolean r13 = r13 instanceof android.graphics.drawable.ColorDrawable
            if (r13 == 0) goto L_0x006e
            android.graphics.drawable.Drawable r13 = r10.getBackground()
            android.graphics.drawable.ColorDrawable r13 = (android.graphics.drawable.ColorDrawable) r13
            w1.h r0 = new w1.h
            r0.<init>()
            int r13 = r13.getColor()
            android.content.res.ColorStateList r13 = android.content.res.ColorStateList.valueOf(r13)
            r0.b0(r13)
            r0.Q(r7)
            androidx.core.view.a0.x0(r10, r0)
        L_0x006e:
            int r13 = e1.l.f6200p
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x007d
            boolean r13 = r12.getBoolean(r13, r6)
            r10.q(r13, r6, r6)
        L_0x007d:
            if (r8 < r9) goto L_0x008f
            int r13 = e1.l.f6191o
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x008f
            int r13 = r12.getDimensionPixelSize(r13, r6)
            float r13 = (float) r13
            com.google.android.material.appbar.e.b(r10, r13)
        L_0x008f:
            r13 = 26
            if (r8 < r13) goto L_0x00b1
            int r13 = e1.l.f6182n
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x00a2
            boolean r13 = r12.getBoolean(r13, r6)
            r10.setKeyboardNavigationCluster(r13)
        L_0x00a2:
            int r13 = e1.l.f6173m
            boolean r0 = r12.hasValue(r13)
            if (r0 == 0) goto L_0x00b1
            boolean r13 = r12.getBoolean(r13, r6)
            r10.setTouchscreenBlocksFocus(r13)
        L_0x00b1:
            int r13 = e1.l.f6209q
            boolean r13 = r12.getBoolean(r13, r6)
            r10.f4275q = r13
            int r13 = e1.l.f6218r
            int r11 = r12.getResourceId(r13, r11)
            r10.f4276x = r11
            int r11 = e1.l.f6227s
            android.graphics.drawable.Drawable r11 = r12.getDrawable(r11)
            r10.setStatusBarForeground(r11)
            r12.recycle()
            com.google.android.material.appbar.AppBarLayout$a r11 = new com.google.android.material.appbar.AppBarLayout$a
            r11.<init>()
            androidx.core.view.a0.F0(r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void c() {
        WeakReference<View> weakReference = this.f4277y;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f4277y = null;
    }

    private View d(View view) {
        int i8;
        if (this.f4277y == null && (i8 = this.f4276x) != -1) {
            View findViewById = view != null ? view.findViewById(i8) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f4276x);
            }
            if (findViewById != null) {
                this.f4277y = new WeakReference<>(findViewById);
            }
        }
        WeakReference<View> weakReference = this.f4277y;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean i() {
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            if (((f) getChildAt(i8).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void k() {
        this.f4265c = -1;
        this.f4266d = -1;
        this.f4267e = -1;
    }

    private void q(boolean z7, boolean z8, boolean z9) {
        int i8 = 0;
        int i9 = (z7 ? 1 : 2) | (z8 ? 4 : 0);
        if (z9) {
            i8 = 8;
        }
        this.f4269h = i9 | i8;
        requestLayout();
    }

    private boolean r(boolean z7) {
        if (this.f4273n == z7) {
            return false;
        }
        this.f4273n = z7;
        refreshDrawableState();
        return true;
    }

    private boolean u() {
        return this.K0 != null && getTopInset() > 0;
    }

    private boolean w() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return childAt.getVisibility() != 8 && !a0.C(childAt);
    }

    private void x(h hVar, boolean z7) {
        float dimension = getResources().getDimension(e1.d.a_res_0x7f070064);
        float f8 = z7 ? 0.0f : dimension;
        if (!z7) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.f4278z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f8, dimension);
        this.f4278z = ofFloat;
        ofFloat.setDuration(getResources().getInteger(e1.g.f6028a));
        this.f4278z.setInterpolator(f1.a.f6489a);
        this.f4278z.addUpdateListener(new b(hVar));
        this.f4278z.start();
    }

    private void y() {
        setWillNotDraw(!u());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (u()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f4264a);
            this.K0.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.K0;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public f generateDefaultLayoutParams() {
        return new f(-1, -2);
    }

    /* renamed from: f */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (Build.VERSION.SDK_INT < 19 || !(layoutParams instanceof LinearLayout.LayoutParams)) ? layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams) : new f((LinearLayout.LayoutParams) layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    int getDownNestedPreScrollRange() {
        int i8;
        int H;
        int i9 = this.f4266d;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            f fVar = (f) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i11 = fVar.f4304a;
            if ((i11 & 5) == 5) {
                int i12 = ((LinearLayout.LayoutParams) fVar).topMargin + ((LinearLayout.LayoutParams) fVar).bottomMargin;
                if ((i11 & 8) != 0) {
                    H = a0.H(childAt);
                } else if ((i11 & 2) != 0) {
                    H = measuredHeight - a0.H(childAt);
                } else {
                    i8 = i12 + measuredHeight;
                    if (childCount == 0 && a0.C(childAt)) {
                        i8 = Math.min(i8, measuredHeight - getTopInset());
                    }
                    i10 += i8;
                }
                i8 = i12 + H;
                if (childCount == 0) {
                    i8 = Math.min(i8, measuredHeight - getTopInset());
                }
                i10 += i8;
            } else if (i10 > 0) {
                break;
            }
        }
        int max = Math.max(0, i10);
        this.f4266d = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i8 = this.f4267e;
        if (i8 != -1) {
            return i8;
        }
        int childCount = getChildCount();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            f fVar = (f) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) fVar).topMargin + ((LinearLayout.LayoutParams) fVar).bottomMargin;
            int i11 = fVar.f4304a;
            if ((i11 & 1) == 0) {
                break;
            }
            i10 += measuredHeight;
            if ((i11 & 2) != 0) {
                i10 -= a0.H(childAt);
                break;
            }
            i9++;
        }
        int max = Math.max(0, i10);
        this.f4267e = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f4276x;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int H = a0.H(this);
        if (H == 0) {
            int childCount = getChildCount();
            H = childCount >= 1 ? a0.H(getChildAt(childCount - 1)) : 0;
            if (H == 0) {
                return getHeight() / 3;
            }
        }
        return (H * 2) + topInset;
    }

    int getPendingAction() {
        return this.f4269h;
    }

    public Drawable getStatusBarForeground() {
        return this.K0;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        j0 j0Var = this.f4270j;
        if (j0Var != null) {
            return j0Var.l();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i8 = this.f4265c;
        if (i8 != -1) {
            return i8;
        }
        int childCount = getChildCount();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            f fVar = (f) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i11 = fVar.f4304a;
            if ((i11 & 1) == 0) {
                break;
            }
            i10 += measuredHeight + ((LinearLayout.LayoutParams) fVar).topMargin + ((LinearLayout.LayoutParams) fVar).bottomMargin;
            if (i9 == 0 && a0.C(childAt)) {
                i10 -= getTopInset();
            }
            if ((i11 & 2) != 0) {
                i10 -= a0.H(childAt);
                break;
            }
            i9++;
        }
        int max = Math.max(0, i10);
        this.f4265c = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean h() {
        return this.f4268g;
    }

    boolean j() {
        return getTotalScrollRange() != 0;
    }

    public boolean l() {
        return this.f4275q;
    }

    void m(int i8) {
        this.f4264a = i8;
        if (!willNotDraw()) {
            a0.j0(this);
        }
        List<c> list = this.f4271l;
        if (list != null) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                c cVar = this.f4271l.get(i9);
                if (cVar != null) {
                    cVar.a(this, i8);
                }
            }
        }
    }

    j0 n(j0 j0Var) {
        j0 j0Var2 = a0.C(this) ? j0Var : null;
        if (!e0.c.a(this.f4270j, j0Var2)) {
            this.f4270j = j0Var2;
            y();
            requestLayout();
        }
        return j0Var;
    }

    void o() {
        this.f4269h = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        if (this.Q == null) {
            this.Q = new int[4];
        }
        int[] iArr = this.Q;
        int[] onCreateDrawableState = super.onCreateDrawableState(i8 + iArr.length);
        boolean z7 = this.f4273n;
        int i9 = e1.b.K_res_0x7f040387;
        if (!z7) {
            i9 = -i9;
        }
        iArr[0] = i9;
        iArr[1] = (!z7 || !this.f4274p) ? -e1.b.L_res_0x7f040388 : e1.b.L_res_0x7f040388;
        int i10 = e1.b.I_res_0x7f040385;
        if (!z7) {
            i10 = -i10;
        }
        iArr[2] = i10;
        iArr[3] = (!z7 || !this.f4274p) ? -e1.b.H_res_0x7f040384 : e1.b.H_res_0x7f040384;
        return LinearLayout.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        super.onLayout(z7, i8, i9, i10, i11);
        boolean z8 = true;
        if (a0.C(this) && w()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                a0.d0(getChildAt(childCount), topInset);
            }
        }
        k();
        this.f4268g = false;
        int childCount2 = getChildCount();
        int i12 = 0;
        while (true) {
            if (i12 >= childCount2) {
                break;
            } else if (((f) getChildAt(i12).getLayoutParams()).d() != null) {
                this.f4268g = true;
                break;
            } else {
                i12++;
            }
        }
        Drawable drawable = this.K0;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f4272m) {
            if (!this.f4275q && !i()) {
                z8 = false;
            }
            r(z8);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        int mode = View.MeasureSpec.getMode(i9);
        if (mode != 1073741824 && a0.C(this) && w()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = a0.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i9));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        k();
    }

    public void p(boolean z7, boolean z8) {
        q(z7, z8, true);
    }

    boolean s(boolean z7) {
        return t(z7, !this.f4272m);
    }

    @Override // android.view.View
    public void setElevation(float f8) {
        super.setElevation(f8);
        i.d(this, f8);
    }

    public void setExpanded(boolean z7) {
        p(z7, a0.W(this));
    }

    public void setLiftOnScroll(boolean z7) {
        this.f4275q = z7;
    }

    public void setLiftOnScrollTargetViewId(int i8) {
        this.f4276x = i8;
        c();
    }

    public void setLiftableOverrideEnabled(boolean z7) {
        this.f4272m = z7;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i8) {
        if (i8 == 1) {
            super.setOrientation(i8);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.K0;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.K0 = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.K0.setState(getDrawableState());
                }
                y.a.m(this.K0, a0.F(this));
                this.K0.setVisible(getVisibility() == 0, false);
                this.K0.setCallback(this);
            }
            y();
            a0.j0(this);
        }
    }

    public void setStatusBarForegroundColor(int i8) {
        setStatusBarForeground(new ColorDrawable(i8));
    }

    public void setStatusBarForegroundResource(int i8) {
        setStatusBarForeground(f.a.b(getContext(), i8));
    }

    @Deprecated
    public void setTargetElevation(float f8) {
        if (Build.VERSION.SDK_INT >= 21) {
            e.b(this, f8);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z7 = i8 == 0;
        Drawable drawable = this.K0;
        if (drawable != null) {
            drawable.setVisible(z7, false);
        }
    }

    boolean t(boolean z7, boolean z8) {
        if (!z8 || this.f4274p == z7) {
            return false;
        }
        this.f4274p = z7;
        refreshDrawableState();
        if (!this.f4275q || !(getBackground() instanceof h)) {
            return true;
        }
        x((h) getBackground(), z7);
        return true;
    }

    boolean v(View view) {
        View d8 = d(view);
        if (d8 != null) {
            view = d8;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.K0;
    }
}
