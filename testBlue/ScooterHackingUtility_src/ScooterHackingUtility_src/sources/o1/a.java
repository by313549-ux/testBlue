package o1;

import android.content.Context;
import android.graphics.Color;
import t1.b;

/* loaded from: classes.dex */
public class a {

    /* renamed from: f  reason: collision with root package name */
    private static final int f8963f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8964a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8965b;

    /* renamed from: c  reason: collision with root package name */
    private final int f8966c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8967d;

    /* renamed from: e  reason: collision with root package name */
    private final float f8968e;

    public a(Context context) {
        this(b.b(context, e1.b.s_res_0x7f04016d, false), l1.a.a(context, e1.b.f6002r, 0), l1.a.a(context, e1.b.q_res_0x7f04016b, 0), l1.a.a(context, e1.b.o_res_0x7f0400fb, 0), context.getResources().getDisplayMetrics().density);
    }

    public a(boolean z7, int i8, int i9, int i10, float f8) {
        this.f8964a = z7;
        this.f8965b = i8;
        this.f8966c = i9;
        this.f8967d = i10;
        this.f8968e = f8;
    }

    private boolean e(int i8) {
        return x.a.f(i8, 255) == this.f8967d;
    }

    public float a(float f8) {
        float f9 = this.f8968e;
        if (f9 <= 0.0f || f8 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f8 / f9)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i8, float f8) {
        int i9;
        float a8 = a(f8);
        int alpha = Color.alpha(i8);
        int f9 = l1.a.f(x.a.f(i8, 255), this.f8965b, a8);
        if (a8 > 0.0f && (i9 = this.f8966c) != 0) {
            f9 = l1.a.e(f9, x.a.f(i9, f8963f));
        }
        return x.a.f(f9, alpha);
    }

    public int c(int i8, float f8) {
        return (!this.f8964a || !e(i8)) ? i8 : b(i8, f8);
    }

    public boolean d() {
        return this.f8964a;
    }
}
