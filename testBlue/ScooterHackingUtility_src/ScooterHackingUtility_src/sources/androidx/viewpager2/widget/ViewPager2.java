package androidx.viewpager2.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.a0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import f0.c;
import f0.f;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    static boolean N0 = true;
    e M0;

    /* renamed from: e  reason: collision with root package name */
    int f3520e;

    /* renamed from: j  reason: collision with root package name */
    private LinearLayoutManager f3523j;

    /* renamed from: m  reason: collision with root package name */
    private Parcelable f3525m;

    /* renamed from: n  reason: collision with root package name */
    RecyclerView f3526n;

    /* renamed from: p  reason: collision with root package name */
    private q f3527p;

    /* renamed from: q  reason: collision with root package name */
    e f3528q;

    /* renamed from: x  reason: collision with root package name */
    private b f3529x;

    /* renamed from: y  reason: collision with root package name */
    private c f3530y;

    /* renamed from: z  reason: collision with root package name */
    private d f3531z;

    /* renamed from: a  reason: collision with root package name */
    private final Rect f3517a = new Rect();

    /* renamed from: c  reason: collision with root package name */
    private final Rect f3518c = new Rect();

    /* renamed from: d  reason: collision with root package name */
    private b f3519d = new b(3);

    /* renamed from: g  reason: collision with root package name */
    boolean f3521g = false;

    /* renamed from: h  reason: collision with root package name */
    private RecyclerView.j f3522h = new a();

    /* renamed from: l  reason: collision with root package name */
    private int f3524l = -1;
    private RecyclerView.m H = null;
    private boolean Q = false;
    private boolean K0 = true;
    private int L0 = -1;

    /* loaded from: classes.dex */
    class a extends g {
        a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f3521g = true;
            viewPager2.f3528q.l();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends i {
        b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void a(int i8) {
            if (i8 == 0) {
                ViewPager2.this.o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i8) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f3520e != i8) {
                viewPager2.f3520e = i8;
                viewPager2.M0.q();
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends i {
        c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.i
        public void c(int i8) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f3526n.requestFocus(2);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements RecyclerView.r {
        d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void a(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) qVar).width != -1 || ((ViewGroup.MarginLayoutParams) qVar).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public void b(View view) {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class e {
        private e() {
        }

        /* synthetic */ e(ViewPager2 viewPager2, a aVar) {
            this();
        }

        boolean a() {
            return false;
        }

        boolean b(int i8) {
            return false;
        }

        boolean c(int i8, Bundle bundle) {
            return false;
        }

        boolean d() {
            return false;
        }

        void e(RecyclerView.h<?> hVar) {
        }

        void f(RecyclerView.h<?> hVar) {
        }

        String g() {
            throw new IllegalStateException("Not implemented.");
        }

        void h(b bVar, RecyclerView recyclerView) {
        }

        void i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        void j(f0.c cVar) {
        }

        boolean k(int i8) {
            throw new IllegalStateException("Not implemented.");
        }

        boolean l(int i8, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        void m() {
        }

        CharSequence n() {
            throw new IllegalStateException("Not implemented.");
        }

        void o(AccessibilityEvent accessibilityEvent) {
        }

        void p() {
        }

        void q() {
        }

        void r() {
        }

        void s() {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends e {
        f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean b(int i8) {
            return (i8 == 8192 || i8 == 4096) && !ViewPager2.this.e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void j(f0.c cVar) {
            if (!ViewPager2.this.e()) {
                cVar.P(c.a.f6470r);
                cVar.P(c.a.f6469q);
                cVar.q0(false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean k(int i8) {
            if (b(i8)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public CharSequence n() {
            if (d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    private static abstract class g extends RecyclerView.j {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void b(int i8, int i9) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void c(int i8, int i9, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void d(int i8, int i9) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void e(int i8, int i9, int i10) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public final void f(int i8, int i9) {
            a();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class h extends LinearLayoutManager {
        h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public void M0(RecyclerView.w wVar, RecyclerView.b0 b0Var, f0.c cVar) {
            super.M0(wVar, b0Var, cVar);
            ViewPager2.this.M0.j(cVar);
        }

        /* INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void M1(RecyclerView.b0 b0Var, int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.M1(b0Var, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean h1(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i8, Bundle bundle) {
            return ViewPager2.this.M0.b(i8) ? ViewPager2.this.M0.k(i8) : super.h1(wVar, b0Var, i8, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z7, boolean z8) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class i {
        public void a(int i8) {
        }

        public void b(int i8, float f8, int i9) {
        }

        public void c(int i8) {
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j extends e {

        /* renamed from: b  reason: collision with root package name */
        private final f0.f f3538b = new a();

        /* renamed from: c  reason: collision with root package name */
        private final f0.f f3539c = new b();

        /* renamed from: d  reason: collision with root package name */
        private RecyclerView.j f3540d;

        /* loaded from: classes.dex */
        class a implements f0.f {
            a() {
            }

            @Override // f0.f
            public boolean a(View view, f.a aVar) {
                j.this.v(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class b implements f0.f {
            b() {
            }

            @Override // f0.f
            public boolean a(View view, f.a aVar) {
                j.this.v(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* loaded from: classes.dex */
        class c extends g {
            c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.g, androidx.recyclerview.widget.RecyclerView.j
            public void a() {
                j.this.w();
            }
        }

        j() {
            super(ViewPager2.this, null);
        }

        private void t(AccessibilityNodeInfo accessibilityNodeInfo) {
            int i8;
            int i9;
            if (ViewPager2.this.getAdapter() == null) {
                i9 = 0;
            } else if (ViewPager2.this.getOrientation() == 1) {
                i9 = ViewPager2.this.getAdapter().g();
            } else {
                i8 = ViewPager2.this.getAdapter().g();
                i9 = 0;
                f0.c.y0(accessibilityNodeInfo).Z(c.b.a(i9, i8, false, 0));
            }
            i8 = 0;
            f0.c.y0(accessibilityNodeInfo).Z(c.b.a(i9, i8, false, 0));
        }

        private void u(AccessibilityNodeInfo accessibilityNodeInfo) {
            int g8;
            RecyclerView.h adapter = ViewPager2.this.getAdapter();
            if (adapter != null && (g8 = adapter.g()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.f3520e > 0) {
                    accessibilityNodeInfo.addAction(8192);
                }
                if (ViewPager2.this.f3520e < g8 - 1) {
                    accessibilityNodeInfo.addAction(4096);
                }
                accessibilityNodeInfo.setScrollable(true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean c(int i8, Bundle bundle) {
            return i8 == 8192 || i8 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void e(RecyclerView.h<?> hVar) {
            w();
            if (hVar != null) {
                hVar.B(this.f3540d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void f(RecyclerView.h<?> hVar) {
            if (hVar != null) {
                hVar.D(this.f3540d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public String g() {
            if (a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void h(b bVar, RecyclerView recyclerView) {
            a0.D0(recyclerView, 2);
            this.f3540d = new c();
            if (a0.D(ViewPager2.this) == 0) {
                a0.D0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void i(AccessibilityNodeInfo accessibilityNodeInfo) {
            t(accessibilityNodeInfo);
            if (Build.VERSION.SDK_INT >= 16) {
                u(accessibilityNodeInfo);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public boolean l(int i8, Bundle bundle) {
            if (c(i8, bundle)) {
                v(i8 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
                return true;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void m() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void o(AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void p() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void q() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void r() {
            w();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void s() {
            w();
            if (Build.VERSION.SDK_INT < 21) {
                ViewPager2.this.sendAccessibilityEvent(2048);
            }
        }

        void v(int i8) {
            if (ViewPager2.this.e()) {
                ViewPager2.this.k(i8, true);
            }
        }

        void w() {
            int g8;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i8 = 16908360;
            a0.m0(viewPager2, 16908360);
            a0.m0(viewPager2, 16908361);
            a0.m0(viewPager2, 16908358);
            a0.m0(viewPager2, 16908359);
            if (ViewPager2.this.getAdapter() != null && (g8 = ViewPager2.this.getAdapter().g()) != 0 && ViewPager2.this.e()) {
                if (ViewPager2.this.getOrientation() == 0) {
                    boolean d8 = ViewPager2.this.d();
                    int i9 = d8 ? 16908360 : 16908361;
                    if (d8) {
                        i8 = 16908361;
                    }
                    if (ViewPager2.this.f3520e < g8 - 1) {
                        a0.o0(viewPager2, new c.a(i9, null), null, this.f3538b);
                    }
                    if (ViewPager2.this.f3520e > 0) {
                        a0.o0(viewPager2, new c.a(i8, null), null, this.f3539c);
                        return;
                    }
                    return;
                }
                if (ViewPager2.this.f3520e < g8 - 1) {
                    a0.o0(viewPager2, new c.a(16908359, null), null, this.f3538b);
                }
                if (ViewPager2.this.f3520e > 0) {
                    a0.o0(viewPager2, new c.a(16908358, null), null, this.f3539c);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface k {
        void a(View view, float f8);
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class l extends q {
        l() {
        }

        @Override // androidx.recyclerview.widget.q, androidx.recyclerview.widget.u
        public View f(RecyclerView.p pVar) {
            if (ViewPager2.this.c()) {
                return null;
            }
            return super.f(pVar);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class m extends RecyclerView {
        m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.M0.d() ? ViewPager2.this.M0.n() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f3520e);
            accessibilityEvent.setToIndex(ViewPager2.this.f3520e);
            ViewPager2.this.M0.o(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.e() && super.onTouchEvent(motionEvent);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class n extends View.BaseSavedState {
        public static final Parcelable.Creator<n> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f3547a;

        /* renamed from: c  reason: collision with root package name */
        int f3548c;

        /* renamed from: d  reason: collision with root package name */
        Parcelable f3549d;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<n> {
            a() {
            }

            /* renamed from: a */
            public n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            /* renamed from: b */
            public n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return Build.VERSION.SDK_INT >= 24 ? new n(parcel, classLoader) : new n(parcel);
            }

            /* renamed from: c */
            public n[] newArray(int i8) {
                return new n[i8];
            }
        }

        n(Parcel parcel) {
            super(parcel);
            r(parcel, null);
        }

        n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            r(parcel, classLoader);
        }

        n(Parcelable parcelable) {
            super(parcelable);
        }

        private void r(Parcel parcel, ClassLoader classLoader) {
            this.f3547a = parcel.readInt();
            this.f3548c = parcel.readInt();
            this.f3549d = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f3547a);
            parcel.writeInt(this.f3548c);
            parcel.writeParcelable(this.f3549d, i8);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class o implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final int f3550a;

        /* renamed from: c  reason: collision with root package name */
        private final RecyclerView f3551c;

        o(int i8, RecyclerView recyclerView) {
            this.f3550a = i8;
            this.f3551c = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3551c.q1(this.f3550a);
        }
    }

    public ViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context, attributeSet);
    }

    private RecyclerView.r a() {
        return new d();
    }

    private void b(Context context, AttributeSet attributeSet) {
        this.M0 = N0 ? new j() : new f();
        m mVar = new m(context);
        this.f3526n = mVar;
        mVar.setId(a0.n());
        this.f3526n.setDescendantFocusability(131072);
        h hVar = new h(context);
        this.f3523j = hVar;
        this.f3526n.setLayoutManager(hVar);
        this.f3526n.setScrollingTouchSlop(1);
        l(context, attributeSet);
        this.f3526n.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f3526n.j(a());
        e eVar = new e(this);
        this.f3528q = eVar;
        this.f3530y = new c(this, eVar, this.f3526n);
        l lVar = new l();
        this.f3527p = lVar;
        lVar.b(this.f3526n);
        this.f3526n.l(this.f3528q);
        b bVar = new b(3);
        this.f3529x = bVar;
        this.f3528q.o(bVar);
        b bVar2 = new b();
        c cVar = new c();
        this.f3529x.d(bVar2);
        this.f3529x.d(cVar);
        this.M0.h(this.f3529x, this.f3526n);
        this.f3529x.d(this.f3519d);
        d dVar = new d(this.f3523j);
        this.f3531z = dVar;
        this.f3529x.d(dVar);
        RecyclerView recyclerView = this.f3526n;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    private void f(RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.B(this.f3522h);
        }
    }

    private void i() {
        RecyclerView.h adapter;
        if (this.f3524l != -1 && (adapter = getAdapter()) != null) {
            Parcelable parcelable = this.f3525m;
            if (parcelable != null) {
                if (adapter instanceof androidx.viewpager2.adapter.b) {
                    ((androidx.viewpager2.adapter.b) adapter).b(parcelable);
                }
                this.f3525m = null;
            }
            int max = Math.max(0, Math.min(this.f3524l, adapter.g() - 1));
            this.f3520e = max;
            this.f3524l = -1;
            this.f3526n.i1(max);
            this.M0.m();
        }
    }

    private void l(Context context, AttributeSet attributeSet) {
        int[] iArr = y0.a.f11161g;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(y0.a.f11162h, 0));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private void m(RecyclerView.h<?> hVar) {
        if (hVar != null) {
            hVar.D(this.f3522h);
        }
    }

    public boolean c() {
        return this.f3530y.a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i8) {
        return this.f3526n.canScrollHorizontally(i8);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i8) {
        return this.f3526n.canScrollVertically(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.f3523j.Z() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof n) {
            int i8 = ((n) parcelable).f3547a;
            sparseArray.put(this.f3526n.getId(), sparseArray.get(i8));
            sparseArray.remove(i8);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        i();
    }

    public boolean e() {
        return this.K0;
    }

    public void g(i iVar) {
        this.f3519d.d(iVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.M0.a() ? this.M0.g() : super.getAccessibilityClassName();
    }

    public RecyclerView.h getAdapter() {
        return this.f3526n.getAdapter();
    }

    public int getCurrentItem() {
        return this.f3520e;
    }

    public int getItemDecorationCount() {
        return this.f3526n.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.L0;
    }

    public int getOrientation() {
        return this.f3523j.l2();
    }

    int getPageSize() {
        int i8;
        int i9;
        RecyclerView recyclerView = this.f3526n;
        if (getOrientation() == 0) {
            i8 = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            i9 = recyclerView.getPaddingRight();
        } else {
            i8 = recyclerView.getHeight() - recyclerView.getPaddingTop();
            i9 = recyclerView.getPaddingBottom();
        }
        return i8 - i9;
    }

    public int getScrollState() {
        return this.f3528q.h();
    }

    public void h() {
        if (this.f3531z.d() != null) {
            double g8 = this.f3528q.g();
            int i8 = (int) g8;
            float f8 = (float) (g8 - i8);
            this.f3531z.b(i8, f8, Math.round(getPageSize() * f8));
        }
    }

    public void j(int i8, boolean z7) {
        if (!c()) {
            k(i8, z7);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    void k(int i8, boolean z7) {
        RecyclerView.h adapter = getAdapter();
        if (adapter == null) {
            if (this.f3524l != -1) {
                this.f3524l = Math.max(i8, 0);
            }
        } else if (adapter.g() > 0) {
            int min = Math.min(Math.max(i8, 0), adapter.g() - 1);
            if (min != this.f3520e || !this.f3528q.j()) {
                int i9 = this.f3520e;
                if (min != i9 || !z7) {
                    double d8 = i9;
                    this.f3520e = min;
                    this.M0.q();
                    if (!this.f3528q.j()) {
                        d8 = this.f3528q.g();
                    }
                    this.f3528q.m(min, z7);
                    if (!z7) {
                        this.f3526n.i1(min);
                        return;
                    }
                    double d9 = min;
                    if (Math.abs(d9 - d8) > 3.0d) {
                        this.f3526n.i1(d9 > d8 ? min - 3 : min + 3);
                        RecyclerView recyclerView = this.f3526n;
                        recyclerView.post(new o(min, recyclerView));
                        return;
                    }
                    this.f3526n.q1(min);
                }
            }
        }
    }

    public void n(i iVar) {
        this.f3519d.e(iVar);
    }

    void o() {
        q qVar = this.f3527p;
        if (qVar != null) {
            View f8 = qVar.f(this.f3523j);
            if (f8 != null) {
                int h02 = this.f3523j.h0(f8);
                if (h02 != this.f3520e && getScrollState() == 0) {
                    this.f3529x.c(h02);
                }
                this.f3521g = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.M0.i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i8, int i9, int i10, int i11) {
        int measuredWidth = this.f3526n.getMeasuredWidth();
        int measuredHeight = this.f3526n.getMeasuredHeight();
        this.f3517a.left = getPaddingLeft();
        this.f3517a.right = (i10 - i8) - getPaddingRight();
        this.f3517a.top = getPaddingTop();
        this.f3517a.bottom = (i11 - i9) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f3517a, this.f3518c);
        RecyclerView recyclerView = this.f3526n;
        Rect rect = this.f3518c;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f3521g) {
            o();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        measureChild(this.f3526n, i8, i9);
        int measuredWidth = this.f3526n.getMeasuredWidth();
        int measuredHeight = this.f3526n.getMeasuredHeight();
        int measuredState = this.f3526n.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(ViewGroup.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i8, measuredState), ViewGroup.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i9, measuredState << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        n nVar = (n) parcelable;
        super.onRestoreInstanceState(nVar.getSuperState());
        this.f3524l = nVar.f3548c;
        this.f3525m = nVar.f3549d;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        n nVar = new n(super.onSaveInstanceState());
        nVar.f3547a = this.f3526n.getId();
        int i8 = this.f3524l;
        if (i8 == -1) {
            i8 = this.f3520e;
        }
        nVar.f3548c = i8;
        Parcelable parcelable = this.f3525m;
        if (parcelable == null) {
            RecyclerView.h adapter = this.f3526n.getAdapter();
            if (adapter instanceof androidx.viewpager2.adapter.b) {
                parcelable = ((androidx.viewpager2.adapter.b) adapter).a();
            }
            return nVar;
        }
        nVar.f3549d = parcelable;
        return nVar;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i8, Bundle bundle) {
        return this.M0.c(i8, bundle) ? this.M0.l(i8, bundle) : super.performAccessibilityAction(i8, bundle);
    }

    public void setAdapter(RecyclerView.h hVar) {
        RecyclerView.h adapter = this.f3526n.getAdapter();
        this.M0.f(adapter);
        m(adapter);
        this.f3526n.setAdapter(hVar);
        this.f3520e = 0;
        i();
        this.M0.e(hVar);
        f(hVar);
    }

    public void setCurrentItem(int i8) {
        j(i8, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i8) {
        super.setLayoutDirection(i8);
        this.M0.p();
    }

    public void setOffscreenPageLimit(int i8) {
        if (i8 >= 1 || i8 == -1) {
            this.L0 = i8;
            this.f3526n.requestLayout();
            return;
        }
        throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
    }

    public void setOrientation(int i8) {
        this.f3523j.y2(i8);
        this.M0.r();
    }

    public void setPageTransformer(k kVar) {
        boolean z7 = this.Q;
        if (kVar != null) {
            if (!z7) {
                this.H = this.f3526n.getItemAnimator();
                this.Q = true;
            }
            this.f3526n.setItemAnimator(null);
        } else if (z7) {
            this.f3526n.setItemAnimator(this.H);
            this.H = null;
            this.Q = false;
        }
        if (kVar != this.f3531z.d()) {
            this.f3531z.e(kVar);
            h();
        }
    }

    public void setUserInputEnabled(boolean z7) {
        this.K0 = z7;
        this.M0.s();
    }
}
