package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements RecyclerView.a0.b {
    int A;
    int B;
    private boolean C;
    d D;
    final a E;
    private final b F;
    private int G;
    private int[] H;

    /* renamed from: s  reason: collision with root package name */
    int f2776s;

    /* renamed from: t  reason: collision with root package name */
    private c f2777t;

    /* renamed from: u  reason: collision with root package name */
    p f2778u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f2779v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f2780w;

    /* renamed from: x  reason: collision with root package name */
    boolean f2781x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f2782y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f2783z;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        p f2784a;

        /* renamed from: b  reason: collision with root package name */
        int f2785b;

        /* renamed from: c  reason: collision with root package name */
        int f2786c;

        /* renamed from: d  reason: collision with root package name */
        boolean f2787d;

        /* renamed from: e  reason: collision with root package name */
        boolean f2788e;

        a() {
            e();
        }

        void a() {
            this.f2786c = this.f2787d ? this.f2784a.i() : this.f2784a.m();
        }

        public void b(View view, int i8) {
            this.f2786c = this.f2787d ? this.f2784a.d(view) + this.f2784a.o() : this.f2784a.g(view);
            this.f2785b = i8;
        }

        public void c(View view, int i8) {
            int o8 = this.f2784a.o();
            if (o8 >= 0) {
                b(view, i8);
                return;
            }
            this.f2785b = i8;
            if (this.f2787d) {
                int i9 = (this.f2784a.i() - o8) - this.f2784a.d(view);
                this.f2786c = this.f2784a.i() - i9;
                if (i9 > 0) {
                    int e8 = this.f2786c - this.f2784a.e(view);
                    int m8 = this.f2784a.m();
                    int min = e8 - (m8 + Math.min(this.f2784a.g(view) - m8, 0));
                    if (min < 0) {
                        this.f2786c += Math.min(i9, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g8 = this.f2784a.g(view);
            int m9 = g8 - this.f2784a.m();
            this.f2786c = g8;
            if (m9 > 0) {
                int i10 = (this.f2784a.i() - Math.min(0, (this.f2784a.i() - o8) - this.f2784a.d(view))) - (g8 + this.f2784a.e(view));
                if (i10 < 0) {
                    this.f2786c -= Math.min(m9, -i10);
                }
            }
        }

        boolean d(View view, RecyclerView.b0 b0Var) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return !qVar.c() && qVar.a() >= 0 && qVar.a() < b0Var.b();
        }

        void e() {
            this.f2785b = -1;
            this.f2786c = Integer.MIN_VALUE;
            this.f2787d = false;
            this.f2788e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f2785b + ", mCoordinate=" + this.f2786c + ", mLayoutFromEnd=" + this.f2787d + ", mValid=" + this.f2788e + '}';
        }
    }

    /* INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f2789a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f2790b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f2791c;

        /* renamed from: d  reason: collision with root package name */
        public boolean f2792d;

        protected b() {
        }

        void a() {
            this.f2789a = 0;
            this.f2790b = false;
            this.f2791c = false;
            this.f2792d = false;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b  reason: collision with root package name */
        int f2794b;

        /* renamed from: c  reason: collision with root package name */
        int f2795c;

        /* renamed from: d  reason: collision with root package name */
        int f2796d;

        /* renamed from: e  reason: collision with root package name */
        int f2797e;

        /* renamed from: f  reason: collision with root package name */
        int f2798f;

        /* renamed from: g  reason: collision with root package name */
        int f2799g;

        /* renamed from: k  reason: collision with root package name */
        int f2803k;

        /* renamed from: m  reason: collision with root package name */
        boolean f2805m;

        /* renamed from: a  reason: collision with root package name */
        boolean f2793a = true;

        /* renamed from: h  reason: collision with root package name */
        int f2800h = 0;

        /* renamed from: i  reason: collision with root package name */
        int f2801i = 0;

        /* renamed from: j  reason: collision with root package name */
        boolean f2802j = false;

        /* renamed from: l  reason: collision with root package name */
        List<RecyclerView.e0> f2804l = null;

        c() {
        }

        private View e() {
            int size = this.f2804l.size();
            for (int i8 = 0; i8 < size; i8++) {
                View view = this.f2804l.get(i8).f2895a;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.c() && this.f2796d == qVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View f8 = f(view);
            this.f2796d = f8 == null ? -1 : ((RecyclerView.q) f8.getLayoutParams()).a();
        }

        /* INFO: Access modifiers changed from: package-private */
        public boolean c(RecyclerView.b0 b0Var) {
            int i8 = this.f2796d;
            return i8 >= 0 && i8 < b0Var.b();
        }

        /* INFO: Access modifiers changed from: package-private */
        public View d(RecyclerView.w wVar) {
            if (this.f2804l != null) {
                return e();
            }
            View o8 = wVar.o(this.f2796d);
            this.f2796d += this.f2797e;
            return o8;
        }

        public View f(View view) {
            int a8;
            int size = this.f2804l.size();
            View view2 = null;
            int i8 = Integer.MAX_VALUE;
            for (int i9 = 0; i9 < size; i9++) {
                View view3 = this.f2804l.get(i9).f2895a;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.c() && (a8 = (qVar.a() - this.f2796d) * this.f2797e) >= 0 && a8 < i8) {
                    view2 = view3;
                    if (a8 == 0) {
                        break;
                    }
                    i8 = a8;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f2806a;

        /* renamed from: c  reason: collision with root package name */
        int f2807c;

        /* renamed from: d  reason: collision with root package name */
        boolean f2808d;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<d> {
            a() {
            }

            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            /* renamed from: b */
            public d[] newArray(int i8) {
                return new d[i8];
            }
        }

        public d() {
        }

        d(Parcel parcel) {
            this.f2806a = parcel.readInt();
            this.f2807c = parcel.readInt();
            this.f2808d = parcel.readInt() != 1 ? false : true;
        }

        public d(d dVar) {
            this.f2806a = dVar.f2806a;
            this.f2807c = dVar.f2807c;
            this.f2808d = dVar.f2808d;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        boolean r() {
            return this.f2806a >= 0;
        }

        void s() {
            this.f2806a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeInt(this.f2806a);
            parcel.writeInt(this.f2807c);
            parcel.writeInt(this.f2808d ? 1 : 0);
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    public LinearLayoutManager(Context context, int i8, boolean z7) {
        this.f2776s = 1;
        this.f2780w = false;
        this.f2781x = false;
        this.f2782y = false;
        this.f2783z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        y2(i8);
        z2(z7);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f2776s = 1;
        this.f2780w = false;
        this.f2781x = false;
        this.f2782y = false;
        this.f2783z = true;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.p.d i02 = RecyclerView.p.i0(context, attributeSet, i8, i9);
        y2(i02.f2954a);
        z2(i02.f2956c);
        A2(i02.f2957d);
    }

    private boolean B2(RecyclerView.w wVar, RecyclerView.b0 b0Var, a aVar) {
        View f22;
        boolean z7 = false;
        if (J() == 0) {
            return false;
        }
        View V = V();
        if (V == null || !aVar.d(V, b0Var)) {
            boolean z8 = this.f2779v;
            boolean z9 = this.f2782y;
            if (z8 != z9 || (f22 = f2(wVar, b0Var, aVar.f2787d, z9)) == null) {
                return false;
            }
            aVar.b(f22, h0(f22));
            if (!b0Var.e() && L1()) {
                int g8 = this.f2778u.g(f22);
                int d8 = this.f2778u.d(f22);
                int m8 = this.f2778u.m();
                int i8 = this.f2778u.i();
                boolean z10 = d8 <= m8 && g8 < m8;
                if (g8 >= i8 && d8 > i8) {
                    z7 = true;
                }
                if (z10 || z7) {
                    if (aVar.f2787d) {
                        m8 = i8;
                    }
                    aVar.f2786c = m8;
                }
            }
            return true;
        }
        aVar.c(V, h0(V));
        return true;
    }

    private boolean C2(RecyclerView.b0 b0Var, a aVar) {
        int i8;
        boolean z7 = false;
        if (!b0Var.e() && (i8 = this.A) != -1) {
            if (i8 < 0 || i8 >= b0Var.b()) {
                this.A = -1;
                this.B = Integer.MIN_VALUE;
            } else {
                aVar.f2785b = this.A;
                d dVar = this.D;
                if (dVar != null && dVar.r()) {
                    boolean z8 = this.D.f2808d;
                    aVar.f2787d = z8;
                    aVar.f2786c = z8 ? this.f2778u.i() - this.D.f2807c : this.f2778u.m() + this.D.f2807c;
                    return true;
                } else if (this.B == Integer.MIN_VALUE) {
                    View C = C(this.A);
                    if (C == null) {
                        if (J() > 0) {
                            if ((this.A < h0(I(0))) == this.f2781x) {
                                z7 = true;
                            }
                            aVar.f2787d = z7;
                        }
                        aVar.a();
                    } else if (this.f2778u.e(C) > this.f2778u.n()) {
                        aVar.a();
                        return true;
                    } else if (this.f2778u.g(C) - this.f2778u.m() < 0) {
                        aVar.f2786c = this.f2778u.m();
                        aVar.f2787d = false;
                        return true;
                    } else if (this.f2778u.i() - this.f2778u.d(C) < 0) {
                        aVar.f2786c = this.f2778u.i();
                        aVar.f2787d = true;
                        return true;
                    } else {
                        aVar.f2786c = aVar.f2787d ? this.f2778u.d(C) + this.f2778u.o() : this.f2778u.g(C);
                    }
                    return true;
                } else {
                    boolean z9 = this.f2781x;
                    aVar.f2787d = z9;
                    aVar.f2786c = z9 ? this.f2778u.i() - this.B : this.f2778u.m() + this.B;
                    return true;
                }
            }
        }
        return false;
    }

    private void D2(RecyclerView.w wVar, RecyclerView.b0 b0Var, a aVar) {
        if (!C2(b0Var, aVar) && !B2(wVar, b0Var, aVar)) {
            aVar.a();
            aVar.f2785b = this.f2782y ? b0Var.b() - 1 : 0;
        }
    }

    private void E2(int i8, int i9, boolean z7, RecyclerView.b0 b0Var) {
        int i10;
        this.f2777t.f2805m = v2();
        this.f2777t.f2798f = i8;
        int[] iArr = this.H;
        boolean z8 = false;
        iArr[0] = 0;
        int i11 = 1;
        iArr[1] = 0;
        M1(b0Var, iArr);
        int max = Math.max(0, this.H[0]);
        int max2 = Math.max(0, this.H[1]);
        if (i8 == 1) {
            z8 = true;
        }
        c cVar = this.f2777t;
        int i12 = z8 ? max2 : max;
        cVar.f2800h = i12;
        if (!z8) {
            max = max2;
        }
        cVar.f2801i = max;
        if (z8) {
            cVar.f2800h = i12 + this.f2778u.j();
            View i22 = i2();
            c cVar2 = this.f2777t;
            if (this.f2781x) {
                i11 = -1;
            }
            cVar2.f2797e = i11;
            int h02 = h0(i22);
            c cVar3 = this.f2777t;
            cVar2.f2796d = h02 + cVar3.f2797e;
            cVar3.f2794b = this.f2778u.d(i22);
            i10 = this.f2778u.d(i22) - this.f2778u.i();
        } else {
            View j22 = j2();
            this.f2777t.f2800h += this.f2778u.m();
            c cVar4 = this.f2777t;
            if (!this.f2781x) {
                i11 = -1;
            }
            cVar4.f2797e = i11;
            int h03 = h0(j22);
            c cVar5 = this.f2777t;
            cVar4.f2796d = h03 + cVar5.f2797e;
            cVar5.f2794b = this.f2778u.g(j22);
            i10 = (-this.f2778u.g(j22)) + this.f2778u.m();
        }
        c cVar6 = this.f2777t;
        cVar6.f2795c = i9;
        if (z7) {
            cVar6.f2795c = i9 - i10;
        }
        cVar6.f2799g = i10;
    }

    private void F2(int i8, int i9) {
        this.f2777t.f2795c = this.f2778u.i() - i9;
        c cVar = this.f2777t;
        cVar.f2797e = this.f2781x ? -1 : 1;
        cVar.f2796d = i8;
        cVar.f2798f = 1;
        cVar.f2794b = i9;
        cVar.f2799g = Integer.MIN_VALUE;
    }

    private void G2(a aVar) {
        F2(aVar.f2785b, aVar.f2786c);
    }

    private void H2(int i8, int i9) {
        this.f2777t.f2795c = i9 - this.f2778u.m();
        c cVar = this.f2777t;
        cVar.f2796d = i8;
        cVar.f2797e = this.f2781x ? 1 : -1;
        cVar.f2798f = -1;
        cVar.f2794b = i9;
        cVar.f2799g = Integer.MIN_VALUE;
    }

    private void I2(a aVar) {
        H2(aVar.f2785b, aVar.f2786c);
    }

    private int O1(RecyclerView.b0 b0Var) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return s.a(b0Var, this.f2778u, X1(!this.f2783z, true), W1(!this.f2783z, true), this, this.f2783z);
    }

    private int P1(RecyclerView.b0 b0Var) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return s.b(b0Var, this.f2778u, X1(!this.f2783z, true), W1(!this.f2783z, true), this, this.f2783z, this.f2781x);
    }

    private int Q1(RecyclerView.b0 b0Var) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return s.c(b0Var, this.f2778u, X1(!this.f2783z, true), W1(!this.f2783z, true), this, this.f2783z);
    }

    private View V1() {
        return b2(0, J());
    }

    private View Z1() {
        return b2(J() - 1, -1);
    }

    private View d2() {
        return this.f2781x ? V1() : Z1();
    }

    private View e2() {
        return this.f2781x ? Z1() : V1();
    }

    private int g2(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z7) {
        int i9;
        int i10 = this.f2778u.i() - i8;
        if (i10 <= 0) {
            return 0;
        }
        int i11 = -x2(-i10, wVar, b0Var);
        int i12 = i8 + i11;
        if (!z7 || (i9 = this.f2778u.i() - i12) <= 0) {
            return i11;
        }
        this.f2778u.r(i9);
        return i9 + i11;
    }

    private int h2(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z7) {
        int m8;
        int m9 = i8 - this.f2778u.m();
        if (m9 <= 0) {
            return 0;
        }
        int i9 = -x2(m9, wVar, b0Var);
        int i10 = i8 + i9;
        if (!z7 || (m8 = i10 - this.f2778u.m()) <= 0) {
            return i9;
        }
        this.f2778u.r(-m8);
        return i9 - m8;
    }

    private View i2() {
        return I(this.f2781x ? 0 : J() - 1);
    }

    private View j2() {
        return I(this.f2781x ? J() - 1 : 0);
    }

    private void p2(RecyclerView.w wVar, RecyclerView.b0 b0Var, int i8, int i9) {
        if (b0Var.g() && J() != 0 && !b0Var.e() && L1()) {
            List<RecyclerView.e0> k8 = wVar.k();
            int size = k8.size();
            int h02 = h0(I(0));
            int i10 = 0;
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                RecyclerView.e0 e0Var = k8.get(i12);
                if (!e0Var.x()) {
                    char c8 = 1;
                    if ((e0Var.o() < h02) != this.f2781x) {
                        c8 = 65535;
                    }
                    int e8 = this.f2778u.e(e0Var.f2895a);
                    if (c8 == 65535) {
                        i10 += e8;
                    } else {
                        i11 += e8;
                    }
                }
            }
            this.f2777t.f2804l = k8;
            if (i10 > 0) {
                H2(h0(j2()), i8);
                c cVar = this.f2777t;
                cVar.f2800h = i10;
                cVar.f2795c = 0;
                cVar.a();
                U1(wVar, this.f2777t, b0Var, false);
            }
            if (i11 > 0) {
                F2(h0(i2()), i9);
                c cVar2 = this.f2777t;
                cVar2.f2800h = i11;
                cVar2.f2795c = 0;
                cVar2.a();
                U1(wVar, this.f2777t, b0Var, false);
            }
            this.f2777t.f2804l = null;
        }
    }

    private void r2(RecyclerView.w wVar, c cVar) {
        if (cVar.f2793a && !cVar.f2805m) {
            int i8 = cVar.f2799g;
            int i9 = cVar.f2801i;
            if (cVar.f2798f == -1) {
                t2(wVar, i8, i9);
            } else {
                u2(wVar, i8, i9);
            }
        }
    }

    private void s2(RecyclerView.w wVar, int i8, int i9) {
        if (i8 != i9) {
            if (i9 > i8) {
                for (int i10 = i9 - 1; i10 >= i8; i10--) {
                    n1(i10, wVar);
                }
                return;
            }
            while (i8 > i9) {
                n1(i8, wVar);
                i8--;
            }
        }
    }

    private void t2(RecyclerView.w wVar, int i8, int i9) {
        int J = J();
        if (i8 >= 0) {
            int h8 = (this.f2778u.h() - i8) + i9;
            if (this.f2781x) {
                for (int i10 = 0; i10 < J; i10++) {
                    View I = I(i10);
                    if (this.f2778u.g(I) < h8 || this.f2778u.q(I) < h8) {
                        s2(wVar, 0, i10);
                        return;
                    }
                }
                return;
            }
            int i11 = J - 1;
            for (int i12 = i11; i12 >= 0; i12--) {
                View I2 = I(i12);
                if (this.f2778u.g(I2) < h8 || this.f2778u.q(I2) < h8) {
                    s2(wVar, i11, i12);
                    return;
                }
            }
        }
    }

    private void u2(RecyclerView.w wVar, int i8, int i9) {
        if (i8 >= 0) {
            int i10 = i8 - i9;
            int J = J();
            if (this.f2781x) {
                int i11 = J - 1;
                for (int i12 = i11; i12 >= 0; i12--) {
                    View I = I(i12);
                    if (this.f2778u.d(I) > i10 || this.f2778u.p(I) > i10) {
                        s2(wVar, i11, i12);
                        return;
                    }
                }
                return;
            }
            for (int i13 = 0; i13 < J; i13++) {
                View I2 = I(i13);
                if (this.f2778u.d(I2) > i10 || this.f2778u.p(I2) > i10) {
                    s2(wVar, 0, i13);
                    return;
                }
            }
        }
    }

    private void w2() {
        this.f2781x = (this.f2776s == 1 || !m2()) ? this.f2780w : !this.f2780w;
    }

    public void A2(boolean z7) {
        g(null);
        if (this.f2782y != z7) {
            this.f2782y = z7;
            t1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View C(int i8) {
        int J = J();
        if (J == 0) {
            return null;
        }
        int h02 = i8 - h0(I(0));
        if (h02 >= 0 && h02 < J) {
            View I = I(h02);
            if (h0(I) == i8) {
                return I;
            }
        }
        return super.C(i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q D() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    boolean G1() {
        return (X() == 1073741824 || p0() == 1073741824 || !q0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.I0(recyclerView, wVar);
        if (this.C) {
            k1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I1(RecyclerView recyclerView, RecyclerView.b0 b0Var, int i8) {
        l lVar = new l(recyclerView.getContext());
        lVar.p(i8);
        J1(lVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View J0(View view, int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int R1;
        w2();
        if (J() == 0 || (R1 = R1(i8)) == Integer.MIN_VALUE) {
            return null;
        }
        T1();
        E2(R1, (int) (this.f2778u.n() * 0.33333334f), false, b0Var);
        c cVar = this.f2777t;
        cVar.f2799g = Integer.MIN_VALUE;
        cVar.f2793a = false;
        U1(wVar, cVar, b0Var, true);
        View e22 = R1 == -1 ? e2() : d2();
        View j22 = R1 == -1 ? j2() : i2();
        if (!j22.hasFocusable()) {
            return e22;
        }
        if (e22 == null) {
            return null;
        }
        return j22;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            accessibilityEvent.setFromIndex(Y1());
            accessibilityEvent.setToIndex(a2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean L1() {
        return this.D == null && this.f2779v == this.f2782y;
    }

    /* INFO: Access modifiers changed from: protected */
    public void M1(RecyclerView.b0 b0Var, int[] iArr) {
        int i8;
        int k22 = k2(b0Var);
        if (this.f2777t.f2798f == -1) {
            i8 = 0;
        } else {
            i8 = k22;
            k22 = 0;
        }
        iArr[0] = k22;
        iArr[1] = i8;
    }

    void N1(RecyclerView.b0 b0Var, c cVar, RecyclerView.p.c cVar2) {
        int i8 = cVar.f2796d;
        if (i8 >= 0 && i8 < b0Var.b()) {
            cVar2.a(i8, Math.max(0, cVar.f2799g));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public int R1(int i8) {
        return i8 != 1 ? i8 != 2 ? i8 != 17 ? i8 != 33 ? i8 != 66 ? (i8 == 130 && this.f2776s == 1) ? 1 : Integer.MIN_VALUE : this.f2776s == 0 ? 1 : Integer.MIN_VALUE : this.f2776s == 1 ? -1 : Integer.MIN_VALUE : this.f2776s == 0 ? -1 : Integer.MIN_VALUE : (this.f2776s != 1 && m2()) ? -1 : 1 : (this.f2776s != 1 && m2()) ? 1 : -1;
    }

    c S1() {
        return new c();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void T1() {
        if (this.f2777t == null) {
            this.f2777t = S1();
        }
    }

    int U1(RecyclerView.w wVar, c cVar, RecyclerView.b0 b0Var, boolean z7) {
        int i8 = cVar.f2795c;
        int i9 = cVar.f2799g;
        if (i9 != Integer.MIN_VALUE) {
            if (i8 < 0) {
                cVar.f2799g = i9 + i8;
            }
            r2(wVar, cVar);
        }
        int i10 = cVar.f2795c + cVar.f2800h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.f2805m && i10 <= 0) || !cVar.c(b0Var)) {
                break;
            }
            bVar.a();
            o2(wVar, b0Var, cVar, bVar);
            if (!bVar.f2790b) {
                cVar.f2794b += bVar.f2789a * cVar.f2798f;
                if (!bVar.f2791c || cVar.f2804l != null || !b0Var.e()) {
                    int i11 = cVar.f2795c;
                    int i12 = bVar.f2789a;
                    cVar.f2795c = i11 - i12;
                    i10 -= i12;
                }
                int i13 = cVar.f2799g;
                if (i13 != Integer.MIN_VALUE) {
                    int i14 = i13 + bVar.f2789a;
                    cVar.f2799g = i14;
                    int i15 = cVar.f2795c;
                    if (i15 < 0) {
                        cVar.f2799g = i14 + i15;
                    }
                    r2(wVar, cVar);
                }
                if (z7 && bVar.f2792d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i8 - cVar.f2795c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public View W1(boolean z7, boolean z8) {
        int J;
        int i8;
        if (this.f2781x) {
            J = 0;
            i8 = J();
        } else {
            J = J() - 1;
            i8 = -1;
        }
        return c2(J, i8, z7, z8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        View C;
        int i14;
        int i15;
        int i16 = -1;
        if (!(this.D == null && this.A == -1) && b0Var.b() == 0) {
            k1(wVar);
            return;
        }
        d dVar = this.D;
        if (dVar != null && dVar.r()) {
            this.A = this.D.f2806a;
        }
        T1();
        this.f2777t.f2793a = false;
        w2();
        View V = V();
        a aVar = this.E;
        if (!aVar.f2788e || this.A != -1 || this.D != null) {
            aVar.e();
            a aVar2 = this.E;
            aVar2.f2787d = this.f2781x ^ this.f2782y;
            D2(wVar, b0Var, aVar2);
            this.E.f2788e = true;
        } else if (V != null && (this.f2778u.g(V) >= this.f2778u.i() || this.f2778u.d(V) <= this.f2778u.m())) {
            this.E.c(V, h0(V));
        }
        c cVar = this.f2777t;
        cVar.f2798f = cVar.f2803k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        M1(b0Var, iArr);
        int max = Math.max(0, this.H[0]) + this.f2778u.m();
        int max2 = Math.max(0, this.H[1]) + this.f2778u.j();
        if (!(!b0Var.e() || (i13 = this.A) == -1 || this.B == Integer.MIN_VALUE || (C = C(i13)) == null)) {
            if (this.f2781x) {
                i14 = this.f2778u.i() - this.f2778u.d(C);
                i15 = this.B;
            } else {
                i15 = this.f2778u.g(C) - this.f2778u.m();
                i14 = this.B;
            }
            int i17 = i14 - i15;
            if (i17 > 0) {
                max += i17;
            } else {
                max2 -= i17;
            }
        }
        a aVar3 = this.E;
        if (!aVar3.f2787d ? !this.f2781x : this.f2781x) {
            i16 = 1;
        }
        q2(wVar, b0Var, aVar3, i16);
        w(wVar);
        this.f2777t.f2805m = v2();
        this.f2777t.f2802j = b0Var.e();
        this.f2777t.f2801i = 0;
        a aVar4 = this.E;
        if (aVar4.f2787d) {
            I2(aVar4);
            c cVar2 = this.f2777t;
            cVar2.f2800h = max;
            U1(wVar, cVar2, b0Var, false);
            c cVar3 = this.f2777t;
            i9 = cVar3.f2794b;
            int i18 = cVar3.f2796d;
            int i19 = cVar3.f2795c;
            if (i19 > 0) {
                max2 += i19;
            }
            G2(this.E);
            c cVar4 = this.f2777t;
            cVar4.f2800h = max2;
            cVar4.f2796d += cVar4.f2797e;
            U1(wVar, cVar4, b0Var, false);
            c cVar5 = this.f2777t;
            i8 = cVar5.f2794b;
            int i20 = cVar5.f2795c;
            if (i20 > 0) {
                H2(i18, i9);
                c cVar6 = this.f2777t;
                cVar6.f2800h = i20;
                U1(wVar, cVar6, b0Var, false);
                i9 = this.f2777t.f2794b;
            }
        } else {
            G2(aVar4);
            c cVar7 = this.f2777t;
            cVar7.f2800h = max2;
            U1(wVar, cVar7, b0Var, false);
            c cVar8 = this.f2777t;
            i8 = cVar8.f2794b;
            int i21 = cVar8.f2796d;
            int i22 = cVar8.f2795c;
            if (i22 > 0) {
                max += i22;
            }
            I2(this.E);
            c cVar9 = this.f2777t;
            cVar9.f2800h = max;
            cVar9.f2796d += cVar9.f2797e;
            U1(wVar, cVar9, b0Var, false);
            c cVar10 = this.f2777t;
            i9 = cVar10.f2794b;
            int i23 = cVar10.f2795c;
            if (i23 > 0) {
                F2(i21, i8);
                c cVar11 = this.f2777t;
                cVar11.f2800h = i23;
                U1(wVar, cVar11, b0Var, false);
                i8 = this.f2777t.f2794b;
            }
        }
        if (J() > 0) {
            if (this.f2781x ^ this.f2782y) {
                int g22 = g2(i8, wVar, b0Var, true);
                i11 = i9 + g22;
                i10 = i8 + g22;
                i12 = h2(i11, wVar, b0Var, false);
            } else {
                int h22 = h2(i9, wVar, b0Var, true);
                i11 = i9 + h22;
                i10 = i8 + h22;
                i12 = g2(i10, wVar, b0Var, false);
            }
            i9 = i11 + i12;
            i8 = i10 + i12;
        }
        p2(wVar, b0Var, i9, i8);
        if (!b0Var.e()) {
            this.f2778u.s();
        } else {
            this.E.e();
        }
        this.f2779v = this.f2782y;
    }

    /* INFO: Access modifiers changed from: package-private */
    public View X1(boolean z7, boolean z8) {
        int i8;
        int J;
        if (this.f2781x) {
            i8 = J() - 1;
            J = -1;
        } else {
            i8 = 0;
            J = J();
        }
        return c2(i8, J, z7, z8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView.b0 b0Var) {
        super.Y0(b0Var);
        this.D = null;
        this.A = -1;
        this.B = Integer.MIN_VALUE;
        this.E.e();
    }

    public int Y1() {
        View c22 = c2(0, J(), false, true);
        if (c22 == null) {
            return -1;
        }
        return h0(c22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0.b
    public PointF a(int i8) {
        if (J() == 0) {
            return null;
        }
        boolean z7 = false;
        int i9 = 1;
        if (i8 < h0(I(0))) {
            z7 = true;
        }
        if (z7 != this.f2781x) {
            i9 = -1;
        }
        return this.f2776s == 0 ? new PointF(i9, 0.0f) : new PointF(0.0f, i9);
    }

    public int a2() {
        View c22 = c2(J() - 1, -1, false, true);
        if (c22 == null) {
            return -1;
        }
        return h0(c22);
    }

    View b2(int i8, int i9) {
        int i10;
        int i11;
        T1();
        if ((i9 > i8 ? (char) 1 : i9 < i8 ? (char) 65535 : (char) 0) == 0) {
            return I(i8);
        }
        if (this.f2778u.g(I(i8)) < this.f2778u.m()) {
            i11 = 16644;
            i10 = 16388;
        } else {
            i11 = 4161;
            i10 = 4097;
        }
        return (this.f2776s == 0 ? this.f2938e : this.f2939f).a(i8, i9, i11, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.D = dVar;
            if (this.A != -1) {
                dVar.s();
            }
            t1();
        }
    }

    View c2(int i8, int i9, boolean z7, boolean z8) {
        T1();
        int i10 = 320;
        int i11 = z7 ? 24579 : 320;
        if (!z8) {
            i10 = 0;
        }
        return (this.f2776s == 0 ? this.f2938e : this.f2939f).a(i8, i9, i11, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable d1() {
        if (this.D != null) {
            return new d(this.D);
        }
        d dVar = new d();
        if (J() > 0) {
            T1();
            boolean z7 = this.f2779v ^ this.f2781x;
            dVar.f2808d = z7;
            if (z7) {
                View i22 = i2();
                dVar.f2807c = this.f2778u.i() - this.f2778u.d(i22);
                dVar.f2806a = h0(i22);
            } else {
                View j22 = j2();
                dVar.f2806a = h0(j22);
                dVar.f2807c = this.f2778u.g(j22) - this.f2778u.m();
            }
        } else {
            dVar.s();
        }
        return dVar;
    }

    View f2(RecyclerView.w wVar, RecyclerView.b0 b0Var, boolean z7, boolean z8) {
        int i8;
        int i9;
        T1();
        r2 = J();
        int i10 = -1;
        if (z8) {
            i9 = J() - 1;
            i8 = -1;
        } else {
            i9 = 0;
            i8 = 1;
        }
        int b8 = b0Var.b();
        int m8 = this.f2778u.m();
        int i11 = this.f2778u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i9 != i10) {
            View I = I(i9);
            int h02 = h0(I);
            int g8 = this.f2778u.g(I);
            int d8 = this.f2778u.d(I);
            if (h02 >= 0 && h02 < b8) {
                if (!((RecyclerView.q) I.getLayoutParams()).c()) {
                    boolean z9 = d8 <= m8 && g8 < m8;
                    boolean z10 = g8 >= i11 && d8 > i11;
                    if (!z9 && !z10) {
                        return I;
                    }
                    if (z7) {
                        if (!z10) {
                            if (view != null) {
                            }
                            view = I;
                        }
                        view2 = I;
                    } else {
                        if (!z9) {
                            if (view != null) {
                            }
                            view = I;
                        }
                        view2 = I;
                    }
                } else if (view3 == null) {
                    view3 = I;
                }
            }
            i9 += i8;
        }
        return view != null ? view : view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g(String str) {
        if (this.D == null) {
            super.g(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean k() {
        return this.f2776s == 0;
    }

    @Deprecated
    protected int k2(RecyclerView.b0 b0Var) {
        if (b0Var.d()) {
            return this.f2778u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean l() {
        return this.f2776s == 1;
    }

    public int l2() {
        return this.f2776s;
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean m2() {
        return Z() == 1;
    }

    public boolean n2() {
        return this.f2783z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void o(int i8, int i9, RecyclerView.b0 b0Var, RecyclerView.p.c cVar) {
        if (this.f2776s != 0) {
            i8 = i9;
        }
        if (J() != 0 && i8 != 0) {
            T1();
            E2(i8 > 0 ? 1 : -1, Math.abs(i8), true, b0Var);
            N1(b0Var, this.f2777t, cVar);
        }
    }

    void o2(RecyclerView.w wVar, RecyclerView.b0 b0Var, c cVar, b bVar) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        View d8 = cVar.d(wVar);
        if (d8 == null) {
            bVar.f2790b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) d8.getLayoutParams();
        if (cVar.f2804l == null) {
            if (this.f2781x == (cVar.f2798f == -1)) {
                d(d8);
            } else {
                e(d8, 0);
            }
        } else {
            if (this.f2781x == (cVar.f2798f == -1)) {
                b(d8);
            } else {
                c(d8, 0);
            }
        }
        A0(d8, 0, 0);
        bVar.f2789a = this.f2778u.e(d8);
        if (this.f2776s == 1) {
            if (m2()) {
                i12 = o0() - f0();
                i11 = i12 - this.f2778u.f(d8);
            } else {
                i11 = e0();
                i12 = this.f2778u.f(d8) + i11;
            }
            int i13 = cVar.f2798f;
            int i14 = cVar.f2794b;
            if (i13 == -1) {
                i10 = i14 - bVar.f2789a;
                i8 = i14;
                i9 = i12;
            } else {
                i8 = bVar.f2789a + i14;
                i10 = i14;
                i9 = i12;
            }
        } else {
            int g02 = g0();
            int f8 = this.f2778u.f(d8) + g02;
            int i15 = cVar.f2798f;
            int i16 = cVar.f2794b;
            if (i15 == -1) {
                i11 = i16 - bVar.f2789a;
                i9 = i16;
                i10 = g02;
                i8 = f8;
            } else {
                i9 = bVar.f2789a + i16;
                i10 = g02;
                i8 = f8;
                i11 = i16;
            }
        }
        z0(d8, i11, i10, i9, i8);
        if (qVar.c() || qVar.b()) {
            bVar.f2791c = true;
        }
        bVar.f2792d = d8.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void p(int i8, RecyclerView.p.c cVar) {
        boolean z7;
        int i9;
        d dVar = this.D;
        int i10 = -1;
        if (dVar == null || !dVar.r()) {
            w2();
            z7 = this.f2781x;
            i9 = this.A;
            if (i9 == -1) {
                i9 = z7 ? i8 - 1 : 0;
            }
        } else {
            d dVar2 = this.D;
            z7 = dVar2.f2808d;
            i9 = dVar2.f2806a;
        }
        if (!z7) {
            i10 = 1;
        }
        for (int i11 = 0; i11 < this.G && i9 >= 0 && i9 < i8; i11++) {
            cVar.a(i9, 0);
            i9 += i10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int q(RecyclerView.b0 b0Var) {
        return O1(b0Var);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q2(RecyclerView.w wVar, RecyclerView.b0 b0Var, a aVar, int i8) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int r(RecyclerView.b0 b0Var) {
        return P1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int s(RecyclerView.b0 b0Var) {
        return Q1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean s0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int t(RecyclerView.b0 b0Var) {
        return O1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int u(RecyclerView.b0 b0Var) {
        return P1(b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.b0 b0Var) {
        return Q1(b0Var);
    }

    boolean v2() {
        return this.f2778u.k() == 0 && this.f2778u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w1(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.f2776s == 1) {
            return 0;
        }
        return x2(i8, wVar, b0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void x1(int i8) {
        this.A = i8;
        this.B = Integer.MIN_VALUE;
        d dVar = this.D;
        if (dVar != null) {
            dVar.s();
        }
        t1();
    }

    int x2(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (J() == 0 || i8 == 0) {
            return 0;
        }
        T1();
        this.f2777t.f2793a = true;
        int i9 = i8 > 0 ? 1 : -1;
        int abs = Math.abs(i8);
        E2(i9, abs, true, b0Var);
        c cVar = this.f2777t;
        int U1 = cVar.f2799g + U1(wVar, cVar, b0Var, false);
        if (U1 < 0) {
            return 0;
        }
        if (abs > U1) {
            i8 = i9 * U1;
        }
        this.f2778u.r(-i8);
        this.f2777t.f2803k = i8;
        return i8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y1(int i8, RecyclerView.w wVar, RecyclerView.b0 b0Var) {
        if (this.f2776s == 0) {
            return 0;
        }
        return x2(i8, wVar, b0Var);
    }

    public void y2(int i8) {
        if (i8 == 0 || i8 == 1) {
            g(null);
            if (i8 != this.f2776s || this.f2778u == null) {
                p b8 = p.b(this, i8);
                this.f2778u = b8;
                this.E.f2784a = b8;
                this.f2776s = i8;
                t1();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("invalid orientation:" + i8);
    }

    public void z2(boolean z7) {
        g(null);
        if (z7 != this.f2780w) {
            this.f2780w = z7;
            t1();
        }
    }
}
