package androidx.constraintlayout.motion.widget;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import p.a;
import p.b;
import t.c;
import t.d;
import t.e;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    boolean f1263a;

    /* renamed from: b  reason: collision with root package name */
    private k f1264b;

    /* renamed from: c  reason: collision with root package name */
    private k f1265c;

    /* renamed from: d  reason: collision with root package name */
    private f f1266d;

    /* renamed from: e  reason: collision with root package name */
    private f f1267e;

    /* renamed from: f  reason: collision with root package name */
    private a[] f1268f;

    /* renamed from: g  reason: collision with root package name */
    private a f1269g;

    /* renamed from: h  reason: collision with root package name */
    float f1270h;

    /* renamed from: i  reason: collision with root package name */
    float f1271i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f1272j;

    /* renamed from: k  reason: collision with root package name */
    private double[] f1273k;

    /* renamed from: l  reason: collision with root package name */
    private double[] f1274l;

    /* renamed from: m  reason: collision with root package name */
    private String[] f1275m;

    /* renamed from: n  reason: collision with root package name */
    private float[] f1276n;

    /* renamed from: o  reason: collision with root package name */
    private ArrayList<k> f1277o;

    /* renamed from: p  reason: collision with root package name */
    private HashMap<String, e> f1278p;

    /* renamed from: q  reason: collision with root package name */
    private HashMap<String, d> f1279q;

    /* renamed from: r  reason: collision with root package name */
    private HashMap<String, c> f1280r;

    /* renamed from: s  reason: collision with root package name */
    private e[] f1281s;

    /* renamed from: t  reason: collision with root package name */
    private int f1282t;

    /* renamed from: u  reason: collision with root package name */
    private View f1283u;

    /* renamed from: v  reason: collision with root package name */
    private int f1284v;

    /* renamed from: w  reason: collision with root package name */
    private float f1285w;

    /* renamed from: x  reason: collision with root package name */
    private Interpolator f1286x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f1287y;

    private float a(float f8, float[] fArr) {
        float f9 = 0.0f;
        float f10 = 1.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f11 = this.f1271i;
            if (f11 != 1.0d) {
                float f12 = this.f1270h;
                if (f8 < f12) {
                    f8 = 0.0f;
                }
                if (f8 > f12 && f8 < 1.0d) {
                    f8 = Math.min((f8 - f12) * f11, 1.0f);
                }
            }
        }
        b bVar = this.f1264b.f1334a;
        float f13 = Float.NaN;
        Iterator<k> it = this.f1277o.iterator();
        while (it.hasNext()) {
            k next = it.next();
            b bVar2 = next.f1334a;
            if (bVar2 != null) {
                float f14 = next.f1336d;
                if (f14 < f8) {
                    bVar = bVar2;
                    f9 = f14;
                } else if (Float.isNaN(f13)) {
                    f13 = next.f1336d;
                }
            }
        }
        if (bVar != null) {
            if (!Float.isNaN(f13)) {
                f10 = f13;
            }
            float f15 = f10 - f9;
            double d8 = (f8 - f9) / f15;
            f8 = (((float) bVar.a(d8)) * f15) + f9;
            if (fArr != null) {
                fArr[0] = (float) bVar.b(d8);
            }
        }
        return f8;
    }

    public void b(double d8, float[] fArr, float[] fArr2) {
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f1268f[0].b(d8, dArr);
        this.f1268f[0].d(d8, dArr2);
        Arrays.fill(fArr2, 0.0f);
        this.f1264b.b(d8, this.f1272j, dArr, fArr, dArr2, fArr2);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean c(View view, float f8, long j8, p.c cVar) {
        boolean z7;
        e.a aVar;
        char c8;
        double d8;
        View view2;
        float a8 = a(f8, null);
        int i8 = this.f1284v;
        if (i8 != d.f1260a) {
            float f9 = 1.0f / i8;
            float floor = ((float) Math.floor(a8 / f9)) * f9;
            float f10 = (a8 % f9) / f9;
            if (!Float.isNaN(this.f1285w)) {
                f10 = (f10 + this.f1285w) % 1.0f;
            }
            Interpolator interpolator = this.f1286x;
            a8 = ((interpolator != null ? interpolator.getInterpolation(f10) : ((double) f10) > 0.5d ? 1.0f : 0.0f) * f9) + floor;
        }
        HashMap<String, d> hashMap = this.f1279q;
        if (hashMap != null) {
            for (d dVar : hashMap.values()) {
                dVar.b(view, a8);
            }
        }
        HashMap<String, e> hashMap2 = this.f1278p;
        if (hashMap2 != null) {
            e.a aVar2 = null;
            boolean z8 = false;
            for (e eVar : hashMap2.values()) {
                if (eVar instanceof e.a) {
                    aVar2 = (e.a) eVar;
                } else {
                    z8 |= eVar.b(view, a8, j8, cVar);
                }
            }
            z7 = z8;
            aVar = aVar2;
        } else {
            aVar = null;
            z7 = false;
        }
        a[] aVarArr = this.f1268f;
        if (aVarArr != null) {
            double d9 = a8;
            aVarArr[0].b(d9, this.f1273k);
            this.f1268f[0].d(d9, this.f1274l);
            a aVar3 = this.f1269g;
            if (aVar3 != null) {
                double[] dArr = this.f1273k;
                if (dArr.length > 0) {
                    aVar3.b(d9, dArr);
                    this.f1269g.d(d9, this.f1274l);
                }
            }
            if (!this.f1287y) {
                d8 = d9;
                this.f1264b.c(a8, view, this.f1272j, this.f1273k, this.f1274l, null, this.f1263a);
                this.f1263a = false;
            } else {
                d8 = d9;
            }
            if (this.f1282t != d.f1260a) {
                if (this.f1283u == null) {
                    this.f1283u = ((View) view.getParent()).findViewById(this.f1282t);
                }
                if (this.f1283u != null) {
                    float top = (view2.getTop() + this.f1283u.getBottom()) / 2.0f;
                    float left = (this.f1283u.getLeft() + this.f1283u.getRight()) / 2.0f;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(left - view.getLeft());
                        view.setPivotY(top - view.getTop());
                    }
                }
            }
            HashMap<String, d> hashMap3 = this.f1279q;
            if (hashMap3 != null) {
                for (d dVar2 : hashMap3.values()) {
                    if (dVar2 instanceof d.a) {
                        double[] dArr2 = this.f1274l;
                        if (dArr2.length > 1) {
                            ((d.a) dVar2).c(view, a8, dArr2[0], dArr2[1]);
                        }
                    }
                }
            }
            if (aVar != null) {
                double[] dArr3 = this.f1274l;
                c8 = 1;
                z7 |= aVar.c(view, cVar, a8, j8, dArr3[0], dArr3[1]);
            } else {
                c8 = 1;
            }
            int i9 = 1;
            while (true) {
                a[] aVarArr2 = this.f1268f;
                if (i9 >= aVarArr2.length) {
                    break;
                }
                aVarArr2[i9].c(d8, this.f1276n);
                t.a.b(this.f1264b.f1348z.get(this.f1275m[i9 - 1]), view, this.f1276n);
                i9++;
            }
            f fVar = this.f1266d;
            if (fVar.f1261a == 0) {
                if (a8 > 0.0f) {
                    if (a8 >= 1.0f) {
                        fVar = this.f1267e;
                    } else if (this.f1267e.f1262c != fVar.f1262c) {
                        view.setVisibility(0);
                    }
                }
                view.setVisibility(fVar.f1262c);
            }
            if (this.f1281s != null) {
                int i10 = 0;
                while (true) {
                    e[] eVarArr = this.f1281s;
                    if (i10 >= eVarArr.length) {
                        break;
                    }
                    eVarArr[i10].a(a8, view);
                    i10++;
                }
            }
        } else {
            c8 = 1;
            k kVar = this.f1264b;
            float f11 = kVar.f1338g;
            k kVar2 = this.f1265c;
            float f12 = f11 + ((kVar2.f1338g - f11) * a8);
            float f13 = kVar.f1339h;
            float f14 = f13 + ((kVar2.f1339h - f13) * a8);
            float f15 = kVar.f1340j;
            float f16 = kVar2.f1340j;
            float f17 = kVar.f1341l;
            float f18 = kVar2.f1341l;
            float f19 = f12 + 0.5f;
            int i11 = (int) f19;
            float f20 = f14 + 0.5f;
            int i12 = (int) f20;
            int i13 = (int) (f19 + ((f16 - f15) * a8) + f15);
            int i14 = (int) (f20 + ((f18 - f17) * a8) + f17);
            int i15 = i13 - i11;
            int i16 = i14 - i12;
            if (!(f16 == f15 && f18 == f17 && !this.f1263a)) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i15, 1073741824), View.MeasureSpec.makeMeasureSpec(i16, 1073741824));
                this.f1263a = false;
            }
            view.layout(i11, i12, i13, i14);
        }
        HashMap<String, c> hashMap4 = this.f1280r;
        if (hashMap4 != null) {
            for (c cVar2 : hashMap4.values()) {
                if (cVar2 instanceof c.a) {
                    double[] dArr4 = this.f1274l;
                    ((c.a) cVar2).c(view, a8, dArr4[0], dArr4[c8]);
                } else {
                    cVar2.b(view, a8);
                }
            }
        }
        return z7;
    }

    public String toString() {
        return " start: x: " + this.f1264b.f1338g + " y: " + this.f1264b.f1339h + " end: x: " + this.f1265c.f1338g + " y: " + this.f1265c.f1339h;
    }
}
