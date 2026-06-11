package com.jjoe64.graphview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.OverScroller;
import androidx.core.view.a0;
import androidx.core.widget.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k2.f;

/* loaded from: classes.dex */
public class h {
    private boolean A;
    protected d C;
    private boolean D;
    private Integer E;
    private Paint F;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f5392c;

    /* renamed from: e  reason: collision with root package name */
    private final ScaleGestureDetector.OnScaleGestureListener f5394e;

    /* renamed from: f  reason: collision with root package name */
    private final GestureDetector.SimpleOnGestureListener f5395f;

    /* renamed from: h  reason: collision with root package name */
    private final GraphView f5397h;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f5402m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f5403n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f5404o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f5405p;

    /* renamed from: q  reason: collision with root package name */
    protected GestureDetector f5406q;

    /* renamed from: r  reason: collision with root package name */
    protected ScaleGestureDetector f5407r;

    /* renamed from: s  reason: collision with root package name */
    protected OverScroller f5408s;

    /* renamed from: t  reason: collision with root package name */
    private e f5409t;

    /* renamed from: u  reason: collision with root package name */
    private e f5410u;

    /* renamed from: v  reason: collision with root package name */
    private e f5411v;

    /* renamed from: w  reason: collision with root package name */
    private e f5412w;

    /* renamed from: x  reason: collision with root package name */
    protected c f5413x;

    /* renamed from: y  reason: collision with root package name */
    protected c f5414y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f5415z;

    /* renamed from: a  reason: collision with root package name */
    protected double f5390a = Double.NaN;

    /* renamed from: b  reason: collision with root package name */
    protected double f5391b = Double.NaN;

    /* renamed from: d  reason: collision with root package name */
    private f f5393d = new f(Double.NaN, Double.NaN, Double.NaN, Double.NaN);

    /* renamed from: i  reason: collision with root package name */
    protected f f5398i = new f();

    /* renamed from: j  reason: collision with root package name */
    protected double f5399j = 0.0d;

    /* renamed from: k  reason: collision with root package name */
    protected double f5400k = 0.0d;

    /* renamed from: l  reason: collision with root package name */
    protected f f5401l = new f();
    private int B = 0;

    /* renamed from: g  reason: collision with root package name */
    private Paint f5396g = new Paint();

    /* loaded from: classes.dex */
    class a implements ScaleGestureDetector.OnScaleGestureListener {
        a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            double c8 = h.this.f5398i.c();
            h hVar = h.this;
            double d8 = hVar.f5399j;
            if (d8 != 0.0d && c8 > d8) {
                c8 = d8;
            }
            double d9 = hVar.f5398i.f5375a + (c8 / 2.0d);
            int i8 = Build.VERSION.SDK_INT;
            double scaleFactor = c8 / ((i8 < 11 || !hVar.f5392c) ? scaleGestureDetector.getScaleFactor() : scaleGestureDetector.getCurrentSpanX() / scaleGestureDetector.getPreviousSpanX());
            h hVar2 = h.this;
            f fVar = hVar2.f5398i;
            double d10 = d9 - (scaleFactor / 2.0d);
            fVar.f5375a = d10;
            fVar.f5376b = d10 + scaleFactor;
            double s8 = hVar2.s(true);
            if (!Double.isNaN(h.this.f5393d.f5375a)) {
                s8 = Math.min(s8, h.this.f5393d.f5375a);
            }
            h hVar3 = h.this;
            f fVar2 = hVar3.f5398i;
            if (fVar2.f5375a < s8) {
                fVar2.f5375a = s8;
                fVar2.f5376b = s8 + scaleFactor;
            }
            double q8 = hVar3.q(true);
            if (!Double.isNaN(h.this.f5393d.f5376b)) {
                q8 = Math.max(q8, h.this.f5393d.f5376b);
            }
            if (scaleFactor == 0.0d) {
                h.this.f5398i.f5376b = q8;
            }
            h hVar4 = h.this;
            f fVar3 = hVar4.f5398i;
            double d11 = fVar3.f5375a;
            double d12 = (d11 + scaleFactor) - q8;
            if (d12 > 0.0d) {
                if (d11 - d12 > s8) {
                    double d13 = d11 - d12;
                    fVar3.f5375a = d13;
                    fVar3.f5376b = d13 + scaleFactor;
                } else {
                    fVar3.f5375a = s8;
                    fVar3.f5376b = q8;
                }
            }
            if (hVar4.f5392c && i8 >= 11 && scaleGestureDetector.getCurrentSpanY() != 0.0f && scaleGestureDetector.getPreviousSpanY() != 0.0f) {
                boolean z7 = h.this.f5397h.f5269h != null;
                double a8 = h.this.f5398i.a() * (-1.0d);
                h hVar5 = h.this;
                double d14 = hVar5.f5400k;
                if (d14 != 0.0d && a8 > d14) {
                    a8 = d14;
                }
                double d15 = hVar5.f5398i.f5378d + (a8 / 2.0d);
                double currentSpanY = a8 / (scaleGestureDetector.getCurrentSpanY() / scaleGestureDetector.getPreviousSpanY());
                h hVar6 = h.this;
                f fVar4 = hVar6.f5398i;
                double d16 = d15 - (currentSpanY / 2.0d);
                fVar4.f5378d = d16;
                fVar4.f5377c = d16 + currentSpanY;
                if (!z7) {
                    double t8 = hVar6.t(true);
                    if (!Double.isNaN(h.this.f5393d.f5378d)) {
                        t8 = Math.min(t8, h.this.f5393d.f5378d);
                    }
                    h hVar7 = h.this;
                    f fVar5 = hVar7.f5398i;
                    if (fVar5.f5378d < t8) {
                        fVar5.f5378d = t8;
                        fVar5.f5377c = t8 + currentSpanY;
                    }
                    double r8 = hVar7.r(true);
                    if (!Double.isNaN(h.this.f5393d.f5377c)) {
                        r8 = Math.max(r8, h.this.f5393d.f5377c);
                    }
                    if (currentSpanY == 0.0d) {
                        h.this.f5398i.f5377c = r8;
                    }
                    f fVar6 = h.this.f5398i;
                    double d17 = fVar6.f5378d;
                    double d18 = (d17 + currentSpanY) - r8;
                    if (d18 > 0.0d) {
                        if (d17 - d18 > t8) {
                            double d19 = d17 - d18;
                            fVar6.f5378d = d19;
                            fVar6.f5377c = d19 + currentSpanY;
                        } else {
                            fVar6.f5378d = t8;
                            fVar6.f5377c = r8;
                        }
                    }
                } else {
                    double a9 = hVar6.f5397h.f5269h.f5383e.a() * (-1.0d);
                    double d20 = h.this.f5397h.f5269h.f5383e.f5378d + (a9 / 2.0d);
                    double currentSpanY2 = a9 / (scaleGestureDetector.getCurrentSpanY() / scaleGestureDetector.getPreviousSpanY());
                    h.this.f5397h.f5269h.f5383e.f5378d = d20 - (currentSpanY2 / 2.0d);
                    h.this.f5397h.f5269h.f5383e.f5377c = h.this.f5397h.f5269h.f5383e.f5378d + currentSpanY2;
                }
            }
            h.this.f5397h.g(true, false);
            a0.j0(h.this.f5397h);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            if (h.this.f5397h.e() || !h.this.f5404o) {
                return false;
            }
            h.this.f5402m = true;
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            h hVar = h.this;
            hVar.f5402m = false;
            d dVar = hVar.C;
            if (dVar != null) {
                dVar.a(hVar.s(false), h.this.q(false), d.a.SCALE);
            }
            a0.j0(h.this.f5397h);
        }
    }

    /* loaded from: classes.dex */
    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (h.this.f5397h.e()) {
                return true;
            }
            if (!h.this.f5403n) {
                return false;
            }
            h hVar = h.this;
            if (hVar.f5402m) {
                return false;
            }
            hVar.z();
            h.this.f5408s.forceFinished(true);
            a0.j0(h.this.f5397h);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f8, float f9) {
            return true;
        }

        /* WARN: Code restructure failed: missing block: B:52:0x01d7, code lost:
            if (r2 < 0.0d) goto L_0x01e9;
         */
        /* WARN: Code restructure failed: missing block: B:54:0x01e7, code lost:
            if (r2 > 0.0d) goto L_0x01e9;
         */
        /* WARN: Code restructure failed: missing block: B:55:0x01e9, code lost:
            r16 = r16 - r2;
         */
        /* WARN: Code restructure failed: missing block: B:56:0x01ed, code lost:
            r2 = r33.f5417a;
            r3 = r2.f5398i;
            r3.f5375a += r16;
            r3.f5376b += r16;
            r3 = r2.C;
         */
        /* WARN: Code restructure failed: missing block: B:57:0x01ff, code lost:
            if (r3 == null) goto L_0x0213;
         */
        /* WARN: Code restructure failed: missing block: B:58:0x0201, code lost:
            r3.a(r2.s(false), r33.f5417a.q(false), com.jjoe64.graphview.h.d.a.f5422a);
         */
        /* WARN: Code restructure failed: missing block: B:64:0x0228, code lost:
            if (r10 < 0.0d) goto L_0x0238;
         */
        /* WARN: Code restructure failed: missing block: B:66:0x0236, code lost:
            if (r10 > 0.0d) goto L_0x0238;
         */
        /* WARN: Code restructure failed: missing block: B:67:0x0238, code lost:
            r8 = r8 - r10;
         */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onScroll(android.view.MotionEvent r34, android.view.MotionEvent r35, float r36, float r37) {
            /*
                Method dump skipped, instructions count: 794
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.jjoe64.graphview.h.b.onScroll(android.view.MotionEvent, android.view.MotionEvent, float, float):boolean");
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        INITIAL,
        AUTO_ADJUSTED,
        FIX
    }

    /* loaded from: classes.dex */
    public interface d {

        /* loaded from: classes.dex */
        public enum a {
            SCROLL,
            SCALE
        }

        void a(double d8, double d9, a aVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public h(GraphView graphView) {
        a aVar = new a();
        this.f5394e = aVar;
        b bVar = new b();
        this.f5395f = bVar;
        this.f5408s = new OverScroller(graphView.getContext());
        this.f5409t = new e(graphView.getContext());
        this.f5410u = new e(graphView.getContext());
        this.f5411v = new e(graphView.getContext());
        this.f5412w = new e(graphView.getContext());
        this.f5406q = new GestureDetector(graphView.getContext(), bVar);
        this.f5407r = new ScaleGestureDetector(graphView.getContext(), aVar);
        this.f5397h = graphView;
        c cVar = c.INITIAL;
        this.f5413x = cVar;
        this.f5414y = cVar;
    }

    private void n(Canvas canvas) {
        boolean z7;
        if (!this.f5409t.d()) {
            int save = canvas.save();
            canvas.translate(this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop());
            this.f5409t.i(this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentHeight());
            z7 = this.f5409t.b(canvas);
            canvas.restoreToCount(save);
        } else {
            z7 = false;
        }
        z7 = true;
        if (!this.f5410u.d()) {
            int save2 = canvas.save();
            canvas.translate(this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight());
            canvas.rotate(180.0f, this.f5397h.getGraphContentWidth() / 2, 0.0f);
            this.f5410u.i(this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentHeight());
            if (this.f5410u.b(canvas)) {
                z7 = true;
            }
            canvas.restoreToCount(save2);
        }
        if (!this.f5411v.d()) {
            int save3 = canvas.save();
            canvas.translate(this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight());
            canvas.rotate(-90.0f, 0.0f, 0.0f);
            this.f5411v.i(this.f5397h.getGraphContentHeight(), this.f5397h.getGraphContentWidth());
            if (this.f5411v.b(canvas)) {
                z7 = true;
            }
            canvas.restoreToCount(save3);
        }
        if (!this.f5412w.d()) {
            int save4 = canvas.save();
            canvas.translate(this.f5397h.getGraphContentLeft() + this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentTop());
            canvas.rotate(90.0f, 0.0f, 0.0f);
            this.f5412w.i(this.f5397h.getGraphContentHeight(), this.f5397h.getGraphContentWidth());
            if (!this.f5412w.b(canvas)) {
                z7 = z7;
            }
            canvas.restoreToCount(save4);
        }
        if (z7) {
            a0.j0(this.f5397h);
        }
    }

    /* INFO: Access modifiers changed from: private */
    public void z() {
        this.f5411v.h();
        this.f5412w.h();
        this.f5409t.h();
        this.f5410u.h();
    }

    public void A(double d8) {
        this.f5398i.f5376b = d8;
    }

    public void B(double d8) {
        this.f5398i.f5377c = d8;
    }

    public void C(double d8) {
        this.f5398i.f5375a = d8;
    }

    public void D(double d8) {
        this.f5398i.f5378d = d8;
    }

    public void E(boolean z7) {
        this.f5404o = z7;
        if (z7) {
            this.f5403n = true;
            G(true);
        }
    }

    public void F(boolean z7) {
        this.f5403n = z7;
    }

    public void G(boolean z7) {
        this.f5415z = z7;
        if (z7) {
            this.f5413x = c.FIX;
        }
    }

    public void H(boolean z7) {
        this.A = z7;
        if (z7) {
            this.f5414y = c.FIX;
        }
    }

    public void k() {
        List<f> series = this.f5397h.getSeries();
        ArrayList<f> arrayList = new ArrayList(this.f5397h.getSeries());
        g gVar = this.f5397h.f5269h;
        if (gVar != null) {
            arrayList.addAll(gVar.f());
        }
        this.f5401l.b(0.0d, 0.0d, 0.0d, 0.0d);
        if (!arrayList.isEmpty() && !((f) arrayList.get(0)).isEmpty()) {
            double i8 = ((f) arrayList.get(0)).i();
            for (f fVar : arrayList) {
                if (!fVar.isEmpty() && i8 > fVar.i()) {
                    i8 = fVar.i();
                }
            }
            this.f5401l.f5375a = i8;
            double a8 = ((f) arrayList.get(0)).a();
            for (f fVar2 : arrayList) {
                if (!fVar2.isEmpty() && a8 < fVar2.a()) {
                    a8 = fVar2.a();
                }
            }
            this.f5401l.f5376b = a8;
            if (!series.isEmpty() && !series.get(0).isEmpty()) {
                double b8 = series.get(0).b();
                for (f fVar3 : series) {
                    if (!fVar3.isEmpty() && b8 > fVar3.b()) {
                        b8 = fVar3.b();
                    }
                }
                this.f5401l.f5378d = b8;
                double g8 = series.get(0).g();
                for (f fVar4 : series) {
                    if (!fVar4.isEmpty() && g8 < fVar4.g()) {
                        g8 = fVar4.g();
                    }
                }
                this.f5401l.f5377c = g8;
            }
        }
        c cVar = this.f5414y;
        c cVar2 = c.AUTO_ADJUSTED;
        if (cVar == cVar2) {
            this.f5414y = c.INITIAL;
        }
        c cVar3 = this.f5414y;
        c cVar4 = c.INITIAL;
        if (cVar3 == cVar4) {
            f fVar5 = this.f5398i;
            f fVar6 = this.f5401l;
            fVar5.f5377c = fVar6.f5377c;
            fVar5.f5378d = fVar6.f5378d;
        }
        if (this.f5413x == cVar2) {
            this.f5413x = cVar4;
        }
        if (this.f5413x == cVar4) {
            f fVar7 = this.f5398i;
            f fVar8 = this.f5401l;
            fVar7.f5375a = fVar8.f5375a;
            fVar7.f5376b = fVar8.f5376b;
        } else if (this.f5415z && !this.A && this.f5401l.c() != 0.0d) {
            double d8 = Double.MAX_VALUE;
            for (f fVar9 : series) {
                f fVar10 = this.f5398i;
                Iterator f8 = fVar9.f(fVar10.f5375a, fVar10.f5376b);
                while (f8.hasNext()) {
                    double y7 = ((k2.c) f8.next()).getY();
                    if (d8 > y7) {
                        d8 = y7;
                    }
                }
            }
            if (d8 != Double.MAX_VALUE) {
                this.f5398i.f5378d = d8;
            }
            double d9 = Double.MIN_VALUE;
            for (f fVar11 : series) {
                f fVar12 = this.f5398i;
                Iterator f9 = fVar11.f(fVar12.f5375a, fVar12.f5376b);
                while (f9.hasNext()) {
                    double y8 = ((k2.c) f9.next()).getY();
                    if (d9 < y8) {
                        d9 = y8;
                    }
                }
            }
            if (d9 != Double.MIN_VALUE) {
                this.f5398i.f5377c = d9;
            }
        }
        f fVar13 = this.f5398i;
        double d10 = fVar13.f5375a;
        double d11 = fVar13.f5376b;
        if (d10 == d11) {
            fVar13.f5376b = d11 + 1.0d;
        }
        double d12 = fVar13.f5377c;
        if (d12 == fVar13.f5378d) {
            fVar13.f5377c = d12 + 1.0d;
        }
    }

    public void l() {
    }

    public void m(Canvas canvas) {
        n(canvas);
    }

    public void o(Canvas canvas) {
        int i8 = this.B;
        if (i8 != 0) {
            this.f5396g.setColor(i8);
            canvas.drawRect(this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop(), this.f5397h.getGraphContentLeft() + this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight(), this.f5396g);
        }
        if (this.D) {
            Paint paint = this.F;
            if (paint == null) {
                paint = this.f5396g;
                paint.setColor(p());
            }
            canvas.drawLine(this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop(), this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight(), paint);
            canvas.drawLine(this.f5397h.getGraphContentLeft(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight(), this.f5397h.getGraphContentLeft() + this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight(), paint);
            GraphView graphView = this.f5397h;
            if (graphView.f5269h != null) {
                canvas.drawLine(graphView.getGraphContentLeft() + this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentTop(), this.f5397h.getGraphContentLeft() + this.f5397h.getGraphContentWidth(), this.f5397h.getGraphContentTop() + this.f5397h.getGraphContentHeight(), paint);
            }
        }
    }

    public int p() {
        Integer num = this.E;
        return num != null ? num.intValue() : this.f5397h.getGridLabelRenderer().n();
    }

    public double q(boolean z7) {
        return (z7 ? this.f5401l : this.f5398i).f5376b;
    }

    public double r(boolean z7) {
        return (z7 ? this.f5401l : this.f5398i).f5377c;
    }

    public double s(boolean z7) {
        return (z7 ? this.f5401l : this.f5398i).f5375a;
    }

    public double t(boolean z7) {
        return (z7 ? this.f5401l : this.f5398i).f5378d;
    }

    /* INFO: Access modifiers changed from: protected */
    public double u() {
        if (!w() || this.f5397h.getGridLabelRenderer().I()) {
            return 0.0d;
        }
        if (Double.isNaN(this.f5391b)) {
            this.f5391b = s(false);
        }
        return this.f5391b;
    }

    /* INFO: Access modifiers changed from: protected */
    public double v() {
        if (!x() || this.f5397h.getGridLabelRenderer().J()) {
            return 0.0d;
        }
        if (Double.isNaN(this.f5390a)) {
            this.f5390a = t(false);
        }
        return this.f5390a;
    }

    public boolean w() {
        return this.f5415z;
    }

    public boolean x() {
        return this.A;
    }

    public boolean y(MotionEvent motionEvent) {
        boolean onTouchEvent = this.f5407r.onTouchEvent(motionEvent) | this.f5406q.onTouchEvent(motionEvent);
        if (!this.f5397h.e()) {
            return onTouchEvent;
        }
        if (motionEvent.getAction() == 0) {
            this.f5397h.getCursorMode().e(motionEvent);
            onTouchEvent |= true;
        }
        if (motionEvent.getAction() == 2) {
            this.f5397h.getCursorMode().f(motionEvent);
            onTouchEvent |= true;
        }
        return motionEvent.getAction() == 1 ? onTouchEvent | this.f5397h.getCursorMode().g(motionEvent) : onTouchEvent;
    }
}
