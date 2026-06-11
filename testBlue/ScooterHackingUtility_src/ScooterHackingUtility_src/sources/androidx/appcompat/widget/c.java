package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c extends androidx.appcompat.view.menu.a implements b.a {
    private int H;
    private int K0;
    private boolean L0;
    private boolean M0;
    private boolean N0;
    private boolean O0;
    private int P0;
    private int Q;
    e R0;
    a S0;
    RunnableC0018c T0;
    private b U0;
    int W0;

    /* renamed from: p  reason: collision with root package name */
    d f905p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f906q;

    /* renamed from: x  reason: collision with root package name */
    private boolean f907x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f908y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f909z;
    private final SparseBooleanArray Q0 = new SparseBooleanArray();
    final f V0 = new f();

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends i {
        public a(Context context, m mVar, View view) {
            super(context, mVar, view, false, d.a.l_res_0x7f040022);
            if (!((g) mVar.getItem()).l()) {
                View view2 = c.this.f905p;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) c.this).f560m : view2);
            }
            j(c.this.V0);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            c cVar = c.this;
            cVar.S0 = null;
            cVar.W0 = 0;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public j.e a() {
            a aVar = c.this.S0;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0018c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private e f912a;

        public RunnableC0018c(e eVar) {
            this.f912a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) c.this).f554d != null) {
                ((androidx.appcompat.view.menu.a) c.this).f554d.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) c.this).f560m;
            if (!(view == null || view.getWindowToken() == null || !this.f912a.m())) {
                c.this.R0 = this.f912a;
            }
            c.this.T0 = null;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d extends AppCompatImageView implements ActionMenuView.a {

        /* loaded from: classes.dex */
        class a extends j0 {

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ c f915n;

            /* WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f915n = cVar;
            }

            @Override // androidx.appcompat.widget.j0
            public j.e b() {
                e eVar = c.this.R0;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.j0
            public boolean c() {
                c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.j0
            public boolean d() {
                c cVar = c.this;
                if (cVar.T0 != null) {
                    return false;
                }
                cVar.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, d.a.k_res_0x7f040021);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            b1.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i8, int i9, int i10, int i11) {
            boolean frame = super.setFrame(i8, i9, i10, i11);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                y.a.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class e extends i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z7) {
            super(context, eVar, view, z7, d.a.l_res_0x7f040022);
            h(8388613);
            j(c.this.V0);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) c.this).f554d != null) {
                ((androidx.appcompat.view.menu.a) c.this).f554d.close();
            }
            c.this.R0 = null;
            super.e();
        }
    }

    /* loaded from: classes.dex */
    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z7) {
            if (eVar instanceof m) {
                eVar.D().e(false);
            }
            j.a m8 = c.this.m();
            if (m8 != null) {
                m8.a(eVar, z7);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) c.this).f554d) {
                return false;
            }
            c.this.W0 = ((m) eVar).getItem().getItemId();
            j.a m8 = c.this.m();
            if (m8 != null) {
                return m8.b(eVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, d.g.c_res_0x7f0d0003, d.g.b_res_0x7f0d0002);
    }

    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f560m;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f905p;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f907x) {
            return this.f906q;
        }
        return null;
    }

    public boolean B() {
        k kVar;
        RunnableC0018c cVar = this.T0;
        if (cVar == null || (kVar = this.f560m) == null) {
            e eVar = this.R0;
            if (eVar == null) {
                return false;
            }
            eVar.b();
            return true;
        }
        ((View) kVar).removeCallbacks(cVar);
        this.T0 = null;
        return true;
    }

    public boolean C() {
        a aVar = this.S0;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.T0 != null || E();
    }

    public boolean E() {
        e eVar = this.R0;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.L0) {
            this.K0 = i.a.b(this.f553c).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f554d;
        if (eVar != null) {
            eVar.K(true);
        }
    }

    public void G(boolean z7) {
        this.O0 = z7;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f560m = actionMenuView;
        actionMenuView.b(this.f554d);
    }

    public void I(Drawable drawable) {
        d dVar = this.f905p;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f907x = true;
        this.f906q = drawable;
    }

    public void J(boolean z7) {
        this.f908y = z7;
        this.f909z = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f908y || E() || (eVar = this.f554d) == null || this.f560m == null || this.T0 != null || eVar.z().isEmpty()) {
            return false;
        }
        RunnableC0018c cVar = new RunnableC0018c(new e(this.f553c, this.f554d, this.f905p, true));
        this.T0 = cVar;
        ((View) this.f560m).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void a(androidx.appcompat.view.menu.e eVar, boolean z7) {
        y();
        super.a(eVar, z7);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        int i8;
        ArrayList<g> arrayList;
        int i9;
        int i10;
        c cVar = this;
        androidx.appcompat.view.menu.e eVar = cVar.f554d;
        View view = null;
        int i11 = 0;
        if (eVar != null) {
            arrayList = eVar.E();
            i8 = arrayList.size();
        } else {
            arrayList = null;
            i8 = 0;
        }
        int i12 = cVar.K0;
        int i13 = cVar.Q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f560m;
        boolean z7 = false;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < i8; i16++) {
            g gVar = arrayList.get(i16);
            if (gVar.o()) {
                i14++;
            } else if (gVar.n()) {
                i15++;
            } else {
                z7 = true;
            }
            if (cVar.O0 && gVar.isActionViewExpanded()) {
                i12 = 0;
            }
        }
        if (cVar.f908y && (z7 || i15 + i14 > i12)) {
            i12--;
        }
        int i17 = i12 - i14;
        SparseBooleanArray sparseBooleanArray = cVar.Q0;
        sparseBooleanArray.clear();
        if (cVar.M0) {
            int i18 = cVar.P0;
            i9 = i13 / i18;
            i10 = i18 + ((i13 % i18) / i9);
        } else {
            i10 = 0;
            i9 = 0;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < i8) {
            g gVar2 = arrayList.get(i19);
            if (gVar2.o()) {
                View n8 = cVar.n(gVar2, view, viewGroup);
                if (cVar.M0) {
                    i9 -= ActionMenuView.L(n8, i10, i9, makeMeasureSpec, i11);
                } else {
                    n8.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = n8.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i20 == 0) {
                    i20 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                i8 = i8;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z8 = sparseBooleanArray.get(groupId2);
                boolean z9 = (i17 > 0 || z8) && i13 > 0 && (!cVar.M0 || i9 > 0);
                boolean z10 = z9;
                i8 = i8;
                if (z9) {
                    View n9 = cVar.n(gVar2, null, viewGroup);
                    if (cVar.M0) {
                        int L = ActionMenuView.L(n9, i10, i9, makeMeasureSpec, 0);
                        i9 -= L;
                        if (L == 0) {
                            z10 = false;
                        }
                    } else {
                        n9.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    int measuredWidth2 = n9.getMeasuredWidth();
                    i13 -= measuredWidth2;
                    if (i20 == 0) {
                        i20 = measuredWidth2;
                    }
                    z9 = z10 & (!cVar.M0 ? i13 + i20 > 0 : i13 >= 0);
                }
                if (z9 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z8) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i21 = 0; i21 < i19; i21++) {
                        g gVar3 = arrayList.get(i21);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i17++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z9) {
                    i17--;
                }
                gVar2.u(z9);
            } else {
                i8 = i8;
                gVar2.u(false);
                i19++;
                view = null;
                cVar = this;
                i11 = 0;
            }
            i19++;
            view = null;
            cVar = this;
            i11 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void d(Context context, androidx.appcompat.view.menu.e eVar) {
        super.d(context, eVar);
        Resources resources = context.getResources();
        i.a b8 = i.a.b(context);
        if (!this.f909z) {
            this.f908y = b8.h();
        }
        if (!this.N0) {
            this.H = b8.c();
        }
        if (!this.L0) {
            this.K0 = b8.d();
        }
        int i8 = this.H;
        if (this.f908y) {
            if (this.f905p == null) {
                d dVar = new d(this.f552a);
                this.f905p = dVar;
                if (this.f907x) {
                    dVar.setImageDrawable(this.f906q);
                    this.f906q = null;
                    this.f907x = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f905p.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i8 -= this.f905p.getMeasuredWidth();
        } else {
            this.f905p = null;
        }
        this.Q = i8;
        this.P0 = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a
    public void g(g gVar, k.a aVar) {
        aVar.e(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f560m);
        if (this.U0 == null) {
            this.U0 = new b();
        }
        actionMenuItemView.setPopupCallback(this.U0);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        boolean z7 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        m mVar2 = mVar;
        while (mVar2.e0() != this.f554d) {
            mVar2 = (m) mVar2.e0();
        }
        View z8 = z(mVar2.getItem());
        if (z8 == null) {
            return false;
        }
        this.W0 = mVar.getItem().getItemId();
        int size = mVar.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i8);
            if (item.isVisible() && item.getIcon() != null) {
                z7 = true;
                break;
            }
            i8++;
        }
        a aVar = new a(this.f553c, mVar, z8);
        this.S0 = aVar;
        aVar.g(z7);
        this.S0.k();
        super.i(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void j(boolean z7) {
        super.j(z7);
        ((View) this.f560m).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f554d;
        boolean z8 = false;
        if (eVar != null) {
            ArrayList<g> s8 = eVar.s();
            int size = s8.size();
            for (int i8 = 0; i8 < size; i8++) {
                androidx.core.view.b b8 = s8.get(i8).b();
                if (b8 != null) {
                    b8.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f554d;
        ArrayList<g> z9 = eVar2 != null ? eVar2.z() : null;
        if (this.f908y && z9 != null) {
            int size2 = z9.size();
            if (size2 == 1) {
                z8 = !z9.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z8 = true;
            }
        }
        d dVar = this.f905p;
        if (z8) {
            if (dVar == null) {
                this.f905p = new d(this.f552a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f905p.getParent();
            if (viewGroup != this.f560m) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f905p);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f560m;
                actionMenuView.addView(this.f905p, actionMenuView.F());
            }
        } else if (dVar != null) {
            ViewParent parent = dVar.getParent();
            k kVar = this.f560m;
            if (parent == kVar) {
                ((ViewGroup) kVar).removeView(this.f905p);
            }
        }
        ((ActionMenuView) this.f560m).setOverflowReserved(this.f908y);
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i8) {
        if (viewGroup.getChildAt(i8) == this.f905p) {
            return false;
        }
        return super.l(viewGroup, i8);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.o(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public k o(ViewGroup viewGroup) {
        k kVar = this.f560m;
        k o8 = super.o(viewGroup);
        if (kVar != o8) {
            ((ActionMenuView) o8).setPresenter(this);
        }
        return o8;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i8, g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
