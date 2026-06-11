package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.a0;
import androidx.core.view.f0;
import androidx.core.view.h0;
import d.e;
import d.f;
import d.h;
import d.j;

/* loaded from: classes.dex */
public class a1 implements f0 {

    /* renamed from: a  reason: collision with root package name */
    Toolbar f876a;

    /* renamed from: b  reason: collision with root package name */
    private int f877b;

    /* renamed from: c  reason: collision with root package name */
    private View f878c;

    /* renamed from: d  reason: collision with root package name */
    private View f879d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f880e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f881f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f882g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f883h;

    /* renamed from: i  reason: collision with root package name */
    CharSequence f884i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f885j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f886k;

    /* renamed from: l  reason: collision with root package name */
    Window.Callback f887l;

    /* renamed from: m  reason: collision with root package name */
    boolean f888m;

    /* renamed from: n  reason: collision with root package name */
    private c f889n;

    /* renamed from: o  reason: collision with root package name */
    private int f890o;

    /* renamed from: p  reason: collision with root package name */
    private int f891p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f892q;

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final j.a f893a;

        a() {
            this.f893a = new j.a(a1.this.f876a.getContext(), 0, 16908332, 0, 0, a1.this.f884i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a1 a1Var = a1.this;
            Window.Callback callback = a1Var.f887l;
            if (callback != null && a1Var.f888m) {
                callback.onMenuItemSelected(0, this.f893a);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends h0 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f895a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f896b;

        b(int i8) {
            this.f896b = i8;
        }

        @Override // androidx.core.view.g0
        public void a(View view) {
            if (!this.f895a) {
                a1.this.f876a.setVisibility(this.f896b);
            }
        }

        @Override // androidx.core.view.h0, androidx.core.view.g0
        public void b(View view) {
            a1.this.f876a.setVisibility(0);
        }

        @Override // androidx.core.view.h0, androidx.core.view.g0
        public void c(View view) {
            this.f895a = true;
        }
    }

    public a1(Toolbar toolbar, boolean z7) {
        this(toolbar, z7, h.a_res_0x7f120001, e.f5449n);
    }

    public a1(Toolbar toolbar, boolean z7, int i8, int i9) {
        Drawable drawable;
        this.f890o = 0;
        this.f891p = 0;
        this.f876a = toolbar;
        this.f884i = toolbar.getTitle();
        this.f885j = toolbar.getSubtitle();
        this.f883h = this.f884i != null;
        this.f882g = toolbar.getNavigationIcon();
        y0 v7 = y0.v(toolbar.getContext(), null, j.f5463a, d.a.c_res_0x7f040007, 0);
        this.f892q = v7.g(j.f5518l);
        if (z7) {
            CharSequence p8 = v7.p(j.f5548r);
            if (!TextUtils.isEmpty(p8)) {
                setTitle(p8);
            }
            CharSequence p9 = v7.p(j.f5538p);
            if (!TextUtils.isEmpty(p9)) {
                F(p9);
            }
            Drawable g8 = v7.g(j.f5528n);
            if (g8 != null) {
                B(g8);
            }
            Drawable g9 = v7.g(j.f5523m);
            if (g9 != null) {
                setIcon(g9);
            }
            if (this.f882g == null && (drawable = this.f892q) != null) {
                E(drawable);
            }
            x(v7.k(j.f5498h, 0));
            int n8 = v7.n(j.f5493g, 0);
            if (n8 != 0) {
                z(LayoutInflater.from(this.f876a.getContext()).inflate(n8, (ViewGroup) this.f876a, false));
                x(this.f877b | 16);
            }
            int m8 = v7.m(j.f5508j, 0);
            if (m8 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f876a.getLayoutParams();
                layoutParams.height = m8;
                this.f876a.setLayoutParams(layoutParams);
            }
            int e8 = v7.e(j.f5488f, -1);
            int e9 = v7.e(j.f5483e, -1);
            if (e8 >= 0 || e9 >= 0) {
                this.f876a.J(Math.max(e8, 0), Math.max(e9, 0));
            }
            int n9 = v7.n(j.f5553s, 0);
            if (n9 != 0) {
                Toolbar toolbar2 = this.f876a;
                toolbar2.N(toolbar2.getContext(), n9);
            }
            int n10 = v7.n(j.f5543q, 0);
            if (n10 != 0) {
                Toolbar toolbar3 = this.f876a;
                toolbar3.M(toolbar3.getContext(), n10);
            }
            int n11 = v7.n(j.f5533o, 0);
            if (n11 != 0) {
                this.f876a.setPopupTheme(n11);
            }
        } else {
            this.f877b = y();
        }
        v7.w();
        A(i8);
        this.f886k = this.f876a.getNavigationContentDescription();
        this.f876a.setNavigationOnClickListener(new a());
    }

    private void G(CharSequence charSequence) {
        this.f884i = charSequence;
        if ((this.f877b & 8) != 0) {
            this.f876a.setTitle(charSequence);
            if (this.f883h) {
                a0.w0(this.f876a.getRootView(), charSequence);
            }
        }
    }

    private void H() {
        if ((this.f877b & 4) == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f886k)) {
            this.f876a.setNavigationContentDescription(this.f891p);
        } else {
            this.f876a.setNavigationContentDescription(this.f886k);
        }
    }

    private void I() {
        Drawable drawable;
        Toolbar toolbar;
        if ((this.f877b & 4) != 0) {
            toolbar = this.f876a;
            drawable = this.f882g;
            if (drawable == null) {
                drawable = this.f892q;
            }
        } else {
            toolbar = this.f876a;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void J() {
        Drawable drawable;
        int i8 = this.f877b;
        if ((i8 & 2) == 0) {
            drawable = null;
        } else if ((i8 & 1) == 0 || (drawable = this.f881f) == null) {
            drawable = this.f880e;
        }
        this.f876a.setLogo(drawable);
    }

    private int y() {
        if (this.f876a.getNavigationIcon() == null) {
            return 11;
        }
        this.f892q = this.f876a.getNavigationIcon();
        return 15;
    }

    public void A(int i8) {
        if (i8 != this.f891p) {
            this.f891p = i8;
            if (TextUtils.isEmpty(this.f876a.getNavigationContentDescription())) {
                C(this.f891p);
            }
        }
    }

    public void B(Drawable drawable) {
        this.f881f = drawable;
        J();
    }

    public void C(int i8) {
        D(i8 == 0 ? null : d().getString(i8));
    }

    public void D(CharSequence charSequence) {
        this.f886k = charSequence;
        H();
    }

    public void E(Drawable drawable) {
        this.f882g = drawable;
        I();
    }

    public void F(CharSequence charSequence) {
        this.f885j = charSequence;
        if ((this.f877b & 8) != 0) {
            this.f876a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.f0
    public void a(Menu menu, j.a aVar) {
        if (this.f889n == null) {
            c cVar = new c(this.f876a.getContext());
            this.f889n = cVar;
            cVar.p(f.g_res_0x7f0a004c);
        }
        this.f889n.h(aVar);
        this.f876a.K((androidx.appcompat.view.menu.e) menu, this.f889n);
    }

    @Override // androidx.appcompat.widget.f0
    public boolean b() {
        return this.f876a.A();
    }

    @Override // androidx.appcompat.widget.f0
    public boolean c() {
        return this.f876a.B();
    }

    @Override // androidx.appcompat.widget.f0
    public void collapseActionView() {
        this.f876a.e();
    }

    @Override // androidx.appcompat.widget.f0
    public Context d() {
        return this.f876a.getContext();
    }

    @Override // androidx.appcompat.widget.f0
    public boolean e() {
        return this.f876a.w();
    }

    @Override // androidx.appcompat.widget.f0
    public boolean f() {
        return this.f876a.Q();
    }

    @Override // androidx.appcompat.widget.f0
    public void g() {
        this.f888m = true;
    }

    @Override // androidx.appcompat.widget.f0
    public CharSequence getTitle() {
        return this.f876a.getTitle();
    }

    @Override // androidx.appcompat.widget.f0
    public boolean h() {
        return this.f876a.d();
    }

    @Override // androidx.appcompat.widget.f0
    public void i() {
        this.f876a.f();
    }

    @Override // androidx.appcompat.widget.f0
    public void j(j.a aVar, e.a aVar2) {
        this.f876a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.f0
    public int k() {
        return this.f877b;
    }

    @Override // androidx.appcompat.widget.f0
    public void l(int i8) {
        this.f876a.setVisibility(i8);
    }

    @Override // androidx.appcompat.widget.f0
    public Menu m() {
        return this.f876a.getMenu();
    }

    @Override // androidx.appcompat.widget.f0
    public void n(int i8) {
        B(i8 != 0 ? f.a.b(d(), i8) : null);
    }

    @Override // androidx.appcompat.widget.f0
    public void o(r0 r0Var) {
        View view = this.f878c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f876a;
            if (parent == toolbar) {
                toolbar.removeView(this.f878c);
            }
        }
        this.f878c = r0Var;
        if (r0Var != null && this.f890o == 2) {
            this.f876a.addView(r0Var, 0);
            Toolbar.e eVar = (Toolbar.e) this.f878c.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) eVar).width = -2;
            ((ViewGroup.MarginLayoutParams) eVar).height = -2;
            eVar.f351a = 8388691;
            r0Var.setAllowCollapse(true);
        }
    }

    @Override // androidx.appcompat.widget.f0
    public ViewGroup p() {
        return this.f876a;
    }

    @Override // androidx.appcompat.widget.f0
    public void q(boolean z7) {
    }

    @Override // androidx.appcompat.widget.f0
    public int r() {
        return this.f890o;
    }

    @Override // androidx.appcompat.widget.f0
    public f0 s(int i8, long j8) {
        return a0.e(this.f876a).a(i8 == 0 ? 1.0f : 0.0f).d(j8).f(new b(i8));
    }

    @Override // androidx.appcompat.widget.f0
    public void setIcon(int i8) {
        setIcon(i8 != 0 ? f.a.b(d(), i8) : null);
    }

    @Override // androidx.appcompat.widget.f0
    public void setIcon(Drawable drawable) {
        this.f880e = drawable;
        J();
    }

    @Override // androidx.appcompat.widget.f0
    public void setTitle(CharSequence charSequence) {
        this.f883h = true;
        G(charSequence);
    }

    @Override // androidx.appcompat.widget.f0
    public void setWindowCallback(Window.Callback callback) {
        this.f887l = callback;
    }

    @Override // androidx.appcompat.widget.f0
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f883h) {
            G(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.f0
    public void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.f0
    public boolean u() {
        return this.f876a.v();
    }

    @Override // androidx.appcompat.widget.f0
    public void v() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.f0
    public void w(boolean z7) {
        this.f876a.setCollapsible(z7);
    }

    @Override // androidx.appcompat.widget.f0
    public void x(int i8) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i9 = this.f877b ^ i8;
        this.f877b = i8;
        if (i9 != 0) {
            if ((i9 & 4) != 0) {
                if ((i8 & 4) != 0) {
                    H();
                }
                I();
            }
            if ((i9 & 3) != 0) {
                J();
            }
            if ((i9 & 8) != 0) {
                if ((i8 & 8) != 0) {
                    this.f876a.setTitle(this.f884i);
                    toolbar = this.f876a;
                    charSequence = this.f885j;
                } else {
                    charSequence = null;
                    this.f876a.setTitle((CharSequence) null);
                    toolbar = this.f876a;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i9 & 16) != 0 && (view = this.f879d) != null) {
                if ((i8 & 16) != 0) {
                    this.f876a.addView(view);
                } else {
                    this.f876a.removeView(view);
                }
            }
        }
    }

    public void z(View view) {
        View view2 = this.f879d;
        if (!(view2 == null || (this.f877b & 16) == 0)) {
            this.f876a.removeView(view2);
        }
        this.f879d = view;
        if (view != null && (this.f877b & 16) != 0) {
            this.f876a.addView(view);
        }
    }
}
