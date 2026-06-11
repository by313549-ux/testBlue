package com.jjoe64.graphview;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import k2.c;
import k2.f;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final Paint f5281a;

    /* renamed from: b  reason: collision with root package name */
    protected final GraphView f5282b;

    /* renamed from: c  reason: collision with root package name */
    protected float f5283c;

    /* renamed from: d  reason: collision with root package name */
    protected float f5284d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f5285e;

    /* renamed from: i  reason: collision with root package name */
    protected double f5289i;

    /* renamed from: k  reason: collision with root package name */
    protected int f5291k;

    /* renamed from: j  reason: collision with root package name */
    protected b f5290j = new b();

    /* renamed from: f  reason: collision with root package name */
    protected final Map<k2.a, c> f5286f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    protected final Paint f5287g = new Paint();

    /* renamed from: h  reason: collision with root package name */
    protected final Paint f5288h = new Paint();

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public float f5292a;

        /* renamed from: b  reason: collision with root package name */
        public int f5293b;

        /* renamed from: c  reason: collision with root package name */
        public int f5294c;

        /* renamed from: d  reason: collision with root package name */
        public int f5295d;

        /* renamed from: e  reason: collision with root package name */
        public int f5296e;

        /* renamed from: f  reason: collision with root package name */
        public int f5297f;

        /* renamed from: g  reason: collision with root package name */
        public int f5298g;

        private b() {
        }
    }

    public a(GraphView graphView) {
        this.f5282b = graphView;
        Paint paint = new Paint();
        this.f5281a = paint;
        paint.setColor(Color.argb(128, 180, 180, 180));
        paint.setStrokeWidth(10.0f);
        h();
    }

    private void c() {
        k2.a aVar;
        c o8;
        this.f5286f.clear();
        double d8 = 0.0d;
        for (f fVar : this.f5282b.getSeries()) {
            if ((fVar instanceof k2.a) && (o8 = (aVar = (k2.a) fVar).o(this.f5283c)) != null) {
                d8 = o8.getX();
                this.f5286f.put(aVar, o8);
            }
        }
        if (!this.f5286f.isEmpty()) {
            this.f5289i = d8;
        }
    }

    public void a(Canvas canvas) {
        if (this.f5285e) {
            float f8 = this.f5283c;
            canvas.drawLine(f8, 0.0f, f8, canvas.getHeight(), this.f5281a);
        }
        for (Map.Entry<k2.a, c> entry : this.f5286f.entrySet()) {
            entry.getKey().m(this.f5282b, canvas, false, entry.getValue());
        }
        if (!this.f5286f.isEmpty()) {
            b(canvas);
        }
    }

    protected void b(Canvas canvas) {
        b bVar;
        int i8;
        int i9;
        this.f5288h.setTextSize(this.f5290j.f5292a);
        this.f5288h.setColor(this.f5290j.f5298g);
        int i10 = (int) (bVar.f5292a * 0.8d);
        int i11 = this.f5290j.f5295d;
        if (i11 == 0 && (i11 = this.f5291k) == 0) {
            Rect rect = new Rect();
            for (Map.Entry<k2.a, c> entry : this.f5286f.entrySet()) {
                String d8 = d(entry.getKey(), entry.getValue());
                this.f5288h.getTextBounds(d8, 0, d8.length(), rect);
                i11 = Math.max(i11, rect.width());
            }
            if (i11 == 0) {
                i11 = 1;
            }
            b bVar2 = this.f5290j;
            i11 += (bVar2.f5294c * 2) + i10 + bVar2.f5293b;
            this.f5291k = i11;
        }
        float f8 = this.f5283c;
        b bVar3 = this.f5290j;
        float f9 = i11;
        float f10 = (f8 - bVar3.f5297f) - f9;
        float f11 = 0.0f;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        float size = (bVar3.f5292a + bVar3.f5293b) * (this.f5286f.size() + 1);
        b bVar4 = this.f5290j;
        float f12 = size - bVar4.f5293b;
        float f13 = (this.f5284d - f12) - (bVar4.f5292a * 4.5f);
        if (f13 >= 0.0f) {
            f11 = f13;
        }
        this.f5287g.setColor(bVar4.f5296e);
        canvas.drawRoundRect(new RectF(f10, f11, f9 + f10, f12 + f11 + (bVar4.f5294c * 2)), 8.0f, 8.0f, this.f5287g);
        this.f5288h.setFakeBoldText(true);
        String b8 = this.f5282b.getGridLabelRenderer().s().b(this.f5289i, true);
        b bVar5 = this.f5290j;
        canvas.drawText(b8, bVar5.f5294c + f10, (i8 / 2) + f11 + bVar5.f5292a, this.f5288h);
        this.f5288h.setFakeBoldText(false);
        int i12 = 1;
        for (Iterator<Map.Entry<k2.a, c>> it = this.f5286f.entrySet().iterator(); it.hasNext(); it = it) {
            Map.Entry<k2.a, c> next = it.next();
            this.f5287g.setColor(next.getKey().e());
            b bVar6 = this.f5290j;
            int i13 = bVar6.f5294c;
            float f14 = i12;
            float f15 = bVar6.f5292a;
            int i14 = bVar6.f5293b;
            float f16 = i10;
            canvas.drawRect(new RectF(i13 + f10, i13 + f11 + ((i14 + f15) * f14), i13 + f10 + f16, i13 + f11 + ((f15 + i14) * f14) + f16), this.f5287g);
            String d9 = d(next.getKey(), next.getValue());
            b bVar7 = this.f5290j;
            float f17 = bVar7.f5294c + f10 + f16;
            int i15 = bVar7.f5293b;
            float f18 = bVar7.f5292a;
            canvas.drawText(d9, f17 + i15, (i9 / 2) + f11 + f18 + (f14 * (f18 + i15)), this.f5288h);
            i12++;
        }
    }

    protected String d(f fVar, c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        if (fVar.getTitle() != null) {
            stringBuffer.append(fVar.getTitle());
            stringBuffer.append(": ");
        }
        stringBuffer.append(this.f5282b.getGridLabelRenderer().s().b(cVar.getY(), false));
        return stringBuffer.toString();
    }

    public void e(MotionEvent motionEvent) {
        float max = Math.max(motionEvent.getX(), this.f5282b.getGraphContentLeft());
        this.f5283c = max;
        this.f5283c = Math.min(max, this.f5282b.getGraphContentLeft() + this.f5282b.getGraphContentWidth());
        this.f5284d = motionEvent.getY();
        this.f5285e = true;
        c();
        this.f5282b.invalidate();
    }

    public void f(MotionEvent motionEvent) {
        if (this.f5285e) {
            float max = Math.max(motionEvent.getX(), this.f5282b.getGraphContentLeft());
            this.f5283c = max;
            this.f5283c = Math.min(max, this.f5282b.getGraphContentLeft() + this.f5282b.getGraphContentWidth());
            this.f5284d = motionEvent.getY();
            c();
            this.f5282b.invalidate();
        }
    }

    public boolean g(MotionEvent motionEvent) {
        this.f5285e = false;
        c();
        this.f5282b.invalidate();
        return true;
    }

    public void h() {
        this.f5290j.f5292a = this.f5282b.getGridLabelRenderer().x();
        b bVar = this.f5290j;
        float f8 = bVar.f5292a;
        bVar.f5293b = (int) (f8 / 5.0f);
        bVar.f5294c = (int) (f8 / 2.0f);
        bVar.f5295d = 0;
        bVar.f5296e = Color.argb(180, 100, 100, 100);
        b bVar2 = this.f5290j;
        bVar2.f5297f = (int) bVar2.f5292a;
        TypedValue typedValue = new TypedValue();
        this.f5282b.getContext().getTheme().resolveAttribute(16842818, typedValue, true);
        int i8 = -16777216;
        try {
            TypedArray obtainStyledAttributes = this.f5282b.getContext().obtainStyledAttributes(typedValue.data, new int[]{16842806});
            i8 = obtainStyledAttributes.getColor(0, -16777216);
            obtainStyledAttributes.recycle();
        } catch (Exception unused) {
        }
        this.f5290j.f5298g = i8;
        this.f5291k = 0;
    }
}
