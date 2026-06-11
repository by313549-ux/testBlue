package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.m0;
import androidx.appcompat.widget.n0;
import androidx.core.view.a0;
import androidx.core.view.e;
import d.g;
import java.util.ArrayList;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b extends h implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int U0 = g.e_res_0x7f0d000b;
    View H;
    private boolean K0;
    private boolean L0;
    private int M0;
    private int N0;
    private boolean P0;
    private j.a Q0;
    ViewTreeObserver R0;
    private PopupWindow.OnDismissListener S0;
    boolean T0;

    /* renamed from: c  reason: collision with root package name */
    private final Context f562c;

    /* renamed from: d  reason: collision with root package name */
    private final int f563d;

    /* renamed from: e  reason: collision with root package name */
    private final int f564e;

    /* renamed from: g  reason: collision with root package name */
    private final int f565g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f566h;

    /* renamed from: z  reason: collision with root package name */
    private View f575z;

    /* renamed from: l  reason: collision with root package name */
    private final List<e> f568l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    final List<d> f569m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f570n = new a();

    /* renamed from: p  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f571p = new View$OnAttachStateChangeListenerC0016b();

    /* renamed from: q  reason: collision with root package name */
    private final m0 f572q = new c();

    /* renamed from: x  reason: collision with root package name */
    private int f573x = 0;

    /* renamed from: y  reason: collision with root package name */
    private int f574y = 0;
    private boolean O0 = false;
    private int Q = D();

    /* renamed from: j  reason: collision with root package name */
    final Handler f567j = new Handler();

    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (b.this.b() && b.this.f569m.size() > 0 && !b.this.f569m.get(0).f583a.B()) {
                View view = b.this.H;
                if (view == null || !view.isShown()) {
                    b.this.dismiss();
                    return;
                }
                for (d dVar : b.this.f569m) {
                    dVar.f583a.g();
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnAttachStateChangeListenerC0016b implements View.OnAttachStateChangeListener {
        View$OnAttachStateChangeListenerC0016b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.R0;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.R0 = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.R0.removeGlobalOnLayoutListener(bVar.f570n);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* loaded from: classes.dex */
    class c implements m0 {

        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f579a;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ MenuItem f580c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ e f581d;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f579a = dVar;
                this.f580c = menuItem;
                this.f581d = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f579a;
                if (dVar != null) {
                    b.this.T0 = true;
                    dVar.f584b.e(false);
                    b.this.T0 = false;
                }
                if (this.f580c.isEnabled() && this.f580c.hasSubMenu()) {
                    this.f581d.L(this.f580c, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.m0
        public void a(e eVar, MenuItem menuItem) {
            d dVar = null;
            b.this.f567j.removeCallbacksAndMessages(null);
            int size = b.this.f569m.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    i8 = -1;
                    break;
                } else if (eVar == b.this.f569m.get(i8).f584b) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 != -1) {
                int i9 = i8 + 1;
                if (i9 < b.this.f569m.size()) {
                    dVar = b.this.f569m.get(i9);
                }
                b.this.f567j.postAtTime(new a(dVar, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
            }
        }

        @Override // androidx.appcompat.widget.m0
        public void i(e eVar, MenuItem menuItem) {
            b.this.f567j.removeCallbacksAndMessages(eVar);
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final n0 f583a;

        /* renamed from: b  reason: collision with root package name */
        public final e f584b;

        /* renamed from: c  reason: collision with root package name */
        public final int f585c;

        public d(n0 n0Var, e eVar, int i8) {
            this.f583a = n0Var;
            this.f584b = eVar;
            this.f585c = i8;
        }

        public ListView a() {
            return this.f583a.l();
        }
    }

    public b(Context context, View view, int i8, int i9, boolean z7) {
        this.f562c = context;
        this.f575z = view;
        this.f564e = i8;
        this.f565g = i9;
        this.f566h = z7;
        Resources resources = context.getResources();
        this.f563d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(d.d.d_res_0x7f070017));
    }

    private int A(e eVar) {
        int size = this.f569m.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (eVar == this.f569m.get(i8).f584b) {
                return i8;
            }
        }
        return -1;
    }

    private MenuItem B(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = eVar.getItem(i8);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(d dVar, e eVar) {
        int i8;
        d dVar2;
        int firstVisiblePosition;
        MenuItem B = B(dVar.f584b, eVar);
        if (B == null) {
            return null;
        }
        ListView a8 = dVar.a();
        ListAdapter adapter = a8.getAdapter();
        int i9 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i8 = headerViewListAdapter.getHeadersCount();
            dVar2 = (d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (d) adapter;
            i8 = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i9 >= count) {
                i9 = -1;
                break;
            } else if (B == dVar2.getItem(i9)) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 != -1 && (firstVisiblePosition = (i9 + i8) - a8.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a8.getChildCount()) {
            return a8.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return a0.F(this.f575z) == 1 ? 0 : 1;
    }

    private int E(int i8) {
        List<d> list = this.f569m;
        ListView a8 = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        a8.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.H.getWindowVisibleDisplayFrame(rect);
        return this.Q == 1 ? (iArr[0] + a8.getWidth()) + i8 > rect.right ? 0 : 1 : iArr[0] - i8 < 0 ? 1 : 0;
    }

    private void F(e eVar) {
        View view;
        d dVar;
        int i8;
        int i9;
        int i10;
        LayoutInflater from = LayoutInflater.from(this.f562c);
        d dVar2 = new d(eVar, from, this.f566h, U0);
        if (!b() && this.O0) {
            dVar2.d(true);
        } else if (b()) {
            dVar2.d(h.x(eVar));
        }
        int o8 = h.o(dVar2, null, this.f562c, this.f563d);
        n0 z7 = z();
        z7.o(dVar2);
        z7.F(o8);
        z7.G(this.f574y);
        if (this.f569m.size() > 0) {
            List<d> list = this.f569m;
            dVar = list.get(list.size() - 1);
            view = C(dVar, eVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            z7.U(false);
            z7.R(null);
            int E = E(o8);
            boolean z8 = E == 1;
            this.Q = E;
            if (Build.VERSION.SDK_INT >= 26) {
                z7.D(view);
                i9 = 0;
                i8 = 0;
            } else {
                int[] iArr = new int[2];
                this.f575z.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f574y & 7) == 5) {
                    iArr[0] = iArr[0] + this.f575z.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i8 = iArr2[0] - iArr[0];
                i9 = iArr2[1] - iArr[1];
            }
            if ((this.f574y & 5) == 5) {
                if (!z8) {
                    o8 = view.getWidth();
                    i10 = i8 - o8;
                }
                i10 = i8 + o8;
            } else {
                if (z8) {
                    o8 = view.getWidth();
                    i10 = i8 + o8;
                }
                i10 = i8 - o8;
            }
            z7.d(i10);
            z7.M(true);
            z7.n(i9);
        } else {
            if (this.K0) {
                z7.d(this.M0);
            }
            if (this.L0) {
                z7.n(this.N0);
            }
            z7.H(n());
        }
        this.f569m.add(new d(z7, eVar, this.Q));
        z7.g();
        ListView l8 = z7.l();
        l8.setOnKeyListener(this);
        if (dVar == null && this.P0 && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(g.l_res_0x7f0d0012, (ViewGroup) l8, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(eVar.x());
            l8.addHeaderView(frameLayout, null, false);
            z7.g();
        }
    }

    private n0 z() {
        n0 n0Var = new n0(this.f562c, null, this.f564e, this.f565g);
        n0Var.T(this.f572q);
        n0Var.L(this);
        n0Var.K(this);
        n0Var.D(this.f575z);
        n0Var.G(this.f574y);
        n0Var.J(true);
        n0Var.I(2);
        return n0Var;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z7) {
        int A = A(eVar);
        if (A >= 0) {
            int i8 = A + 1;
            if (i8 < this.f569m.size()) {
                this.f569m.get(i8).f584b.e(false);
            }
            d remove = this.f569m.remove(A);
            remove.f584b.O(this);
            if (this.T0) {
                remove.f583a.S(null);
                remove.f583a.E(0);
            }
            remove.f583a.dismiss();
            int size = this.f569m.size();
            this.Q = size > 0 ? this.f569m.get(size - 1).f585c : D();
            if (size == 0) {
                dismiss();
                j.a aVar = this.Q0;
                if (aVar != null) {
                    aVar.a(eVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.R0;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.R0.removeGlobalOnLayoutListener(this.f570n);
                    }
                    this.R0 = null;
                }
                this.H.removeOnAttachStateChangeListener(this.f571p);
                this.S0.onDismiss();
            } else if (z7) {
                this.f569m.get(0).f584b.e(false);
            }
        }
    }

    @Override // j.e
    public boolean b() {
        return this.f569m.size() > 0 && this.f569m.get(0).f583a.b();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // j.e
    public void dismiss() {
        int size = this.f569m.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f569m.toArray(new d[size]);
            for (int i8 = size - 1; i8 >= 0; i8--) {
                d dVar = dVarArr[i8];
                if (dVar.f583a.b()) {
                    dVar.f583a.dismiss();
                }
            }
        }
    }

    @Override // j.e
    public void g() {
        if (!b()) {
            for (e eVar : this.f568l) {
                F(eVar);
            }
            this.f568l.clear();
            View view = this.f575z;
            this.H = view;
            if (view != null) {
                boolean z7 = this.R0 == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.R0 = viewTreeObserver;
                if (z7) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f570n);
                }
                this.H.addOnAttachStateChangeListener(this.f571p);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.Q0 = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        for (d dVar : this.f569m) {
            if (mVar == dVar.f584b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        k(mVar);
        j.a aVar = this.Q0;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z7) {
        for (d dVar : this.f569m) {
            h.y(dVar.a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void k(e eVar) {
        eVar.c(this, this.f562c);
        if (b()) {
            F(eVar);
        } else {
            this.f568l.add(eVar);
        }
    }

    @Override // j.e
    public ListView l() {
        if (this.f569m.isEmpty()) {
            return null;
        }
        List<d> list = this.f569m;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f569m.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f569m.get(i8);
            if (!dVar.f583a.b()) {
                break;
            }
            i8++;
        }
        if (dVar != null) {
            dVar.f584b.e(false);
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
        if (this.f575z != view) {
            this.f575z = view;
            this.f574y = e.b(this.f573x, a0.F(view));
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(boolean z7) {
        this.O0 = z7;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(int i8) {
        if (this.f573x != i8) {
            this.f573x = i8;
            this.f574y = e.b(i8, a0.F(this.f575z));
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(int i8) {
        this.K0 = true;
        this.M0 = i8;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.S0 = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.h
    public void v(boolean z7) {
        this.P0 = z7;
    }

    @Override // androidx.appcompat.view.menu.h
    public void w(int i8) {
        this.L0 = true;
        this.N0 = i8;
    }
}
