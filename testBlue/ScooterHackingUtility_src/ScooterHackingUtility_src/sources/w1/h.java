package w1;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import w1.m;
import w1.n;
import w1.o;

/* loaded from: classes.dex */
public class h extends Drawable implements y.b, p {
    private static final String Q0 = h.class.getSimpleName();
    private static final Paint R0;
    private final v1.a H;
    private final n K0;
    private PorterDuffColorFilter L0;
    private PorterDuffColorFilter M0;
    private int N0;
    private final RectF O0;
    private boolean P0;
    private final n.b Q;

    /* renamed from: a  reason: collision with root package name */
    private c f10889a;

    /* renamed from: c  reason: collision with root package name */
    private final o.g[] f10890c;

    /* renamed from: d  reason: collision with root package name */
    private final o.g[] f10891d;

    /* renamed from: e  reason: collision with root package name */
    private final BitSet f10892e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10893g;

    /* renamed from: h  reason: collision with root package name */
    private final Matrix f10894h;

    /* renamed from: j  reason: collision with root package name */
    private final Path f10895j;

    /* renamed from: l  reason: collision with root package name */
    private final Path f10896l;

    /* renamed from: m  reason: collision with root package name */
    private final RectF f10897m;

    /* renamed from: n  reason: collision with root package name */
    private final RectF f10898n;

    /* renamed from: p  reason: collision with root package name */
    private final Region f10899p;

    /* renamed from: q  reason: collision with root package name */
    private final Region f10900q;

    /* renamed from: x  reason: collision with root package name */
    private m f10901x;

    /* renamed from: y  reason: collision with root package name */
    private final Paint f10902y;

    /* renamed from: z  reason: collision with root package name */
    private final Paint f10903z;

    /* loaded from: classes.dex */
    class a implements n.b {
        a() {
        }

        @Override // w1.n.b
        public void a(o oVar, Matrix matrix, int i8) {
            h.this.f10892e.set(i8 + 4, oVar.e());
            h.this.f10891d[i8] = oVar.f(matrix);
        }

        @Override // w1.n.b
        public void b(o oVar, Matrix matrix, int i8) {
            h.this.f10892e.set(i8, oVar.e());
            h.this.f10890c[i8] = oVar.f(matrix);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements m.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f10905a;

        b(float f8) {
            this.f10905a = f8;
        }

        @Override // w1.m.c
        public c a(c cVar) {
            return cVar instanceof k ? cVar : new b(this.f10905a, cVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        public m f10907a;

        /* renamed from: b  reason: collision with root package name */
        public o1.a f10908b;

        /* renamed from: c  reason: collision with root package name */
        public ColorFilter f10909c;

        /* renamed from: d  reason: collision with root package name */
        public ColorStateList f10910d;

        /* renamed from: e  reason: collision with root package name */
        public ColorStateList f10911e;

        /* renamed from: f  reason: collision with root package name */
        public ColorStateList f10912f;

        /* renamed from: g  reason: collision with root package name */
        public ColorStateList f10913g;

        /* renamed from: h  reason: collision with root package name */
        public PorterDuff.Mode f10914h;

        /* renamed from: i  reason: collision with root package name */
        public Rect f10915i;

        /* renamed from: j  reason: collision with root package name */
        public float f10916j;

        /* renamed from: k  reason: collision with root package name */
        public float f10917k;

        /* renamed from: l  reason: collision with root package name */
        public float f10918l;

        /* renamed from: m  reason: collision with root package name */
        public int f10919m;

        /* renamed from: n  reason: collision with root package name */
        public float f10920n;

        /* renamed from: o  reason: collision with root package name */
        public float f10921o;

        /* renamed from: p  reason: collision with root package name */
        public float f10922p;

        /* renamed from: q  reason: collision with root package name */
        public int f10923q;

        /* renamed from: r  reason: collision with root package name */
        public int f10924r;

        /* renamed from: s  reason: collision with root package name */
        public int f10925s;

        /* renamed from: t  reason: collision with root package name */
        public int f10926t;

        /* renamed from: u  reason: collision with root package name */
        public boolean f10927u;

        /* renamed from: v  reason: collision with root package name */
        public Paint.Style f10928v;

        public c(c cVar) {
            this.f10910d = null;
            this.f10911e = null;
            this.f10912f = null;
            this.f10913g = null;
            this.f10914h = PorterDuff.Mode.SRC_IN;
            this.f10915i = null;
            this.f10916j = 1.0f;
            this.f10917k = 1.0f;
            this.f10919m = 255;
            this.f10920n = 0.0f;
            this.f10921o = 0.0f;
            this.f10922p = 0.0f;
            this.f10923q = 0;
            this.f10924r = 0;
            this.f10925s = 0;
            this.f10926t = 0;
            this.f10927u = false;
            this.f10928v = Paint.Style.FILL_AND_STROKE;
            this.f10907a = cVar.f10907a;
            this.f10908b = cVar.f10908b;
            this.f10918l = cVar.f10918l;
            this.f10909c = cVar.f10909c;
            this.f10910d = cVar.f10910d;
            this.f10911e = cVar.f10911e;
            this.f10914h = cVar.f10914h;
            this.f10913g = cVar.f10913g;
            this.f10919m = cVar.f10919m;
            this.f10916j = cVar.f10916j;
            this.f10925s = cVar.f10925s;
            this.f10923q = cVar.f10923q;
            this.f10927u = cVar.f10927u;
            this.f10917k = cVar.f10917k;
            this.f10920n = cVar.f10920n;
            this.f10921o = cVar.f10921o;
            this.f10922p = cVar.f10922p;
            this.f10924r = cVar.f10924r;
            this.f10926t = cVar.f10926t;
            this.f10912f = cVar.f10912f;
            this.f10928v = cVar.f10928v;
            if (cVar.f10915i != null) {
                this.f10915i = new Rect(cVar.f10915i);
            }
        }

        public c(m mVar, o1.a aVar) {
            this.f10910d = null;
            this.f10911e = null;
            this.f10912f = null;
            this.f10913g = null;
            this.f10914h = PorterDuff.Mode.SRC_IN;
            this.f10915i = null;
            this.f10916j = 1.0f;
            this.f10917k = 1.0f;
            this.f10919m = 255;
            this.f10920n = 0.0f;
            this.f10921o = 0.0f;
            this.f10922p = 0.0f;
            this.f10923q = 0;
            this.f10924r = 0;
            this.f10925s = 0;
            this.f10926t = 0;
            this.f10927u = false;
            this.f10928v = Paint.Style.FILL_AND_STROKE;
            this.f10907a = mVar;
            this.f10908b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVar = new h(this, null);
            hVar.f10893g = true;
            return hVar;
        }
    }

    static {
        Paint paint = new Paint(1);
        R0 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public h() {
        this(new m());
    }

    public h(Context context, AttributeSet attributeSet, int i8, int i9) {
        this(m.e(context, attributeSet, i8, i9).m());
    }

    private h(c cVar) {
        this.f10890c = new o.g[4];
        this.f10891d = new o.g[4];
        this.f10892e = new BitSet(8);
        this.f10894h = new Matrix();
        this.f10895j = new Path();
        this.f10896l = new Path();
        this.f10897m = new RectF();
        this.f10898n = new RectF();
        this.f10899p = new Region();
        this.f10900q = new Region();
        Paint paint = new Paint(1);
        this.f10902y = paint;
        Paint paint2 = new Paint(1);
        this.f10903z = paint2;
        this.H = new v1.a();
        this.K0 = Looper.getMainLooper().getThread() == Thread.currentThread() ? n.k() : new n();
        this.O0 = new RectF();
        this.P0 = true;
        this.f10889a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        o0();
        n0(getState());
        this.Q = new a();
    }

    /* synthetic */ h(c cVar, a aVar) {
        this(cVar);
    }

    public h(m mVar) {
        this(new c(mVar, null));
    }

    private float G() {
        if (P()) {
            return this.f10903z.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean N() {
        c cVar = this.f10889a;
        int i8 = cVar.f10923q;
        return i8 != 1 && cVar.f10924r > 0 && (i8 == 2 || X());
    }

    private boolean O() {
        Paint.Style style = this.f10889a.f10928v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean P() {
        Paint.Style style = this.f10889a.f10928v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f10903z.getStrokeWidth() > 0.0f;
    }

    private void R() {
        super.invalidateSelf();
    }

    private void U(Canvas canvas) {
        if (N()) {
            canvas.save();
            W(canvas);
            if (!this.P0) {
                n(canvas);
            } else {
                int width = (int) (this.O0.width() - getBounds().width());
                int height = (int) (this.O0.height() - getBounds().height());
                if (width < 0 || height < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap createBitmap = Bitmap.createBitmap(((int) this.O0.width()) + (this.f10889a.f10924r * 2) + width, ((int) this.O0.height()) + (this.f10889a.f10924r * 2) + height, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f8 = (getBounds().left - this.f10889a.f10924r) - width;
                float f9 = (getBounds().top - this.f10889a.f10924r) - height;
                canvas2.translate(-f8, -f9);
                n(canvas2);
                canvas.drawBitmap(createBitmap, f8, f9, (Paint) null);
                createBitmap.recycle();
            }
            canvas.restore();
        }
    }

    private static int V(int i8, int i9) {
        return (i8 * (i9 + (i9 >>> 7))) >>> 8;
    }

    private void W(Canvas canvas) {
        int B = B();
        int C = C();
        if (Build.VERSION.SDK_INT < 21 && this.P0) {
            Rect clipBounds = canvas.getClipBounds();
            int i8 = this.f10889a.f10924r;
            clipBounds.inset(-i8, -i8);
            clipBounds.offset(B, C);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(B, C);
    }

    private PorterDuffColorFilter f(Paint paint, boolean z7) {
        if (!z7) {
            return null;
        }
        int color = paint.getColor();
        int l8 = l(color);
        this.N0 = l8;
        if (l8 != color) {
            return new PorterDuffColorFilter(l8, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f10889a.f10916j != 1.0f) {
            this.f10894h.reset();
            Matrix matrix = this.f10894h;
            float f8 = this.f10889a.f10916j;
            matrix.setScale(f8, f8, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f10894h);
        }
        path.computeBounds(this.O0, true);
    }

    private void i() {
        m y7 = E().y(new b(-G()));
        this.f10901x = y7;
        this.K0.d(y7, this.f10889a.f10917k, v(), this.f10896l);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z7) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z7) {
            colorForState = l(colorForState);
        }
        this.N0 = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z7) {
        return (colorStateList == null || mode == null) ? f(paint, z7) : j(colorStateList, mode, z7);
    }

    public static h m(Context context, float f8) {
        int b8 = l1.a.b(context, e1.b.o_res_0x7f0400fb, h.class.getSimpleName());
        h hVar = new h();
        hVar.Q(context);
        hVar.b0(ColorStateList.valueOf(b8));
        hVar.a0(f8);
        return hVar;
    }

    private void n(Canvas canvas) {
        if (this.f10892e.cardinality() > 0) {
            Log.w(Q0, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f10889a.f10925s != 0) {
            canvas.drawPath(this.f10895j, this.H.c());
        }
        for (int i8 = 0; i8 < 4; i8++) {
            this.f10890c[i8].b(this.H, this.f10889a.f10924r, canvas);
            this.f10891d[i8].b(this.H, this.f10889a.f10924r, canvas);
        }
        if (this.P0) {
            int B = B();
            int C = C();
            canvas.translate(-B, -C);
            canvas.drawPath(this.f10895j, R0);
            canvas.translate(B, C);
        }
    }

    private boolean n0(int[] iArr) {
        boolean z7;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f10889a.f10910d == null || color2 == (colorForState2 = this.f10889a.f10910d.getColorForState(iArr, (color2 = this.f10902y.getColor())))) {
            z7 = false;
        } else {
            this.f10902y.setColor(colorForState2);
            z7 = true;
        }
        if (this.f10889a.f10911e == null || color == (colorForState = this.f10889a.f10911e.getColorForState(iArr, (color = this.f10903z.getColor())))) {
            return z7;
        }
        this.f10903z.setColor(colorForState);
        return true;
    }

    private void o(Canvas canvas) {
        q(canvas, this.f10902y, this.f10895j, this.f10889a.f10907a, u());
    }

    private boolean o0() {
        PorterDuffColorFilter porterDuffColorFilter = this.L0;
        PorterDuffColorFilter porterDuffColorFilter2 = this.M0;
        c cVar = this.f10889a;
        this.L0 = k(cVar.f10913g, cVar.f10914h, this.f10902y, true);
        c cVar2 = this.f10889a;
        this.M0 = k(cVar2.f10912f, cVar2.f10914h, this.f10903z, false);
        c cVar3 = this.f10889a;
        if (cVar3.f10927u) {
            this.H.d(cVar3.f10913g.getColorForState(getState(), 0));
        }
        return !e0.c.a(porterDuffColorFilter, this.L0) || !e0.c.a(porterDuffColorFilter2, this.M0);
    }

    private void p0() {
        float M = M();
        this.f10889a.f10924r = (int) Math.ceil(0.75f * M);
        this.f10889a.f10925s = (int) Math.ceil(M * 0.25f);
        o0();
        R();
    }

    private void q(Canvas canvas, Paint paint, Path path, m mVar, RectF rectF) {
        if (mVar.u(rectF)) {
            float a8 = mVar.t().a(rectF) * this.f10889a.f10917k;
            canvas.drawRoundRect(rectF, a8, a8, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    private RectF v() {
        this.f10898n.set(u());
        float G = G();
        this.f10898n.inset(G, G);
        return this.f10898n;
    }

    public int A() {
        return this.N0;
    }

    public int B() {
        c cVar = this.f10889a;
        return (int) (cVar.f10925s * Math.sin(Math.toRadians(cVar.f10926t)));
    }

    public int C() {
        c cVar = this.f10889a;
        return (int) (cVar.f10925s * Math.cos(Math.toRadians(cVar.f10926t)));
    }

    public int D() {
        return this.f10889a.f10924r;
    }

    public m E() {
        return this.f10889a.f10907a;
    }

    public ColorStateList F() {
        return this.f10889a.f10911e;
    }

    public float H() {
        return this.f10889a.f10918l;
    }

    public ColorStateList I() {
        return this.f10889a.f10913g;
    }

    public float J() {
        return this.f10889a.f10907a.r().a(u());
    }

    public float K() {
        return this.f10889a.f10907a.t().a(u());
    }

    public float L() {
        return this.f10889a.f10922p;
    }

    public float M() {
        return w() + L();
    }

    public void Q(Context context) {
        this.f10889a.f10908b = new o1.a(context);
        p0();
    }

    public boolean S() {
        o1.a aVar = this.f10889a.f10908b;
        return aVar != null && aVar.d();
    }

    public boolean T() {
        return this.f10889a.f10907a.u(u());
    }

    public boolean X() {
        int i8 = Build.VERSION.SDK_INT;
        return i8 < 21 || (!T() && !this.f10895j.isConvex() && i8 < 29);
    }

    public void Y(float f8) {
        setShapeAppearanceModel(this.f10889a.f10907a.w(f8));
    }

    public void Z(c cVar) {
        setShapeAppearanceModel(this.f10889a.f10907a.x(cVar));
    }

    public void a0(float f8) {
        c cVar = this.f10889a;
        if (cVar.f10921o != f8) {
            cVar.f10921o = f8;
            p0();
        }
    }

    public void b0(ColorStateList colorStateList) {
        c cVar = this.f10889a;
        if (cVar.f10910d != colorStateList) {
            cVar.f10910d = colorStateList;
            onStateChange(getState());
        }
    }

    public void c0(float f8) {
        c cVar = this.f10889a;
        if (cVar.f10917k != f8) {
            cVar.f10917k = f8;
            this.f10893g = true;
            invalidateSelf();
        }
    }

    public void d0(int i8, int i9, int i10, int i11) {
        c cVar = this.f10889a;
        if (cVar.f10915i == null) {
            cVar.f10915i = new Rect();
        }
        this.f10889a.f10915i.set(i8, i9, i10, i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f10902y.setColorFilter(this.L0);
        int alpha = this.f10902y.getAlpha();
        this.f10902y.setAlpha(V(alpha, this.f10889a.f10919m));
        this.f10903z.setColorFilter(this.M0);
        this.f10903z.setStrokeWidth(this.f10889a.f10918l);
        int alpha2 = this.f10903z.getAlpha();
        this.f10903z.setAlpha(V(alpha2, this.f10889a.f10919m));
        if (this.f10893g) {
            i();
            g(u(), this.f10895j);
            this.f10893g = false;
        }
        U(canvas);
        if (O()) {
            o(canvas);
        }
        if (P()) {
            r(canvas);
        }
        this.f10902y.setAlpha(alpha);
        this.f10903z.setAlpha(alpha2);
    }

    public void e0(float f8) {
        c cVar = this.f10889a;
        if (cVar.f10920n != f8) {
            cVar.f10920n = f8;
            p0();
        }
    }

    public void f0(boolean z7) {
        this.P0 = z7;
    }

    public void g0(int i8) {
        this.H.d(i8);
        this.f10889a.f10927u = false;
        R();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10889a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f10889a.f10923q != 2) {
            if (T()) {
                outline.setRoundRect(getBounds(), J() * this.f10889a.f10917k);
                return;
            }
            g(u(), this.f10895j);
            if (this.f10895j.isConvex() || Build.VERSION.SDK_INT >= 29) {
                try {
                    outline.setConvexPath(this.f10895j);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f10889a.f10915i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f10899p.set(getBounds());
        g(u(), this.f10895j);
        this.f10900q.setPath(this.f10895j, this.f10899p);
        this.f10899p.op(this.f10900q, Region.Op.DIFFERENCE);
        return this.f10899p;
    }

    /* INFO: Access modifiers changed from: protected */
    public final void h(RectF rectF, Path path) {
        n nVar = this.K0;
        c cVar = this.f10889a;
        nVar.e(cVar.f10907a, cVar.f10917k, rectF, this.Q, path);
    }

    public void h0(int i8) {
        c cVar = this.f10889a;
        if (cVar.f10926t != i8) {
            cVar.f10926t = i8;
            R();
        }
    }

    public void i0(int i8) {
        c cVar = this.f10889a;
        if (cVar.f10923q != i8) {
            cVar.f10923q = i8;
            R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f10893g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f10889a.f10913g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f10889a.f10912f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f10889a.f10911e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f10889a.f10910d) != null && colorStateList4.isStateful())));
    }

    public void j0(float f8, int i8) {
        m0(f8);
        l0(ColorStateList.valueOf(i8));
    }

    public void k0(float f8, ColorStateList colorStateList) {
        m0(f8);
        l0(colorStateList);
    }

    /* INFO: Access modifiers changed from: protected */
    public int l(int i8) {
        float M = M() + z();
        o1.a aVar = this.f10889a.f10908b;
        return aVar != null ? aVar.c(i8, M) : i8;
    }

    public void l0(ColorStateList colorStateList) {
        c cVar = this.f10889a;
        if (cVar.f10911e != colorStateList) {
            cVar.f10911e = colorStateList;
            onStateChange(getState());
        }
    }

    public void m0(float f8) {
        this.f10889a.f10918l = f8;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f10889a = new c(this.f10889a);
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f10893g = true;
        super.onBoundsChange(rect);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h.b
    public boolean onStateChange(int[] iArr) {
        boolean z7 = n0(iArr) || o0();
        if (z7) {
            invalidateSelf();
        }
        return z7;
    }

    /* INFO: Access modifiers changed from: protected */
    public void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f10889a.f10907a, rectF);
    }

    /* INFO: Access modifiers changed from: protected */
    public void r(Canvas canvas) {
        q(canvas, this.f10903z, this.f10896l, this.f10901x, v());
    }

    public float s() {
        return this.f10889a.f10907a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        c cVar = this.f10889a;
        if (cVar.f10919m != i8) {
            cVar.f10919m = i8;
            R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10889a.f10909c = colorFilter;
        R();
    }

    @Override // w1.p
    public void setShapeAppearanceModel(m mVar) {
        this.f10889a.f10907a = mVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTint(int i8) {
        setTintList(ColorStateList.valueOf(i8));
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintList(ColorStateList colorStateList) {
        this.f10889a.f10913g = colorStateList;
        o0();
        R();
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f10889a;
        if (cVar.f10914h != mode) {
            cVar.f10914h = mode;
            o0();
            R();
        }
    }

    public float t() {
        return this.f10889a.f10907a.l().a(u());
    }

    /* INFO: Access modifiers changed from: protected */
    public RectF u() {
        this.f10897m.set(getBounds());
        return this.f10897m;
    }

    public float w() {
        return this.f10889a.f10921o;
    }

    public ColorStateList x() {
        return this.f10889a.f10910d;
    }

    public float y() {
        return this.f10889a.f10917k;
    }

    public float z() {
        return this.f10889a.f10920n;
    }
}
