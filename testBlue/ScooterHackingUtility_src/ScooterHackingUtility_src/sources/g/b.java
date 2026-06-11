package g;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b extends Drawable implements Drawable.Callback {

    /* renamed from: a  reason: collision with root package name */
    private d f6570a;

    /* renamed from: c  reason: collision with root package name */
    private Rect f6571c;

    /* renamed from: d  reason: collision with root package name */
    private Drawable f6572d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f6573e;

    /* renamed from: h  reason: collision with root package name */
    private boolean f6575h;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6577l;

    /* renamed from: m  reason: collision with root package name */
    private Runnable f6578m;

    /* renamed from: n  reason: collision with root package name */
    private long f6579n;

    /* renamed from: p  reason: collision with root package name */
    private long f6580p;

    /* renamed from: q  reason: collision with root package name */
    private c f6581q;

    /* renamed from: g  reason: collision with root package name */
    private int f6574g = 255;

    /* renamed from: j  reason: collision with root package name */
    private int f6576j = -1;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* renamed from: g.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0097b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c implements Drawable.Callback {

        /* renamed from: a  reason: collision with root package name */
        private Drawable.Callback f6583a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f6583a;
            this.f6583a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f6583a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
            Drawable.Callback callback = this.f6583a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j8);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f6583a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a  reason: collision with root package name */
        final b f6584a;

        /* renamed from: b  reason: collision with root package name */
        Resources f6585b;

        /* renamed from: c  reason: collision with root package name */
        int f6586c;

        /* renamed from: d  reason: collision with root package name */
        int f6587d;

        /* renamed from: e  reason: collision with root package name */
        int f6588e;

        /* renamed from: f  reason: collision with root package name */
        SparseArray<Drawable.ConstantState> f6589f;

        /* renamed from: g  reason: collision with root package name */
        Drawable[] f6590g;

        /* renamed from: h  reason: collision with root package name */
        int f6591h;

        /* renamed from: i  reason: collision with root package name */
        boolean f6592i;

        /* renamed from: j  reason: collision with root package name */
        boolean f6593j;

        /* renamed from: k  reason: collision with root package name */
        Rect f6594k;

        /* renamed from: l  reason: collision with root package name */
        boolean f6595l;

        /* renamed from: m  reason: collision with root package name */
        boolean f6596m;

        /* renamed from: n  reason: collision with root package name */
        int f6597n;

        /* renamed from: o  reason: collision with root package name */
        int f6598o;

        /* renamed from: p  reason: collision with root package name */
        int f6599p;

        /* renamed from: q  reason: collision with root package name */
        int f6600q;

        /* renamed from: r  reason: collision with root package name */
        boolean f6601r;

        /* renamed from: s  reason: collision with root package name */
        int f6602s;

        /* renamed from: t  reason: collision with root package name */
        boolean f6603t;

        /* renamed from: u  reason: collision with root package name */
        boolean f6604u;

        /* renamed from: v  reason: collision with root package name */
        boolean f6605v;

        /* renamed from: w  reason: collision with root package name */
        boolean f6606w;

        /* renamed from: x  reason: collision with root package name */
        boolean f6607x;

        /* renamed from: y  reason: collision with root package name */
        boolean f6608y;

        /* renamed from: z  reason: collision with root package name */
        int f6609z;

        /* INFO: Access modifiers changed from: package-private */
        public d(d dVar, b bVar, Resources resources) {
            this.f6592i = false;
            this.f6595l = false;
            this.f6607x = true;
            this.A = 0;
            this.B = 0;
            this.f6584a = bVar;
            Rect rect = null;
            this.f6585b = resources != null ? resources : dVar != null ? dVar.f6585b : null;
            int f8 = b.f(resources, dVar != null ? dVar.f6586c : 0);
            this.f6586c = f8;
            if (dVar != null) {
                this.f6587d = dVar.f6587d;
                this.f6588e = dVar.f6588e;
                this.f6605v = true;
                this.f6606w = true;
                this.f6592i = dVar.f6592i;
                this.f6595l = dVar.f6595l;
                this.f6607x = dVar.f6607x;
                this.f6608y = dVar.f6608y;
                this.f6609z = dVar.f6609z;
                this.A = dVar.A;
                this.B = dVar.B;
                this.C = dVar.C;
                this.D = dVar.D;
                this.E = dVar.E;
                this.F = dVar.F;
                this.G = dVar.G;
                this.H = dVar.H;
                this.I = dVar.I;
                if (dVar.f6586c == f8) {
                    if (dVar.f6593j) {
                        this.f6594k = dVar.f6594k != null ? new Rect(dVar.f6594k) : rect;
                        this.f6593j = true;
                    }
                    if (dVar.f6596m) {
                        this.f6597n = dVar.f6597n;
                        this.f6598o = dVar.f6598o;
                        this.f6599p = dVar.f6599p;
                        this.f6600q = dVar.f6600q;
                        this.f6596m = true;
                    }
                }
                if (dVar.f6601r) {
                    this.f6602s = dVar.f6602s;
                    this.f6601r = true;
                }
                if (dVar.f6603t) {
                    this.f6604u = dVar.f6604u;
                    this.f6603t = true;
                }
                Drawable[] drawableArr = dVar.f6590g;
                this.f6590g = new Drawable[drawableArr.length];
                this.f6591h = dVar.f6591h;
                SparseArray<Drawable.ConstantState> sparseArray = dVar.f6589f;
                this.f6589f = sparseArray != null ? sparseArray.clone() : new SparseArray<>(this.f6591h);
                int i8 = this.f6591h;
                for (int i9 = 0; i9 < i8; i9++) {
                    if (drawableArr[i9] != null) {
                        Drawable.ConstantState constantState = drawableArr[i9].getConstantState();
                        if (constantState != null) {
                            this.f6589f.put(i9, constantState);
                        } else {
                            this.f6590g[i9] = drawableArr[i9];
                        }
                    }
                }
                return;
            }
            this.f6590g = new Drawable[10];
            this.f6591h = 0;
        }

        private void e() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f6589f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i8 = 0; i8 < size; i8++) {
                    this.f6590g[this.f6589f.keyAt(i8)] = s(this.f6589f.valueAt(i8).newDrawable(this.f6585b));
                }
                this.f6589f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                y.a.m(drawable, this.f6609z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f6584a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i8 = this.f6591h;
            if (i8 >= this.f6590g.length) {
                o(i8, i8 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f6584a);
            this.f6590g[i8] = drawable;
            this.f6591h++;
            this.f6588e = drawable.getChangingConfigurations() | this.f6588e;
            p();
            this.f6594k = null;
            this.f6593j = false;
            this.f6596m = false;
            this.f6605v = false;
            return i8;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i8 = this.f6591h;
                Drawable[] drawableArr = this.f6590g;
                for (int i9 = 0; i9 < i8; i9++) {
                    if (drawableArr[i9] != null && y.a.b(drawableArr[i9])) {
                        y.a.a(drawableArr[i9], theme);
                        this.f6588e |= drawableArr[i9].getChangingConfigurations();
                    }
                }
                y(C0097b.c(theme));
            }
        }

        public boolean c() {
            if (this.f6605v) {
                return this.f6606w;
            }
            e();
            this.f6605v = true;
            int i8 = this.f6591h;
            Drawable[] drawableArr = this.f6590g;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9].getConstantState() == null) {
                    this.f6606w = false;
                    return false;
                }
            }
            this.f6606w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i8 = this.f6591h;
            Drawable[] drawableArr = this.f6590g;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f6589f.get(i9);
                    if (constantState != null && C0097b.a(constantState)) {
                        return true;
                    }
                } else if (y.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f6596m = true;
            e();
            int i8 = this.f6591h;
            Drawable[] drawableArr = this.f6590g;
            this.f6598o = -1;
            this.f6597n = -1;
            this.f6600q = 0;
            this.f6599p = 0;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f6597n) {
                    this.f6597n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f6598o) {
                    this.f6598o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f6599p) {
                    this.f6599p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f6600q) {
                    this.f6600q = minimumHeight;
                }
            }
        }

        /* INFO: Access modifiers changed from: package-private */
        public final int f() {
            return this.f6590g.length;
        }

        public final Drawable g(int i8) {
            int indexOfKey;
            Drawable drawable = this.f6590g[i8];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f6589f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i8)) < 0) {
                return null;
            }
            Drawable s8 = s(this.f6589f.valueAt(indexOfKey).newDrawable(this.f6585b));
            this.f6590g[i8] = s8;
            this.f6589f.removeAt(indexOfKey);
            if (this.f6589f.size() == 0) {
                this.f6589f = null;
            }
            return s8;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f6587d | this.f6588e;
        }

        public final int h() {
            return this.f6591h;
        }

        public final int i() {
            if (!this.f6596m) {
                d();
            }
            return this.f6598o;
        }

        public final int j() {
            if (!this.f6596m) {
                d();
            }
            return this.f6600q;
        }

        public final int k() {
            if (!this.f6596m) {
                d();
            }
            return this.f6599p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f6592i) {
                return null;
            }
            Rect rect2 = this.f6594k;
            if (rect2 != null || this.f6593j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i8 = this.f6591h;
            Drawable[] drawableArr = this.f6590g;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i10 = rect3.left;
                    if (i10 > rect.left) {
                        rect.left = i10;
                    }
                    int i11 = rect3.top;
                    if (i11 > rect.top) {
                        rect.top = i11;
                    }
                    int i12 = rect3.right;
                    if (i12 > rect.right) {
                        rect.right = i12;
                    }
                    int i13 = rect3.bottom;
                    if (i13 > rect.bottom) {
                        rect.bottom = i13;
                    }
                }
            }
            this.f6593j = true;
            this.f6594k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f6596m) {
                d();
            }
            return this.f6597n;
        }

        public final int n() {
            if (this.f6601r) {
                return this.f6602s;
            }
            e();
            int i8 = this.f6591h;
            Drawable[] drawableArr = this.f6590g;
            int opacity = i8 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i9 = 1; i9 < i8; i9++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i9].getOpacity());
            }
            this.f6602s = opacity;
            this.f6601r = true;
            return opacity;
        }

        public void o(int i8, int i9) {
            Drawable[] drawableArr = new Drawable[i9];
            Drawable[] drawableArr2 = this.f6590g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i8);
            }
            this.f6590g = drawableArr;
        }

        void p() {
            this.f6601r = false;
            this.f6603t = false;
        }

        public final boolean q() {
            return this.f6595l;
        }

        abstract void r();

        public final void t(boolean z7) {
            this.f6595l = z7;
        }

        public final void u(int i8) {
            this.A = i8;
        }

        public final void v(int i8) {
            this.B = i8;
        }

        final boolean w(int i8, int i9) {
            int i10 = this.f6591h;
            Drawable[] drawableArr = this.f6590g;
            boolean z7 = false;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11] != null) {
                    z7 = Build.VERSION.SDK_INT >= 23 ? y.a.m(drawableArr[i11], i8) : false;
                    if (i11 == i9) {
                    }
                }
            }
            this.f6609z = i8;
            return z7;
        }

        public final void x(boolean z7) {
            this.f6592i = z7;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f6585b = resources;
                int f8 = b.f(resources, this.f6586c);
                int i8 = this.f6586c;
                this.f6586c = f8;
                if (i8 != f8) {
                    this.f6596m = false;
                    this.f6593j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f6581q == null) {
            this.f6581q = new c();
        }
        drawable.setCallback(this.f6581q.b(drawable.getCallback()));
        try {
            if (this.f6570a.A <= 0 && this.f6575h) {
                drawable.setAlpha(this.f6574g);
            }
            d dVar = this.f6570a;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    y.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f6570a;
                if (dVar2.I) {
                    y.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f6570a.f6607x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 23) {
                y.a.m(drawable, y.a.f(this));
            }
            if (i8 >= 19) {
                y.a.j(drawable, this.f6570a.C);
            }
            Rect rect = this.f6571c;
            if (i8 >= 21 && rect != null) {
                y.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f6581q.a());
        }
    }

    private boolean e() {
        return isAutoMirrored() && y.a.f(this) == 1;
    }

    static int f(Resources resources, int i8) {
        if (resources != null) {
            i8 = resources.getDisplayMetrics().densityDpi;
        }
        if (i8 == 0) {
            return 160;
        }
        return i8;
    }

    /* WARN: Removed duplicated region for block: B:14:0x003d  */
    /* WARN: Removed duplicated region for block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f6575h = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f6572d
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r7 = 0
            if (r3 == 0) goto L_0x0036
            long r9 = r13.f6579n
            int r11 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x0038
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0020
            int r9 = r13.f6574g
            r3.setAlpha(r9)
            goto L_0x0036
        L_0x0020:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            g.b$d r9 = r13.f6570a
            int r9 = r9.A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f6574g
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L_0x0039
        L_0x0036:
            r13.f6579n = r7
        L_0x0038:
            r3 = 0
        L_0x0039:
            android.graphics.drawable.Drawable r9 = r13.f6573e
            if (r9 == 0) goto L_0x0061
            long r10 = r13.f6580p
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 == 0) goto L_0x0063
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x004e
            r9.setVisible(r6, r6)
            r0 = 0
            r13.f6573e = r0
            goto L_0x0061
        L_0x004e:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            g.b$d r4 = r13.f6570a
            int r4 = r4.B
            int r3 = r3 / r4
            int r4 = r13.f6574g
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L_0x0064
        L_0x0061:
            r13.f6580p = r7
        L_0x0063:
            r0 = r3
        L_0x0064:
            if (r14 == 0) goto L_0x0070
            if (r0 == 0) goto L_0x0070
            java.lang.Runnable r14 = r13.f6578m
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.b.a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f6570a.b(theme);
    }

    d b() {
        throw null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f6576j;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f6570a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f6573e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Removed duplicated region for block: B:33:0x006b  */
    /* WARN: Removed duplicated region for block: B:34:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean g(int r10) {
        /*
            r9 = this;
            int r0 = r9.f6576j
            r1 = 0
            if (r10 != r0) goto L_0x0006
            return r1
        L_0x0006:
            long r2 = android.os.SystemClock.uptimeMillis()
            g.b$d r0 = r9.f6570a
            int r0 = r0.B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L_0x002e
            android.graphics.drawable.Drawable r0 = r9.f6573e
            if (r0 == 0) goto L_0x001a
            r0.setVisible(r1, r1)
        L_0x001a:
            android.graphics.drawable.Drawable r0 = r9.f6572d
            if (r0 == 0) goto L_0x0029
            r9.f6573e = r0
            g.b$d r0 = r9.f6570a
            int r0 = r0.B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f6580p = r0
            goto L_0x0035
        L_0x0029:
            r9.f6573e = r4
            r9.f6580p = r5
            goto L_0x0035
        L_0x002e:
            android.graphics.drawable.Drawable r0 = r9.f6572d
            if (r0 == 0) goto L_0x0035
            r0.setVisible(r1, r1)
        L_0x0035:
            if (r10 < 0) goto L_0x0055
            g.b$d r0 = r9.f6570a
            int r1 = r0.f6591h
            if (r10 >= r1) goto L_0x0055
            android.graphics.drawable.Drawable r0 = r0.g(r10)
            r9.f6572d = r0
            r9.f6576j = r10
            if (r0 == 0) goto L_0x005a
            g.b$d r10 = r9.f6570a
            int r10 = r10.A
            if (r10 <= 0) goto L_0x0051
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f6579n = r2
        L_0x0051:
            r9.d(r0)
            goto L_0x005a
        L_0x0055:
            r9.f6572d = r4
            r10 = -1
            r9.f6576j = r10
        L_0x005a:
            long r0 = r9.f6579n
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0067
            long r0 = r9.f6580p
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x0079
        L_0x0067:
            java.lang.Runnable r0 = r9.f6578m
            if (r0 != 0) goto L_0x0073
            g.b$a r0 = new g.b$a
            r0.<init>()
            r9.f6578m = r0
            goto L_0x0076
        L_0x0073:
            r9.unscheduleSelf(r0)
        L_0x0076:
            r9.a(r10)
        L_0x0079:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: g.b.g(int):boolean");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6574g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f6570a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f6570a.c()) {
            return null;
        }
        this.f6570a.f6587d = getChangingConfigurations();
        return this.f6570a;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f6572d;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f6571c;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f6570a.q()) {
            return this.f6570a.i();
        }
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f6570a.q()) {
            return this.f6570a.m();
        }
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f6570a.q()) {
            return this.f6570a.j();
        }
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f6570a.q()) {
            return this.f6570a.k();
        }
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f6572d;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f6570a.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            C0097b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean z7;
        Rect l8 = this.f6570a.l();
        if (l8 != null) {
            rect.set(l8);
            z7 = (l8.right | ((l8.left | l8.top) | l8.bottom)) != 0;
        } else {
            Drawable drawable = this.f6572d;
            z7 = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i8 = rect.left;
            rect.left = rect.right;
            rect.right = i8;
        }
        return z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(d dVar) {
        this.f6570a = dVar;
        int i8 = this.f6576j;
        if (i8 >= 0) {
            Drawable g8 = dVar.g(i8);
            this.f6572d = g8;
            if (g8 != null) {
                d(g8);
            }
        }
        this.f6573e = null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void i(Resources resources) {
        this.f6570a.y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f6570a;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable == this.f6572d && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f6570a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        Drawable drawable = this.f6573e;
        boolean z7 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f6573e = null;
            z7 = true;
        } else {
            z7 = false;
        }
        Drawable drawable2 = this.f6572d;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f6575h) {
                this.f6572d.setAlpha(this.f6574g);
            }
        }
        if (this.f6580p != 0) {
            this.f6580p = 0L;
            z7 = true;
        }
        if (this.f6579n != 0) {
            this.f6579n = 0L;
        }
        if (z7) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f6577l && super.mutate() == this) {
            d b8 = b();
            b8.r();
            h(b8);
            this.f6577l = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f6573e;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f6572d;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        return this.f6570a.w(i8, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        Drawable drawable = this.f6573e;
        if (drawable != null) {
            return drawable.setLevel(i8);
        }
        Drawable drawable2 = this.f6572d;
        if (drawable2 != null) {
            return drawable2.setLevel(i8);
        }
        return false;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f6573e;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f6572d;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        if (drawable == this.f6572d && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (!this.f6575h || this.f6574g != i8) {
            this.f6575h = true;
            this.f6574g = i8;
            Drawable drawable = this.f6572d;
            if (drawable == null) {
                return;
            }
            if (this.f6579n == 0) {
                drawable.setAlpha(i8);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z7) {
        d dVar = this.f6570a;
        if (dVar.C != z7) {
            dVar.C = z7;
            Drawable drawable = this.f6572d;
            if (drawable != null) {
                y.a.j(drawable, z7);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f6570a;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f6572d;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z7) {
        d dVar = this.f6570a;
        if (dVar.f6607x != z7) {
            dVar.f6607x = z7;
            Drawable drawable = this.f6572d;
            if (drawable != null) {
                drawable.setDither(z7);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f8, float f9) {
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            y.a.k(drawable, f8, f9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i8, int i9, int i10, int i11) {
        Rect rect = this.f6571c;
        if (rect == null) {
            this.f6571c = new Rect(i8, i9, i10, i11);
        } else {
            rect.set(i8, i9, i10, i11);
        }
        Drawable drawable = this.f6572d;
        if (drawable != null) {
            y.a.l(drawable, i8, i9, i10, i11);
        }
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f6570a;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            y.a.o(this.f6572d, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f6570a;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            y.a.p(this.f6572d, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        boolean visible = super.setVisible(z7, z8);
        Drawable drawable = this.f6573e;
        if (drawable != null) {
            drawable.setVisible(z7, z8);
        }
        Drawable drawable2 = this.f6572d;
        if (drawable2 != null) {
            drawable2.setVisible(z7, z8);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f6572d && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }
}
