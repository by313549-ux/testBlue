package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.r0;
import androidx.core.view.a0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import androidx.core.view.i0;
import d.f;
import d.j;
import i.b;
import i.g;
import i.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class l extends a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* renamed from: a  reason: collision with root package name */
    Context f490a;

    /* renamed from: b  reason: collision with root package name */
    private Context f491b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f492c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarOverlayLayout f493d;

    /* renamed from: e  reason: collision with root package name */
    ActionBarContainer f494e;

    /* renamed from: f  reason: collision with root package name */
    f0 f495f;

    /* renamed from: g  reason: collision with root package name */
    ActionBarContextView f496g;

    /* renamed from: h  reason: collision with root package name */
    View f497h;

    /* renamed from: i  reason: collision with root package name */
    r0 f498i;

    /* renamed from: l  reason: collision with root package name */
    private boolean f501l;

    /* renamed from: m  reason: collision with root package name */
    d f502m;

    /* renamed from: n  reason: collision with root package name */
    i.b f503n;

    /* renamed from: o  reason: collision with root package name */
    b.a f504o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f505p;

    /* renamed from: r  reason: collision with root package name */
    private boolean f507r;

    /* renamed from: u  reason: collision with root package name */
    boolean f510u;

    /* renamed from: v  reason: collision with root package name */
    boolean f511v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f512w;

    /* renamed from: y  reason: collision with root package name */
    h f514y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f515z;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<Object> f499j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private int f500k = -1;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<a.b> f506q = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    private int f508s = 0;

    /* renamed from: t  reason: collision with root package name */
    boolean f509t = true;

    /* renamed from: x  reason: collision with root package name */
    private boolean f513x = true;
    final g0 B = new a();
    final g0 C = new b();
    final i0 D = new c();

    /* loaded from: classes.dex */
    class a extends h0 {
        a() {
        }

        @Override // androidx.core.view.g0
        public void a(View view) {
            View view2;
            l lVar = l.this;
            if (lVar.f509t && (view2 = lVar.f497h) != null) {
                view2.setTranslationY(0.0f);
                l.this.f494e.setTranslationY(0.0f);
            }
            l.this.f494e.setVisibility(8);
            l.this.f494e.setTransitioning(false);
            l lVar2 = l.this;
            lVar2.f514y = null;
            lVar2.A();
            ActionBarOverlayLayout actionBarOverlayLayout = l.this.f493d;
            if (actionBarOverlayLayout != null) {
                a0.p0(actionBarOverlayLayout);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends h0 {
        b() {
        }

        @Override // androidx.core.view.g0
        public void a(View view) {
            l lVar = l.this;
            lVar.f514y = null;
            lVar.f494e.requestLayout();
        }
    }

    /* loaded from: classes.dex */
    class c implements i0 {
        c() {
        }

        @Override // androidx.core.view.i0
        public void a(View view) {
            ((View) l.this.f494e.getParent()).invalidate();
        }
    }

    /* loaded from: classes.dex */
    public class d extends i.b implements e.a {

        /* renamed from: d  reason: collision with root package name */
        private final Context f519d;

        /* renamed from: e  reason: collision with root package name */
        private final e f520e;

        /* renamed from: g  reason: collision with root package name */
        private b.a f521g;

        /* renamed from: h  reason: collision with root package name */
        private WeakReference<View> f522h;

        public d(Context context, b.a aVar) {
            this.f519d = context;
            this.f521g = aVar;
            e S = new e(context).S(1);
            this.f520e = S;
            S.R(this);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(e eVar, MenuItem menuItem) {
            b.a aVar = this.f521g;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(e eVar) {
            if (this.f521g != null) {
                k();
                l.this.f496g.l();
            }
        }

        @Override // i.b
        public void c() {
            l lVar = l.this;
            if (lVar.f502m == this) {
                if (!l.z(lVar.f510u, lVar.f511v, false)) {
                    l lVar2 = l.this;
                    lVar2.f503n = this;
                    lVar2.f504o = this.f521g;
                } else {
                    this.f521g.c(this);
                }
                this.f521g = null;
                l.this.y(false);
                l.this.f496g.g();
                l lVar3 = l.this;
                lVar3.f493d.setHideOnContentScrollEnabled(lVar3.A);
                l.this.f502m = null;
            }
        }

        @Override // i.b
        public View d() {
            WeakReference<View> weakReference = this.f522h;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // i.b
        public Menu e() {
            return this.f520e;
        }

        @Override // i.b
        public MenuInflater f() {
            return new g(this.f519d);
        }

        @Override // i.b
        public CharSequence g() {
            return l.this.f496g.getSubtitle();
        }

        @Override // i.b
        public CharSequence i() {
            return l.this.f496g.getTitle();
        }

        @Override // i.b
        public void k() {
            if (l.this.f502m == this) {
                this.f520e.d0();
                try {
                    this.f521g.b(this, this.f520e);
                } finally {
                    this.f520e.c0();
                }
            }
        }

        @Override // i.b
        public boolean l() {
            return l.this.f496g.j();
        }

        @Override // i.b
        public void m(View view) {
            l.this.f496g.setCustomView(view);
            this.f522h = new WeakReference<>(view);
        }

        @Override // i.b
        public void n(int i8) {
            o(l.this.f490a.getResources().getString(i8));
        }

        @Override // i.b
        public void o(CharSequence charSequence) {
            l.this.f496g.setSubtitle(charSequence);
        }

        @Override // i.b
        public void q(int i8) {
            r(l.this.f490a.getResources().getString(i8));
        }

        @Override // i.b
        public void r(CharSequence charSequence) {
            l.this.f496g.setTitle(charSequence);
        }

        @Override // i.b
        public void s(boolean z7) {
            super.s(z7);
            l.this.f496g.setTitleOptional(z7);
        }

        public boolean t() {
            this.f520e.d0();
            try {
                return this.f521g.d(this, this.f520e);
            } finally {
                this.f520e.c0();
            }
        }
    }

    public l(Activity activity, boolean z7) {
        this.f492c = activity;
        View decorView = activity.getWindow().getDecorView();
        G(decorView);
        if (!z7) {
            this.f497h = decorView.findViewById(16908290);
        }
    }

    public l(Dialog dialog) {
        G(dialog.getWindow().getDecorView());
    }

    private f0 D(View view) {
        if (view instanceof f0) {
            return (f0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void F() {
        if (this.f512w) {
            this.f512w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f493d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            O(false);
        }
    }

    private void G(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(f.p_res_0x7f0a00e0);
        this.f493d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f495f = D(view.findViewById(f.a_res_0x7f0a0038));
        this.f496g = (ActionBarContextView) view.findViewById(f.f_res_0x7f0a0042);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(f.c_res_0x7f0a003a);
        this.f494e = actionBarContainer;
        f0 f0Var = this.f495f;
        if (f0Var == null || this.f496g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f490a = f0Var.d();
        boolean z7 = (this.f495f.k() & 4) != 0;
        if (z7) {
            this.f501l = true;
        }
        i.a b8 = i.a.b(this.f490a);
        L(b8.a() || z7);
        J(b8.g());
        TypedArray obtainStyledAttributes = this.f490a.obtainStyledAttributes(null, j.f5463a, d.a.c_res_0x7f040007, 0);
        if (obtainStyledAttributes.getBoolean(j.f5513k, false)) {
            K(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(j.f5503i, 0);
        if (dimensionPixelSize != 0) {
            I(dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    private void J(boolean z7) {
        this.f507r = z7;
        if (!z7) {
            this.f495f.o(null);
            this.f494e.setTabContainer(this.f498i);
        } else {
            this.f494e.setTabContainer(null);
            this.f495f.o(this.f498i);
        }
        boolean z8 = true;
        boolean z9 = E() == 2;
        r0 r0Var = this.f498i;
        if (r0Var != null) {
            if (z9) {
                r0Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f493d;
                if (actionBarOverlayLayout != null) {
                    a0.p0(actionBarOverlayLayout);
                }
            } else {
                r0Var.setVisibility(8);
            }
        }
        this.f495f.w(!this.f507r && z9);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f493d;
        if (this.f507r || !z9) {
            z8 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z8);
    }

    private boolean M() {
        return a0.W(this.f494e);
    }

    private void N() {
        if (!this.f512w) {
            this.f512w = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f493d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            O(false);
        }
    }

    private void O(boolean z7) {
        if (z(this.f510u, this.f511v, this.f512w)) {
            if (!this.f513x) {
                this.f513x = true;
                C(z7);
            }
        } else if (this.f513x) {
            this.f513x = false;
            B(z7);
        }
    }

    static boolean z(boolean z7, boolean z8, boolean z9) {
        if (z9) {
            return true;
        }
        return !z7 && !z8;
    }

    void A() {
        b.a aVar = this.f504o;
        if (aVar != null) {
            aVar.c(this.f503n);
            this.f503n = null;
            this.f504o = null;
        }
    }

    public void B(boolean z7) {
        View view;
        int[] iArr;
        h hVar = this.f514y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f508s != 0 || (!this.f515z && !z7)) {
            this.B.a(null);
            return;
        }
        this.f494e.setAlpha(1.0f);
        this.f494e.setTransitioning(true);
        h hVar2 = new h();
        float f8 = -this.f494e.getHeight();
        if (z7) {
            this.f494e.getLocationInWindow(new int[]{0, 0});
            f8 -= iArr[1];
        }
        androidx.core.view.f0 k8 = a0.e(this.f494e).k(f8);
        k8.i(this.D);
        hVar2.c(k8);
        if (this.f509t && (view = this.f497h) != null) {
            hVar2.c(a0.e(view).k(f8));
        }
        hVar2.f(E);
        hVar2.e(250L);
        hVar2.g(this.B);
        this.f514y = hVar2;
        hVar2.h();
    }

    public void C(boolean z7) {
        View view;
        View view2;
        int[] iArr;
        h hVar = this.f514y;
        if (hVar != null) {
            hVar.a();
        }
        this.f494e.setVisibility(0);
        if (this.f508s != 0 || (!this.f515z && !z7)) {
            this.f494e.setAlpha(1.0f);
            this.f494e.setTranslationY(0.0f);
            if (this.f509t && (view = this.f497h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.a(null);
        } else {
            this.f494e.setTranslationY(0.0f);
            float f8 = -this.f494e.getHeight();
            if (z7) {
                this.f494e.getLocationInWindow(new int[]{0, 0});
                f8 -= iArr[1];
            }
            this.f494e.setTranslationY(f8);
            h hVar2 = new h();
            androidx.core.view.f0 k8 = a0.e(this.f494e).k(0.0f);
            k8.i(this.D);
            hVar2.c(k8);
            if (this.f509t && (view2 = this.f497h) != null) {
                view2.setTranslationY(f8);
                hVar2.c(a0.e(this.f497h).k(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f514y = hVar2;
            hVar2.h();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f493d;
        if (actionBarOverlayLayout != null) {
            a0.p0(actionBarOverlayLayout);
        }
    }

    public int E() {
        return this.f495f.r();
    }

    public void H(int i8, int i9) {
        int k8 = this.f495f.k();
        if ((i9 & 4) != 0) {
            this.f501l = true;
        }
        this.f495f.x((i8 & i9) | ((~i9) & k8));
    }

    public void I(float f8) {
        a0.B0(this.f494e, f8);
    }

    public void K(boolean z7) {
        if (!z7 || this.f493d.w()) {
            this.A = z7;
            this.f493d.setHideOnContentScrollEnabled(z7);
            return;
        }
        throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
    }

    public void L(boolean z7) {
        this.f495f.q(z7);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a(boolean z7) {
        this.f509t = z7;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
        if (this.f511v) {
            this.f511v = false;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
        h hVar = this.f514y;
        if (hVar != null) {
            hVar.a();
            this.f514y = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d(int i8) {
        this.f508s = i8;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        if (!this.f511v) {
            this.f511v = true;
            O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f() {
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        f0 f0Var = this.f495f;
        if (f0Var == null || !f0Var.u()) {
            return false;
        }
        this.f495f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z7) {
        if (z7 != this.f505p) {
            this.f505p = z7;
            int size = this.f506q.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f506q.get(i8).a(z7);
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f495f.k();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f491b == null) {
            TypedValue typedValue = new TypedValue();
            this.f490a.getTheme().resolveAttribute(d.a.g_res_0x7f04000c, typedValue, true);
            int i8 = typedValue.resourceId;
            if (i8 != 0) {
                this.f491b = new ContextThemeWrapper(this.f490a, i8);
            } else {
                this.f491b = this.f490a;
            }
        }
        return this.f491b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        J(i.a.b(this.f490a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i8, KeyEvent keyEvent) {
        Menu e8;
        d dVar = this.f502m;
        if (dVar == null || (e8 = dVar.e()) == null) {
            return false;
        }
        boolean z7 = true;
        if (KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() == 1) {
            z7 = false;
        }
        e8.setQwertyMode(z7);
        return e8.performShortcut(i8, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z7) {
        if (!this.f501l) {
            s(z7);
        }
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z7) {
        H(z7 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z7) {
        H(z7 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.a
    public void u(boolean z7) {
        h hVar;
        this.f515z = z7;
        if (!z7 && (hVar = this.f514y) != null) {
            hVar.a();
        }
    }

    @Override // androidx.appcompat.app.a
    public void v(CharSequence charSequence) {
        this.f495f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f495f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public i.b x(b.a aVar) {
        d dVar = this.f502m;
        if (dVar != null) {
            dVar.c();
        }
        this.f493d.setHideOnContentScrollEnabled(false);
        this.f496g.k();
        d dVar2 = new d(this.f496g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f502m = dVar2;
        dVar2.k();
        this.f496g.h(dVar2);
        y(true);
        return dVar2;
    }

    public void y(boolean z7) {
        androidx.core.view.f0 f0Var;
        androidx.core.view.f0 f0Var2;
        if (z7) {
            N();
        } else {
            F();
        }
        if (M()) {
            if (z7) {
                f0Var = this.f495f.s(4, 100L);
                f0Var2 = this.f496g.f(0, 200L);
            } else {
                f0Var2 = this.f495f.s(0, 200L);
                f0Var = this.f496g.f(8, 100L);
            }
            h hVar = new h();
            hVar.d(f0Var, f0Var2);
            hVar.h();
        } else if (z7) {
            this.f495f.l(4);
            this.f496g.setVisibility(0);
        } else {
            this.f495f.l(0);
            this.f496g.setVisibility(8);
        }
    }
}
