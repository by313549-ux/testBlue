package com.jjoe64.graphview;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.List;
import k2.f;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    protected final GraphView f5379a;

    /* renamed from: f  reason: collision with root package name */
    protected d f5384f;

    /* renamed from: h  reason: collision with root package name */
    private Paint f5386h;

    /* renamed from: i  reason: collision with root package name */
    private String f5387i;

    /* renamed from: j  reason: collision with root package name */
    public float f5388j;

    /* renamed from: k  reason: collision with root package name */
    public int f5389k;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5381c = true;

    /* renamed from: d  reason: collision with root package name */
    protected f f5382d = new f();

    /* renamed from: e  reason: collision with root package name */
    protected f f5383e = new f();

    /* renamed from: g  reason: collision with root package name */
    protected double f5385g = Double.NaN;

    /* renamed from: b  reason: collision with root package name */
    protected List<f> f5380b = new ArrayList();

    /* INFO: Access modifiers changed from: package-private */
    public g(GraphView graphView) {
        this.f5379a = graphView;
        b bVar = new b();
        this.f5384f = bVar;
        bVar.a(graphView.getViewport());
    }

    public void a() {
        List<f> f8 = f();
        this.f5382d.b(0.0d, 0.0d, 0.0d, 0.0d);
        if (!(f8.isEmpty() || f8.get(0).isEmpty())) {
            double i8 = f8.get(0).i();
            for (f fVar : f8) {
                if (!fVar.isEmpty() && i8 > fVar.i()) {
                    i8 = fVar.i();
                }
            }
            this.f5382d.f5375a = i8;
            double a8 = f8.get(0).a();
            for (f fVar2 : f8) {
                if (!fVar2.isEmpty() && a8 < fVar2.a()) {
                    a8 = fVar2.a();
                }
            }
            this.f5382d.f5376b = a8;
            if (!(f8.isEmpty() || f8.get(0).isEmpty())) {
                double b8 = f8.get(0).b();
                for (f fVar3 : f8) {
                    if (!fVar3.isEmpty() && b8 > fVar3.b()) {
                        b8 = fVar3.b();
                    }
                }
                this.f5382d.f5378d = b8;
                double g8 = f8.get(0).g();
                for (f fVar4 : f8) {
                    if (!fVar4.isEmpty() && g8 < fVar4.g()) {
                        g8 = fVar4.g();
                    }
                }
                this.f5382d.f5377c = g8;
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void b(Canvas canvas) {
        String str = this.f5387i;
        if (str != null && str.length() > 0) {
            this.f5386h.setColor(h());
            this.f5386h.setTextSize(i());
            float width = canvas.getWidth() - (i() / 2.0f);
            float height = canvas.getHeight() / 2;
            canvas.save();
            canvas.rotate(-90.0f, width, height);
            canvas.drawText(this.f5387i, width, height, this.f5386h);
            canvas.restore();
        }
    }

    public d c() {
        return this.f5384f;
    }

    public double d(boolean z7) {
        return (z7 ? this.f5382d : this.f5383e).f5377c;
    }

    public double e(boolean z7) {
        return (z7 ? this.f5382d : this.f5383e).f5378d;
    }

    public List<f> f() {
        return this.f5380b;
    }

    public String g() {
        return this.f5387i;
    }

    public int h() {
        return this.f5389k;
    }

    public float i() {
        if (g() == null || g().length() == 0) {
            return 0.0f;
        }
        return this.f5388j;
    }

    public boolean j() {
        return this.f5381c;
    }

    public void k(float f8) {
        this.f5388j = f8;
    }
}
