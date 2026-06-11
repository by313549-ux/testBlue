package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.a0;

/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {
    private static final int K0 = ViewConfiguration.getTapTimeout();
    private boolean H;
    private boolean Q;

    /* renamed from: d  reason: collision with root package name */
    final View f2107d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f2108e;

    /* renamed from: j  reason: collision with root package name */
    private int f2111j;

    /* renamed from: l  reason: collision with root package name */
    private int f2112l;

    /* renamed from: q  reason: collision with root package name */
    private boolean f2116q;

    /* renamed from: x  reason: collision with root package name */
    boolean f2117x;

    /* renamed from: y  reason: collision with root package name */
    boolean f2118y;

    /* renamed from: z  reason: collision with root package name */
    boolean f2119z;

    /* renamed from: a  reason: collision with root package name */
    final C0030a f2105a = new C0030a();

    /* renamed from: c  reason: collision with root package name */
    private final Interpolator f2106c = new AccelerateInterpolator();

    /* renamed from: g  reason: collision with root package name */
    private float[] f2109g = {0.0f, 0.0f};

    /* renamed from: h  reason: collision with root package name */
    private float[] f2110h = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: m  reason: collision with root package name */
    private float[] f2113m = {0.0f, 0.0f};

    /* renamed from: n  reason: collision with root package name */
    private float[] f2114n = {0.0f, 0.0f};

    /* renamed from: p  reason: collision with root package name */
    private float[] f2115p = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* INFO: Access modifiers changed from: private */
    /* renamed from: androidx.core.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0030a {

        /* renamed from: a  reason: collision with root package name */
        private int f2120a;

        /* renamed from: b  reason: collision with root package name */
        private int f2121b;

        /* renamed from: c  reason: collision with root package name */
        private float f2122c;

        /* renamed from: d  reason: collision with root package name */
        private float f2123d;

        /* renamed from: j  reason: collision with root package name */
        private float f2129j;

        /* renamed from: k  reason: collision with root package name */
        private int f2130k;

        /* renamed from: e  reason: collision with root package name */
        private long f2124e = Long.MIN_VALUE;

        /* renamed from: i  reason: collision with root package name */
        private long f2128i = -1;

        /* renamed from: f  reason: collision with root package name */
        private long f2125f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f2126g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f2127h = 0;

        C0030a() {
        }

        private float e(long j8) {
            long j9 = this.f2124e;
            if (j8 < j9) {
                return 0.0f;
            }
            long j10 = this.f2128i;
            if (j10 < 0 || j8 < j10) {
                return a.e(((float) (j8 - j9)) / this.f2120a, 0.0f, 1.0f) * 0.5f;
            }
            float f8 = this.f2129j;
            return (1.0f - f8) + (f8 * a.e(((float) (j8 - j10)) / this.f2130k, 0.0f, 1.0f));
        }

        private float g(float f8) {
            return ((-4.0f) * f8 * f8) + (f8 * 4.0f);
        }

        public void a() {
            if (this.f2125f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float g8 = g(e(currentAnimationTimeMillis));
                this.f2125f = currentAnimationTimeMillis;
                float f8 = ((float) (currentAnimationTimeMillis - this.f2125f)) * g8;
                this.f2126g = (int) (this.f2122c * f8);
                this.f2127h = (int) (f8 * this.f2123d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int b() {
            return this.f2126g;
        }

        public int c() {
            return this.f2127h;
        }

        public int d() {
            float f8 = this.f2122c;
            return (int) (f8 / Math.abs(f8));
        }

        public int f() {
            float f8 = this.f2123d;
            return (int) (f8 / Math.abs(f8));
        }

        public boolean h() {
            return this.f2128i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f2128i + ((long) this.f2130k);
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2130k = a.f((int) (currentAnimationTimeMillis - this.f2124e), 0, this.f2121b);
            this.f2129j = e(currentAnimationTimeMillis);
            this.f2128i = currentAnimationTimeMillis;
        }

        public void j(int i8) {
            this.f2121b = i8;
        }

        public void k(int i8) {
            this.f2120a = i8;
        }

        public void l(float f8, float f9) {
            this.f2122c = f8;
            this.f2123d = f9;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f2124e = currentAnimationTimeMillis;
            this.f2128i = -1L;
            this.f2125f = currentAnimationTimeMillis;
            this.f2129j = 0.5f;
            this.f2126g = 0;
            this.f2127h = 0;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f2119z) {
                if (aVar.f2117x) {
                    aVar.f2117x = false;
                    aVar.f2105a.m();
                }
                C0030a aVar2 = a.this.f2105a;
                if (aVar2.h() || !a.this.u()) {
                    a.this.f2119z = false;
                    return;
                }
                a aVar3 = a.this;
                if (aVar3.f2118y) {
                    aVar3.f2118y = false;
                    aVar3.c();
                }
                aVar2.a();
                a.this.j(aVar2.b(), aVar2.c());
                a0.k0(a.this.f2107d, this);
            }
        }
    }

    public a(View view) {
        this.f2107d = view;
        float f8 = Resources.getSystem().getDisplayMetrics().density;
        float f9 = (int) ((1575.0f * f8) + 0.5f);
        o(f9, f9);
        float f10 = (int) ((f8 * 315.0f) + 0.5f);
        p(f10, f10);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(K0);
        r(500);
        q(500);
    }

    private float d(int i8, float f8, float f9, float f10) {
        float h8 = h(this.f2109g[i8], f9, this.f2110h[i8], f8);
        int i9 = (h8 > 0.0f ? 1 : (h8 == 0.0f ? 0 : -1));
        if (i9 == 0) {
            return 0.0f;
        }
        float f11 = this.f2113m[i8];
        float f12 = this.f2114n[i8];
        float f13 = this.f2115p[i8];
        float f14 = f11 * f10;
        return i9 > 0 ? e(h8 * f14, f12, f13) : -e((-h8) * f14, f12, f13);
    }

    static float e(float f8, float f9, float f10) {
        return f8 > f10 ? f10 : f8 < f9 ? f9 : f8;
    }

    static int f(int i8, int i9, int i10) {
        return i8 > i10 ? i10 : i8 < i9 ? i9 : i8;
    }

    private float g(float f8, float f9) {
        if (f9 == 0.0f) {
            return 0.0f;
        }
        int i8 = this.f2111j;
        if (i8 == 0 || i8 == 1) {
            if (f8 < f9) {
                if (f8 >= 0.0f) {
                    return 1.0f - (f8 / f9);
                }
                if (this.f2119z && i8 == 1) {
                    return 1.0f;
                }
            }
        } else if (i8 == 2 && f8 < 0.0f) {
            return f8 / (-f9);
        }
        return 0.0f;
    }

    private float h(float f8, float f9, float f10, float f11) {
        float f12;
        float e8 = e(f8 * f9, 0.0f, f10);
        float g8 = g(f9 - f11, e8) - g(f11, e8);
        if (g8 < 0.0f) {
            f12 = -this.f2106c.getInterpolation(-g8);
        } else if (g8 <= 0.0f) {
            return 0.0f;
        } else {
            f12 = this.f2106c.getInterpolation(g8);
        }
        return e(f12, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f2117x) {
            this.f2119z = false;
        } else {
            this.f2105a.i();
        }
    }

    private void v() {
        int i8;
        if (this.f2108e == null) {
            this.f2108e = new b();
        }
        this.f2119z = true;
        this.f2117x = true;
        if (this.f2116q || (i8 = this.f2112l) <= 0) {
            this.f2108e.run();
        } else {
            a0.l0(this.f2107d, this.f2108e, i8);
        }
        this.f2116q = true;
    }

    public abstract boolean a(int i8);

    public abstract boolean b(int i8);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f2107d.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i8, int i9);

    public a k(int i8) {
        this.f2112l = i8;
        return this;
    }

    public a l(int i8) {
        this.f2111j = i8;
        return this;
    }

    public a m(boolean z7) {
        if (this.H && !z7) {
            i();
        }
        this.H = z7;
        return this;
    }

    public a n(float f8, float f9) {
        float[] fArr = this.f2110h;
        fArr[0] = f8;
        fArr[1] = f9;
        return this;
    }

    public a o(float f8, float f9) {
        float[] fArr = this.f2115p;
        fArr[0] = f8 / 1000.0f;
        fArr[1] = f9 / 1000.0f;
        return this;
    }

    /* WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L_0x0058;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.H
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L_0x001a
            if (r0 == r2) goto L_0x0016
            r3 = 2
            if (r0 == r3) goto L_0x001e
            r6 = 3
            if (r0 == r6) goto L_0x0016
            goto L_0x0058
        L_0x0016:
            r5.i()
            goto L_0x0058
        L_0x001a:
            r5.f2118y = r2
            r5.f2116q = r1
        L_0x001e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f2107d
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f2107d
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f2105a
            r7.l(r0, r6)
            boolean r6 = r5.f2119z
            if (r6 != 0) goto L_0x0058
            boolean r6 = r5.u()
            if (r6 == 0) goto L_0x0058
            r5.v()
        L_0x0058:
            boolean r6 = r5.Q
            if (r6 == 0) goto L_0x0061
            boolean r6 = r5.f2119z
            if (r6 == 0) goto L_0x0061
            r1 = 1
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f8, float f9) {
        float[] fArr = this.f2114n;
        fArr[0] = f8 / 1000.0f;
        fArr[1] = f9 / 1000.0f;
        return this;
    }

    public a q(int i8) {
        this.f2105a.j(i8);
        return this;
    }

    public a r(int i8) {
        this.f2105a.k(i8);
        return this;
    }

    public a s(float f8, float f9) {
        float[] fArr = this.f2109g;
        fArr[0] = f8;
        fArr[1] = f9;
        return this;
    }

    public a t(float f8, float f9) {
        float[] fArr = this.f2113m;
        fArr[0] = f8 / 1000.0f;
        fArr[1] = f9 / 1000.0f;
        return this;
    }

    boolean u() {
        C0030a aVar = this.f2105a;
        int f8 = aVar.f();
        int d8 = aVar.d();
        return (f8 != 0 && b(f8)) || (d8 != 0 && a(d8));
    }
}
