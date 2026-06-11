package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a0;
import androidx.core.view.j0;
import com.google.android.material.internal.p;
import e1.j;
import e1.k;
import e1.l;
import f0.c;
import f0.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import k0.c;
import w1.m;

/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a0  reason: collision with root package name */
    private static final int f4402a0 = k.f6046h;
    int A;
    float B;
    int C;
    float D;
    boolean E;
    private boolean F;
    private boolean G;
    int H;
    int I;
    k0.c J;
    private boolean K;
    private int L;
    private boolean M;
    private int N;
    int O;
    int P;
    WeakReference<V> Q;
    WeakReference<View> R;
    private final ArrayList<f> S;
    private VelocityTracker T;
    int U;
    private int V;
    boolean W;
    private Map<View, Integer> X;
    private int Y;
    private final c.AbstractC0116c Z;

    /* renamed from: a  reason: collision with root package name */
    private int f4403a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f4404b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4405c;

    /* renamed from: d  reason: collision with root package name */
    private float f4406d;

    /* renamed from: e  reason: collision with root package name */
    private int f4407e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f4408f;

    /* renamed from: g  reason: collision with root package name */
    private int f4409g;

    /* renamed from: h  reason: collision with root package name */
    private int f4410h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f4411i;

    /* renamed from: j  reason: collision with root package name */
    private w1.h f4412j;

    /* renamed from: k  reason: collision with root package name */
    private int f4413k;

    /* renamed from: l  reason: collision with root package name */
    private int f4414l;

    /* renamed from: m  reason: collision with root package name */
    private int f4415m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f4416n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f4417o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f4418p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f4419q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f4420r;

    /* renamed from: s  reason: collision with root package name */
    private int f4421s;

    /* renamed from: t  reason: collision with root package name */
    private int f4422t;

    /* renamed from: u  reason: collision with root package name */
    private m f4423u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f4424v;

    /* renamed from: w  reason: collision with root package name */
    private BottomSheetBehavior<V>.h f4425w;

    /* renamed from: x  reason: collision with root package name */
    private ValueAnimator f4426x;

    /* renamed from: y  reason: collision with root package name */
    int f4427y;

    /* renamed from: z  reason: collision with root package name */
    int f4428z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f4429a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f4430c;

        a(View view, int i8) {
            this.f4429a = view;
            this.f4430c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.y0(this.f4429a, this.f4430c);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f4412j != null) {
                BottomSheetBehavior.this.f4412j.c0(floatValue);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements p.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f4433a;

        c(boolean z7) {
            this.f4433a = z7;
        }

        @Override // com.google.android.material.internal.p.d
        public j0 a(View view, j0 j0Var, p.e eVar) {
            BottomSheetBehavior.this.f4422t = j0Var.l();
            boolean g8 = p.g(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f4417o) {
                BottomSheetBehavior.this.f4421s = j0Var.i();
                paddingBottom = eVar.f4896d + BottomSheetBehavior.this.f4421s;
            }
            if (BottomSheetBehavior.this.f4418p) {
                paddingLeft = (g8 ? eVar.f4895c : eVar.f4893a) + j0Var.j();
            }
            if (BottomSheetBehavior.this.f4419q) {
                paddingRight = (g8 ? eVar.f4893a : eVar.f4895c) + j0Var.k();
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f4433a) {
                BottomSheetBehavior.this.f4415m = j0Var.g().f11038d;
            }
            if (BottomSheetBehavior.this.f4417o || this.f4433a) {
                BottomSheetBehavior.this.J0(false);
            }
            return j0Var;
        }
    }

    /* loaded from: classes.dex */
    class d extends c.AbstractC0116c {

        /* renamed from: a  reason: collision with root package name */
        private long f4435a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.P + bottomSheetBehavior.c0()) / 2;
        }

        @Override // k0.c.AbstractC0116c
        public int a(View view, int i8, int i9) {
            return view.getLeft();
        }

        @Override // k0.c.AbstractC0116c
        public int b(View view, int i8, int i9) {
            int c02 = BottomSheetBehavior.this.c0();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return a0.a.b(i8, c02, bottomSheetBehavior.E ? bottomSheetBehavior.P : bottomSheetBehavior.C);
        }

        @Override // k0.c.AbstractC0116c
        public int e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.E ? bottomSheetBehavior.P : bottomSheetBehavior.C;
        }

        @Override // k0.c.AbstractC0116c
        public void j(int i8) {
            if (i8 == 1 && BottomSheetBehavior.this.G) {
                BottomSheetBehavior.this.w0(1);
            }
        }

        @Override // k0.c.AbstractC0116c
        public void k(View view, int i8, int i9, int i10, int i11) {
            BottomSheetBehavior.this.Z(i9);
        }

        /* WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
            if (java.lang.Math.abs(r9.getTop() - r8.f4436b.c0()) < java.lang.Math.abs(r9.getTop() - r8.f4436b.A)) goto L_0x00a0;
         */
        /* WARN: Code restructure failed: missing block: B:43:0x00e7, code lost:
            if (r8.f4436b.D0() == false) goto L_0x00ea;
         */
        /* WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
            r10 = r8.f4436b.A;
         */
        /* WARN: Code restructure failed: missing block: B:48:0x010e, code lost:
            if (java.lang.Math.abs(r10 - r8.f4436b.f4428z) < java.lang.Math.abs(r10 - r8.f4436b.C)) goto L_0x0010;
         */
        /* WARN: Code restructure failed: missing block: B:54:0x012a, code lost:
            if (r8.f4436b.D0() != false) goto L_0x00c1;
         */
        /* WARN: Code restructure failed: missing block: B:58:0x0144, code lost:
            if (r8.f4436b.D0() == false) goto L_0x00ea;
         */
        @Override // k0.c.AbstractC0116c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void l(android.view.View r9, float r10, float r11) {
            /*
                Method dump skipped, instructions count: 338
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d.l(android.view.View, float, float):void");
        }

        @Override // k0.c.AbstractC0116c
        public boolean m(View view, int i8) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i9 = bottomSheetBehavior.H;
            if (i9 == 1 || bottomSheetBehavior.W) {
                return false;
            }
            if (i9 == 3 && bottomSheetBehavior.U == i8) {
                WeakReference<View> weakReference = bottomSheetBehavior.R;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f4435a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.Q;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements f0.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4437a;

        e(int i8) {
            this.f4437a = i8;
        }

        @Override // f0.f
        public boolean a(View view, f.a aVar) {
            BottomSheetBehavior.this.v0(this.f4437a);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
        public abstract void a(View view, float f8);

        public abstract void b(View view, int i8);
    }

    /* INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class g extends j0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        final int f4439d;

        /* renamed from: e  reason: collision with root package name */
        int f4440e;

        /* renamed from: g  reason: collision with root package name */
        boolean f4441g;

        /* renamed from: h  reason: collision with root package name */
        boolean f4442h;

        /* renamed from: j  reason: collision with root package name */
        boolean f4443j;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            /* renamed from: c */
            public g[] newArray(int i8) {
                return new g[i8];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4439d = parcel.readInt();
            this.f4440e = parcel.readInt();
            boolean z7 = false;
            this.f4441g = parcel.readInt() == 1;
            this.f4442h = parcel.readInt() == 1;
            this.f4443j = parcel.readInt() == 1 ? true : z7;
        }

        public g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f4439d = bottomSheetBehavior.H;
            this.f4440e = ((BottomSheetBehavior) bottomSheetBehavior).f4407e;
            this.f4441g = ((BottomSheetBehavior) bottomSheetBehavior).f4404b;
            this.f4442h = bottomSheetBehavior.E;
            this.f4443j = ((BottomSheetBehavior) bottomSheetBehavior).F;
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f4439d);
            parcel.writeInt(this.f4440e);
            parcel.writeInt(this.f4441g ? 1 : 0);
            parcel.writeInt(this.f4442h ? 1 : 0);
            parcel.writeInt(this.f4443j ? 1 : 0);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final View f4444a;

        /* renamed from: c  reason: collision with root package name */
        private boolean f4445c;

        /* renamed from: d  reason: collision with root package name */
        int f4446d;

        h(View view, int i8) {
            this.f4444a = view;
            this.f4446d = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.c cVar = BottomSheetBehavior.this.J;
            if (cVar == null || !cVar.k(true)) {
                BottomSheetBehavior.this.w0(this.f4446d);
            } else {
                a0.k0(this.f4444a, this);
            }
            this.f4445c = false;
        }
    }

    public BottomSheetBehavior() {
        this.f4403a = 0;
        this.f4404b = true;
        this.f4405c = false;
        this.f4413k = -1;
        this.f4414l = -1;
        this.f4425w = null;
        this.B = 0.5f;
        this.D = -1.0f;
        this.G = true;
        this.H = 4;
        this.I = 4;
        this.S = new ArrayList<>();
        this.Y = -1;
        this.Z = new d();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i8;
        this.f4403a = 0;
        this.f4404b = true;
        this.f4405c = false;
        this.f4413k = -1;
        this.f4414l = -1;
        this.f4425w = null;
        this.B = 0.5f;
        this.D = -1.0f;
        this.G = true;
        this.H = 4;
        this.I = 4;
        this.S = new ArrayList<>();
        this.Y = -1;
        this.Z = new d();
        this.f4410h = context.getResources().getDimensionPixelSize(e1.d.Z);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.T);
        this.f4411i = obtainStyledAttributes.hasValue(l.f6165l0);
        int i9 = l.X;
        boolean hasValue = obtainStyledAttributes.hasValue(i9);
        if (hasValue) {
            X(context, attributeSet, hasValue, t1.c.a(context, obtainStyledAttributes, i9));
        } else {
            W(context, attributeSet, hasValue);
        }
        Y();
        if (Build.VERSION.SDK_INT >= 21) {
            this.D = obtainStyledAttributes.getDimension(l.W, -1.0f);
        }
        int i10 = l.U;
        if (obtainStyledAttributes.hasValue(i10)) {
            q0(obtainStyledAttributes.getDimensionPixelSize(i10, -1));
        }
        int i11 = l.V;
        if (obtainStyledAttributes.hasValue(i11)) {
            p0(obtainStyledAttributes.getDimensionPixelSize(i11, -1));
        }
        int i12 = l.f6093d0;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i12);
        if (peekValue == null || (i8 = peekValue.data) != -1) {
            r0(obtainStyledAttributes.getDimensionPixelSize(i12, -1));
        } else {
            r0(i8);
        }
        o0(obtainStyledAttributes.getBoolean(l.f6084c0, false));
        m0(obtainStyledAttributes.getBoolean(l.f6120g0, false));
        l0(obtainStyledAttributes.getBoolean(l.f6066a0, true));
        u0(obtainStyledAttributes.getBoolean(l.f6111f0, false));
        j0(obtainStyledAttributes.getBoolean(l.Y, true));
        t0(obtainStyledAttributes.getInt(l.f6102e0, 0));
        n0(obtainStyledAttributes.getFloat(l.f6075b0, 0.5f));
        int i13 = l.Z;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i13);
        k0((peekValue2 == null || peekValue2.type != 16) ? obtainStyledAttributes.getDimensionPixelOffset(i13, 0) : peekValue2.data);
        this.f4417o = obtainStyledAttributes.getBoolean(l.f6129h0, false);
        this.f4418p = obtainStyledAttributes.getBoolean(l.f6138i0, false);
        this.f4419q = obtainStyledAttributes.getBoolean(l.f6147j0, false);
        this.f4420r = obtainStyledAttributes.getBoolean(l.f6156k0, true);
        obtainStyledAttributes.recycle();
        this.f4406d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    private boolean B0() {
        return this.J != null && (this.G || this.H == 1);
    }

    private void G0() {
        V v7;
        c.a aVar;
        WeakReference<V> weakReference = this.Q;
        if (weakReference != null && (v7 = weakReference.get()) != null) {
            a0.m0(v7, 524288);
            a0.m0(v7, 262144);
            a0.m0(v7, 1048576);
            int i8 = this.Y;
            if (i8 != -1) {
                a0.m0(v7, i8);
            }
            int i9 = 6;
            if (!this.f4404b && this.H != 6) {
                this.Y = R(v7, j.a_res_0x7f12002d, 6);
            }
            if (this.E && this.H != 5) {
                g0(v7, c.a.f6477y, 5);
            }
            int i10 = this.H;
            if (i10 == 3) {
                if (this.f4404b) {
                    i9 = 4;
                }
                aVar = c.a.f6476x;
            } else if (i10 == 4) {
                if (this.f4404b) {
                    i9 = 3;
                }
                aVar = c.a.f6475w;
            } else if (i10 == 6) {
                g0(v7, c.a.f6476x, 4);
                g0(v7, c.a.f6475w, 3);
                return;
            } else {
                return;
            }
            g0(v7, aVar, i9);
        }
    }

    private void H0(int i8) {
        ValueAnimator valueAnimator;
        if (i8 != 2) {
            boolean z7 = i8 == 3;
            if (this.f4424v != z7) {
                this.f4424v = z7;
                if (this.f4412j != null && (valueAnimator = this.f4426x) != null) {
                    if (valueAnimator.isRunning()) {
                        this.f4426x.reverse();
                        return;
                    }
                    float f8 = z7 ? 0.0f : 1.0f;
                    this.f4426x.setFloatValues(1.0f - f8, f8);
                    this.f4426x.start();
                }
            }
        }
    }

    private void I0(boolean z7) {
        Map<View, Integer> map;
        int intValue;
        WeakReference<V> weakReference = this.Q;
        if (weakReference != null) {
            ViewParent parent = weakReference.get().getParent();
            if (parent instanceof CoordinatorLayout) {
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
                int childCount = coordinatorLayout.getChildCount();
                if (Build.VERSION.SDK_INT >= 16 && z7) {
                    if (this.X == null) {
                        this.X = new HashMap(childCount);
                    } else {
                        return;
                    }
                }
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = coordinatorLayout.getChildAt(i8);
                    if (childAt != this.Q.get()) {
                        if (z7) {
                            if (Build.VERSION.SDK_INT >= 16) {
                                this.X.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            }
                            if (this.f4405c) {
                                intValue = 4;
                                a0.D0(childAt, intValue);
                            }
                        } else if (this.f4405c && (map = this.X) != null && map.containsKey(childAt)) {
                            intValue = this.X.get(childAt).intValue();
                            a0.D0(childAt, intValue);
                        }
                    }
                }
                if (!z7) {
                    this.X = null;
                } else if (this.f4405c) {
                    this.Q.get().sendAccessibilityEvent(8);
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void J0(boolean z7) {
        V v7;
        if (this.Q != null) {
            S();
            if (this.H == 4 && (v7 = this.Q.get()) != null) {
                if (z7) {
                    z0(this.H);
                } else {
                    v7.requestLayout();
                }
            }
        }
    }

    private int R(V v7, int i8, int i9) {
        return a0.c(v7, v7.getResources().getString(i8), V(i9));
    }

    private void S() {
        int U = U();
        if (this.f4404b) {
            this.C = Math.max(this.P - U, this.f4428z);
        } else {
            this.C = this.P - U;
        }
    }

    private void T() {
        this.A = (int) (this.P * (1.0f - this.B));
    }

    private int U() {
        int i8;
        return this.f4408f ? Math.min(Math.max(this.f4409g, this.P - ((this.O * 9) / 16)), this.N) + this.f4421s : (this.f4416n || this.f4417o || (i8 = this.f4415m) <= 0) ? this.f4407e + this.f4421s : Math.max(this.f4407e, i8 + this.f4410h);
    }

    private f0.f V(int i8) {
        return new e(i8);
    }

    private void W(Context context, AttributeSet attributeSet, boolean z7) {
        X(context, attributeSet, z7, null);
    }

    private void X(Context context, AttributeSet attributeSet, boolean z7, ColorStateList colorStateList) {
        if (this.f4411i) {
            this.f4423u = m.e(context, attributeSet, e1.b.e_res_0x7f04006b, f4402a0).m();
            w1.h hVar = new w1.h(this.f4423u);
            this.f4412j = hVar;
            hVar.Q(context);
            if (!z7 || colorStateList == null) {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(16842801, typedValue, true);
                this.f4412j.setTint(typedValue.data);
                return;
            }
            this.f4412j.b0(colorStateList);
        }
    }

    private void Y() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4426x = ofFloat;
        ofFloat.setDuration(500L);
        this.f4426x.addUpdateListener(new b());
    }

    private int b0(int i8, int i9, int i10, int i11) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, i9, i11);
        if (i10 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i10), 1073741824);
        }
        if (size != 0) {
            i10 = Math.min(size, i10);
        }
        return View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE);
    }

    private float d0() {
        VelocityTracker velocityTracker = this.T;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f4406d);
        return this.T.getYVelocity(this.U);
    }

    private void g0(V v7, c.a aVar, int i8) {
        a0.o0(v7, aVar, null, V(i8));
    }

    private void h0() {
        this.U = -1;
        VelocityTracker velocityTracker = this.T;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.T = null;
        }
    }

    private void i0(g gVar) {
        int i8 = this.f4403a;
        if (i8 != 0) {
            if (i8 == -1 || (i8 & 1) == 1) {
                this.f4407e = gVar.f4440e;
            }
            if (i8 == -1 || (i8 & 2) == 2) {
                this.f4404b = gVar.f4441g;
            }
            if (i8 == -1 || (i8 & 4) == 4) {
                this.E = gVar.f4442h;
            }
            if (i8 == -1 || (i8 & 8) == 8) {
                this.F = gVar.f4443j;
            }
        }
    }

    private void x0(View view) {
        boolean z7 = Build.VERSION.SDK_INT >= 29 && !e0() && !this.f4408f;
        if (this.f4417o || this.f4418p || this.f4419q || z7) {
            p.a(view, new c(z7));
        }
    }

    private void z0(int i8) {
        V v7 = this.Q.get();
        if (v7 != null) {
            ViewParent parent = v7.getParent();
            if (parent == null || !parent.isLayoutRequested() || !a0.V(v7)) {
                y0(v7, i8);
            } else {
                v7.post(new a(v7, i8));
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V v7, View view, View view2, int i8, int i9) {
        this.L = 0;
        this.M = false;
        return (i8 & 2) != 0;
    }

    public boolean A0(long j8, float f8) {
        return false;
    }

    /* WARN: Code restructure failed: missing block: B:34:0x0070, code lost:
        if (java.lang.Math.abs(r3 - r2.f4428z) < java.lang.Math.abs(r3 - r2.C)) goto L_0x002e;
     */
    /* WARN: Code restructure failed: missing block: B:40:0x0086, code lost:
        if (D0() != false) goto L_0x009d;
     */
    /* WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.C)) goto L_0x00b6;
     */
    /* WARN: Code restructure failed: missing block: B:47:0x00b4, code lost:
        if (java.lang.Math.abs(r3 - r2.A) < java.lang.Math.abs(r3 - r2.C)) goto L_0x00b6;
     */
    /* WARN: Code restructure failed: missing block: B:48:0x00b6, code lost:
        r3 = r2.A;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.c0()
            r0 = 3
            if (r3 != r6) goto L_0x000f
            r2.w0(r0)
            return
        L_0x000f:
            boolean r3 = r2.f0()
            if (r3 == 0) goto L_0x0024
            java.lang.ref.WeakReference<android.view.View> r3 = r2.R
            if (r3 == 0) goto L_0x0023
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L_0x0023
            boolean r3 = r2.M
            if (r3 != 0) goto L_0x0024
        L_0x0023:
            return
        L_0x0024:
            int r3 = r2.L
            r5 = 6
            r6 = 4
            if (r3 <= 0) goto L_0x0043
            boolean r3 = r2.f4404b
            if (r3 == 0) goto L_0x0032
        L_0x002e:
            int r3 = r2.f4428z
            goto L_0x00b9
        L_0x0032:
            int r3 = r4.getTop()
            int r6 = r2.A
            if (r3 <= r6) goto L_0x003d
            r3 = r6
            goto L_0x00b8
        L_0x003d:
            int r3 = r2.c0()
            goto L_0x00b9
        L_0x0043:
            boolean r3 = r2.E
            if (r3 == 0) goto L_0x0055
            float r3 = r2.d0()
            boolean r3 = r2.C0(r4, r3)
            if (r3 == 0) goto L_0x0055
            int r3 = r2.P
            r0 = 5
            goto L_0x00b9
        L_0x0055:
            int r3 = r2.L
            if (r3 != 0) goto L_0x0099
            int r3 = r4.getTop()
            boolean r1 = r2.f4404b
            if (r1 == 0) goto L_0x0073
            int r5 = r2.f4428z
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.C
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L_0x009d
            goto L_0x002e
        L_0x0073:
            int r1 = r2.A
            if (r3 >= r1) goto L_0x0089
            int r1 = r2.C
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L_0x0082
            goto L_0x003d
        L_0x0082:
            boolean r3 = r2.D0()
            if (r3 == 0) goto L_0x00b6
            goto L_0x009d
        L_0x0089:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.C
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L_0x009d
            goto L_0x00b6
        L_0x0099:
            boolean r3 = r2.f4404b
            if (r3 == 0) goto L_0x00a1
        L_0x009d:
            int r3 = r2.C
            r0 = 4
            goto L_0x00b9
        L_0x00a1:
            int r3 = r4.getTop()
            int r0 = r2.A
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.C
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L_0x009d
        L_0x00b6:
            int r3 = r2.A
        L_0x00b8:
            r0 = 6
        L_0x00b9:
            r5 = 0
            r2.F0(r4, r0, r3, r5)
            r2.M = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.C(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    boolean C0(View view, float f8) {
        if (this.F) {
            return true;
        }
        if (view.getTop() < this.C) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f8 * 0.1f)) - ((float) this.C)) / ((float) U()) > 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
        if (!v7.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.H == 1 && actionMasked == 0) {
            return true;
        }
        if (B0()) {
            this.J.z(motionEvent);
        }
        if (actionMasked == 0) {
            h0();
        }
        if (this.T == null) {
            this.T = VelocityTracker.obtain();
        }
        this.T.addMovement(motionEvent);
        if (B0() && actionMasked == 2 && !this.K && Math.abs(this.V - motionEvent.getY()) > this.J.u()) {
            this.J.b(v7, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.K;
    }

    public boolean D0() {
        return false;
    }

    public boolean E0() {
        return true;
    }

    void F0(View view, int i8, int i9, boolean z7) {
        k0.c cVar = this.J;
        if (cVar != null && (!z7 ? cVar.H(view, view.getLeft(), i9) : cVar.F(view.getLeft(), i9))) {
            w0(2);
            H0(i8);
            if (this.f4425w == null) {
                this.f4425w = new h(view, i8);
            }
            if (!((h) this.f4425w).f4445c) {
                BottomSheetBehavior<V>.h hVar = this.f4425w;
                hVar.f4446d = i8;
                a0.k0(view, hVar);
                ((h) this.f4425w).f4445c = true;
                return;
            }
            this.f4425w.f4446d = i8;
            return;
        }
        w0(i8);
    }

    void Z(int i8) {
        float f8;
        float f9;
        V v7 = this.Q.get();
        if (!(v7 == null || this.S.isEmpty())) {
            int i9 = this.C;
            if (i8 > i9 || i9 == c0()) {
                int i10 = this.C;
                f8 = i10 - i8;
                f9 = this.P - i10;
            } else {
                int i11 = this.C;
                f8 = i11 - i8;
                f9 = i11 - c0();
            }
            float f10 = f8 / f9;
            for (int i12 = 0; i12 < this.S.size(); i12++) {
                this.S.get(i12).a(v7, f10);
            }
        }
    }

    View a0(View view) {
        if (a0.X(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View a02 = a0(viewGroup.getChildAt(i8));
            if (a02 != null) {
                return a02;
            }
        }
        return null;
    }

    public int c0() {
        if (this.f4404b) {
            return this.f4428z;
        }
        return Math.max(this.f4427y, this.f4420r ? 0 : this.f4422t);
    }

    public boolean e0() {
        return this.f4416n;
    }

    public boolean f0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        super.g(fVar);
        this.Q = null;
        this.J = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void j() {
        super.j();
        this.Q = null;
        this.J = null;
    }

    public void j0(boolean z7) {
        this.G = z7;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
        k0.c cVar;
        if (!v7.isShown() || !this.G) {
            this.K = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            h0();
        }
        if (this.T == null) {
            this.T = VelocityTracker.obtain();
        }
        this.T.addMovement(motionEvent);
        View view = null;
        if (actionMasked == 0) {
            int x7 = (int) motionEvent.getX();
            this.V = (int) motionEvent.getY();
            if (this.H != 2) {
                WeakReference<View> weakReference = this.R;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && coordinatorLayout.B(view2, x7, this.V)) {
                    this.U = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.W = true;
                }
            }
            this.K = this.U == -1 && !coordinatorLayout.B(v7, x7, this.V);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.W = false;
            this.U = -1;
            if (this.K) {
                this.K = false;
                return false;
            }
        }
        if (!this.K && (cVar = this.J) != null && cVar.G(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.R;
        if (weakReference2 != null) {
            view = weakReference2.get();
        }
        return actionMasked == 2 && view != null && !this.K && this.H != 1 && !coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY()) && this.J != null && Math.abs(((float) this.V) - motionEvent.getY()) > ((float) this.J.u());
    }

    public void k0(int i8) {
        if (i8 >= 0) {
            this.f4427y = i8;
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v7, int i8) {
        int i9;
        w1.h hVar;
        if (a0.C(coordinatorLayout) && !a0.C(v7)) {
            v7.setFitsSystemWindows(true);
        }
        if (this.Q == null) {
            this.f4409g = coordinatorLayout.getResources().getDimensionPixelSize(e1.d.b_res_0x7f070073);
            x0(v7);
            this.Q = new WeakReference<>(v7);
            if (this.f4411i && (hVar = this.f4412j) != null) {
                a0.x0(v7, hVar);
            }
            w1.h hVar2 = this.f4412j;
            if (hVar2 != null) {
                float f8 = this.D;
                if (f8 == -1.0f) {
                    f8 = a0.z(v7);
                }
                hVar2.a0(f8);
                boolean z7 = this.H == 3;
                this.f4424v = z7;
                this.f4412j.c0(z7 ? 0.0f : 1.0f);
            }
            G0();
            if (a0.D(v7) == 0) {
                a0.D0(v7, 1);
            }
        }
        if (this.J == null) {
            this.J = k0.c.m(coordinatorLayout, this.Z);
        }
        int top = v7.getTop();
        coordinatorLayout.I(v7, i8);
        this.O = coordinatorLayout.getWidth();
        this.P = coordinatorLayout.getHeight();
        int height = v7.getHeight();
        this.N = height;
        int i10 = this.P;
        int i11 = i10 - height;
        int i12 = this.f4422t;
        if (i11 < i12) {
            if (this.f4420r) {
                this.N = i10;
            } else {
                this.N = i10 - i12;
            }
        }
        this.f4428z = Math.max(0, i10 - this.N);
        T();
        S();
        int i13 = this.H;
        if (i13 == 3) {
            i9 = c0();
        } else if (i13 == 6) {
            i9 = this.A;
        } else if (this.E && i13 == 5) {
            i9 = this.P;
        } else if (i13 == 4) {
            i9 = this.C;
        } else {
            if (i13 == 1 || i13 == 2) {
                a0.d0(v7, top - v7.getTop());
            }
            this.R = new WeakReference<>(a0(v7));
            return true;
        }
        a0.d0(v7, i9);
        this.R = new WeakReference<>(a0(v7));
        return true;
    }

    public void l0(boolean z7) {
        if (this.f4404b != z7) {
            this.f4404b = z7;
            if (this.Q != null) {
                S();
            }
            w0((!this.f4404b || this.H != 6) ? this.H : 3);
            G0();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v7, int i8, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v7.getLayoutParams();
        v7.measure(b0(i8, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, this.f4413k, marginLayoutParams.width), b0(i10, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, this.f4414l, marginLayoutParams.height));
        return true;
    }

    public void m0(boolean z7) {
        this.f4416n = z7;
    }

    public void n0(float f8) {
        if (f8 <= 0.0f || f8 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.B = f8;
        if (this.Q != null) {
            T();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, V v7, View view, float f8, float f9) {
        WeakReference<View> weakReference;
        if (!f0() || (weakReference = this.R) == null || view != weakReference.get()) {
            return false;
        }
        return this.H != 3 || super.o(coordinatorLayout, v7, view, f8, f9);
    }

    public void o0(boolean z7) {
        if (this.E != z7) {
            this.E = z7;
            if (!z7 && this.H == 5) {
                v0(4);
            }
            G0();
        }
    }

    public void p0(int i8) {
        this.f4414l = i8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int[] iArr, int i10) {
        int i11;
        if (i10 != 1) {
            WeakReference<View> weakReference = this.R;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (!f0() || view == view2) {
                int top = v7.getTop();
                int i12 = top - i9;
                if (i9 > 0) {
                    if (i12 < c0()) {
                        iArr[1] = top - c0();
                        a0.d0(v7, -iArr[1]);
                        i11 = 3;
                        w0(i11);
                    } else if (this.G) {
                        iArr[1] = i9;
                        a0.d0(v7, -i9);
                        w0(1);
                    } else {
                        return;
                    }
                } else if (i9 < 0 && !view.canScrollVertically(-1)) {
                    int i13 = this.C;
                    if (i12 > i13 && !this.E) {
                        iArr[1] = top - i13;
                        a0.d0(v7, -iArr[1]);
                        i11 = 4;
                        w0(i11);
                    } else if (this.G) {
                        iArr[1] = i9;
                        a0.d0(v7, -i9);
                        w0(1);
                    } else {
                        return;
                    }
                }
                Z(v7.getTop());
                this.L = i9;
                this.M = true;
            }
        }
    }

    public void q0(int i8) {
        this.f4413k = i8;
    }

    public void r0(int i8) {
        s0(i8, false);
    }

    public final void s0(int i8, boolean z7) {
        boolean z8 = true;
        if (i8 == -1) {
            if (!this.f4408f) {
                this.f4408f = true;
            }
            z8 = false;
        } else {
            if (this.f4408f || this.f4407e != i8) {
                this.f4408f = false;
                this.f4407e = Math.max(0, i8);
            }
            z8 = false;
        }
        if (z8) {
            J0(z7);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
    }

    public void t0(int i8) {
        this.f4403a = i8;
    }

    public void u0(boolean z7) {
        this.F = z7;
    }

    public void v0(int i8) {
        if (i8 != this.H) {
            if (this.Q != null) {
                z0(i8);
            } else if (i8 == 4 || i8 == 3 || i8 == 6 || (this.E && i8 == 5)) {
                this.H = i8;
                this.I = i8;
            }
        }
    }

    void w0(int i8) {
        V v7;
        if (this.H != i8) {
            this.H = i8;
            if (i8 == 4 || i8 == 3 || i8 == 6 || (this.E && i8 == 5)) {
                this.I = i8;
            }
            WeakReference<V> weakReference = this.Q;
            if (!(weakReference == null || (v7 = weakReference.get()) == null)) {
                if (i8 == 3) {
                    I0(true);
                } else if (i8 == 6 || i8 == 5 || i8 == 4) {
                    I0(false);
                }
                H0(i8);
                for (int i9 = 0; i9 < this.S.size(); i9++) {
                    this.S.get(i9).b(v7, i8);
                }
                G0();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout coordinatorLayout, V v7, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.x(coordinatorLayout, v7, gVar.r());
        i0(gVar);
        int i8 = gVar.f4439d;
        if (i8 == 1 || i8 == 2) {
            i8 = 4;
        }
        this.H = i8;
        this.I = i8;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout coordinatorLayout, V v7) {
        return new g(super.y(coordinatorLayout, v7), (BottomSheetBehavior<?>) this);
    }

    void y0(View view, int i8) {
        int i9;
        int i10;
        if (i8 == 4) {
            i9 = this.C;
        } else if (i8 == 6) {
            int i11 = this.A;
            if (!this.f4404b || i11 > (i10 = this.f4428z)) {
                i9 = i11;
            } else {
                i9 = i10;
                i8 = 3;
            }
        } else if (i8 == 3) {
            i9 = c0();
        } else if (!this.E || i8 != 5) {
            Log.w("BottomSheetBehavior", "The bottom sheet may be in an invalid state. Ensure `hideable` is true when using `STATE_HIDDEN`.");
            return;
        } else {
            i9 = this.P;
        }
        F0(view, i8, i9, false);
    }
}
