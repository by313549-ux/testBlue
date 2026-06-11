package com.jjoe64.graphview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import k2.f;

/* loaded from: classes.dex */
public class GraphView extends View {

    /* renamed from: a  reason: collision with root package name */
    private List<f> f5264a;

    /* renamed from: c  reason: collision with root package name */
    private c f5265c;

    /* renamed from: d  reason: collision with root package name */
    private h f5266d;

    /* renamed from: e  reason: collision with root package name */
    private String f5267e;

    /* renamed from: g  reason: collision with root package name */
    private b f5268g;

    /* renamed from: h  reason: collision with root package name */
    protected g f5269h;

    /* renamed from: j  reason: collision with root package name */
    private c f5270j;

    /* renamed from: l  reason: collision with root package name */
    private e f5271l;

    /* renamed from: m  reason: collision with root package name */
    private Paint f5272m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f5273n;

    /* renamed from: p  reason: collision with root package name */
    private Paint f5274p;

    /* renamed from: q  reason: collision with root package name */
    private a f5275q;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        float f5276a;

        /* renamed from: b  reason: collision with root package name */
        int f5277b;

        private b() {
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        private long f5278a;

        /* renamed from: b  reason: collision with root package name */
        private PointF f5279b;

        private c() {
        }

        public boolean a(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                this.f5278a = System.currentTimeMillis();
                this.f5279b = new PointF(motionEvent.getX(), motionEvent.getY());
                return false;
            } else if (this.f5278a <= 0 || motionEvent.getAction() != 2) {
                return motionEvent.getAction() == 1 && System.currentTimeMillis() - this.f5278a < 400;
            } else {
                if (Math.abs(motionEvent.getX() - this.f5279b.x) <= 60.0f && Math.abs(motionEvent.getY() - this.f5279b.y) <= 60.0f) {
                    return false;
                }
                this.f5278a = 0L;
                return false;
            }
        }
    }

    public GraphView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d();
    }

    public void a(f fVar) {
        fVar.d(this);
        this.f5264a.add(fVar);
        g(false, false);
    }

    /* INFO: Access modifiers changed from: protected */
    public void b(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 11 && !canvas.isHardwareAccelerated()) {
            Log.w("GraphView", "GraphView should be used in hardware accelerated mode.You can use android:hardwareAccelerated=\"true\" on your activity. Read this for more info:https://developer.android.com/guide/topics/graphics/hardware-accel.html");
        }
        c(canvas);
        this.f5266d.o(canvas);
        this.f5265c.h(canvas);
        for (f fVar : this.f5264a) {
            fVar.c(this, canvas, false);
        }
        g gVar = this.f5269h;
        if (gVar != null) {
            for (f fVar2 : gVar.f()) {
                fVar2.c(this, canvas, true);
            }
        }
        a aVar = this.f5275q;
        if (aVar != null) {
            aVar.a(canvas);
        }
        this.f5266d.m(canvas);
        this.f5271l.a(canvas);
    }

    protected void c(Canvas canvas) {
        String str = this.f5267e;
        if (str != null && str.length() > 0) {
            this.f5272m.setColor(this.f5268g.f5277b);
            this.f5272m.setTextSize(this.f5268g.f5276a);
            this.f5272m.setTextAlign(Paint.Align.CENTER);
            float textSize = this.f5272m.getTextSize();
            canvas.drawText(this.f5267e, canvas.getWidth() / 2, textSize, this.f5272m);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        this.f5266d.l();
    }

    protected void d() {
        Paint paint = new Paint();
        this.f5274p = paint;
        paint.setTextAlign(Paint.Align.CENTER);
        this.f5274p.setColor(-16777216);
        this.f5274p.setTextSize(50.0f);
        this.f5268g = new b();
        this.f5266d = new h(this);
        this.f5265c = new c(this);
        this.f5271l = new e(this);
        this.f5264a = new ArrayList();
        this.f5272m = new Paint();
        this.f5270j = new c();
        f();
    }

    public boolean e() {
        return this.f5273n;
    }

    protected void f() {
        this.f5268g.f5277b = this.f5265c.r();
        this.f5268g.f5276a = this.f5265c.x();
    }

    public void g(boolean z7, boolean z8) {
        this.f5266d.k();
        g gVar = this.f5269h;
        if (gVar != null) {
            gVar.a();
        }
        this.f5265c.G(z7, z8);
        postInvalidate();
    }

    public a getCursorMode() {
        return this.f5275q;
    }

    public int getGraphContentHeight() {
        return (((getHeight() - (getGridLabelRenderer().w().f5339i * 2)) - getGridLabelRenderer().t()) - getTitleHeight()) - getGridLabelRenderer().p();
    }

    public int getGraphContentLeft() {
        return getGridLabelRenderer().w().f5339i + getGridLabelRenderer().v() + getGridLabelRenderer().A();
    }

    public int getGraphContentTop() {
        return getGridLabelRenderer().w().f5339i + getTitleHeight();
    }

    public int getGraphContentWidth() {
        int width = (getWidth() - (getGridLabelRenderer().w().f5339i * 2)) - getGridLabelRenderer().v();
        return this.f5269h != null ? (int) ((width - getGridLabelRenderer().u()) - this.f5269h.i()) : width;
    }

    public c getGridLabelRenderer() {
        return this.f5265c;
    }

    public e getLegendRenderer() {
        return this.f5271l;
    }

    public g getSecondScale() {
        if (this.f5269h == null) {
            g gVar = new g(this);
            this.f5269h = gVar;
            gVar.k(this.f5265c.f5301a.f5331a);
        }
        return this.f5269h;
    }

    public List<f> getSeries() {
        return this.f5264a;
    }

    public String getTitle() {
        return this.f5267e;
    }

    public int getTitleColor() {
        return this.f5268g.f5277b;
    }

    protected int getTitleHeight() {
        String str = this.f5267e;
        if (str == null || str.length() <= 0) {
            return 0;
        }
        return (int) this.f5272m.getTextSize();
    }

    public float getTitleTextSize() {
        return this.f5268g.f5276a;
    }

    public h getViewport() {
        return this.f5266d;
    }

    public void h() {
        this.f5264a.clear();
        g(false, false);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawColor(Color.rgb(200, 200, 200));
            canvas.drawText("GraphView: No Preview available", canvas.getWidth() / 2, canvas.getHeight() / 2, this.f5274p);
            return;
        }
        b(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        g(false, false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean y7 = this.f5266d.y(motionEvent);
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (this.f5270j.a(motionEvent)) {
            for (f fVar : this.f5264a) {
                fVar.h(motionEvent.getX(), motionEvent.getY());
            }
            g gVar = this.f5269h;
            if (gVar != null) {
                for (f fVar2 : gVar.f()) {
                    fVar2.h(motionEvent.getX(), motionEvent.getY());
                }
            }
        }
        return y7 || onTouchEvent;
    }

    public void setCursorMode(boolean z7) {
        this.f5273n = z7;
        if (!z7) {
            this.f5275q = null;
            invalidate();
        } else if (this.f5275q == null) {
            this.f5275q = new a(this);
        }
        for (f fVar : this.f5264a) {
            if (fVar instanceof k2.a) {
                ((k2.a) fVar).l();
            }
        }
    }

    public void setLegendRenderer(e eVar) {
        this.f5271l = eVar;
    }

    public void setTitle(String str) {
        this.f5267e = str;
    }

    public void setTitleColor(int i8) {
        this.f5268g.f5277b = i8;
    }

    public void setTitleTextSize(float f8) {
        this.f5268g.f5276a = f8;
    }
}
