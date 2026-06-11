package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.a0;
import androidx.core.view.h;
import androidx.core.view.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    private int H;
    private int K0;
    private int L0;
    private q0 M0;
    private int N0;
    private int O0;
    private int P0;
    private int Q;
    private CharSequence Q0;
    private CharSequence R0;
    private ColorStateList S0;
    private ColorStateList T0;
    private boolean U0;
    private boolean V0;
    private final ArrayList<View> W0;
    private final ArrayList<View> X0;
    private final int[] Y0;
    final j Z0;

    /* renamed from: a  reason: collision with root package name */
    private ActionMenuView f805a;

    /* renamed from: a1  reason: collision with root package name */
    private ArrayList<MenuItem> f806a1;

    /* renamed from: b1  reason: collision with root package name */
    f f807b1;

    /* renamed from: c  reason: collision with root package name */
    private TextView f808c;

    /* renamed from: c1  reason: collision with root package name */
    private final ActionMenuView.e f809c1;

    /* renamed from: d  reason: collision with root package name */
    private TextView f810d;

    /* renamed from: d1  reason: collision with root package name */
    private a1 f811d1;

    /* renamed from: e  reason: collision with root package name */
    private ImageButton f812e;

    /* renamed from: e1  reason: collision with root package name */
    private c f813e1;

    /* renamed from: f1  reason: collision with root package name */
    private d f814f1;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f815g;

    /* renamed from: g1  reason: collision with root package name */
    private j.a f816g1;

    /* renamed from: h  reason: collision with root package name */
    private Drawable f817h;

    /* renamed from: h1  reason: collision with root package name */
    private e.a f818h1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f819i1;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f820j;

    /* renamed from: j1  reason: collision with root package name */
    private final Runnable f821j1;

    /* renamed from: l  reason: collision with root package name */
    ImageButton f822l;

    /* renamed from: m  reason: collision with root package name */
    View f823m;

    /* renamed from: n  reason: collision with root package name */
    private Context f824n;

    /* renamed from: p  reason: collision with root package name */
    private int f825p;

    /* renamed from: q  reason: collision with root package name */
    private int f826q;

    /* renamed from: x  reason: collision with root package name */
    private int f827x;

    /* renamed from: y  reason: collision with root package name */
    int f828y;

    /* renamed from: z  reason: collision with root package name */
    private int f829z;

    /* loaded from: classes.dex */
    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.Z0.b(menuItem)) {
                return true;
            }
            f fVar = Toolbar.this.f807b1;
            if (fVar != null) {
                return fVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements androidx.appcompat.view.menu.j {

        /* renamed from: a  reason: collision with root package name */
        androidx.appcompat.view.menu.e f833a;

        /* renamed from: c  reason: collision with root package name */
        androidx.appcompat.view.menu.g f834c;

        d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void a(androidx.appcompat.view.menu.e eVar, boolean z7) {
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void d(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f833a;
            if (!(eVar2 == null || (gVar = this.f834c) == null)) {
                eVar2.f(gVar);
            }
            this.f833a = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            View view = Toolbar.this.f823m;
            if (view instanceof i.c) {
                ((i.c) view).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f823m);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f822l);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f823m = null;
            toolbar3.a();
            this.f834c = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean f(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f822l.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f822l);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f822l);
            }
            Toolbar.this.f823m = gVar.getActionView();
            this.f834c = gVar;
            ViewParent parent2 = Toolbar.this.f823m.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f823m);
                }
                e m8 = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                m8.f351a = 8388611 | (toolbar4.f828y & 112);
                m8.f836b = 2;
                toolbar4.f823m.setLayoutParams(m8);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f823m);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            gVar.r(true);
            View view = Toolbar.this.f823m;
            if (view instanceof i.c) {
                ((i.c) view).c();
            }
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean i(m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void j(boolean z7) {
            if (this.f834c != null) {
                androidx.appcompat.view.menu.e eVar = this.f833a;
                boolean z8 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            break;
                        } else if (this.f833a.getItem(i8) == this.f834c) {
                            z8 = true;
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                if (!z8) {
                    e(this.f833a, this.f834c);
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class e extends a.C0014a {

        /* renamed from: b  reason: collision with root package name */
        int f836b;

        public e(int i8, int i9) {
            super(i8, i9);
            this.f836b = 0;
            this.f351a = 8388627;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f836b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f836b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f836b = 0;
            a(marginLayoutParams);
        }

        public e(a.C0014a aVar) {
            super(aVar);
            this.f836b = 0;
        }

        public e(e eVar) {
            super((a.C0014a) eVar);
            this.f836b = 0;
            this.f836b = eVar.f836b;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* loaded from: classes.dex */
    public static class g extends j0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: d  reason: collision with root package name */
        int f837d;

        /* renamed from: e  reason: collision with root package name */
        boolean f838e;

        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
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
            this.f837d = parcel.readInt();
            this.f838e = parcel.readInt() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // j0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f837d);
            parcel.writeInt(this.f838e ? 1 : 0);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, d.a.N);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.P0 = 8388627;
        this.W0 = new ArrayList<>();
        this.X0 = new ArrayList<>();
        this.Y0 = new int[2];
        this.Z0 = new androidx.core.view.j(new Runnable() { // from class: androidx.appcompat.widget.z0
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.y();
            }
        });
        this.f806a1 = new ArrayList<>();
        this.f809c1 = new a();
        this.f821j1 = new b();
        Context context2 = getContext();
        int[] iArr = d.j.R2;
        y0 v7 = y0.v(context2, attributeSet, iArr, i8, 0);
        a0.r0(this, context, iArr, attributeSet, v7.r(), i8, 0);
        this.f826q = v7.n(d.j.f5562t3, 0);
        this.f827x = v7.n(d.j.f5517k3, 0);
        this.P0 = v7.l(d.j.S2, this.P0);
        this.f828y = v7.l(d.j.T2, 48);
        int e8 = v7.e(d.j.f5532n3, 0);
        int i9 = d.j.f5557s3;
        e8 = v7.s(i9) ? v7.e(i9, e8) : e8;
        this.L0 = e8;
        this.K0 = e8;
        this.Q = e8;
        this.H = e8;
        int e9 = v7.e(d.j.f5547q3, -1);
        if (e9 >= 0) {
            this.H = e9;
        }
        int e10 = v7.e(d.j.f5542p3, -1);
        if (e10 >= 0) {
            this.Q = e10;
        }
        int e11 = v7.e(d.j.f5552r3, -1);
        if (e11 >= 0) {
            this.K0 = e11;
        }
        int e12 = v7.e(d.j.f5537o3, -1);
        if (e12 >= 0) {
            this.L0 = e12;
        }
        this.f829z = v7.f(d.j.f5487e3, -1);
        int e13 = v7.e(d.j.f5467a3, Integer.MIN_VALUE);
        int e14 = v7.e(d.j.W2, Integer.MIN_VALUE);
        int f8 = v7.f(d.j.Y2, 0);
        int f9 = v7.f(d.j.Z2, 0);
        h();
        this.M0.e(f8, f9);
        if (!(e13 == Integer.MIN_VALUE && e14 == Integer.MIN_VALUE)) {
            this.M0.g(e13, e14);
        }
        this.N0 = v7.e(d.j.f5472b3, Integer.MIN_VALUE);
        this.O0 = v7.e(d.j.X2, Integer.MIN_VALUE);
        this.f817h = v7.g(d.j.V2);
        this.f820j = v7.p(d.j.U2);
        CharSequence p8 = v7.p(d.j.f5527m3);
        if (!TextUtils.isEmpty(p8)) {
            setTitle(p8);
        }
        CharSequence p9 = v7.p(d.j.f5512j3);
        if (!TextUtils.isEmpty(p9)) {
            setSubtitle(p9);
        }
        this.f824n = getContext();
        setPopupTheme(v7.n(d.j.f5507i3, 0));
        Drawable g8 = v7.g(d.j.f5502h3);
        if (g8 != null) {
            setNavigationIcon(g8);
        }
        CharSequence p10 = v7.p(d.j.f5497g3);
        if (!TextUtils.isEmpty(p10)) {
            setNavigationContentDescription(p10);
        }
        Drawable g9 = v7.g(d.j.f5477c3);
        if (g9 != null) {
            setLogo(g9);
        }
        CharSequence p11 = v7.p(d.j.f5482d3);
        if (!TextUtils.isEmpty(p11)) {
            setLogoDescription(p11);
        }
        int i10 = d.j.f5567u3;
        if (v7.s(i10)) {
            setTitleTextColor(v7.c(i10));
        }
        int i11 = d.j.f5522l3;
        if (v7.s(i11)) {
            setSubtitleTextColor(v7.c(i11));
        }
        int i12 = d.j.f5492f3;
        if (v7.s(i12)) {
            x(v7.n(i12, 0));
        }
        v7.w();
    }

    private int C(View view, int i8, int[] iArr, int i9) {
        e eVar = (e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int max = i8 + Math.max(0, i10);
        iArr[0] = Math.max(0, -i10);
        int q8 = q(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, q8, max + measuredWidth, view.getMeasuredHeight() + q8);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
    }

    private int D(View view, int i8, int[] iArr, int i9) {
        e eVar = (e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int max = i8 - Math.max(0, i10);
        iArr[1] = Math.max(0, -i10);
        int q8 = q(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, q8, max, view.getMeasuredHeight() + q8);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    private int E(View view, int i8, int i9, int i10, int i11, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i12 = marginLayoutParams.leftMargin - iArr[0];
        int i13 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i12) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i12);
        iArr[1] = Math.max(0, -i13);
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + max + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void F(View view, int i8, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.Z0.a(getMenu(), getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f806a1 = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.f821j1);
        post(this.f821j1);
    }

    private boolean O() {
        if (!this.f819i1) {
            return false;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i8) {
        boolean z7 = a0.F(this) == 1;
        int childCount = getChildCount();
        int b8 = androidx.core.view.e.b(i8, a0.F(this));
        list.clear();
        if (z7) {
            for (int i9 = childCount - 1; i9 >= 0; i9--) {
                View childAt = getChildAt(i9);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f836b == 0 && P(childAt) && p(eVar.f351a) == b8) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = getChildAt(i10);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f836b == 0 && P(childAt2) && p(eVar2.f351a) == b8) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z7) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        e m8 = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        m8.f836b = 1;
        if (!z7 || this.f823m == null) {
            addView(view, m8);
            return;
        }
        view.setLayoutParams(m8);
        this.X0.add(view);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i8 = 0; i8 < menu.size(); i8++) {
            arrayList.add(menu.getItem(i8));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new i.g(getContext());
    }

    private void h() {
        if (this.M0 == null) {
            this.M0 = new q0();
        }
    }

    private void i() {
        if (this.f815g == null) {
            this.f815g = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f805a.N() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f805a.getMenu();
            if (this.f814f1 == null) {
                this.f814f1 = new d();
            }
            this.f805a.setExpandedActionViewsExclusive(true);
            eVar.c(this.f814f1, this.f824n);
        }
    }

    private void k() {
        if (this.f805a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f805a = actionMenuView;
            actionMenuView.setPopupTheme(this.f825p);
            this.f805a.setOnMenuItemClickListener(this.f809c1);
            this.f805a.O(this.f816g1, this.f818h1);
            e m8 = generateDefaultLayoutParams();
            m8.f351a = 8388613 | (this.f828y & 112);
            this.f805a.setLayoutParams(m8);
            c(this.f805a, false);
        }
    }

    private void l() {
        if (this.f812e == null) {
            this.f812e = new o(getContext(), null, d.a.M_res_0x7f040425);
            e m8 = generateDefaultLayoutParams();
            m8.f351a = 8388611 | (this.f828y & 112);
            this.f812e.setLayoutParams(m8);
        }
    }

    private int p(int i8) {
        int F = a0.F(this);
        int b8 = androidx.core.view.e.b(i8, F) & 7;
        return (b8 == 1 || b8 == 3 || b8 == 5) ? b8 : F == 1 ? 5 : 3;
    }

    private int q(View view, int i8) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i8 > 0 ? (measuredHeight - i8) / 2 : 0;
        int r8 = r(eVar.f351a);
        if (r8 == 48) {
            return getPaddingTop() - i9;
        }
        if (r8 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i9;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i10 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i11 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (i10 < i11) {
            i10 = i11;
        } else {
            int i12 = (((height - paddingBottom) - measuredHeight) - i10) - paddingTop;
            int i13 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i12 < i13) {
                i10 = Math.max(0, i10 - (i13 - i12));
            }
        }
        return paddingTop + i10;
    }

    private int r(int i8) {
        int i9 = i8 & 112;
        return (i9 == 16 || i9 == 48 || i9 == 80) ? i9 : this.P0 & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return h.b(marginLayoutParams) + h.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i8 = iArr[0];
        int i9 = iArr[1];
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            View view = list.get(i11);
            e eVar = (e) view.getLayoutParams();
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - i8;
            int i13 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - i9;
            int max = Math.max(0, i12);
            int max2 = Math.max(0, i13);
            i8 = Math.max(0, -i12);
            i9 = Math.max(0, -i13);
            i10 += max + view.getMeasuredWidth() + max2;
        }
        return i10;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.X0.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f805a;
        return actionMenuView != null && actionMenuView.I();
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f805a;
        return actionMenuView != null && actionMenuView.J();
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((e) childAt.getLayoutParams()).f836b == 2 || childAt == this.f805a)) {
                removeViewAt(childCount);
                this.X0.add(childAt);
            }
        }
    }

    public void J(int i8, int i9) {
        h();
        this.M0.g(i8, i9);
    }

    public void K(androidx.appcompat.view.menu.e eVar, c cVar) {
        if (eVar != null || this.f805a != null) {
            k();
            androidx.appcompat.view.menu.e N = this.f805a.N();
            if (N != eVar) {
                if (N != null) {
                    N.O(this.f813e1);
                    N.O(this.f814f1);
                }
                if (this.f814f1 == null) {
                    this.f814f1 = new d();
                }
                cVar.G(true);
                if (eVar != null) {
                    eVar.c(cVar, this.f824n);
                    eVar.c(this.f814f1, this.f824n);
                } else {
                    cVar.d(this.f824n, null);
                    this.f814f1.d(this.f824n, null);
                    cVar.j(true);
                    this.f814f1.j(true);
                }
                this.f805a.setPopupTheme(this.f825p);
                this.f805a.setPresenter(cVar);
                this.f813e1 = cVar;
            }
        }
    }

    public void L(j.a aVar, e.a aVar2) {
        this.f816g1 = aVar;
        this.f818h1 = aVar2;
        ActionMenuView actionMenuView = this.f805a;
        if (actionMenuView != null) {
            actionMenuView.O(aVar, aVar2);
        }
    }

    public void M(Context context, int i8) {
        this.f827x = i8;
        TextView textView = this.f810d;
        if (textView != null) {
            textView.setTextAppearance(context, i8);
        }
    }

    public void N(Context context, int i8) {
        this.f826q = i8;
        TextView textView = this.f808c;
        if (textView != null) {
            textView.setTextAppearance(context, i8);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f805a;
        return actionMenuView != null && actionMenuView.P();
    }

    void a() {
        for (int size = this.X0.size() - 1; size >= 0; size--) {
            addView(this.X0.get(size));
        }
        this.X0.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f805a) != null && actionMenuView.K();
    }

    public void e() {
        d dVar = this.f814f1;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f834c;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f805a;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f822l == null) {
            o oVar = new o(getContext(), null, d.a.M_res_0x7f040425);
            this.f822l = oVar;
            oVar.setImageDrawable(this.f817h);
            this.f822l.setContentDescription(this.f820j);
            e m8 = generateDefaultLayoutParams();
            m8.f351a = 8388611 | (this.f828y & 112);
            m8.f836b = 2;
            this.f822l.setLayoutParams(m8);
            this.f822l.setOnClickListener(new c());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f822l;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f822l;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        q0 q0Var = this.M0;
        if (q0Var != null) {
            return q0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i8 = this.O0;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        q0 q0Var = this.M0;
        if (q0Var != null) {
            return q0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        q0 q0Var = this.M0;
        if (q0Var != null) {
            return q0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        q0 q0Var = this.M0;
        if (q0Var != null) {
            return q0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i8 = this.N0;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e N;
        ActionMenuView actionMenuView = this.f805a;
        return actionMenuView != null && (N = actionMenuView.N()) != null && N.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.O0, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return a0.F(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return a0.F(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.N0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f815g;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f815g;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f805a.getMenu();
    }

    View getNavButtonView() {
        return this.f812e;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f812e;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f812e;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    c getOuterActionMenuPresenter() {
        return this.f813e1;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f805a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f824n;
    }

    public int getPopupTheme() {
        return this.f825p;
    }

    public CharSequence getSubtitle() {
        return this.R0;
    }

    final TextView getSubtitleTextView() {
        return this.f810d;
    }

    public CharSequence getTitle() {
        return this.Q0;
    }

    public int getTitleMarginBottom() {
        return this.L0;
    }

    public int getTitleMarginEnd() {
        return this.Q;
    }

    public int getTitleMarginStart() {
        return this.H;
    }

    public int getTitleMarginTop() {
        return this.K0;
    }

    final TextView getTitleTextView() {
        return this.f808c;
    }

    public f0 getWrapper() {
        if (this.f811d1 == null) {
            this.f811d1 = new a1(this, true);
        }
        return this.f811d1;
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    /* renamed from: n */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof a.C0014a ? new e((a.C0014a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f821j1);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.V0 = false;
        }
        if (!this.V0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.V0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.V0 = false;
        }
        return true;
    }

    /* INFO: Access modifiers changed from: protected */
    /* WARN: Removed duplicated region for block: B:109:0x0295 A[LOOP:0: B:108:0x0293->B:109:0x0295, LOOP_END] */
    /* WARN: Removed duplicated region for block: B:112:0x02b7 A[LOOP:1: B:111:0x02b5->B:112:0x02b7, LOOP_END] */
    /* WARN: Removed duplicated region for block: B:115:0x02e1  */
    /* WARN: Removed duplicated region for block: B:120:0x02f0 A[LOOP:2: B:119:0x02ee->B:120:0x02f0, LOOP_END] */
    /* WARN: Removed duplicated region for block: B:20:0x005d  */
    /* WARN: Removed duplicated region for block: B:26:0x0072  */
    /* WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* WARN: Removed duplicated region for block: B:48:0x0113  */
    /* WARN: Removed duplicated region for block: B:54:0x0123  */
    /* WARN: Removed duplicated region for block: B:55:0x0126  */
    /* WARN: Removed duplicated region for block: B:57:0x012a  */
    /* WARN: Removed duplicated region for block: B:58:0x012d  */
    /* WARN: Removed duplicated region for block: B:70:0x015e  */
    /* WARN: Removed duplicated region for block: B:80:0x019c  */
    /* WARN: Removed duplicated region for block: B:82:0x01ad  */
    /* WARN: Removed duplicated region for block: B:95:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int[] iArr = this.Y0;
        boolean b8 = f1.b(this);
        int i17 = 0;
        int i18 = !b8 ? 1 : 0;
        if (P(this.f812e)) {
            F(this.f812e, i8, 0, i9, 0, this.f829z);
            i12 = this.f812e.getMeasuredWidth() + s(this.f812e);
            i11 = Math.max(0, this.f812e.getMeasuredHeight() + t(this.f812e));
            i10 = View.combineMeasuredStates(0, this.f812e.getMeasuredState());
        } else {
            i12 = 0;
            i11 = 0;
            i10 = 0;
        }
        if (P(this.f822l)) {
            F(this.f822l, i8, 0, i9, 0, this.f829z);
            i12 = this.f822l.getMeasuredWidth() + s(this.f822l);
            i11 = Math.max(i11, this.f822l.getMeasuredHeight() + t(this.f822l));
            i10 = View.combineMeasuredStates(i10, this.f822l.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i12);
        iArr[b8 ? 1 : 0] = Math.max(0, currentContentInsetStart - i12);
        if (P(this.f805a)) {
            F(this.f805a, i8, max, i9, 0, this.f829z);
            i13 = this.f805a.getMeasuredWidth() + s(this.f805a);
            i11 = Math.max(i11, this.f805a.getMeasuredHeight() + t(this.f805a));
            i10 = View.combineMeasuredStates(i10, this.f805a.getMeasuredState());
        } else {
            i13 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i13);
        iArr[i18] = Math.max(0, currentContentInsetEnd - i13);
        if (P(this.f823m)) {
            max2 += E(this.f823m, i8, max2, i9, 0, iArr);
            i11 = Math.max(i11, this.f823m.getMeasuredHeight() + t(this.f823m));
            i10 = View.combineMeasuredStates(i10, this.f823m.getMeasuredState());
        }
        if (P(this.f815g)) {
            max2 += E(this.f815g, i8, max2, i9, 0, iArr);
            i11 = Math.max(i11, this.f815g.getMeasuredHeight() + t(this.f815g));
            i10 = View.combineMeasuredStates(i10, this.f815g.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (((e) childAt.getLayoutParams()).f836b == 0 && P(childAt)) {
                max2 += E(childAt, i8, max2, i9, 0, iArr);
                i11 = Math.max(i11, childAt.getMeasuredHeight() + t(childAt));
                i10 = View.combineMeasuredStates(i10, childAt.getMeasuredState());
            }
        }
        int i20 = this.K0 + this.L0;
        int i21 = this.H + this.Q;
        if (P(this.f808c)) {
            E(this.f808c, i8, max2 + i21, i9, i20, iArr);
            i15 = this.f808c.getMeasuredWidth() + s(this.f808c);
            i14 = this.f808c.getMeasuredHeight() + t(this.f808c);
            i16 = View.combineMeasuredStates(i10, this.f808c.getMeasuredState());
        } else {
            i16 = i10;
            i15 = 0;
            i14 = 0;
        }
        if (P(this.f810d)) {
            i15 = Math.max(i15, E(this.f810d, i8, max2 + i21, i9, i14 + i20, iArr));
            i14 += this.f810d.getMeasuredHeight() + t(this.f810d);
            i16 = View.combineMeasuredStates(i16, this.f810d.getMeasuredState());
        }
        int max3 = Math.max(i11, i14);
        int paddingLeft = max2 + i15 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i8, (-16777216) & i16);
        i17 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i9, i16 << 16);
        if (!O()) {
        }
        setMeasuredDimension(resolveSizeAndState, i17);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.r());
        ActionMenuView actionMenuView = this.f805a;
        androidx.appcompat.view.menu.e N = actionMenuView != null ? actionMenuView.N() : null;
        int i8 = gVar.f837d;
        if (!(i8 == 0 || this.f814f1 == null || N == null || (findItem = N.findItem(i8)) == null)) {
            findItem.expandActionView();
        }
        if (gVar.f838e) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
        if (Build.VERSION.SDK_INT >= 17) {
            super.onRtlPropertiesChanged(i8);
        }
        h();
        q0 q0Var = this.M0;
        boolean z7 = true;
        if (i8 != 1) {
            z7 = false;
        }
        q0Var.f(z7);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        g gVar2 = new g(super.onSaveInstanceState());
        d dVar = this.f814f1;
        if (!(dVar == null || (gVar = dVar.f834c) == null)) {
            gVar2.f837d = gVar.getItemId();
        }
        gVar2.f838e = B();
        return gVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.U0 = false;
        }
        if (!this.U0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.U0 = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.U0 = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i8) {
        setCollapseContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f822l;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i8) {
        setCollapseIcon(f.a.b(getContext(), i8));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f822l.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f822l;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f817h);
        }
    }

    public void setCollapsible(boolean z7) {
        this.f819i1 = z7;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.O0) {
            this.O0 = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.N0) {
            this.N0 = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i8) {
        setLogo(f.a.b(getContext(), i8));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f815g)) {
                c(this.f815g, true);
            }
        } else {
            ImageView imageView = this.f815g;
            if (imageView != null && z(imageView)) {
                removeView(this.f815g);
                this.X0.remove(this.f815g);
            }
        }
        ImageView imageView2 = this.f815g;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i8) {
        setLogoDescription(getContext().getText(i8));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f815g;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i8) {
        setNavigationContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f812e;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            b1.a(this.f812e, charSequence);
        }
    }

    public void setNavigationIcon(int i8) {
        setNavigationIcon(f.a.b(getContext(), i8));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f812e)) {
                c(this.f812e, true);
            }
        } else {
            ImageButton imageButton = this.f812e;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f812e);
                this.X0.remove(this.f812e);
            }
        }
        ImageButton imageButton2 = this.f812e;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f812e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
        this.f807b1 = fVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f805a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i8) {
        if (this.f825p != i8) {
            this.f825p = i8;
            if (i8 == 0) {
                this.f824n = getContext();
            } else {
                this.f824n = new ContextThemeWrapper(getContext(), i8);
            }
        }
    }

    public void setSubtitle(int i8) {
        setSubtitle(getContext().getText(i8));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f810d == null) {
                Context context = getContext();
                b0 b0Var = new b0(context);
                this.f810d = b0Var;
                b0Var.setSingleLine();
                this.f810d.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f827x;
                if (i8 != 0) {
                    this.f810d.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.T0;
                if (colorStateList != null) {
                    this.f810d.setTextColor(colorStateList);
                }
            }
            if (!z(this.f810d)) {
                c(this.f810d, true);
            }
        } else {
            TextView textView = this.f810d;
            if (textView != null && z(textView)) {
                removeView(this.f810d);
                this.X0.remove(this.f810d);
            }
        }
        TextView textView2 = this.f810d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.R0 = charSequence;
    }

    public void setSubtitleTextColor(int i8) {
        setSubtitleTextColor(ColorStateList.valueOf(i8));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.T0 = colorStateList;
        TextView textView = this.f810d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i8) {
        setTitle(getContext().getText(i8));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f808c == null) {
                Context context = getContext();
                b0 b0Var = new b0(context);
                this.f808c = b0Var;
                b0Var.setSingleLine();
                this.f808c.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f826q;
                if (i8 != 0) {
                    this.f808c.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.S0;
                if (colorStateList != null) {
                    this.f808c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f808c)) {
                c(this.f808c, true);
            }
        } else {
            TextView textView = this.f808c;
            if (textView != null && z(textView)) {
                removeView(this.f808c);
                this.X0.remove(this.f808c);
            }
        }
        TextView textView2 = this.f808c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.Q0 = charSequence;
    }

    public void setTitleMarginBottom(int i8) {
        this.L0 = i8;
        requestLayout();
    }

    public void setTitleMarginEnd(int i8) {
        this.Q = i8;
        requestLayout();
    }

    public void setTitleMarginStart(int i8) {
        this.H = i8;
        requestLayout();
    }

    public void setTitleMarginTop(int i8) {
        this.K0 = i8;
        requestLayout();
    }

    public void setTitleTextColor(int i8) {
        setTitleTextColor(ColorStateList.valueOf(i8));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.S0 = colorStateList;
        TextView textView = this.f808c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        d dVar = this.f814f1;
        return (dVar == null || dVar.f834c == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f805a;
        return actionMenuView != null && actionMenuView.H();
    }

    public void x(int i8) {
        getMenuInflater().inflate(i8, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it = this.f806a1.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        G();
    }
}
