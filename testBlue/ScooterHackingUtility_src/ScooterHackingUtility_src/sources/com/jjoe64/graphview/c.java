package com.jjoe64.graphview;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.TypedValue;
import com.jjoe64.graphview.h;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private final GraphView f5302b;

    /* renamed from: c  reason: collision with root package name */
    private Map<Integer, Double> f5303c;

    /* renamed from: d  reason: collision with root package name */
    private Map<Integer, Double> f5304d;

    /* renamed from: e  reason: collision with root package name */
    private Map<Integer, Double> f5305e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f5306f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f5307g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f5308h;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f5309i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f5310j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f5311k;

    /* renamed from: l  reason: collision with root package name */
    private Integer f5312l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f5313m;

    /* renamed from: n  reason: collision with root package name */
    private Integer f5314n;

    /* renamed from: o  reason: collision with root package name */
    private Integer f5315o;

    /* renamed from: p  reason: collision with root package name */
    private Integer f5316p;

    /* renamed from: q  reason: collision with root package name */
    private Integer f5317q;

    /* renamed from: r  reason: collision with root package name */
    private d f5318r;

    /* renamed from: s  reason: collision with root package name */
    private String f5319s;

    /* renamed from: t  reason: collision with root package name */
    private String f5320t;

    /* renamed from: a  reason: collision with root package name */
    protected C0078c f5301a = new C0078c();

    /* renamed from: u  reason: collision with root package name */
    private int f5321u = 5;

    /* renamed from: v  reason: collision with root package name */
    private int f5322v = 5;

    /* renamed from: x  reason: collision with root package name */
    private boolean f5324x = true;

    /* renamed from: w  reason: collision with root package name */
    private boolean f5323w = true;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5325a;

        static {
            int[] iArr = new int[d.values().length];
            f5325a = iArr;
            try {
                iArr[d.MID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5325a[d.ABOVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5325a[d.BELOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        BOTH,
        VERTICAL,
        HORIZONTAL,
        NONE;

        public boolean a() {
            return this == BOTH || (this == HORIZONTAL && this != NONE);
        }

        public boolean c() {
            return this == BOTH || (this == VERTICAL && this != NONE);
        }
    }

    /* renamed from: com.jjoe64.graphview.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0078c {

        /* renamed from: a  reason: collision with root package name */
        public float f5331a;

        /* renamed from: b  reason: collision with root package name */
        public Paint.Align f5332b;

        /* renamed from: c  reason: collision with root package name */
        public Paint.Align f5333c;

        /* renamed from: d  reason: collision with root package name */
        public int f5334d;

        /* renamed from: e  reason: collision with root package name */
        public int f5335e;

        /* renamed from: f  reason: collision with root package name */
        public int f5336f;

        /* renamed from: g  reason: collision with root package name */
        public int f5337g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f5338h;

        /* renamed from: i  reason: collision with root package name */
        public int f5339i;

        /* renamed from: j  reason: collision with root package name */
        public float f5340j;

        /* renamed from: k  reason: collision with root package name */
        public int f5341k;

        /* renamed from: l  reason: collision with root package name */
        public float f5342l;

        /* renamed from: m  reason: collision with root package name */
        public int f5343m;

        /* renamed from: n  reason: collision with root package name */
        public float f5344n;

        /* renamed from: o  reason: collision with root package name */
        boolean f5345o;

        /* renamed from: p  reason: collision with root package name */
        boolean f5346p;

        /* renamed from: q  reason: collision with root package name */
        b f5347q;

        /* renamed from: r  reason: collision with root package name */
        int f5348r;

        /* renamed from: s  reason: collision with root package name */
        d f5349s = d.MID;

        public C0078c() {
        }
    }

    /* loaded from: classes.dex */
    public enum d {
        ABOVE,
        MID,
        BELOW
    }

    public c(GraphView graphView) {
        this.f5302b = graphView;
        O(new b());
        M();
    }

    public int A() {
        String str = this.f5320t;
        if (str == null || str.length() <= 0) {
            return 0;
        }
        return (int) z();
    }

    public Paint.Align B() {
        return this.f5301a.f5332b;
    }

    public int C() {
        return this.f5301a.f5334d;
    }

    public Paint.Align D() {
        return this.f5301a.f5333c;
    }

    public int E() {
        return this.f5301a.f5335e;
    }

    /* WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
        if (r10 < 10.0d) goto L_0x0059;
     */
    /* WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
        if (r10 < 15.0d) goto L_0x0059;
     */
    /* WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
        r10 = 10.0d;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected double F(double r10, boolean r12) {
        /*
            r9 = this;
            r0 = 0
        L_0x0001:
            double r1 = java.lang.Math.abs(r10)
            r3 = 4621819117588971520(0x4024000000000000, double:10.0)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x000f
            double r10 = r10 / r3
            int r0 = r0 + 1
            goto L_0x0001
        L_0x000f:
            double r1 = java.lang.Math.abs(r10)
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 >= 0) goto L_0x001e
            double r10 = r10 * r3
            int r0 = r0 + (-1)
            goto L_0x000f
        L_0x001e:
            r1 = 4617315517961601024(0x4014000000000000, double:5.0)
            r7 = 4611686018427387904(0x4000000000000000, double:2.0)
            if (r12 == 0) goto L_0x0038
            int r12 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r12 != 0) goto L_0x0029
            goto L_0x005a
        L_0x0029:
            int r12 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r12 > 0) goto L_0x002e
            goto L_0x0046
        L_0x002e:
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L_0x0033
            goto L_0x0051
        L_0x0033:
            int r12 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r12 >= 0) goto L_0x005a
            goto L_0x0059
        L_0x0038:
            int r12 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r12 != 0) goto L_0x003d
            goto L_0x005a
        L_0x003d:
            r5 = 4617202927970916762(0x401399999999999a, double:4.9)
            int r12 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r12 > 0) goto L_0x0048
        L_0x0046:
            r10 = r7
            goto L_0x005a
        L_0x0048:
            r5 = 4621762822593629389(0x4023cccccccccccd, double:9.9)
            int r12 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r12 > 0) goto L_0x0053
        L_0x0051:
            r10 = r1
            goto L_0x005a
        L_0x0053:
            r1 = 4624633867356078080(0x402e000000000000, double:15.0)
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 >= 0) goto L_0x005a
        L_0x0059:
            r10 = r3
        L_0x005a:
            double r0 = (double) r0
            double r0 = java.lang.Math.pow(r3, r0)
            double r10 = r10 * r0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jjoe64.graphview.c.F(double, boolean):double");
    }

    public void G(boolean z7, boolean z8) {
        if (!z8) {
            this.f5309i = false;
        }
        if (!z7) {
            if (!this.f5311k) {
                this.f5310j = null;
            }
            this.f5312l = null;
            this.f5314n = null;
            this.f5315o = null;
        }
    }

    public boolean H() {
        return this.f5301a.f5345o;
    }

    public boolean I() {
        return this.f5324x;
    }

    public boolean J() {
        return this.f5323w;
    }

    public boolean K() {
        return this.f5301a.f5346p;
    }

    public void L() {
        Paint paint = new Paint();
        this.f5306f = paint;
        paint.setColor(this.f5301a.f5337g);
        this.f5306f.setStrokeWidth(0.0f);
        Paint paint2 = new Paint();
        this.f5307g = paint2;
        paint2.setTextSize(x());
        this.f5307g.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f5308h = paint3;
        paint3.setTextSize(x());
        this.f5308h.setTextAlign(Paint.Align.CENTER);
    }

    public void M() {
        int i8;
        TypedValue typedValue = new TypedValue();
        this.f5302b.getContext().getTheme().resolveAttribute(16842818, typedValue, true);
        int i9 = -7829368;
        int i10 = -16777216;
        int i11 = 20;
        try {
            TypedArray obtainStyledAttributes = this.f5302b.getContext().obtainStyledAttributes(typedValue.data, new int[]{16842806, 16842808, 16842901, 16843327});
            i10 = obtainStyledAttributes.getColor(0, -16777216);
            i9 = obtainStyledAttributes.getColor(1, -7829368);
            i11 = obtainStyledAttributes.getDimensionPixelSize(2, 20);
            i8 = obtainStyledAttributes.getDimensionPixelSize(3, 20);
            obtainStyledAttributes.recycle();
        } catch (Exception unused) {
            i8 = 20;
        }
        C0078c cVar = this.f5301a;
        cVar.f5334d = i10;
        cVar.f5335e = i10;
        cVar.f5336f = i10;
        cVar.f5337g = i9;
        float f8 = i11;
        cVar.f5331a = f8;
        cVar.f5339i = i8;
        cVar.f5348r = ((int) f8) / 5;
        cVar.f5332b = Paint.Align.RIGHT;
        cVar.f5333c = Paint.Align.LEFT;
        cVar.f5338h = true;
        cVar.f5341k = i10;
        cVar.f5343m = i10;
        cVar.f5340j = f8;
        cVar.f5342l = f8;
        cVar.f5345o = true;
        cVar.f5346p = true;
        cVar.f5344n = 0.0f;
        cVar.f5347q = b.BOTH;
        L();
    }

    public void N(int i8) {
        this.f5301a.f5337g = i8;
        L();
    }

    public void O(d dVar) {
        this.f5318r = dVar;
        dVar.a(this.f5302b.getViewport());
    }

    protected boolean a(boolean z7) {
        double d8;
        if (this.f5310j == null) {
            return false;
        }
        double s8 = this.f5302b.getViewport().s(false);
        double q8 = this.f5302b.getViewport().q(false);
        if (s8 == q8) {
            return false;
        }
        int i8 = this.f5322v;
        double d9 = i8 - 1;
        double round = Math.round(((q8 - s8) / d9) * 1000000.0d) / 1000000.0d;
        if (round == 0.0d) {
            round = 1.0E-7d;
            q8 = (d9 * 1.0E-7d) + s8;
        }
        if (I()) {
            round = F(round, false);
        } else {
            Map<Integer, Double> map = this.f5305e;
            if (map != null && map.size() > 1) {
                Iterator<Double> it = this.f5305e.values().iterator();
                double d10 = 0.0d;
                int i9 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        d8 = 0.0d;
                        break;
                    }
                    Double next = it.next();
                    if (i9 != 0) {
                        d8 = next.doubleValue();
                        break;
                    }
                    d10 = next.doubleValue();
                    i9++;
                }
                double d11 = d8 - d10;
                if (d11 > 0.0d) {
                    round = d11 > round ? d11 / 2.0d : d11 < round ? 2.0d * d11 : Double.NaN;
                    double d12 = q8 - s8;
                    int i10 = (int) (d12 / d11);
                    int i11 = (int) (d12 / round);
                    boolean z8 = i10 > i8 || i11 > i8 || i11 > i10;
                    if (round == Double.NaN || !z8 || i11 > i8) {
                        round = d11;
                    }
                }
            }
        }
        double u8 = this.f5302b.getViewport().u();
        double floor = (Math.floor((s8 - u8) / round) * round) + u8;
        if (z7) {
            this.f5302b.getViewport().C(floor);
            this.f5302b.getViewport().A((d9 * round) + floor);
            this.f5302b.getViewport().f5413x = h.c.AUTO_ADJUSTED;
        }
        int c8 = ((int) (this.f5302b.getViewport().f5398i.c() / round)) + 1;
        Map<Integer, Double> map2 = this.f5305e;
        if (map2 != null) {
            map2.clear();
        } else {
            this.f5305e = new LinkedHashMap(c8);
        }
        double graphContentWidth = this.f5302b.getGraphContentWidth() / this.f5302b.getViewport().f5398i.c();
        for (int i12 = 0; i12 < c8; i12++) {
            double d13 = (i12 * round) + floor;
            if (d13 >= this.f5302b.getViewport().f5398i.f5375a) {
                this.f5305e.put(Integer.valueOf((int) ((d13 - this.f5302b.getViewport().f5398i.f5375a) * graphContentWidth)), Double.valueOf(d13));
            }
        }
        return true;
    }

    protected void b() {
        h.c cVar = h.c.FIX;
        boolean c8 = c(!cVar.equals(this.f5302b.getViewport().f5414y));
        this.f5309i = c8;
        boolean d8 = c8 & d();
        this.f5309i = d8;
        this.f5309i = a(!cVar.equals(this.f5302b.getViewport().f5413x)) & d8;
    }

    /* WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* WARN: Removed duplicated region for block: B:52:0x0113  */
    /* WARN: Removed duplicated region for block: B:53:0x0117  */
    /* WARN: Removed duplicated region for block: B:56:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean c(boolean r24) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jjoe64.graphview.c.c(boolean):boolean");
    }

    protected boolean d() {
        double d8;
        if (this.f5317q == null) {
            return false;
        }
        g gVar = this.f5302b.f5269h;
        if (gVar == null) {
            return true;
        }
        double e8 = gVar.e(false);
        double d9 = this.f5302b.f5269h.d(false);
        int i8 = this.f5321u;
        if (this.f5302b.f5269h.j()) {
            double d10 = d9 - e8;
            double round = Math.round((d10 / (i8 - 1)) * 1000000.0d) / 1000000.0d;
            Map<Integer, Double> map = this.f5304d;
            if (map != null && map.size() > 1) {
                Iterator<Double> it = this.f5304d.values().iterator();
                double d11 = 0.0d;
                int i9 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        d8 = 0.0d;
                        break;
                    }
                    Double next = it.next();
                    if (i9 != 0) {
                        d8 = next.doubleValue();
                        break;
                    }
                    d11 = next.doubleValue();
                    i9++;
                }
                double d12 = d8 - d11;
                if (d12 > 0.0d) {
                    round = d12 > round ? d12 / 2.0d : d12 < round ? 2.0d * d12 : Double.NaN;
                    int i10 = (int) (d10 / d12);
                    int i11 = (int) (d10 / round);
                    boolean z7 = i10 > i8 || i11 > i8 || i11 > i10;
                    if (round == Double.NaN || !z7 || i11 > i8) {
                        round = d12;
                    }
                }
            }
            double d13 = this.f5302b.getSecondScale().f5385g;
            double floor = (Math.floor((e8 - d13) / round) * round) + d13;
            int max = Math.max(((int) ((this.f5302b.getSecondScale().f5383e.a() * (-1.0d)) / round)) + 2, 2);
            Map<Integer, Double> map2 = this.f5304d;
            if (map2 != null) {
                map2.clear();
            } else {
                this.f5304d = new LinkedHashMap(max);
            }
            double graphContentHeight = (this.f5302b.getGraphContentHeight() / this.f5302b.getSecondScale().f5383e.a()) * (-1.0d);
            for (int i12 = 0; i12 < max; i12++) {
                double d14 = (i12 * round) + floor;
                if (d14 <= this.f5302b.getSecondScale().f5383e.f5377c && d14 >= this.f5302b.getSecondScale().f5383e.f5378d) {
                    this.f5304d.put(Integer.valueOf((int) ((d14 - this.f5302b.getSecondScale().f5383e.f5378d) * graphContentHeight)), Double.valueOf(d14));
                }
            }
            return true;
        }
        throw new IllegalStateException("Not yet implemented");
    }

    protected void e(Canvas canvas) {
        Integer valueOf;
        int i8 = 1;
        String b8 = this.f5318r.b(((this.f5302b.getViewport().q(false) - this.f5302b.getViewport().s(false)) * 0.783d) + this.f5302b.getViewport().s(false), true);
        if (b8 == null) {
            b8 = "";
        }
        Rect rect = new Rect();
        this.f5307g.getTextBounds(b8, 0, b8.length(), rect);
        this.f5316p = Integer.valueOf(rect.width());
        if (!this.f5313m) {
            this.f5317q = Integer.valueOf(rect.height());
            for (byte b9 : b8.getBytes()) {
                if (b9 == 10) {
                    i8++;
                }
            }
            this.f5317q = Integer.valueOf(this.f5317q.intValue() * i8);
            this.f5317q = Integer.valueOf((int) Math.max(valueOf.intValue(), this.f5301a.f5331a));
        }
        float f8 = this.f5301a.f5344n;
        if (f8 > 0.0f && f8 <= 180.0f) {
            this.f5317q = Integer.valueOf(((int) Math.round(Math.abs(this.f5317q.intValue() * Math.cos(Math.toRadians(this.f5301a.f5344n))))) + ((int) Math.round(Math.abs(this.f5316p.intValue() * Math.sin(Math.toRadians(this.f5301a.f5344n))))));
            this.f5316p = Integer.valueOf(((int) Math.round(Math.abs(this.f5317q.intValue() * Math.sin(Math.toRadians(this.f5301a.f5344n))))) + ((int) Math.round(Math.abs(this.f5316p.intValue() * Math.cos(Math.toRadians(this.f5301a.f5344n))))));
        }
        this.f5317q = Integer.valueOf(this.f5317q.intValue() + this.f5301a.f5348r);
    }

    protected void f(Canvas canvas) {
        g gVar = this.f5302b.f5269h;
        if (gVar == null) {
            this.f5314n = 0;
            this.f5315o = 0;
            return;
        }
        String b8 = this.f5302b.f5269h.c().b(((gVar.d(false) - this.f5302b.f5269h.e(false)) * 0.783d) + this.f5302b.f5269h.e(false), false);
        Rect rect = new Rect();
        this.f5307g.getTextBounds(b8, 0, b8.length(), rect);
        this.f5314n = Integer.valueOf(rect.width());
        this.f5315o = Integer.valueOf(rect.height());
        int i8 = 1;
        for (byte b9 : b8.getBytes()) {
            if (b9 == 10) {
                i8++;
            }
        }
        this.f5315o = Integer.valueOf(this.f5315o.intValue() * i8);
    }

    protected void g(Canvas canvas) {
        String b8 = this.f5318r.b(this.f5302b.getViewport().r(false), false);
        String str = "";
        if (b8 == null) {
            b8 = str;
        }
        Rect rect = new Rect();
        this.f5307g.getTextBounds(b8, 0, b8.length(), rect);
        this.f5310j = Integer.valueOf(rect.width());
        this.f5312l = Integer.valueOf(rect.height());
        String b9 = this.f5318r.b(this.f5302b.getViewport().t(false), false);
        if (b9 != null) {
            str = b9;
        }
        this.f5307g.getTextBounds(str, 0, str.length(), rect);
        Integer valueOf = Integer.valueOf(Math.max(this.f5310j.intValue(), rect.width()));
        this.f5310j = valueOf;
        Integer valueOf2 = Integer.valueOf(valueOf.intValue() + 6);
        this.f5310j = valueOf2;
        this.f5310j = Integer.valueOf(valueOf2.intValue() + this.f5301a.f5348r);
        int i8 = 1;
        for (byte b10 : str.getBytes()) {
            if (b10 == 10) {
                i8++;
            }
        }
        this.f5312l = Integer.valueOf(this.f5312l.intValue() * i8);
    }

    public void h(Canvas canvas) {
        boolean z7 = true;
        if (this.f5316p == null) {
            e(canvas);
            z7 = true;
        } else {
            z7 = false;
        }
        if (this.f5310j == null) {
            g(canvas);
            z7 = true;
        }
        if (this.f5314n == null) {
            f(canvas);
        }
        if (z7) {
            this.f5302b.b(canvas);
            return;
        }
        if (!this.f5309i) {
            b();
        }
        if (this.f5309i) {
            l(canvas);
            m(canvas);
            j(canvas);
            i(canvas);
            k(canvas);
            g gVar = this.f5302b.f5269h;
            if (gVar != null) {
                gVar.b(canvas);
            }
        }
    }

    protected void i(Canvas canvas) {
        String str = this.f5319s;
        if (str != null && str.length() > 0) {
            this.f5308h.setColor(o());
            this.f5308h.setTextSize(q());
            canvas.drawText(this.f5319s, canvas.getWidth() / 2, canvas.getHeight() - this.f5301a.f5339i, this.f5308h);
        }
    }

    /* WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
        if (r1 <= 180.0f) goto L_0x00e2;
     */
    /* WARN: Code restructure failed: missing block: B:30:0x00e0, code lost:
        if (r10 == 0) goto L_0x00e2;
     */
    /* WARN: Code restructure failed: missing block: B:31:0x00e2, code lost:
        r1 = r17.f5307g;
        r5 = android.graphics.Paint.Align.LEFT;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void j(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jjoe64.graphview.c.j(android.graphics.Canvas):void");
    }

    protected void k(Canvas canvas) {
        String str = this.f5320t;
        if (str != null && str.length() > 0) {
            this.f5308h.setColor(y());
            this.f5308h.setTextSize(z());
            float A = A();
            float height = canvas.getHeight() / 2;
            canvas.save();
            canvas.rotate(-90.0f, A, height);
            canvas.drawText(this.f5320t, A, height, this.f5308h);
            canvas.restore();
        }
    }

    /* WARN: Removed duplicated region for block: B:47:0x0126 A[LOOP:1: B:45:0x0123->B:47:0x0126, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void l(android.graphics.Canvas r15) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jjoe64.graphview.c.l(android.graphics.Canvas):void");
    }

    /* WARN: Removed duplicated region for block: B:17:0x009f A[LOOP:1: B:15:0x009c->B:17:0x009f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m(android.graphics.Canvas r12) {
        /*
            r11 = this;
            com.jjoe64.graphview.GraphView r0 = r11.f5302b
            com.jjoe64.graphview.g r1 = r0.f5269h
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            int r0 = r0.getGraphContentLeft()
            com.jjoe64.graphview.GraphView r1 = r11.f5302b
            int r1 = r1.getGraphContentWidth()
            int r0 = r0 + r1
            float r0 = (float) r0
            android.graphics.Paint r1 = r11.f5307g
            int r2 = r11.E()
            r1.setColor(r2)
            android.graphics.Paint r1 = r11.f5307g
            android.graphics.Paint$Align r2 = r11.D()
            r1.setTextAlign(r2)
            java.util.Map<java.lang.Integer, java.lang.Double> r1 = r11.f5304d
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x002f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00b9
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            com.jjoe64.graphview.GraphView r3 = r11.f5302b
            int r3 = r3.getGraphContentTop()
            com.jjoe64.graphview.GraphView r4 = r11.f5302b
            int r4 = r4.getGraphContentHeight()
            int r3 = r3 + r4
            java.lang.Object r4 = r2.getKey()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            int r3 = r3 - r4
            float r3 = (float) r3
            java.lang.Integer r4 = r11.f5314n
            int r4 = r4.intValue()
            int r5 = (int) r0
            android.graphics.Paint$Align r6 = r11.D()
            android.graphics.Paint$Align r7 = android.graphics.Paint.Align.RIGHT
            if (r6 != r7) goto L_0x0065
        L_0x0063:
            int r5 = r5 + r4
            goto L_0x0070
        L_0x0065:
            android.graphics.Paint$Align r6 = r11.D()
            android.graphics.Paint$Align r7 = android.graphics.Paint.Align.CENTER
            if (r6 != r7) goto L_0x0070
            int r4 = r4 / 2
            goto L_0x0063
        L_0x0070:
            com.jjoe64.graphview.GraphView r4 = r11.f5302b
            com.jjoe64.graphview.g r4 = r4.f5269h
            com.jjoe64.graphview.d r4 = r4.f5384f
            java.lang.Object r2 = r2.getValue()
            java.lang.Double r2 = (java.lang.Double) r2
            double r6 = r2.doubleValue()
            r2 = 0
            java.lang.String r4 = r4.b(r6, r2)
            java.lang.String r6 = "\n"
            java.lang.String[] r4 = r4.split(r6)
            int r6 = r4.length
            float r6 = (float) r6
            float r7 = r11.x()
            float r6 = r6 * r7
            r7 = 1066192077(0x3f8ccccd, float:1.1)
            float r6 = r6 * r7
            r8 = 1073741824(0x40000000, float:2.0)
            float r6 = r6 / r8
            float r3 = r3 + r6
        L_0x009c:
            int r6 = r4.length
            if (r2 >= r6) goto L_0x002f
            int r6 = r4.length
            int r6 = r6 - r2
            int r6 = r6 + (-1)
            float r6 = (float) r6
            float r8 = r11.x()
            float r6 = r6 * r8
            float r6 = r6 * r7
            float r6 = r3 - r6
            r8 = r4[r2]
            float r9 = (float) r5
            android.graphics.Paint r10 = r11.f5307g
            r12.drawText(r8, r9, r6, r10)
            int r2 = r2 + 1
            goto L_0x009c
        L_0x00b9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jjoe64.graphview.c.m(android.graphics.Canvas):void");
    }

    public int n() {
        return this.f5301a.f5337g;
    }

    public int o() {
        return this.f5301a.f5343m;
    }

    public int p() {
        String str = this.f5319s;
        if (str == null || str.length() <= 0) {
            return 0;
        }
        return (int) q();
    }

    public float q() {
        return this.f5301a.f5342l;
    }

    public int r() {
        return this.f5301a.f5336f;
    }

    public d s() {
        return this.f5318r;
    }

    public int t() {
        if (this.f5317q == null || !H()) {
            return 0;
        }
        return this.f5317q.intValue();
    }

    public int u() {
        Integer num = this.f5314n;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int v() {
        d dVar = this.f5301a.f5349s;
        if (dVar == d.ABOVE || dVar == d.BELOW || this.f5310j == null || !K()) {
            return 0;
        }
        return this.f5310j.intValue();
    }

    public C0078c w() {
        return this.f5301a;
    }

    public float x() {
        return this.f5301a.f5331a;
    }

    public int y() {
        return this.f5301a.f5341k;
    }

    public float z() {
        return this.f5301a.f5340j;
    }
}
