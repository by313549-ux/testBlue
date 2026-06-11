package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.n0;
import androidx.core.view.a0;
import d.d;
import d.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l extends h implements PopupWindow.OnDismissListener, View.OnKeyListener {
    private static final int O0 = g.m_res_0x7f0d0013;
    ViewTreeObserver H;
    private boolean K0;
    private int L0;
    private boolean N0;
    private boolean Q;

    /* renamed from: c  reason: collision with root package name */
    private final Context f674c;

    /* renamed from: d  reason: collision with root package name */
    private final e f675d;

    /* renamed from: e  reason: collision with root package name */
    private final d f676e;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f677g;

    /* renamed from: h  reason: collision with root package name */
    private final int f678h;

    /* renamed from: j  reason: collision with root package name */
    private final int f679j;

    /* renamed from: l  reason: collision with root package name */
    private final int f680l;

    /* renamed from: m  reason: collision with root package name */
    final n0 f681m;

    /* renamed from: q  reason: collision with root package name */
    private PopupWindow.OnDismissListener f684q;

    /* renamed from: x  reason: collision with root package name */
    private View f685x;

    /* renamed from: y  reason: collision with root package name */
    View f686y;

    /* renamed from: z  reason: collision with root package name */
    private j.a f687z;

    /* renamed from: n  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f682n = new a();

    /* renamed from: p  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f683p = new b();
    private int M0 = 0;

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (l.this.b() && !l.this.f681m.B()) {
                View view = l.this.f686y;
                if (view == null || !view.isShown()) {
                    l.this.dismiss();
                } else {
                    l.this.f681m.g();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = l.this.H;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    l.this.H = view.getViewTreeObserver();
                }
                l lVar = l.this;
                lVar.H.removeGlobalOnLayoutListener(lVar.f682n);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, e eVar, View view, int i8, int i9, boolean z7) {
        this.f674c = context;
        this.f675d = eVar;
        this.f677g = z7;
        this.f676e = new d(eVar, LayoutInflater.from(context), z7, O0);
        this.f679j = i8;
        this.f680l = i9;
        Resources resources = context.getResources();
        this.f678h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(d.d_res_0x7f070017));
        this.f685x = view;
        this.f681m = new n0(context, null, i8, i9);
        eVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (b()) {
            return true;
        }
        if (this.Q || (view = this.f685x) == null) {
            return false;
        }
        this.f686y = view;
        this.f681m.K(this);
        this.f681m.L(this);
        this.f681m.J(true);
        View view2 = this.f686y;
        boolean z7 = this.H == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.H = viewTreeObserver;
        if (z7) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f682n);
        }
        view2.addOnAttachStateChangeListener(this.f683p);
        this.f681m.D(view2);
        this.f681m.G(this.M0);
        if (!this.K0) {
            this.L0 = h.o(this.f676e, null, this.f674c, this.f678h);
            this.K0 = true;
        }
        this.f681m.F(this.L0);
        this.f681m.I(2);
        this.f681m.H(n());
        this.f681m.g();
        ListView l8 = this.f681m.l();
        l8.setOnKeyListener(this);
        if (this.N0 && this.f675d.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f674c).inflate(g.l_res_0x7f0d0012, (ViewGroup) l8, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f675d.x());
            }
            frameLayout.setEnabled(false);
            l8.addHeaderView(frameLayout, null, false);
        }
        this.f681m.o(this.f676e);
        this.f681m.g();
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z7) {
        if (eVar == this.f675d) {
            dismiss();
            j.a aVar = this.f687z;
            if (aVar != null) {
                aVar.a(eVar, z7);
            }
        }
    }

    @Override // j.e
    public boolean b() {
        return !this.Q && this.f681m.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // j.e
    public void dismiss() {
        if (b()) {
            this.f681m.dismiss();
        }
    }

    @Override // j.e
    public void g() {
        if (!z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f687z = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f674c, mVar, this.f686y, this.f677g, this.f679j, this.f680l);
            iVar.j(this.f687z);
            iVar.g(h.x(mVar));
            iVar.i(this.f684q);
            this.f684q = null;
            this.f675d.e(false);
            int e8 = this.f681m.e();
            int h8 = this.f681m.h();
            if ((Gravity.getAbsoluteGravity(this.M0, a0.F(this.f685x)) & 7) == 5) {
                e8 += this.f685x.getWidth();
            }
            if (iVar.n(e8, h8)) {
                j.a aVar = this.f687z;
                if (aVar == null) {
                    return true;
                }
                aVar.b(mVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z7) {
        this.K0 = false;
        d dVar = this.f676e;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void k(e eVar) {
    }

    @Override // j.e
    public ListView l() {
        return this.f681m.l();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.Q = true;
        this.f675d.close();
        ViewTreeObserver viewTreeObserver = this.H;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.H = this.f686y.getViewTreeObserver();
            }
            this.H.removeGlobalOnLayoutListener(this.f682n);
            this.H = null;
        }
        this.f686y.removeOnAttachStateChangeListener(this.f683p);
        PopupWindow.OnDismissListener onDismissListener = this.f684q;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i8, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i8 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(View view) {
        this.f685x = view;
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(boolean z7) {
        this.f676e.d(z7);
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i8) {
        this.M0 = i8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i8) {
        this.f681m.d(i8);
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.f684q = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(boolean z7) {
        this.N0 = z7;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(int i8) {
        this.f681m.n(i8);
    }
}
