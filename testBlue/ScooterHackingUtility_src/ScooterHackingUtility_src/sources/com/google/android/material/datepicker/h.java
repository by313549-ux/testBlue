package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.a0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class h<S> extends p<S> {
    static final Object F1 = "MONTHS_VIEW_GROUP_TAG";
    static final Object G1 = "NAVIGATION_PREV_TAG";
    static final Object H1 = "NAVIGATION_NEXT_TAG";
    static final Object I1 = "SELECTOR_TOGGLE_TAG";
    private c A1;
    private RecyclerView B1;
    private RecyclerView C1;
    private View D1;
    private View E1;

    /* renamed from: v1  reason: collision with root package name */
    private int f4621v1;

    /* renamed from: w1  reason: collision with root package name */
    private d<S> f4622w1;

    /* renamed from: x1  reason: collision with root package name */
    private a f4623x1;

    /* renamed from: y1  reason: collision with root package name */
    private l f4624y1;

    /* renamed from: z1  reason: collision with root package name */
    private k f4625z1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4626a;

        a(int i8) {
            this.f4626a = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.C1.q1(this.f4626a);
        }
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void g(View view, f0.c cVar) {
            super.g(view, cVar);
            cVar.Z(null);
        }
    }

    /* loaded from: classes.dex */
    class c extends q {
        final /* synthetic */ int I;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i8, boolean z7, int i9) {
            super(context, i8, z7);
            this.I = i9;
        }

        /* INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void M1(RecyclerView.b0 b0Var, int[] iArr) {
            if (this.I == 0) {
                iArr[0] = h.this.C1.getWidth();
                iArr[1] = h.this.C1.getWidth();
                return;
            }
            iArr[0] = h.this.C1.getHeight();
            iArr[1] = h.this.C1.getHeight();
        }
    }

    /* loaded from: classes.dex */
    class d implements l {
        d() {
        }

        @Override // com.google.android.material.datepicker.h.l
        public void a(long j8) {
            if (h.this.f4623x1.w().h(j8)) {
                h.this.f4622w1.l(j8);
                Iterator<o<S>> it = h.this.f4679u1.iterator();
                while (it.hasNext()) {
                    it.next().a((S) h.this.f4622w1.a());
                }
                h.this.C1.getAdapter().l();
                if (h.this.B1 != null) {
                    h.this.B1.getAdapter().l();
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends RecyclerView.o {

        /* renamed from: a  reason: collision with root package name */
        private final Calendar f4630a = s.k();

        /* renamed from: b  reason: collision with root package name */
        private final Calendar f4631b = s.k();

        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.b0 b0Var) {
            if ((recyclerView.getAdapter() instanceof t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                t tVar = (t) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (e0.d<Long, Long> dVar : h.this.f4622w1.g()) {
                    Long l8 = dVar.f5990a;
                    if (!(l8 == null || dVar.f5991b == null)) {
                        this.f4630a.setTimeInMillis(l8.longValue());
                        this.f4631b.setTimeInMillis(dVar.f5991b.longValue());
                        int G = tVar.G(this.f4630a.get(1));
                        int G2 = tVar.G(this.f4631b.get(1));
                        View C = gridLayoutManager.C(G);
                        View C2 = gridLayoutManager.C(G2);
                        int T2 = G / gridLayoutManager.T2();
                        int T22 = G2 / gridLayoutManager.T2();
                        int i8 = T2;
                        while (i8 <= T22) {
                            View C3 = gridLayoutManager.C(gridLayoutManager.T2() * i8);
                            if (C3 != null) {
                                canvas.drawRect(i8 == T2 ? C.getLeft() + (C.getWidth() / 2) : 0, C3.getTop() + h.this.A1.f4611d.c(), i8 == T22 ? C2.getLeft() + (C2.getWidth() / 2) : recyclerView.getWidth(), C3.getBottom() - h.this.A1.f4611d.b(), h.this.A1.f4615h);
                            }
                            i8++;
                        }
                    }
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends androidx.core.view.a {
        f() {
        }

        @Override // androidx.core.view.a
        public void g(View view, f0.c cVar) {
            h hVar;
            int i8;
            super.g(view, cVar);
            if (h.this.E1.getVisibility() == 0) {
                hVar = h.this;
                i8 = e1.j.f6040u;
            } else {
                hVar = h.this;
                i8 = e1.j.f6038s;
            }
            cVar.h0(hVar.R(i8));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g extends RecyclerView.u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f4634a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MaterialButton f4635b;

        g(n nVar, MaterialButton materialButton) {
            this.f4634a = nVar;
            this.f4635b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i8) {
            if (i8 == 0) {
                CharSequence text = this.f4635b.getText();
                if (Build.VERSION.SDK_INT >= 16) {
                    recyclerView.announceForAccessibility(text);
                } else {
                    recyclerView.sendAccessibilityEvent(2048);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i8, int i9) {
            LinearLayoutManager e22 = h.this.e2();
            int Y1 = i8 < 0 ? e22.Y1() : e22.a2();
            h.this.f4624y1 = this.f4634a.F(Y1);
            this.f4635b.setText(this.f4634a.G(Y1));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0068h implements View.OnClickListener {
        View$OnClickListenerC0068h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h.this.j2();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class i implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f4638a;

        i(n nVar) {
            this.f4638a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int Y1 = h.this.e2().Y1() + 1;
            if (Y1 < h.this.C1.getAdapter().g()) {
                h.this.h2(this.f4638a.F(Y1));
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class j implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f4640a;

        j(n nVar) {
            this.f4640a = nVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int a22 = h.this.e2().a2() - 1;
            if (a22 >= 0) {
                h.this.h2(this.f4640a.F(a22));
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum k {
        DAY,
        YEAR
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface l {
        void a(long j8);
    }

    private void W1(View view, n nVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(e1.f.p_res_0x7f0a01cd);
        materialButton.setTag(I1);
        a0.t0(materialButton, new f());
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(e1.f.r_res_0x7f0a01cf);
        materialButton2.setTag(G1);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(e1.f.q_res_0x7f0a01ce);
        materialButton3.setTag(H1);
        this.D1 = view.findViewById(e1.f.z_res_0x7f0a01da);
        this.E1 = view.findViewById(e1.f.u_res_0x7f0a01d3);
        i2(k.DAY);
        materialButton.setText(this.f4624y1.y(view.getContext()));
        this.C1.l(new g(nVar, materialButton));
        materialButton.setOnClickListener(new View$OnClickListenerC0068h());
        materialButton3.setOnClickListener(new i(nVar));
        materialButton2.setOnClickListener(new j(nVar));
    }

    private RecyclerView.o X1() {
        return new e();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int c2(Context context) {
        return context.getResources().getDimensionPixelSize(e1.d.M);
    }

    private static int d2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(e1.d.T) + resources.getDimensionPixelOffset(e1.d.U) + resources.getDimensionPixelOffset(e1.d.S);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(e1.d.O);
        int i8 = m.f4664h;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(e1.d.M) * i8) + ((i8 - 1) * resources.getDimensionPixelOffset(e1.d.R)) + resources.getDimensionPixelOffset(e1.d.K);
    }

    public static <T> h<T> f2(d<T> dVar, int i8, a aVar) {
        h<T> hVar = new h<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i8);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.z());
        hVar.y1(bundle);
        return hVar;
    }

    private void g2(int i8) {
        this.C1.post(new a(i8));
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f4621v1);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f4622w1);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4623x1);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f4624y1);
    }

    @Override // com.google.android.material.datepicker.p
    public boolean N1(o<S> oVar) {
        return super.N1(oVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public a Y1() {
        return this.f4623x1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public c Z1() {
        return this.A1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public l a2() {
        return this.f4624y1;
    }

    public d<S> b2() {
        return this.f4622w1;
    }

    LinearLayoutManager e2() {
        return (LinearLayoutManager) this.C1.getLayoutManager();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h2(l lVar) {
        RecyclerView recyclerView;
        int i8;
        n nVar = (n) this.C1.getAdapter();
        int H = nVar.H(lVar);
        int H2 = H - nVar.H(this.f4624y1);
        boolean z7 = true;
        boolean z8 = Math.abs(H2) > 3;
        if (H2 <= 0) {
            z7 = false;
        }
        this.f4624y1 = lVar;
        if (!z8 || !z7) {
            if (z8) {
                recyclerView = this.C1;
                i8 = H + 3;
            }
            g2(H);
        }
        recyclerView = this.C1;
        i8 = H - 3;
        recyclerView.i1(i8);
        g2(H);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i2(k kVar) {
        this.f4625z1 = kVar;
        if (kVar == k.YEAR) {
            this.B1.getLayoutManager().x1(((t) this.B1.getAdapter()).G(this.f4624y1.f4659d));
            this.D1.setVisibility(0);
            this.E1.setVisibility(8);
        } else if (kVar == k.DAY) {
            this.D1.setVisibility(8);
            this.E1.setVisibility(0);
            h2(this.f4624y1);
        }
    }

    void j2() {
        k kVar = this.f4625z1;
        k kVar2 = k.YEAR;
        if (kVar == kVar2) {
            i2(k.DAY);
        } else if (kVar == k.DAY) {
            i2(kVar2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        if (bundle == null) {
            bundle = n();
        }
        this.f4621v1 = bundle.getInt("THEME_RES_ID_KEY");
        this.f4622w1 = (d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f4623x1 = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f4624y1 = (l) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i8;
        int i9;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(p(), this.f4621v1);
        this.A1 = new c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        l A = this.f4623x1.A();
        if (i.r2(contextThemeWrapper)) {
            i9 = e1.h.p_res_0x7f0d007f;
            i8 = 1;
        } else {
            i9 = e1.h.n_res_0x7f0d007a;
            i8 = 0;
        }
        View inflate = cloneInContext.inflate(i9, viewGroup, false);
        inflate.setMinimumHeight(d2(q1()));
        GridView gridView = (GridView) inflate.findViewById(e1.f.v_res_0x7f0a01d4);
        a0.t0(gridView, new b());
        gridView.setAdapter((ListAdapter) new g());
        gridView.setNumColumns(A.f4660e);
        gridView.setEnabled(false);
        this.C1 = (RecyclerView) inflate.findViewById(e1.f.y_res_0x7f0a01d7);
        this.C1.setLayoutManager(new c(p(), i8, false, i8));
        this.C1.setTag(F1);
        n nVar = new n(contextThemeWrapper, this.f4622w1, this.f4623x1, new d());
        this.C1.setAdapter(nVar);
        int integer = contextThemeWrapper.getResources().getInteger(e1.g.f6030c);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(e1.f.z_res_0x7f0a01da);
        this.B1 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.B1.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.B1.setAdapter(new t(this));
            this.B1.h(X1());
        }
        if (inflate.findViewById(e1.f.p_res_0x7f0a01cd) != null) {
            W1(inflate, nVar);
        }
        if (!i.r2(contextThemeWrapper)) {
            new q().b(this.C1);
        }
        this.C1.i1(nVar.H(this.f4624y1));
        return inflate;
    }
}
