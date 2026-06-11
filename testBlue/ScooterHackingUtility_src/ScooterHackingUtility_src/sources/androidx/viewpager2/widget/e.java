package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class e extends RecyclerView.u {

    /* renamed from: a  reason: collision with root package name */
    private ViewPager2.i f3561a;

    /* renamed from: b  reason: collision with root package name */
    private final ViewPager2 f3562b;

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView f3563c;

    /* renamed from: d  reason: collision with root package name */
    private final LinearLayoutManager f3564d;

    /* renamed from: e  reason: collision with root package name */
    private int f3565e;

    /* renamed from: f  reason: collision with root package name */
    private int f3566f;

    /* renamed from: g  reason: collision with root package name */
    private a f3567g = new a();

    /* renamed from: h  reason: collision with root package name */
    private int f3568h;

    /* renamed from: i  reason: collision with root package name */
    private int f3569i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f3570j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f3571k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f3572l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f3573m;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        int f3574a;

        /* renamed from: b  reason: collision with root package name */
        float f3575b;

        /* renamed from: c  reason: collision with root package name */
        int f3576c;

        a() {
        }

        void a() {
            this.f3574a = -1;
            this.f3575b = 0.0f;
            this.f3576c = 0;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public e(ViewPager2 viewPager2) {
        this.f3562b = viewPager2;
        RecyclerView recyclerView = viewPager2.f3526n;
        this.f3563c = recyclerView;
        this.f3564d = (LinearLayoutManager) recyclerView.getLayoutManager();
        n();
    }

    private void c(int i8, float f8, int i9) {
        ViewPager2.i iVar = this.f3561a;
        if (iVar != null) {
            iVar.b(i8, f8, i9);
        }
    }

    private void d(int i8) {
        ViewPager2.i iVar = this.f3561a;
        if (iVar != null) {
            iVar.c(i8);
        }
    }

    private void e(int i8) {
        if ((this.f3565e != 3 || this.f3566f != 0) && this.f3566f != i8) {
            this.f3566f = i8;
            ViewPager2.i iVar = this.f3561a;
            if (iVar != null) {
                iVar.a(i8);
            }
        }
    }

    private int f() {
        return this.f3564d.Y1();
    }

    private boolean k() {
        int i8 = this.f3565e;
        return i8 == 1 || i8 == 4;
    }

    private void n() {
        this.f3565e = 0;
        this.f3566f = 0;
        this.f3567g.a();
        this.f3568h = -1;
        this.f3569i = -1;
        this.f3570j = false;
        this.f3571k = false;
        this.f3573m = false;
        this.f3572l = false;
    }

    private void p(boolean z7) {
        this.f3573m = z7;
        this.f3565e = z7 ? 4 : 1;
        int i8 = this.f3569i;
        if (i8 != -1) {
            this.f3568h = i8;
            this.f3569i = -1;
        } else if (this.f3568h == -1) {
            this.f3568h = f();
        }
        e(1);
    }

    private void q() {
        int i8;
        a aVar = this.f3567g;
        int Y1 = this.f3564d.Y1();
        aVar.f3574a = Y1;
        if (Y1 == -1) {
            aVar.a();
            return;
        }
        View C = this.f3564d.C(Y1);
        if (C == null) {
            aVar.a();
            return;
        }
        int a02 = this.f3564d.a0(C);
        int j02 = this.f3564d.j0(C);
        int m02 = this.f3564d.m0(C);
        int H = this.f3564d.H(C);
        ViewGroup.LayoutParams layoutParams = C.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            a02 += marginLayoutParams.leftMargin;
            j02 += marginLayoutParams.rightMargin;
            m02 += marginLayoutParams.topMargin;
            H += marginLayoutParams.bottomMargin;
        }
        int height = C.getHeight() + m02 + H;
        height = C.getWidth() + a02 + j02;
        if (this.f3564d.l2() == 0) {
            i8 = (C.getLeft() - a02) - this.f3563c.getPaddingLeft();
            if (this.f3562b.d()) {
                i8 = -i8;
            }
        } else {
            i8 = (C.getTop() - m02) - this.f3563c.getPaddingTop();
        }
        int i9 = -i8;
        aVar.f3576c = i9;
        if (i9 >= 0) {
            aVar.f3575b = height == 0 ? 0.0f : i9 / height;
        } else if (new a(this.f3564d).d()) {
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        } else {
            throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f3576c)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.u
    public void a(RecyclerView recyclerView, int i8) {
        boolean z7 = true;
        if (!(this.f3565e == 1 && this.f3566f == 1) && i8 == 1) {
            p(false);
        } else if (!k() || i8 != 2) {
            if (k() && i8 == 0) {
                q();
                if (!this.f3571k) {
                    int i9 = this.f3567g.f3574a;
                    if (i9 != -1) {
                        c(i9, 0.0f, 0);
                    }
                } else {
                    a aVar = this.f3567g;
                    if (aVar.f3576c == 0) {
                        int i10 = this.f3568h;
                        int i11 = aVar.f3574a;
                        if (i10 != i11) {
                            d(i11);
                        }
                    } else {
                        z7 = false;
                    }
                }
                if (z7) {
                    e(0);
                    n();
                }
            }
            if (this.f3565e == 2 && i8 == 0 && this.f3572l) {
                q();
                a aVar2 = this.f3567g;
                if (aVar2.f3576c == 0) {
                    int i12 = this.f3569i;
                    int i13 = aVar2.f3574a;
                    if (i12 != i13) {
                        if (i13 == -1) {
                            i13 = 0;
                        }
                        d(i13);
                    }
                    e(0);
                    n();
                }
            }
        } else if (this.f3571k) {
            e(2);
            this.f3570j = true;
        }
    }

    /* WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        if ((r5 < 0) == r3.f3562b.d()) goto L_0x0022;
     */
    /* WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
        if (r3.f3568h != r5) goto L_0x0045;
     */
    /* WARN: Removed duplicated region for block: B:15:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(androidx.recyclerview.widget.RecyclerView r4, int r5, int r6) {
        /*
            r3 = this;
            r4 = 1
            r3.f3571k = r4
            r3.q()
            boolean r0 = r3.f3570j
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L_0x003a
            r3.f3570j = r2
            if (r6 > 0) goto L_0x0022
            if (r6 != 0) goto L_0x0020
            if (r5 >= 0) goto L_0x0016
            r5 = 1
            goto L_0x0017
        L_0x0016:
            r5 = 0
        L_0x0017:
            androidx.viewpager2.widget.ViewPager2 r6 = r3.f3562b
            boolean r6 = r6.d()
            if (r5 != r6) goto L_0x0020
            goto L_0x0022
        L_0x0020:
            r5 = 0
            goto L_0x0023
        L_0x0022:
            r5 = 1
        L_0x0023:
            if (r5 == 0) goto L_0x002f
            androidx.viewpager2.widget.e$a r5 = r3.f3567g
            int r6 = r5.f3576c
            if (r6 == 0) goto L_0x002f
            int r5 = r5.f3574a
            int r5 = r5 + r4
            goto L_0x0033
        L_0x002f:
            androidx.viewpager2.widget.e$a r5 = r3.f3567g
            int r5 = r5.f3574a
        L_0x0033:
            r3.f3569i = r5
            int r6 = r3.f3568h
            if (r6 == r5) goto L_0x0048
            goto L_0x0045
        L_0x003a:
            int r5 = r3.f3565e
            if (r5 != 0) goto L_0x0048
            androidx.viewpager2.widget.e$a r5 = r3.f3567g
            int r5 = r5.f3574a
            if (r5 != r1) goto L_0x0045
            r5 = 0
        L_0x0045:
            r3.d(r5)
        L_0x0048:
            androidx.viewpager2.widget.e$a r5 = r3.f3567g
            int r6 = r5.f3574a
            if (r6 != r1) goto L_0x004f
            r6 = 0
        L_0x004f:
            float r0 = r5.f3575b
            int r5 = r5.f3576c
            r3.c(r6, r0, r5)
            androidx.viewpager2.widget.e$a r5 = r3.f3567g
            int r6 = r5.f3574a
            int r0 = r3.f3569i
            if (r6 == r0) goto L_0x0060
            if (r0 != r1) goto L_0x006e
        L_0x0060:
            int r5 = r5.f3576c
            if (r5 != 0) goto L_0x006e
            int r5 = r3.f3566f
            if (r5 == r4) goto L_0x006e
            r3.e(r2)
            r3.n()
        L_0x006e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.e.b(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* INFO: Access modifiers changed from: package-private */
    public double g() {
        q();
        a aVar = this.f3567g;
        return aVar.f3574a + aVar.f3575b;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f3566f;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return this.f3573m;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean j() {
        return this.f3566f == 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void l() {
        this.f3572l = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m(int i8, boolean z7) {
        this.f3565e = z7 ? 2 : 3;
        boolean z8 = false;
        this.f3573m = false;
        if (this.f3569i != i8) {
            z8 = true;
        }
        this.f3569i = i8;
        e(2);
        if (z8) {
            d(i8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o(ViewPager2.i iVar) {
        this.f3561a = iVar;
    }
}
