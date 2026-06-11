package com.jjoe64.graphview;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k2.f;

/* loaded from: classes.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    private final GraphView f5356b;

    /* renamed from: d  reason: collision with root package name */
    private Paint f5358d;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5357c = false;

    /* renamed from: a  reason: collision with root package name */
    private c f5355a = new c(this, null);

    /* renamed from: e  reason: collision with root package name */
    private int f5359e = 0;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5360a;

        static {
            int[] iArr = new int[b.values().length];
            f5360a = iArr;
            try {
                iArr[b.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5360a[b.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum b {
        TOP,
        MIDDLE,
        BOTTOM
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        float f5365a;

        /* renamed from: b  reason: collision with root package name */
        int f5366b;

        /* renamed from: c  reason: collision with root package name */
        int f5367c;

        /* renamed from: d  reason: collision with root package name */
        int f5368d;

        /* renamed from: e  reason: collision with root package name */
        int f5369e;

        /* renamed from: f  reason: collision with root package name */
        int f5370f;

        /* renamed from: g  reason: collision with root package name */
        int f5371g;

        /* renamed from: h  reason: collision with root package name */
        b f5372h;

        /* renamed from: i  reason: collision with root package name */
        Point f5373i;

        private c() {
        }

        /* synthetic */ c(e eVar, a aVar) {
            this();
        }
    }

    public e(GraphView graphView) {
        this.f5356b = graphView;
        Paint paint = new Paint();
        this.f5358d = paint;
        paint.setTextAlign(Paint.Align.LEFT);
        c();
    }

    public void a(Canvas canvas) {
        c cVar;
        c cVar2;
        float f8;
        float f9;
        c cVar3;
        float f10;
        float f11;
        c cVar4;
        if (this.f5357c) {
            this.f5358d.setTextSize(this.f5355a.f5365a);
            int i8 = (int) (this.f5355a.f5365a * 0.8d);
            List<f> b8 = b();
            int i9 = this.f5355a.f5368d;
            int i10 = 0;
            if (i9 == 0 && (i9 = this.f5359e) == 0) {
                Rect rect = new Rect();
                for (f fVar : b8) {
                    if (fVar.getTitle() != null) {
                        this.f5358d.getTextBounds(fVar.getTitle(), 0, fVar.getTitle().length(), rect);
                        i9 = Math.max(i9, rect.width());
                    }
                }
                if (i9 == 0) {
                    i9 = 1;
                }
                c cVar5 = this.f5355a;
                i9 += (cVar5.f5367c * 2) + i8 + cVar5.f5366b;
                this.f5359e = i9;
            }
            float size = (this.f5355a.f5365a + cVar.f5366b) * b8.size();
            float f12 = size - cVar2.f5366b;
            if (this.f5355a.f5373i != null) {
                int graphContentLeft = this.f5356b.getGraphContentLeft();
                c cVar6 = this.f5355a;
                f9 = graphContentLeft + cVar6.f5371g + cVar6.f5373i.x;
                int graphContentTop = this.f5356b.getGraphContentTop();
                c cVar7 = this.f5355a;
                f8 = graphContentTop + cVar7.f5371g + cVar7.f5373i.y;
            } else {
                c cVar8 = this.f5355a;
                f9 = ((this.f5356b.getGraphContentLeft() + this.f5356b.getGraphContentWidth()) - i9) - cVar8.f5371g;
                int i11 = a.f5360a[cVar8.f5372h.ordinal()];
                if (i11 != 1) {
                    GraphView graphView = this.f5356b;
                    if (i11 != 2) {
                        int graphContentTop2 = graphView.getGraphContentTop() + this.f5356b.getGraphContentHeight();
                        f11 = (graphContentTop2 - cVar4.f5371g) - f12;
                        f10 = this.f5355a.f5367c * 2;
                    } else {
                        f11 = graphView.getHeight() / 2;
                        f10 = f12 / 2.0f;
                    }
                    f8 = f11 - f10;
                } else {
                    f8 = this.f5356b.getGraphContentTop() + this.f5355a.f5371g;
                }
            }
            this.f5358d.setColor(this.f5355a.f5369e);
            canvas.drawRoundRect(new RectF(f9, f8, i9 + f9, f12 + f8 + (cVar3.f5367c * 2)), 8.0f, 8.0f, this.f5358d);
            for (Iterator<f> it = b8.iterator(); it.hasNext(); it = it) {
                f next = it.next();
                this.f5358d.setColor(next.e());
                c cVar9 = this.f5355a;
                int i12 = cVar9.f5367c;
                float f13 = i10;
                float f14 = cVar9.f5365a;
                int i13 = cVar9.f5366b;
                float f15 = i8;
                canvas.drawRect(new RectF(i12 + f9, i12 + f8 + ((i13 + f14) * f13), i12 + f9 + f15, i12 + f8 + ((f14 + i13) * f13) + f15), this.f5358d);
                if (next.getTitle() != null) {
                    this.f5358d.setColor(this.f5355a.f5370f);
                    String title = next.getTitle();
                    c cVar10 = this.f5355a;
                    int i14 = cVar10.f5367c;
                    float f16 = i14 + f9 + f15;
                    int i15 = cVar10.f5366b;
                    float f17 = cVar10.f5365a;
                    canvas.drawText(title, f16 + i15, i14 + f8 + f17 + (f13 * (f17 + i15)), this.f5358d);
                }
                i10++;
            }
        }
    }

    protected List<f> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f5356b.getSeries());
        GraphView graphView = this.f5356b;
        if (graphView.f5269h != null) {
            arrayList.addAll(graphView.getSecondScale().f());
        }
        return arrayList;
    }

    public void c() {
        c cVar = this.f5355a;
        cVar.f5372h = b.MIDDLE;
        cVar.f5365a = this.f5356b.getGridLabelRenderer().x();
        c cVar2 = this.f5355a;
        float f8 = cVar2.f5365a;
        cVar2.f5366b = (int) (f8 / 5.0f);
        cVar2.f5367c = (int) (f8 / 2.0f);
        cVar2.f5368d = 0;
        cVar2.f5369e = Color.argb(180, 100, 100, 100);
        c cVar3 = this.f5355a;
        cVar3.f5371g = (int) (cVar3.f5365a / 5.0f);
        TypedValue typedValue = new TypedValue();
        this.f5356b.getContext().getTheme().resolveAttribute(16842818, typedValue, true);
        int i8 = -16777216;
        try {
            TypedArray obtainStyledAttributes = this.f5356b.getContext().obtainStyledAttributes(typedValue.data, new int[]{16842806});
            i8 = obtainStyledAttributes.getColor(0, -16777216);
            obtainStyledAttributes.recycle();
        } catch (Exception unused) {
        }
        this.f5355a.f5370f = i8;
        this.f5359e = 0;
    }
}
