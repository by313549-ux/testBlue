package k2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.animation.AccelerateInterpolator;
import com.jjoe64.graphview.GraphView;
import k2.c;

/* loaded from: classes.dex */
public class d<E extends c> extends a<E> {

    /* renamed from: j  reason: collision with root package name */
    private d<E>.b f7329j;

    /* renamed from: k  reason: collision with root package name */
    private Paint f7330k;

    /* renamed from: l  reason: collision with root package name */
    private Paint f7331l;

    /* renamed from: m  reason: collision with root package name */
    private Paint f7332m;

    /* renamed from: n  reason: collision with root package name */
    private Path f7333n;

    /* renamed from: o  reason: collision with root package name */
    private Path f7334o;

    /* renamed from: p  reason: collision with root package name */
    private Paint f7335p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f7336q;

    /* renamed from: s  reason: collision with root package name */
    private long f7338s;

    /* renamed from: t  reason: collision with root package name */
    private AccelerateInterpolator f7339t;

    /* renamed from: u  reason: collision with root package name */
    private int f7340u;

    /* renamed from: r  reason: collision with root package name */
    private double f7337r = Double.NaN;

    /* renamed from: v  reason: collision with root package name */
    private boolean f7341v = false;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        private int f7342a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f7343b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f7344c;

        /* renamed from: d  reason: collision with root package name */
        private float f7345d;

        /* renamed from: e  reason: collision with root package name */
        private int f7346e;

        private b() {
            this.f7342a = 5;
            this.f7343b = false;
            this.f7344c = false;
            this.f7345d = 10.0f;
            this.f7346e = Color.argb(100, 172, 218, 255);
        }
    }

    public d(E[] eArr) {
        super(eArr);
        s();
    }

    private void t(Canvas canvas, float[] fArr, Paint paint) {
        if (fArr.length != 4 || fArr[0] != fArr[2] || fArr[1] != fArr[3]) {
            canvas.drawLines(fArr, paint);
        }
    }

    /* WARN: Removed duplicated region for block: B:100:0x0296  */
    /* WARN: Removed duplicated region for block: B:110:0x02df  */
    /* WARN: Removed duplicated region for block: B:75:0x0202  */
    /* WARN: Removed duplicated region for block: B:76:0x0213  */
    /* WARN: Removed duplicated region for block: B:80:0x021c  */
    /* WARN: Removed duplicated region for block: B:85:0x0242  */
    /* WARN: Removed duplicated region for block: B:88:0x0248  */
    /* WARN: Removed duplicated region for block: B:89:0x0250  */
    /* WARN: Removed duplicated region for block: B:99:0x028e  */
    @Override // k2.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.jjoe64.graphview.GraphView r58, android.graphics.Canvas r59, boolean r60) {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.d.c(com.jjoe64.graphview.GraphView, android.graphics.Canvas, boolean):void");
    }

    @Override // k2.a
    public void m(GraphView graphView, Canvas canvas, boolean z7, c cVar) {
        double q8 = graphView.getViewport().q(false) - graphView.getViewport().s(false);
        double graphContentWidth = graphView.getGraphContentWidth();
        double r8 = graphView.getViewport().r(false) - graphView.getViewport().t(false);
        double graphContentHeight = graphView.getGraphContentHeight();
        float x7 = (float) ((((cVar.getX() - graphView.getViewport().s(false)) * graphContentWidth) / q8) + graphView.getGraphContentLeft());
        float graphContentTop = (float) ((graphView.getGraphContentTop() + graphContentHeight) - (((cVar.getY() - graphView.getViewport().t(false)) * graphContentHeight) / r8));
        canvas.drawCircle(x7, graphContentTop, 30.0f, this.f7330k);
        Paint.Style style = this.f7331l.getStyle();
        this.f7331l.setStyle(Paint.Style.FILL);
        canvas.drawCircle(x7, graphContentTop, 23.0f, this.f7331l);
        this.f7331l.setStyle(style);
    }

    protected void s() {
        this.f7329j = new b();
        Paint paint = new Paint();
        this.f7331l = paint;
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.f7331l.setStyle(Paint.Style.STROKE);
        this.f7332m = new Paint();
        Paint paint2 = new Paint();
        this.f7330k = paint2;
        paint2.setColor(Color.argb(80, 0, 0, 0));
        this.f7330k.setStyle(Paint.Style.FILL);
        this.f7333n = new Path();
        this.f7334o = new Path();
        this.f7339t = new AccelerateInterpolator(2.0f);
    }

    public void u(float f8) {
        ((b) this.f7329j).f7345d = f8;
    }

    public void v(boolean z7) {
        ((b) this.f7329j).f7344c = z7;
    }
}
