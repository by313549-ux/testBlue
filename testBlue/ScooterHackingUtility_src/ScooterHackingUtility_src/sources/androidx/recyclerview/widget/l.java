package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class l extends RecyclerView.a0 {

    /* renamed from: k  reason: collision with root package name */
    protected PointF f3199k;

    /* renamed from: l  reason: collision with root package name */
    private final DisplayMetrics f3200l;

    /* renamed from: n  reason: collision with root package name */
    private float f3202n;

    /* renamed from: i  reason: collision with root package name */
    protected final LinearInterpolator f3197i = new LinearInterpolator();

    /* renamed from: j  reason: collision with root package name */
    protected final DecelerateInterpolator f3198j = new DecelerateInterpolator();

    /* renamed from: m  reason: collision with root package name */
    private boolean f3201m = false;

    /* renamed from: o  reason: collision with root package name */
    protected int f3203o = 0;

    /* renamed from: p  reason: collision with root package name */
    protected int f3204p = 0;

    public l(Context context) {
        this.f3200l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f3201m) {
            this.f3202n = v(this.f3200l);
            this.f3201m = true;
        }
        return this.f3202n;
    }

    private int y(int i8, int i9) {
        int i10 = i8 - i9;
        if (i8 * i10 <= 0) {
            return 0;
        }
        return i10;
    }

    protected int B() {
        PointF pointF = this.f3199k;
        if (pointF != null) {
            float f8 = pointF.y;
            if (f8 != 0.0f) {
                return f8 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    protected void C(RecyclerView.a0.a aVar) {
        PointF a8 = a(f());
        if (a8 == null || (a8.x == 0.0f && a8.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(a8);
        this.f3199k = a8;
        this.f3203o = (int) (a8.x * 10000.0f);
        this.f3204p = (int) (a8.y * 10000.0f);
        aVar.d((int) (this.f3203o * 1.2f), (int) (this.f3204p * 1.2f), (int) (x(10000) * 1.2f), this.f3197i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    protected void l(int i8, int i9, RecyclerView.b0 b0Var, RecyclerView.a0.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f3203o = y(this.f3203o, i8);
        int y7 = y(this.f3204p, i9);
        this.f3204p = y7;
        if (this.f3203o == 0 && y7 == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    protected void n() {
        this.f3204p = 0;
        this.f3203o = 0;
        this.f3199k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a0
    protected void o(View view, RecyclerView.b0 b0Var, RecyclerView.a0.a aVar) {
        int t8 = t(view, z());
        int u8 = u(view, B());
        int w7 = w((int) Math.sqrt((t8 * t8) + (u8 * u8)));
        if (w7 > 0) {
            aVar.d(-t8, -u8, w7, this.f3198j);
        }
    }

    public int s(int i8, int i9, int i10, int i11, int i12) {
        if (i12 == -1) {
            return i10 - i8;
        }
        if (i12 == 0) {
            int i13 = i10 - i8;
            if (i13 > 0) {
                return i13;
            }
            int i14 = i11 - i9;
            if (i14 < 0) {
                return i14;
            }
            return 0;
        } else if (i12 == 1) {
            return i11 - i9;
        } else {
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
    }

    public int t(View view, int i8) {
        RecyclerView.p e8 = e();
        if (e8 == null || !e8.k()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(e8.Q(view) - ((ViewGroup.MarginLayoutParams) qVar).leftMargin, e8.T(view) + ((ViewGroup.MarginLayoutParams) qVar).rightMargin, e8.e0(), e8.o0() - e8.f0(), i8);
    }

    public int u(View view, int i8) {
        RecyclerView.p e8 = e();
        if (e8 == null || !e8.l()) {
            return 0;
        }
        RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
        return s(e8.U(view) - ((ViewGroup.MarginLayoutParams) qVar).topMargin, e8.O(view) + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin, e8.g0(), e8.W() - e8.d0(), i8);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* INFO: Access modifiers changed from: protected */
    public int w(int i8) {
        return (int) Math.ceil(x(i8) / 0.3356d);
    }

    /* INFO: Access modifiers changed from: protected */
    public int x(int i8) {
        return (int) Math.ceil(Math.abs(i8) * A());
    }

    protected int z() {
        PointF pointF = this.f3199k;
        if (pointF != null) {
            float f8 = pointF.x;
            if (f8 != 0.0f) {
                return f8 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
