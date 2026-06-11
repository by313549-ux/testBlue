package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.core.view.a0;
import androidx.core.view.j0;
import androidx.core.view.p;
import androidx.core.view.q;
import androidx.core.view.s;
import androidx.core.view.t;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements p, q {
    static final String N0;
    static final Class<?>[] O0;
    static final ThreadLocal<Map<String, Constructor<c>>> P0;
    static final Comparator<View> Q0;
    private static final e0.e<Rect> R0;
    private boolean H;
    ViewGroup.OnHierarchyChangeListener K0;
    private t L0;
    private final s M0;
    private Drawable Q;

    /* renamed from: a  reason: collision with root package name */
    private final List<View> f1816a;

    /* renamed from: c  reason: collision with root package name */
    private final a<View> f1817c;

    /* renamed from: d  reason: collision with root package name */
    private final List<View> f1818d;

    /* renamed from: e  reason: collision with root package name */
    private final List<View> f1819e;

    /* renamed from: g  reason: collision with root package name */
    private Paint f1820g;

    /* renamed from: h  reason: collision with root package name */
    private final int[] f1821h;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f1822j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f1823l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1824m;

    /* renamed from: n  reason: collision with root package name */
    private int[] f1825n;

    /* renamed from: p  reason: collision with root package name */
    private View f1826p;

    /* renamed from: q  reason: collision with root package name */
    private View f1827q;

    /* renamed from: x  reason: collision with root package name */
    private g f1828x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f1829y;

    /* renamed from: z  reason: collision with root package name */
    private j0 f1830z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements t {
        a() {
        }

        @Override // androidx.core.view.t
        public j0 a(View view, j0 j0Var) {
            return CoordinatorLayout.this.W(j0Var);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        c getBehavior();
    }

    /* loaded from: classes.dex */
    public static abstract class c<V extends View> {
        public c() {
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public boolean A(CoordinatorLayout coordinatorLayout, V v7, View view, View view2, int i8, int i9) {
            if (i9 == 0) {
                return z(coordinatorLayout, v7, view, view2, i8);
            }
            return false;
        }

        @Deprecated
        public void B(CoordinatorLayout coordinatorLayout, V v7, View view) {
        }

        public void C(CoordinatorLayout coordinatorLayout, V v7, View view, int i8) {
            if (i8 == 0) {
                B(coordinatorLayout, v7, view);
            }
        }

        public boolean D(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
            return false;
        }

        public boolean a(CoordinatorLayout coordinatorLayout, V v7) {
            return d(coordinatorLayout, v7) > 0.0f;
        }

        public boolean b(CoordinatorLayout coordinatorLayout, V v7, Rect rect) {
            return false;
        }

        public int c(CoordinatorLayout coordinatorLayout, V v7) {
            return -16777216;
        }

        public float d(CoordinatorLayout coordinatorLayout, V v7) {
            return 0.0f;
        }

        public boolean e(CoordinatorLayout coordinatorLayout, V v7, View view) {
            return false;
        }

        public j0 f(CoordinatorLayout coordinatorLayout, V v7, j0 j0Var) {
            return j0Var;
        }

        public void g(f fVar) {
        }

        public boolean h(CoordinatorLayout coordinatorLayout, V v7, View view) {
            return false;
        }

        public void i(CoordinatorLayout coordinatorLayout, V v7, View view) {
        }

        public void j() {
        }

        public boolean k(CoordinatorLayout coordinatorLayout, V v7, MotionEvent motionEvent) {
            return false;
        }

        public boolean l(CoordinatorLayout coordinatorLayout, V v7, int i8) {
            return false;
        }

        public boolean m(CoordinatorLayout coordinatorLayout, V v7, int i8, int i9, int i10, int i11) {
            return false;
        }

        public boolean n(CoordinatorLayout coordinatorLayout, V v7, View view, float f8, float f9, boolean z7) {
            return false;
        }

        public boolean o(CoordinatorLayout coordinatorLayout, V v7, View view, float f8, float f9) {
            return false;
        }

        @Deprecated
        public void p(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int[] iArr) {
        }

        public void q(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int[] iArr, int i10) {
            if (i10 == 0) {
                p(coordinatorLayout, v7, view, i8, i9, iArr);
            }
        }

        @Deprecated
        public void r(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int i10, int i11) {
        }

        @Deprecated
        public void s(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int i10, int i11, int i12) {
            if (i12 == 0) {
                r(coordinatorLayout, v7, view, i8, i9, i10, i11);
            }
        }

        public void t(CoordinatorLayout coordinatorLayout, V v7, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
            iArr[0] = iArr[0] + i10;
            iArr[1] = iArr[1] + i11;
            s(coordinatorLayout, v7, view, i8, i9, i10, i11, i12);
        }

        @Deprecated
        public void u(CoordinatorLayout coordinatorLayout, V v7, View view, View view2, int i8) {
        }

        public void v(CoordinatorLayout coordinatorLayout, V v7, View view, View view2, int i8, int i9) {
            if (i9 == 0) {
                u(coordinatorLayout, v7, view, view2, i8);
            }
        }

        public boolean w(CoordinatorLayout coordinatorLayout, V v7, Rect rect, boolean z7) {
            return false;
        }

        public void x(CoordinatorLayout coordinatorLayout, V v7, Parcelable parcelable) {
        }

        public Parcelable y(CoordinatorLayout coordinatorLayout, V v7) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        public boolean z(CoordinatorLayout coordinatorLayout, V v7, View view, View view2, int i8) {
            return false;
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* loaded from: classes.dex */
    public @interface d {
        Class<? extends c> value();
    }

    /* loaded from: classes.dex */
    private class e implements ViewGroup.OnHierarchyChangeListener {
        e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.K0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.K0;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        c f1833a;

        /* renamed from: b  reason: collision with root package name */
        boolean f1834b;

        /* renamed from: c  reason: collision with root package name */
        public int f1835c;

        /* renamed from: d  reason: collision with root package name */
        public int f1836d;

        /* renamed from: e  reason: collision with root package name */
        public int f1837e;

        /* renamed from: f  reason: collision with root package name */
        int f1838f;

        /* renamed from: g  reason: collision with root package name */
        public int f1839g;

        /* renamed from: h  reason: collision with root package name */
        public int f1840h;

        /* renamed from: i  reason: collision with root package name */
        int f1841i;

        /* renamed from: j  reason: collision with root package name */
        int f1842j;

        /* renamed from: k  reason: collision with root package name */
        View f1843k;

        /* renamed from: l  reason: collision with root package name */
        View f1844l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f1845m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f1846n;

        /* renamed from: o  reason: collision with root package name */
        private boolean f1847o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f1848p;

        /* renamed from: q  reason: collision with root package name */
        final Rect f1849q;

        /* renamed from: r  reason: collision with root package name */
        Object f1850r;

        public f(int i8, int i9) {
            super(i8, i9);
            this.f1834b = false;
            this.f1835c = 0;
            this.f1836d = 0;
            this.f1837e = -1;
            this.f1838f = -1;
            this.f1839g = 0;
            this.f1840h = 0;
            this.f1849q = new Rect();
        }

        f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1834b = false;
            this.f1835c = 0;
            this.f1836d = 0;
            this.f1837e = -1;
            this.f1838f = -1;
            this.f1839g = 0;
            this.f1840h = 0;
            this.f1849q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.c.f10437e);
            this.f1835c = obtainStyledAttributes.getInteger(u.c.f10438f, 0);
            this.f1838f = obtainStyledAttributes.getResourceId(u.c.f10439g, -1);
            this.f1836d = obtainStyledAttributes.getInteger(u.c.f10440h, 0);
            this.f1837e = obtainStyledAttributes.getInteger(u.c.f10444l, -1);
            this.f1839g = obtainStyledAttributes.getInt(u.c.f10443k, 0);
            this.f1840h = obtainStyledAttributes.getInt(u.c.f10442j, 0);
            int i8 = u.c.f10441i;
            boolean hasValue = obtainStyledAttributes.hasValue(i8);
            this.f1834b = hasValue;
            if (hasValue) {
                this.f1833a = CoordinatorLayout.K(context, attributeSet, obtainStyledAttributes.getString(i8));
            }
            obtainStyledAttributes.recycle();
            c cVar = this.f1833a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1834b = false;
            this.f1835c = 0;
            this.f1836d = 0;
            this.f1837e = -1;
            this.f1838f = -1;
            this.f1839g = 0;
            this.f1840h = 0;
            this.f1849q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1834b = false;
            this.f1835c = 0;
            this.f1836d = 0;
            this.f1837e = -1;
            this.f1838f = -1;
            this.f1839g = 0;
            this.f1840h = 0;
            this.f1849q = new Rect();
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f1834b = false;
            this.f1835c = 0;
            this.f1836d = 0;
            this.f1837e = -1;
            this.f1838f = -1;
            this.f1839g = 0;
            this.f1840h = 0;
            this.f1849q = new Rect();
        }

        private void n(View view, CoordinatorLayout coordinatorLayout) {
            View findViewById = coordinatorLayout.findViewById(this.f1838f);
            this.f1843k = findViewById;
            if (findViewById != null) {
                if (findViewById != coordinatorLayout) {
                    for (ViewParent parent = findViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                findViewById = (View) parent;
                            }
                        } else if (!coordinatorLayout.isInEditMode()) {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f1844l = findViewById;
                    return;
                } else if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (!coordinatorLayout.isInEditMode()) {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f1838f) + " to anchor view " + view);
            }
            this.f1844l = null;
            this.f1843k = null;
        }

        private boolean s(View view, int i8) {
            int b8 = androidx.core.view.e.b(((f) view.getLayoutParams()).f1839g, i8);
            return b8 != 0 && (androidx.core.view.e.b(this.f1840h, i8) & b8) == b8;
        }

        private boolean t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f1843k.getId() != this.f1838f) {
                return false;
            }
            View view2 = this.f1843k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f1844l = null;
                    this.f1843k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f1844l = view2;
            return true;
        }

        boolean a() {
            return this.f1843k == null && this.f1838f != -1;
        }

        boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            c cVar;
            return view2 == this.f1844l || s(view2, a0.F(coordinatorLayout)) || ((cVar = this.f1833a) != null && cVar.e(coordinatorLayout, view, view2));
        }

        boolean c() {
            if (this.f1833a == null) {
                this.f1845m = false;
            }
            return this.f1845m;
        }

        View d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f1838f == -1) {
                this.f1844l = null;
                this.f1843k = null;
                return null;
            }
            if (this.f1843k == null || !t(view, coordinatorLayout)) {
                n(view, coordinatorLayout);
            }
            return this.f1843k;
        }

        public int e() {
            return this.f1838f;
        }

        public c f() {
            return this.f1833a;
        }

        boolean g() {
            return this.f1848p;
        }

        Rect h() {
            return this.f1849q;
        }

        boolean i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z7 = this.f1845m;
            if (z7) {
                return true;
            }
            c cVar = this.f1833a;
            boolean a8 = (cVar != null ? cVar.a(coordinatorLayout, view) : false) | z7;
            this.f1845m = a8;
            return a8;
        }

        boolean j(int i8) {
            if (i8 == 0) {
                return this.f1846n;
            }
            if (i8 != 1) {
                return false;
            }
            return this.f1847o;
        }

        void k() {
            this.f1848p = false;
        }

        void l(int i8) {
            r(i8, false);
        }

        void m() {
            this.f1845m = false;
        }

        public void o(c cVar) {
            c cVar2 = this.f1833a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f1833a = cVar;
                this.f1850r = null;
                this.f1834b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        void p(boolean z7) {
            this.f1848p = z7;
        }

        void q(Rect rect) {
            this.f1849q.set(rect);
        }

        void r(int i8, boolean z7) {
            if (i8 == 0) {
                this.f1846n = z7;
            } else if (i8 == 1) {
                this.f1847o = z7;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements ViewTreeObserver.OnPreDrawListener {
        g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.H(0);
            return true;
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class h extends j0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        SparseArray<Parcelable> f1852d;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            /* renamed from: a */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            /* renamed from: b */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            /* renamed from: c */
            public h[] newArray(int i8) {
                return new h[i8];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f1852d = new SparseArray<>(readInt);
            for (int i8 = 0; i8 < readInt; i8++) {
                this.f1852d.append(iArr[i8], readParcelableArray[i8]);
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            SparseArray<Parcelable> sparseArray = this.f1852d;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i9 = 0; i9 < size; i9++) {
                iArr[i9] = this.f1852d.keyAt(i9);
                parcelableArr[i9] = this.f1852d.valueAt(i9);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i8);
        }
    }

    /* loaded from: classes.dex */
    static class i implements Comparator<View> {
        i() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            float Q = a0.Q(view);
            float Q2 = a0.Q(view2);
            if (Q > Q2) {
                return -1;
            }
            return Q < Q2 ? 1 : 0;
        }
    }

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        N0 = r02 != null ? r02.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            Q0 = new i();
        } else {
            Q0 = null;
        }
        O0 = new Class[]{Context.class, AttributeSet.class};
        P0 = new ThreadLocal<>();
        R0 = new e0.g(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u.a.a_res_0x7f04011b);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f1816a = new ArrayList();
        this.f1817c = new a<>();
        this.f1818d = new ArrayList();
        this.f1819e = new ArrayList();
        this.f1821h = new int[2];
        this.f1822j = new int[2];
        this.M0 = new s(this);
        int[] iArr = u.c.f10434b;
        TypedArray obtainStyledAttributes = i8 == 0 ? context.obtainStyledAttributes(attributeSet, iArr, 0, u.b.a_res_0x7f130434) : context.obtainStyledAttributes(attributeSet, iArr, i8, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            int[] iArr2 = u.c.f10434b;
            if (i8 == 0) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, 0, u.b.a_res_0x7f130434);
            } else {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, obtainStyledAttributes, i8, 0);
            }
        }
        int resourceId = obtainStyledAttributes.getResourceId(u.c.f10435c, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f1825n = resources.getIntArray(resourceId);
            float f8 = resources.getDisplayMetrics().density;
            int length = this.f1825n.length;
            for (int i9 = 0; i9 < length; i9++) {
                int[] iArr3 = this.f1825n;
                iArr3[i9] = (int) (iArr3[i9] * f8);
            }
        }
        this.Q = obtainStyledAttributes.getDrawable(u.c.f10436d);
        obtainStyledAttributes.recycle();
        X();
        super.setOnHierarchyChangeListener(new e());
        if (a0.D(this) == 0) {
            a0.D0(this, 1);
        }
    }

    private boolean A(View view) {
        return this.f1817c.j(view);
    }

    private void C(View view, int i8) {
        f fVar = (f) view.getLayoutParams();
        Rect a8 = a();
        a8.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
        if (this.f1830z != null && a0.C(this) && !a0.C(view)) {
            a8.left += this.f1830z.j();
            a8.top += this.f1830z.l();
            a8.right -= this.f1830z.k();
            a8.bottom -= this.f1830z.i();
        }
        Rect a9 = a();
        androidx.core.view.e.a(S(fVar.f1835c), view.getMeasuredWidth(), view.getMeasuredHeight(), a8, a9, i8);
        view.layout(a9.left, a9.top, a9.right, a9.bottom);
        O(a8);
        O(a9);
    }

    private void D(View view, View view2, int i8) {
        Rect a8 = a();
        Rect a9 = a();
        try {
            t(view2, a8);
            u(view, i8, a8, a9);
            view.layout(a9.left, a9.top, a9.right, a9.bottom);
        } finally {
            O(a8);
            O(a9);
        }
    }

    private void E(View view, int i8, int i9) {
        f fVar = (f) view.getLayoutParams();
        int b8 = androidx.core.view.e.b(T(fVar.f1835c), i9);
        int i10 = b8 & 7;
        int i11 = b8 & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i9 == 1) {
            i8 = width - i8;
        }
        int w7 = w(i8) - measuredWidth;
        int i12 = 0;
        if (i10 == 1) {
            w7 += measuredWidth / 2;
        } else if (i10 == 5) {
            w7 += measuredWidth;
        }
        if (i11 == 16) {
            i12 = 0 + (measuredHeight / 2);
        } else if (i11 == 80) {
            i12 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(w7, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    private void F(View view, Rect rect, int i8) {
        boolean z7;
        int width;
        int i9;
        int i10;
        int i11;
        int height;
        int i12;
        int i13;
        int i14;
        if (a0.W(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            f fVar = (f) view.getLayoutParams();
            c f8 = fVar.f();
            Rect a8 = a();
            Rect a9 = a();
            a9.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (f8 == null || !f8.b(this, view, a8)) {
                a8.set(a9);
            } else if (!a9.contains(a8)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a8.toShortString() + " | Bounds:" + a9.toShortString());
            }
            O(a9);
            if (a8.isEmpty()) {
                O(a8);
                return;
            }
            int b8 = androidx.core.view.e.b(fVar.f1840h, i8);
            boolean z8 = true;
            if ((b8 & 48) != 48 || (i13 = (a8.top - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - fVar.f1842j) >= (i14 = rect.top)) {
                z7 = false;
            } else {
                V(view, i14 - i13);
                z7 = true;
            }
            if ((b8 & 80) == 80 && (height = ((getHeight() - a8.bottom) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) + fVar.f1842j) < (i12 = rect.bottom)) {
                V(view, height - i12);
                z7 = true;
            }
            if (!z7) {
                V(view, 0);
            }
            if ((b8 & 3) != 3 || (i10 = (a8.left - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - fVar.f1841i) >= (i11 = rect.left)) {
                z8 = false;
            } else {
                U(view, i11 - i10);
                z8 = true;
            }
            if ((b8 & 5) == 5 && (width = ((getWidth() - a8.right) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) + fVar.f1841i) < (i9 = rect.right)) {
                U(view, width - i9);
            }
            if (!z8) {
                U(view, 0);
            }
            O(a8);
        }
    }

    /* WARN: Multi-variable type inference failed */
    static c K(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = N0;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = P0;
            Map<String, Constructor<c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(O0);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e8) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e8);
        }
    }

    private boolean L(MotionEvent motionEvent, int i8) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1818d;
        z(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z7 = false;
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            View view = list.get(i9);
            f fVar = (f) view.getLayoutParams();
            c f8 = fVar.f();
            if (!(z7 || z8) || actionMasked == 0) {
                if (!z7 && f8 != null) {
                    if (i8 == 0) {
                        z7 = f8.k(this, view, motionEvent);
                    } else if (i8 == 1) {
                        z7 = f8.D(this, view, motionEvent);
                    }
                    if (z7) {
                        this.f1826p = view;
                    }
                }
                boolean c8 = fVar.c();
                boolean i10 = fVar.i(this, view);
                z8 = i10 && !c8;
                if (i10 && !z8) {
                    break;
                }
            } else if (f8 != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i8 == 0) {
                    f8.k(this, view, motionEvent2);
                } else if (i8 == 1) {
                    f8.D(this, view, motionEvent2);
                }
            }
        }
        list.clear();
        return z7;
    }

    private void M() {
        this.f1816a.clear();
        this.f1817c.c();
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            f y7 = y(childAt);
            y7.d(this, childAt);
            this.f1817c.b(childAt);
            for (int i9 = 0; i9 < childCount; i9++) {
                if (i9 != i8) {
                    View childAt2 = getChildAt(i9);
                    if (y7.b(this, childAt, childAt2)) {
                        if (!this.f1817c.d(childAt2)) {
                            this.f1817c.b(childAt2);
                        }
                        this.f1817c.a(childAt2, childAt);
                    }
                }
            }
        }
        this.f1816a.addAll(this.f1817c.i());
        Collections.reverse(this.f1816a);
    }

    private static void O(Rect rect) {
        rect.setEmpty();
        R0.a(rect);
    }

    private void Q(boolean z7) {
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            c f8 = ((f) childAt.getLayoutParams()).f();
            if (f8 != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z7) {
                    f8.k(this, childAt, obtain);
                } else {
                    f8.D(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            ((f) getChildAt(i9).getLayoutParams()).m();
        }
        this.f1826p = null;
        this.f1823l = false;
    }

    private static int R(int i8) {
        if (i8 == 0) {
            return 17;
        }
        return i8;
    }

    private static int S(int i8) {
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        return (i8 & 112) == 0 ? i8 | 48 : i8;
    }

    private static int T(int i8) {
        if (i8 == 0) {
            return 8388661;
        }
        return i8;
    }

    private void U(View view, int i8) {
        f fVar = (f) view.getLayoutParams();
        int i9 = fVar.f1841i;
        if (i9 != i8) {
            a0.c0(view, i8 - i9);
            fVar.f1841i = i8;
        }
    }

    private void V(View view, int i8) {
        f fVar = (f) view.getLayoutParams();
        int i9 = fVar.f1842j;
        if (i9 != i8) {
            a0.d0(view, i8 - i9);
            fVar.f1842j = i8;
        }
    }

    private void X() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (a0.C(this)) {
                if (this.L0 == null) {
                    this.L0 = new a();
                }
                a0.F0(this, this.L0);
                setSystemUiVisibility(1280);
                return;
            }
            a0.F0(this, null);
        }
    }

    private static Rect a() {
        Rect b8 = R0.b();
        return b8 == null ? new Rect() : b8;
    }

    private static int c(int i8, int i9, int i10) {
        return i8 < i9 ? i9 : i8 > i10 ? i10 : i8;
    }

    private void e(f fVar, Rect rect, int i8, int i9) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i8) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i9) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i8 + max, i9 + max2);
    }

    private j0 f(j0 j0Var) {
        c f8;
        if (j0Var.o()) {
            return j0Var;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (a0.C(childAt) && (f8 = ((f) childAt.getLayoutParams()).f()) != null) {
                j0Var = f8.f(this, childAt, j0Var);
                if (j0Var.o()) {
                    break;
                }
            }
        }
        return j0Var;
    }

    private void v(View view, int i8, Rect rect, Rect rect2, f fVar, int i9, int i10) {
        int b8 = androidx.core.view.e.b(R(fVar.f1835c), i8);
        int b9 = androidx.core.view.e.b(S(fVar.f1836d), i8);
        int i11 = b8 & 7;
        int i12 = b8 & 112;
        int i13 = b9 & 7;
        int i14 = b9 & 112;
        int width = i13 != 1 ? i13 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i14 != 16 ? i14 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i11 == 1) {
            width -= i9 / 2;
        } else if (i11 != 5) {
            width -= i9;
        }
        if (i12 == 16) {
            height -= i10 / 2;
        } else if (i12 != 80) {
            height -= i10;
        }
        rect2.set(width, height, i9 + width, i10 + height);
    }

    private int w(int i8) {
        StringBuilder sb;
        int[] iArr = this.f1825n;
        if (iArr == null) {
            sb = new StringBuilder();
            sb.append("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i8);
        } else if (i8 >= 0 && i8 < iArr.length) {
            return iArr[i8];
        } else {
            sb = new StringBuilder();
            sb.append("Keyline index ");
            sb.append(i8);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e("CoordinatorLayout", sb.toString());
        return 0;
    }

    private void z(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i8) : i8));
        }
        Comparator<View> comparator = Q0;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public boolean B(View view, int i8, int i9) {
        Rect a8 = a();
        t(view, a8);
        try {
            return a8.contains(i8, i9);
        } finally {
            O(a8);
        }
    }

    void G(View view, int i8) {
        c f8;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f1843k != null) {
            Rect a8 = a();
            Rect a9 = a();
            Rect a10 = a();
            t(fVar.f1843k, a8);
            boolean z7 = false;
            q(view, false, a9);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            v(view, i8, a8, a10, fVar, measuredWidth, measuredHeight);
            if (!(a10.left == a9.left && a10.top == a9.top)) {
                z7 = true;
            }
            e(fVar, a10, measuredWidth, measuredHeight);
            int i9 = a10.left - a9.left;
            int i10 = a10.top - a9.top;
            if (i9 != 0) {
                a0.c0(view, i9);
            }
            if (i10 != 0) {
                a0.d0(view, i10);
            }
            if (z7 && (f8 = fVar.f()) != null) {
                f8.h(this, view, fVar.f1843k);
            }
            O(a8);
            O(a9);
            O(a10);
        }
    }

    final void H(int i8) {
        boolean z7;
        int F = a0.F(this);
        int size = this.f1816a.size();
        Rect a8 = a();
        Rect a9 = a();
        Rect a10 = a();
        for (int i9 = 0; i9 < size; i9++) {
            View view = this.f1816a.get(i9);
            f fVar = (f) view.getLayoutParams();
            if (i8 != 0 || view.getVisibility() != 8) {
                for (int i10 = 0; i10 < i9; i10++) {
                    if (fVar.f1844l == this.f1816a.get(i10)) {
                        G(view, F);
                    }
                }
                q(view, true, a9);
                if (fVar.f1839g != 0 && !a9.isEmpty()) {
                    int b8 = androidx.core.view.e.b(fVar.f1839g, F);
                    int i11 = b8 & 112;
                    if (i11 == 48) {
                        a8.top = Math.max(a8.top, a9.bottom);
                    } else if (i11 == 80) {
                        a8.bottom = Math.max(a8.bottom, getHeight() - a9.top);
                    }
                    int i12 = b8 & 7;
                    if (i12 == 3) {
                        a8.left = Math.max(a8.left, a9.right);
                    } else if (i12 == 5) {
                        a8.right = Math.max(a8.right, getWidth() - a9.left);
                    }
                }
                if (fVar.f1840h != 0 && view.getVisibility() == 0) {
                    F(view, a8, F);
                }
                if (i8 != 2) {
                    x(view, a10);
                    if (!a10.equals(a9)) {
                        N(view, a9);
                    }
                }
                for (int i13 = i9 + 1; i13 < size; i13++) {
                    View view2 = this.f1816a.get(i13);
                    f fVar2 = (f) view2.getLayoutParams();
                    c f8 = fVar2.f();
                    if (f8 != null && f8.e(this, view2, view)) {
                        if (i8 != 0 || !fVar2.g()) {
                            if (i8 != 2) {
                                z7 = f8.h(this, view2, view);
                            } else {
                                f8.i(this, view2, view);
                                z7 = true;
                            }
                            if (i8 == 1) {
                                fVar2.p(z7);
                            }
                        } else {
                            fVar2.k();
                        }
                    }
                }
            }
        }
        O(a8);
        O(a9);
        O(a10);
    }

    public void I(View view, int i8) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.a()) {
            View view2 = fVar.f1843k;
            if (view2 != null) {
                D(view, view2, i8);
                return;
            }
            int i9 = fVar.f1837e;
            if (i9 >= 0) {
                E(view, i9, i8);
            } else {
                C(view, i8);
            }
        } else {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
    }

    public void J(View view, int i8, int i9, int i10, int i11) {
        measureChildWithMargins(view, i8, i9, i10, i11);
    }

    void N(View view, Rect rect) {
        ((f) view.getLayoutParams()).q(rect);
    }

    void P() {
        if (this.f1824m && this.f1828x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1828x);
        }
        this.f1829y = false;
    }

    final j0 W(j0 j0Var) {
        if (e0.c.a(this.f1830z, j0Var)) {
            return j0Var;
        }
        this.f1830z = j0Var;
        boolean z7 = true;
        boolean z8 = j0Var != null && j0Var.l() > 0;
        this.H = z8;
        if (z8 || getBackground() != null) {
            z7 = false;
        }
        setWillNotDraw(z7);
        j0 f8 = f(j0Var);
        requestLayout();
        return f8;
    }

    void b() {
        if (this.f1824m) {
            if (this.f1828x == null) {
                this.f1828x = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1828x);
        }
        this.f1829y = true;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // androidx.core.view.p
    public void d(View view, View view2, int i8, int i9) {
        c f8;
        this.M0.c(view, view2, i8, i9);
        this.f1827q = view2;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i9) && (f8 = fVar.f()) != null) {
                f8.v(this, childAt, view, view2, i8, i9);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j8) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f1833a;
        if (cVar != null) {
            float d8 = cVar.d(this, view);
            if (d8 > 0.0f) {
                if (this.f1820g == null) {
                    this.f1820g = new Paint();
                }
                this.f1820g.setColor(fVar.f1833a.c(this, view));
                this.f1820g.setAlpha(c(Math.round(d8 * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1820g);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j8);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.Q;
        boolean z7 = false;
        if (drawable != null && drawable.isStateful()) {
            z7 = false | drawable.setState(drawableState);
        }
        if (z7) {
            invalidate();
        }
    }

    public void g(View view) {
        List g8 = this.f1817c.g(view);
        if (!(g8 == null || g8.isEmpty())) {
            for (int i8 = 0; i8 < g8.size(); i8++) {
                View view2 = (View) g8.get(i8);
                c f8 = ((f) view2.getLayoutParams()).f();
                if (f8 != null) {
                    f8.h(this, view2, view);
                }
            }
        }
    }

    final List<View> getDependencySortedChildren() {
        M();
        return Collections.unmodifiableList(this.f1816a);
    }

    public final j0 getLastWindowInsets() {
        return this.f1830z;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.M0.a();
    }

    public Drawable getStatusBarBackground() {
        return this.Q;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    void h() {
        int childCount = getChildCount();
        boolean z7 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= childCount) {
                break;
            } else if (A(getChildAt(i8))) {
                z7 = true;
                break;
            } else {
                i8++;
            }
        }
        if (z7 == this.f1829y) {
            return;
        }
        if (z7) {
            b();
        } else {
            P();
        }
    }

    @Override // androidx.core.view.p
    public void i(View view, int i8) {
        this.M0.e(view, i8);
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.j(i8)) {
                c f8 = fVar.f();
                if (f8 != null) {
                    f8.C(this, childAt, view, i8);
                }
                fVar.l(i8);
                fVar.k();
            }
        }
        this.f1827q = null;
    }

    @Override // androidx.core.view.p
    public void j(View view, int i8, int i9, int[] iArr, int i10) {
        c f8;
        int childCount = getChildCount();
        boolean z7 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i10) && (f8 = fVar.f()) != null) {
                    int[] iArr2 = this.f1821h;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f8.q(this, childAt, view, i8, i9, iArr2, i10);
                    int[] iArr3 = this.f1821h;
                    i11 = i8 > 0 ? Math.max(i11, iArr3[0]) : Math.min(i11, iArr3[0]);
                    int[] iArr4 = this.f1821h;
                    i12 = i9 > 0 ? Math.max(i12, iArr4[1]) : Math.min(i12, iArr4[1]);
                    z7 = true;
                }
            }
        }
        iArr[0] = i11;
        iArr[1] = i12;
        if (z7) {
            H(1);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public f generateDefaultLayoutParams() {
        return new f(-2, -2);
    }

    /* renamed from: l */
    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    @Override // androidx.core.view.q
    public void m(View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        c f8;
        int childCount = getChildCount();
        boolean z7 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(i12) && (f8 = fVar.f()) != null) {
                    int[] iArr2 = this.f1821h;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    f8.t(this, childAt, view, i8, i9, i10, i11, i12, iArr2);
                    int[] iArr3 = this.f1821h;
                    i13 = i10 > 0 ? Math.max(i13, iArr3[0]) : Math.min(i13, iArr3[0]);
                    i14 = i11 > 0 ? Math.max(i14, this.f1821h[1]) : Math.min(i14, this.f1821h[1]);
                    z7 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i13;
        iArr[1] = iArr[1] + i14;
        if (z7) {
            H(1);
        }
    }

    @Override // androidx.core.view.p
    public void n(View view, int i8, int i9, int i10, int i11, int i12) {
        m(view, i8, i9, i10, i11, 0, this.f1822j);
    }

    @Override // androidx.core.view.p
    public boolean o(View view, View view2, int i8, int i9) {
        int childCount = getChildCount();
        boolean z7 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c f8 = fVar.f();
                if (f8 != null) {
                    boolean A = f8.A(this, childAt, view, view2, i8, i9);
                    z7 |= A;
                    fVar.r(i9, A);
                } else {
                    fVar.r(i9, false);
                }
            }
        }
        return z7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q(false);
        if (this.f1829y) {
            if (this.f1828x == null) {
                this.f1828x = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1828x);
        }
        if (this.f1830z == null && a0.C(this)) {
            a0.p0(this);
        }
        this.f1824m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Q(false);
        if (this.f1829y && this.f1828x != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1828x);
        }
        View view = this.f1827q;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1824m = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H && this.Q != null) {
            j0 j0Var = this.f1830z;
            int l8 = j0Var != null ? j0Var.l() : 0;
            if (l8 > 0) {
                this.Q.setBounds(0, 0, getWidth(), l8);
                this.Q.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            Q(true);
        }
        boolean L = L(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            Q(true);
        }
        return L;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        c f8;
        int F = a0.F(this);
        int size = this.f1816a.size();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.f1816a.get(i12);
            if (view.getVisibility() != 8 && ((f8 = ((f) view.getLayoutParams()).f()) == null || !f8.l(this, view, F))) {
                I(view, F);
            }
        }
    }

    /* WARN: Code restructure failed: missing block: B:43:0x011a, code lost:
        if (r0.m(r30, r20, r11, r21, r23, 0) == false) goto L_0x012a;
     */
    /* WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* WARN: Removed duplicated region for block: B:44:0x011d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedFling(View view, float f8, float f9, boolean z7) {
        c f10;
        int childCount = getChildCount();
        boolean z8 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (f10 = fVar.f()) != null) {
                    z8 |= f10.n(this, childAt, view, f8, f9, z7);
                }
            }
        }
        if (z8) {
            H(1);
        }
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onNestedPreFling(View view, float f8, float f9) {
        c f10;
        int childCount = getChildCount();
        boolean z7 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.j(0) && (f10 = fVar.f()) != null) {
                    z7 |= f10.o(this, childAt, view, f8, f9);
                }
            }
        }
        return z7;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedPreScroll(View view, int i8, int i9, int[] iArr) {
        j(view, i8, i9, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedScroll(View view, int i8, int i9, int i10, int i11) {
        n(view, i8, i9, i10, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onNestedScrollAccepted(View view, View view2, int i8) {
        d(view, view2, i8, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.r());
        SparseArray<Parcelable> sparseArray = hVar.f1852d;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            int id = childAt.getId();
            c f8 = y(childAt).f();
            if (!(id == -1 || f8 == null || (parcelable2 = sparseArray.get(id)) == null)) {
                f8.x(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable y7;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            int id = childAt.getId();
            c f8 = ((f) childAt.getLayoutParams()).f();
            if (!(id == -1 || f8 == null || (y7 = f8.y(this, childAt)) == null)) {
                sparseArray.append(id, y7);
            }
        }
        hVar.f1852d = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public boolean onStartNestedScroll(View view, View view2, int i8) {
        return o(view, view2, i8, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.r
    public void onStopNestedScroll(View view) {
        i(view, 0);
    }

    /* WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r3 != false) goto L_0x0016;
     */
    /* WARN: Removed duplicated region for block: B:13:0x0031  */
    /* WARN: Removed duplicated region for block: B:14:0x0037  */
    /* WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f1826p
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0015
            boolean r3 = r0.L(r1, r4)
            if (r3 == 0) goto L_0x002b
            goto L_0x0016
        L_0x0015:
            r3 = 0
        L_0x0016:
            android.view.View r6 = r0.f1826p
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$f r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.f) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$c r6 = r6.f()
            if (r6 == 0) goto L_0x002b
            android.view.View r7 = r0.f1826p
            boolean r6 = r6.D(r0, r7, r1)
            goto L_0x002c
        L_0x002b:
            r6 = 0
        L_0x002c:
            android.view.View r7 = r0.f1826p
            r8 = 0
            if (r7 != 0) goto L_0x0037
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x004a
        L_0x0037:
            if (r3 == 0) goto L_0x004a
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x004a:
            if (r8 == 0) goto L_0x004f
            r8.recycle()
        L_0x004f:
            if (r2 == r4) goto L_0x0054
            r1 = 3
            if (r2 != r1) goto L_0x0057
        L_0x0054:
            r0.Q(r5)
        L_0x0057:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof f ? new f((f) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    void q(View view, boolean z7, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z7) {
            t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List<View> r(View view) {
        List<View> h8 = this.f1817c.h(view);
        this.f1819e.clear();
        if (h8 != null) {
            this.f1819e.addAll(h8);
        }
        return this.f1819e;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z7) {
        c f8 = ((f) view.getLayoutParams()).f();
        if (f8 == null || !f8.w(this, view, rect, z7)) {
            return super.requestChildRectangleOnScreen(view, rect, z7);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z7) {
        super.requestDisallowInterceptTouchEvent(z7);
        if (z7 && !this.f1823l) {
            Q(false);
            this.f1823l = true;
        }
    }

    public List<View> s(View view) {
        List g8 = this.f1817c.g(view);
        this.f1819e.clear();
        if (g8 != null) {
            this.f1819e.addAll(g8);
        }
        return this.f1819e;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z7) {
        super.setFitsSystemWindows(z7);
        X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.K0 = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.Q;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.Q = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.Q.setState(getDrawableState());
                }
                y.a.m(this.Q, a0.F(this));
                this.Q.setVisible(getVisibility() == 0, false);
                this.Q.setCallback(this);
            }
            a0.j0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i8) {
        setStatusBarBackground(new ColorDrawable(i8));
    }

    public void setStatusBarBackgroundResource(int i8) {
        setStatusBarBackground(i8 != 0 ? androidx.core.content.a.d(getContext(), i8) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        boolean z7 = i8 == 0;
        Drawable drawable = this.Q;
        if (drawable != null && drawable.isVisible() != z7) {
            this.Q.setVisible(z7, false);
        }
    }

    void t(View view, Rect rect) {
        b.a(this, view, rect);
    }

    void u(View view, int i8, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        v(view, i8, rect, rect2, fVar, measuredWidth, measuredHeight);
        e(fVar, rect2, measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.Q;
    }

    void x(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).h());
    }

    f y(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f1834b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.o(behavior);
            } else {
                d dVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    dVar = (d) cls.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.o((c) dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e8) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e8);
                    }
                }
            }
            fVar.f1834b = true;
        }
        return fVar;
    }
}
