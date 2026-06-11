package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import x.d;

/* loaded from: classes.dex */
public class h extends g {

    /* renamed from: p  reason: collision with root package name */
    static final PorterDuff.Mode f3356p = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    private C0049h f3357c;

    /* renamed from: d  reason: collision with root package name */
    private PorterDuffColorFilter f3358d;

    /* renamed from: e  reason: collision with root package name */
    private ColorFilter f3359e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f3360g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f3361h;

    /* renamed from: j  reason: collision with root package name */
    private Drawable.ConstantState f3362j;

    /* renamed from: l  reason: collision with root package name */
    private final float[] f3363l;

    /* renamed from: m  reason: collision with root package name */
    private final Matrix f3364m;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f3365n;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends f {
        b() {
        }

        b(b bVar) {
            super(bVar);
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f3392b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f3391a = x.d.d(string2);
            }
            this.f3393c = w.i.g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (w.i.j(xmlPullParser, "pathData")) {
                TypedArray k8 = w.i.k(resources, theme, attributeSet, a.f3329d);
                f(k8, xmlPullParser);
                k8.recycle();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e  reason: collision with root package name */
        private int[] f3366e;

        /* renamed from: f  reason: collision with root package name */
        w.d f3367f;

        /* renamed from: g  reason: collision with root package name */
        float f3368g;

        /* renamed from: h  reason: collision with root package name */
        w.d f3369h;

        /* renamed from: i  reason: collision with root package name */
        float f3370i;

        /* renamed from: j  reason: collision with root package name */
        float f3371j;

        /* renamed from: k  reason: collision with root package name */
        float f3372k;

        /* renamed from: l  reason: collision with root package name */
        float f3373l;

        /* renamed from: m  reason: collision with root package name */
        float f3374m;

        /* renamed from: n  reason: collision with root package name */
        Paint.Cap f3375n;

        /* renamed from: o  reason: collision with root package name */
        Paint.Join f3376o;

        /* renamed from: p  reason: collision with root package name */
        float f3377p;

        c() {
            this.f3368g = 0.0f;
            this.f3370i = 1.0f;
            this.f3371j = 1.0f;
            this.f3372k = 0.0f;
            this.f3373l = 1.0f;
            this.f3374m = 0.0f;
            this.f3375n = Paint.Cap.BUTT;
            this.f3376o = Paint.Join.MITER;
            this.f3377p = 4.0f;
        }

        c(c cVar) {
            super(cVar);
            this.f3368g = 0.0f;
            this.f3370i = 1.0f;
            this.f3371j = 1.0f;
            this.f3372k = 0.0f;
            this.f3373l = 1.0f;
            this.f3374m = 0.0f;
            this.f3375n = Paint.Cap.BUTT;
            this.f3376o = Paint.Join.MITER;
            this.f3377p = 4.0f;
            this.f3366e = cVar.f3366e;
            this.f3367f = cVar.f3367f;
            this.f3368g = cVar.f3368g;
            this.f3370i = cVar.f3370i;
            this.f3369h = cVar.f3369h;
            this.f3393c = cVar.f3393c;
            this.f3371j = cVar.f3371j;
            this.f3372k = cVar.f3372k;
            this.f3373l = cVar.f3373l;
            this.f3374m = cVar.f3374m;
            this.f3375n = cVar.f3375n;
            this.f3376o = cVar.f3376o;
            this.f3377p = cVar.f3377p;
        }

        private Paint.Cap e(int i8, Paint.Cap cap) {
            return i8 != 0 ? i8 != 1 ? i8 != 2 ? cap : Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }

        private Paint.Join f(int i8, Paint.Join join) {
            return i8 != 0 ? i8 != 1 ? i8 != 2 ? join : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f3366e = null;
            if (w.i.j(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f3392b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f3391a = x.d.d(string2);
                }
                this.f3369h = w.i.e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f3371j = w.i.f(typedArray, xmlPullParser, "fillAlpha", 12, this.f3371j);
                this.f3375n = e(w.i.g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f3375n);
                this.f3376o = f(w.i.g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f3376o);
                this.f3377p = w.i.f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f3377p);
                this.f3367f = w.i.e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f3370i = w.i.f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f3370i);
                this.f3368g = w.i.f(typedArray, xmlPullParser, "strokeWidth", 4, this.f3368g);
                this.f3373l = w.i.f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f3373l);
                this.f3374m = w.i.f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f3374m);
                this.f3372k = w.i.f(typedArray, xmlPullParser, "trimPathStart", 5, this.f3372k);
                this.f3393c = w.i.g(typedArray, xmlPullParser, "fillType", 13, this.f3393c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean a() {
            return this.f3369h.i() || this.f3367f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean b(int[] iArr) {
            return this.f3367f.j(iArr) | this.f3369h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k8 = w.i.k(resources, theme, attributeSet, a.f3328c);
            h(k8, xmlPullParser, theme);
            k8.recycle();
        }

        float getFillAlpha() {
            return this.f3371j;
        }

        int getFillColor() {
            return this.f3369h.e();
        }

        float getStrokeAlpha() {
            return this.f3370i;
        }

        int getStrokeColor() {
            return this.f3367f.e();
        }

        float getStrokeWidth() {
            return this.f3368g;
        }

        float getTrimPathEnd() {
            return this.f3373l;
        }

        float getTrimPathOffset() {
            return this.f3374m;
        }

        float getTrimPathStart() {
            return this.f3372k;
        }

        void setFillAlpha(float f8) {
            this.f3371j = f8;
        }

        void setFillColor(int i8) {
            this.f3369h.k(i8);
        }

        void setStrokeAlpha(float f8) {
            this.f3370i = f8;
        }

        void setStrokeColor(int i8) {
            this.f3367f.k(i8);
        }

        void setStrokeWidth(float f8) {
            this.f3368g = f8;
        }

        void setTrimPathEnd(float f8) {
            this.f3373l = f8;
        }

        void setTrimPathOffset(float f8) {
            this.f3374m = f8;
        }

        void setTrimPathStart(float f8) {
            this.f3372k = f8;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d extends e {

        /* renamed from: a  reason: collision with root package name */
        final Matrix f3378a;

        /* renamed from: b  reason: collision with root package name */
        final ArrayList<e> f3379b;

        /* renamed from: c  reason: collision with root package name */
        float f3380c;

        /* renamed from: d  reason: collision with root package name */
        private float f3381d;

        /* renamed from: e  reason: collision with root package name */
        private float f3382e;

        /* renamed from: f  reason: collision with root package name */
        private float f3383f;

        /* renamed from: g  reason: collision with root package name */
        private float f3384g;

        /* renamed from: h  reason: collision with root package name */
        private float f3385h;

        /* renamed from: i  reason: collision with root package name */
        private float f3386i;

        /* renamed from: j  reason: collision with root package name */
        final Matrix f3387j;

        /* renamed from: k  reason: collision with root package name */
        int f3388k;

        /* renamed from: l  reason: collision with root package name */
        private int[] f3389l;

        /* renamed from: m  reason: collision with root package name */
        private String f3390m;

        public d() {
            super();
            this.f3378a = new Matrix();
            this.f3379b = new ArrayList<>();
            this.f3380c = 0.0f;
            this.f3381d = 0.0f;
            this.f3382e = 0.0f;
            this.f3383f = 1.0f;
            this.f3384g = 1.0f;
            this.f3385h = 0.0f;
            this.f3386i = 0.0f;
            this.f3387j = new Matrix();
            this.f3390m = null;
        }

        public d(d dVar, n.a<String, Object> aVar) {
            super();
            f fVar;
            this.f3378a = new Matrix();
            this.f3379b = new ArrayList<>();
            this.f3380c = 0.0f;
            this.f3381d = 0.0f;
            this.f3382e = 0.0f;
            this.f3383f = 1.0f;
            this.f3384g = 1.0f;
            this.f3385h = 0.0f;
            this.f3386i = 0.0f;
            Matrix matrix = new Matrix();
            this.f3387j = matrix;
            this.f3390m = null;
            this.f3380c = dVar.f3380c;
            this.f3381d = dVar.f3381d;
            this.f3382e = dVar.f3382e;
            this.f3383f = dVar.f3383f;
            this.f3384g = dVar.f3384g;
            this.f3385h = dVar.f3385h;
            this.f3386i = dVar.f3386i;
            this.f3389l = dVar.f3389l;
            String str = dVar.f3390m;
            this.f3390m = str;
            this.f3388k = dVar.f3388k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f3387j);
            ArrayList<e> arrayList = dVar.f3379b;
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                e eVar = arrayList.get(i8);
                if (eVar instanceof d) {
                    this.f3379b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        fVar = new c((c) eVar);
                    } else if (eVar instanceof b) {
                        fVar = new b((b) eVar);
                    } else {
                        throw new IllegalStateException("Unknown object in the tree!");
                    }
                    this.f3379b.add(fVar);
                    String str2 = fVar.f3392b;
                    if (str2 != null) {
                        aVar.put(str2, fVar);
                    }
                }
            }
        }

        private void d() {
            this.f3387j.reset();
            this.f3387j.postTranslate(-this.f3381d, -this.f3382e);
            this.f3387j.postScale(this.f3383f, this.f3384g);
            this.f3387j.postRotate(this.f3380c, 0.0f, 0.0f);
            this.f3387j.postTranslate(this.f3385h + this.f3381d, this.f3386i + this.f3382e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f3389l = null;
            this.f3380c = w.i.f(typedArray, xmlPullParser, "rotation", 5, this.f3380c);
            this.f3381d = typedArray.getFloat(1, this.f3381d);
            this.f3382e = typedArray.getFloat(2, this.f3382e);
            this.f3383f = w.i.f(typedArray, xmlPullParser, "scaleX", 3, this.f3383f);
            this.f3384g = w.i.f(typedArray, xmlPullParser, "scaleY", 4, this.f3384g);
            this.f3385h = w.i.f(typedArray, xmlPullParser, "translateX", 6, this.f3385h);
            this.f3386i = w.i.f(typedArray, xmlPullParser, "translateY", 7, this.f3386i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f3390m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean a() {
            for (int i8 = 0; i8 < this.f3379b.size(); i8++) {
                if (this.f3379b.get(i8).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.h.e
        public boolean b(int[] iArr) {
            boolean z7 = false;
            for (int i8 = 0; i8 < this.f3379b.size(); i8++) {
                z7 |= this.f3379b.get(i8).b(iArr);
            }
            return z7;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray k8 = w.i.k(resources, theme, attributeSet, a.f3327b);
            e(k8, xmlPullParser);
            k8.recycle();
        }

        public String getGroupName() {
            return this.f3390m;
        }

        public Matrix getLocalMatrix() {
            return this.f3387j;
        }

        public float getPivotX() {
            return this.f3381d;
        }

        public float getPivotY() {
            return this.f3382e;
        }

        public float getRotation() {
            return this.f3380c;
        }

        public float getScaleX() {
            return this.f3383f;
        }

        public float getScaleY() {
            return this.f3384g;
        }

        public float getTranslateX() {
            return this.f3385h;
        }

        public float getTranslateY() {
            return this.f3386i;
        }

        public void setPivotX(float f8) {
            if (f8 != this.f3381d) {
                this.f3381d = f8;
                d();
            }
        }

        public void setPivotY(float f8) {
            if (f8 != this.f3382e) {
                this.f3382e = f8;
                d();
            }
        }

        public void setRotation(float f8) {
            if (f8 != this.f3380c) {
                this.f3380c = f8;
                d();
            }
        }

        public void setScaleX(float f8) {
            if (f8 != this.f3383f) {
                this.f3383f = f8;
                d();
            }
        }

        public void setScaleY(float f8) {
            if (f8 != this.f3384g) {
                this.f3384g = f8;
                d();
            }
        }

        public void setTranslateX(float f8) {
            if (f8 != this.f3385h) {
                this.f3385h = f8;
                d();
            }
        }

        public void setTranslateY(float f8) {
            if (f8 != this.f3386i) {
                this.f3386i = f8;
                d();
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static abstract class f extends e {

        /* renamed from: a  reason: collision with root package name */
        protected d.b[] f3391a;

        /* renamed from: b  reason: collision with root package name */
        String f3392b;

        /* renamed from: c  reason: collision with root package name */
        int f3393c;

        /* renamed from: d  reason: collision with root package name */
        int f3394d;

        public f() {
            super();
            this.f3391a = null;
            this.f3393c = 0;
        }

        public f(f fVar) {
            super();
            this.f3391a = null;
            this.f3393c = 0;
            this.f3392b = fVar.f3392b;
            this.f3394d = fVar.f3394d;
            this.f3391a = x.d.f(fVar.f3391a);
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            d.b[] bVarArr = this.f3391a;
            if (bVarArr != null) {
                d.b.e(bVarArr, path);
            }
        }

        public d.b[] getPathData() {
            return this.f3391a;
        }

        public String getPathName() {
            return this.f3392b;
        }

        public void setPathData(d.b[] bVarArr) {
            if (!x.d.b(this.f3391a, bVarArr)) {
                this.f3391a = x.d.f(bVarArr);
            } else {
                x.d.j(this.f3391a, bVarArr);
            }
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class g {

        /* renamed from: q  reason: collision with root package name */
        private static final Matrix f3395q = new Matrix();

        /* renamed from: a  reason: collision with root package name */
        private final Path f3396a;

        /* renamed from: b  reason: collision with root package name */
        private final Path f3397b;

        /* renamed from: c  reason: collision with root package name */
        private final Matrix f3398c;

        /* renamed from: d  reason: collision with root package name */
        Paint f3399d;

        /* renamed from: e  reason: collision with root package name */
        Paint f3400e;

        /* renamed from: f  reason: collision with root package name */
        private PathMeasure f3401f;

        /* renamed from: g  reason: collision with root package name */
        private int f3402g;

        /* renamed from: h  reason: collision with root package name */
        final d f3403h;

        /* renamed from: i  reason: collision with root package name */
        float f3404i;

        /* renamed from: j  reason: collision with root package name */
        float f3405j;

        /* renamed from: k  reason: collision with root package name */
        float f3406k;

        /* renamed from: l  reason: collision with root package name */
        float f3407l;

        /* renamed from: m  reason: collision with root package name */
        int f3408m;

        /* renamed from: n  reason: collision with root package name */
        String f3409n;

        /* renamed from: o  reason: collision with root package name */
        Boolean f3410o;

        /* renamed from: p  reason: collision with root package name */
        final n.a<String, Object> f3411p;

        public g() {
            this.f3398c = new Matrix();
            this.f3404i = 0.0f;
            this.f3405j = 0.0f;
            this.f3406k = 0.0f;
            this.f3407l = 0.0f;
            this.f3408m = 255;
            this.f3409n = null;
            this.f3410o = null;
            this.f3411p = new n.a<>();
            this.f3403h = new d();
            this.f3396a = new Path();
            this.f3397b = new Path();
        }

        public g(g gVar) {
            this.f3398c = new Matrix();
            this.f3404i = 0.0f;
            this.f3405j = 0.0f;
            this.f3406k = 0.0f;
            this.f3407l = 0.0f;
            this.f3408m = 255;
            this.f3409n = null;
            this.f3410o = null;
            n.a<String, Object> aVar = new n.a<>();
            this.f3411p = aVar;
            this.f3403h = new d(gVar.f3403h, aVar);
            this.f3396a = new Path(gVar.f3396a);
            this.f3397b = new Path(gVar.f3397b);
            this.f3404i = gVar.f3404i;
            this.f3405j = gVar.f3405j;
            this.f3406k = gVar.f3406k;
            this.f3407l = gVar.f3407l;
            this.f3402g = gVar.f3402g;
            this.f3408m = gVar.f3408m;
            this.f3409n = gVar.f3409n;
            String str = gVar.f3409n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.f3410o = gVar.f3410o;
        }

        private static float a(float f8, float f9, float f10, float f11) {
            return (f8 * f11) - (f9 * f10);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            dVar.f3378a.set(matrix);
            dVar.f3378a.preConcat(dVar.f3387j);
            canvas.save();
            for (int i10 = 0; i10 < dVar.f3379b.size(); i10++) {
                e eVar = dVar.f3379b.get(i10);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f3378a, canvas, i8, i9, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i8, i9, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            float f8 = i8 / this.f3406k;
            float f9 = i9 / this.f3407l;
            float min = Math.min(f8, f9);
            Matrix matrix = dVar.f3378a;
            this.f3398c.set(matrix);
            this.f3398c.postScale(f8, f9);
            float e8 = e(matrix);
            if (e8 != 0.0f) {
                fVar.d(this.f3396a);
                Path path = this.f3396a;
                this.f3397b.reset();
                if (fVar.c()) {
                    this.f3397b.setFillType(fVar.f3393c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    this.f3397b.addPath(path, this.f3398c);
                    canvas.clipPath(this.f3397b);
                    return;
                }
                c cVar = (c) fVar;
                float f10 = cVar.f3372k;
                if (!(f10 == 0.0f && cVar.f3373l == 1.0f)) {
                    float f11 = cVar.f3374m;
                    float f12 = (f10 + f11) % 1.0f;
                    float f13 = (cVar.f3373l + f11) % 1.0f;
                    if (this.f3401f == null) {
                        this.f3401f = new PathMeasure();
                    }
                    this.f3401f.setPath(this.f3396a, false);
                    float length = this.f3401f.getLength();
                    float f14 = f12 * length;
                    float f15 = f13 * length;
                    path.reset();
                    if (f14 > f15) {
                        this.f3401f.getSegment(f14, length, path, true);
                        this.f3401f.getSegment(0.0f, f15, path, true);
                    } else {
                        this.f3401f.getSegment(f14, f15, path, true);
                    }
                    path.rLineTo(0.0f, 0.0f);
                }
                this.f3397b.addPath(path, this.f3398c);
                if (cVar.f3369h.l()) {
                    w.d dVar2 = cVar.f3369h;
                    if (this.f3400e == null) {
                        Paint paint = new Paint(1);
                        this.f3400e = paint;
                        paint.setStyle(Paint.Style.FILL);
                    }
                    Paint paint2 = this.f3400e;
                    if (dVar2.h()) {
                        Shader f16 = dVar2.f();
                        f16.setLocalMatrix(this.f3398c);
                        paint2.setShader(f16);
                        paint2.setAlpha(Math.round(cVar.f3371j * 255.0f));
                    } else {
                        paint2.setShader(null);
                        paint2.setAlpha(255);
                        paint2.setColor(h.a(dVar2.e(), cVar.f3371j));
                    }
                    paint2.setColorFilter(colorFilter);
                    this.f3397b.setFillType(cVar.f3393c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                    canvas.drawPath(this.f3397b, paint2);
                }
                if (cVar.f3367f.l()) {
                    w.d dVar3 = cVar.f3367f;
                    if (this.f3399d == null) {
                        Paint paint3 = new Paint(1);
                        this.f3399d = paint3;
                        paint3.setStyle(Paint.Style.STROKE);
                    }
                    Paint paint4 = this.f3399d;
                    Paint.Join join = cVar.f3376o;
                    if (join != null) {
                        paint4.setStrokeJoin(join);
                    }
                    Paint.Cap cap = cVar.f3375n;
                    if (cap != null) {
                        paint4.setStrokeCap(cap);
                    }
                    paint4.setStrokeMiter(cVar.f3377p);
                    if (dVar3.h()) {
                        Shader f17 = dVar3.f();
                        f17.setLocalMatrix(this.f3398c);
                        paint4.setShader(f17);
                        paint4.setAlpha(Math.round(cVar.f3370i * 255.0f));
                    } else {
                        paint4.setShader(null);
                        paint4.setAlpha(255);
                        paint4.setColor(h.a(dVar3.e(), cVar.f3370i));
                    }
                    paint4.setColorFilter(colorFilter);
                    paint4.setStrokeWidth(cVar.f3368g * min * e8);
                    canvas.drawPath(this.f3397b, paint4);
                }
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float a8 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
            if (max > 0.0f) {
                return Math.abs(a8) / max;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i8, int i9, ColorFilter colorFilter) {
            c(this.f3403h, f3395q, canvas, i8, i9, colorFilter);
        }

        public boolean f() {
            if (this.f3410o == null) {
                this.f3410o = Boolean.valueOf(this.f3403h.a());
            }
            return this.f3410o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f3403h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f3408m;
        }

        public void setAlpha(float f8) {
            setRootAlpha((int) (f8 * 255.0f));
        }

        public void setRootAlpha(int i8) {
            this.f3408m = i8;
        }
    }

    /* INFO: Access modifiers changed from: private */
    /* renamed from: androidx.vectordrawable.graphics.drawable.h$h  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0049h extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        int f3412a;

        /* renamed from: b  reason: collision with root package name */
        g f3413b;

        /* renamed from: c  reason: collision with root package name */
        ColorStateList f3414c;

        /* renamed from: d  reason: collision with root package name */
        PorterDuff.Mode f3415d;

        /* renamed from: e  reason: collision with root package name */
        boolean f3416e;

        /* renamed from: f  reason: collision with root package name */
        Bitmap f3417f;

        /* renamed from: g  reason: collision with root package name */
        ColorStateList f3418g;

        /* renamed from: h  reason: collision with root package name */
        PorterDuff.Mode f3419h;

        /* renamed from: i  reason: collision with root package name */
        int f3420i;

        /* renamed from: j  reason: collision with root package name */
        boolean f3421j;

        /* renamed from: k  reason: collision with root package name */
        boolean f3422k;

        /* renamed from: l  reason: collision with root package name */
        Paint f3423l;

        public C0049h() {
            this.f3414c = null;
            this.f3415d = h.f3356p;
            this.f3413b = new g();
        }

        public C0049h(C0049h hVar) {
            this.f3414c = null;
            this.f3415d = h.f3356p;
            if (hVar != null) {
                this.f3412a = hVar.f3412a;
                g gVar = new g(hVar.f3413b);
                this.f3413b = gVar;
                if (hVar.f3413b.f3400e != null) {
                    gVar.f3400e = new Paint(hVar.f3413b.f3400e);
                }
                if (hVar.f3413b.f3399d != null) {
                    this.f3413b.f3399d = new Paint(hVar.f3413b.f3399d);
                }
                this.f3414c = hVar.f3414c;
                this.f3415d = hVar.f3415d;
                this.f3416e = hVar.f3416e;
            }
        }

        public boolean a(int i8, int i9) {
            return i8 == this.f3417f.getWidth() && i9 == this.f3417f.getHeight();
        }

        public boolean b() {
            return !this.f3422k && this.f3418g == this.f3414c && this.f3419h == this.f3415d && this.f3421j == this.f3416e && this.f3420i == this.f3413b.getRootAlpha();
        }

        public void c(int i8, int i9) {
            if (this.f3417f == null || !a(i8, i9)) {
                this.f3417f = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
                this.f3422k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f3417f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f3423l == null) {
                Paint paint = new Paint();
                this.f3423l = paint;
                paint.setFilterBitmap(true);
            }
            this.f3423l.setAlpha(this.f3413b.getRootAlpha());
            this.f3423l.setColorFilter(colorFilter);
            return this.f3423l;
        }

        public boolean f() {
            return this.f3413b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f3413b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3412a;
        }

        public boolean h(int[] iArr) {
            boolean g8 = this.f3413b.g(iArr);
            this.f3422k |= g8;
            return g8;
        }

        public void i() {
            this.f3418g = this.f3414c;
            this.f3419h = this.f3415d;
            this.f3420i = this.f3413b.getRootAlpha();
            this.f3421j = this.f3416e;
            this.f3422k = false;
        }

        public void j(int i8, int i9) {
            this.f3417f.eraseColor(0);
            this.f3413b.b(new Canvas(this.f3417f), i8, i9, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new h(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new h(this);
        }
    }

    /* loaded from: classes.dex */
    private static class i extends Drawable.ConstantState {

        /* renamed from: a  reason: collision with root package name */
        private final Drawable.ConstantState f3424a;

        public i(Drawable.ConstantState constantState) {
            this.f3424a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f3424a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3424a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVar = new h();
            hVar.f3355a = (VectorDrawable) this.f3424a.newDrawable();
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            h hVar = new h();
            hVar.f3355a = (VectorDrawable) this.f3424a.newDrawable(resources);
            return hVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            h hVar = new h();
            hVar.f3355a = (VectorDrawable) this.f3424a.newDrawable(resources, theme);
            return hVar;
        }
    }

    h() {
        this.f3361h = true;
        this.f3363l = new float[9];
        this.f3364m = new Matrix();
        this.f3365n = new Rect();
        this.f3357c = new C0049h();
    }

    h(C0049h hVar) {
        this.f3361h = true;
        this.f3363l = new float[9];
        this.f3364m = new Matrix();
        this.f3365n = new Rect();
        this.f3357c = hVar;
        this.f3358d = j(this.f3358d, hVar.f3414c, hVar.f3415d);
    }

    static int a(int i8, float f8) {
        return (i8 & 16777215) | (((int) (Color.alpha(i8) * f8)) << 24);
    }

    public static h b(Resources resources, int i8, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            h hVar = new h();
            hVar.f3355a = w.h.e(resources, i8, theme);
            hVar.f3362j = new i(hVar.f3355a.getConstantState());
            return hVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i8);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            while (true) {
                next = xml.next();
                if (next == 2 || next == 1) {
                    break;
                }
            }
            if (next == 2) {
                return c(resources, xml, asAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException | XmlPullParserException e8) {
            Log.e("VectorDrawableCompat", "parser error", e8);
            return null;
        }
    }

    public static h c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        h hVar = new h();
        hVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return hVar;
    }

    /* WARN: Multi-variable type inference failed */
    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i8;
        int i9;
        b bVar;
        C0049h hVar = this.f3357c;
        g gVar = hVar.f3413b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f3403h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z7 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f3379b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f3411p.put(cVar.getPathName(), cVar);
                    }
                    z7 = false;
                    bVar = cVar;
                } else if ("clip-path".equals(name)) {
                    b bVar2 = new b();
                    bVar2.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f3379b.add(bVar2);
                    String pathName = bVar2.getPathName();
                    bVar = bVar2;
                    if (pathName != null) {
                        gVar.f3411p.put(bVar2.getPathName(), bVar2);
                        bVar = bVar2;
                    }
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f3379b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f3411p.put(dVar2.getGroupName(), dVar2);
                    }
                    i8 = hVar.f3412a;
                    i9 = dVar2.f3388k;
                    hVar.f3412a = i9 | i8;
                }
                i8 = hVar.f3412a;
                i9 = bVar.f3394d;
                hVar.f3412a = i9 | i8;
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z7) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && y.a.f(this) == 1;
    }

    private static PorterDuff.Mode g(int i8, PorterDuff.Mode mode) {
        if (i8 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i8 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i8 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i8) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        C0049h hVar = this.f3357c;
        g gVar = hVar.f3413b;
        hVar.f3415d = g(w.i.g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList c8 = w.i.c(typedArray, xmlPullParser, theme, "tint", 1);
        if (c8 != null) {
            hVar.f3414c = c8;
        }
        hVar.f3416e = w.i.a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f3416e);
        gVar.f3406k = w.i.f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f3406k);
        float f8 = w.i.f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f3407l);
        gVar.f3407l = f8;
        if (gVar.f3406k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f8 > 0.0f) {
            gVar.f3404i = typedArray.getDimension(3, gVar.f3404i);
            float dimension = typedArray.getDimension(2, gVar.f3405j);
            gVar.f3405j = dimension;
            if (gVar.f3404i <= 0.0f) {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                gVar.setAlpha(w.i.f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
                String string = typedArray.getString(0);
                if (string != null) {
                    gVar.f3409n = string;
                    gVar.f3411p.put(string, gVar);
                }
            } else {
                throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f3355a;
        if (drawable == null) {
            return false;
        }
        y.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* INFO: Access modifiers changed from: package-private */
    public Object d(String str) {
        return this.f3357c.f3413b.f3411p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f3365n);
        if (this.f3365n.width() > 0 && this.f3365n.height() > 0) {
            ColorFilter colorFilter = this.f3359e;
            if (colorFilter == null) {
                colorFilter = this.f3358d;
            }
            canvas.getMatrix(this.f3364m);
            this.f3364m.getValues(this.f3363l);
            float abs = Math.abs(this.f3363l[0]);
            float abs2 = Math.abs(this.f3363l[4]);
            float abs3 = Math.abs(this.f3363l[1]);
            float abs4 = Math.abs(this.f3363l[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (this.f3365n.width() * abs));
            int min2 = Math.min(2048, (int) (this.f3365n.height() * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                Rect rect = this.f3365n;
                canvas.translate(rect.left, rect.top);
                if (f()) {
                    canvas.translate(this.f3365n.width(), 0.0f);
                    canvas.scale(-1.0f, 1.0f);
                }
                this.f3365n.offsetTo(0, 0);
                this.f3357c.c(min, min2);
                if (!this.f3361h) {
                    this.f3357c.j(min, min2);
                } else if (!this.f3357c.b()) {
                    this.f3357c.j(min, min2);
                    this.f3357c.i();
                }
                this.f3357c.d(canvas, colorFilter, this.f3365n);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f3355a;
        return drawable != null ? y.a.d(drawable) : this.f3357c.f3413b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f3355a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3357c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f3355a;
        return drawable != null ? y.a.e(drawable) : this.f3359e;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f3355a != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f3355a.getConstantState());
        }
        this.f3357c.f3412a = getChangingConfigurations();
        return this.f3357c;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3355a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f3357c.f3413b.f3405j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3355a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f3357c.f3413b.f3404i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(boolean z7) {
        this.f3361h = z7;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            y.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0049h hVar = this.f3357c;
        hVar.f3413b = new g();
        TypedArray k8 = w.i.k(resources, theme, attributeSet, a.f3326a);
        i(k8, xmlPullParser, theme);
        k8.recycle();
        hVar.f3412a = getChangingConfigurations();
        hVar.f3422k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f3358d = j(this.f3358d, hVar.f3414c, hVar.f3415d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f3355a;
        return drawable != null ? y.a.h(drawable) : this.f3357c.f3416e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C0049h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f3355a;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.f3357c) != null && (hVar.g() || ((colorStateList = this.f3357c.f3414c) != null && colorStateList.isStateful())));
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f3360g && super.mutate() == this) {
            this.f3357c = new C0049h(this.f3357c);
            this.f3360g = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z7 = false;
        C0049h hVar = this.f3357c;
        ColorStateList colorStateList = hVar.f3414c;
        if (!(colorStateList == null || (mode = hVar.f3415d) == null)) {
            this.f3358d = j(this.f3358d, colorStateList, mode);
            invalidateSelf();
            z7 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z7;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j8) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j8);
        } else {
            super.scheduleSelf(runnable, j8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.setAlpha(i8);
        } else if (this.f3357c.f3413b.getRootAlpha() != i8) {
            this.f3357c.f3413b.setRootAlpha(i8);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z7) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            y.a.j(drawable, z7);
        } else {
            this.f3357c.f3416e = z7;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i8) {
        super.setChangingConfigurations(i8);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i8, PorterDuff.Mode mode) {
        super.setColorFilter(i8, mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.f3359e = colorFilter;
        invalidateSelf();
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z7) {
        super.setFilterBitmap(z7);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f8, float f9) {
        super.setHotspot(f8, f9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i8, int i9, int i10, int i11) {
        super.setHotspotBounds(i8, i9, i10, i11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTint(int i8) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            y.a.n(drawable, i8);
        } else {
            setTintList(ColorStateList.valueOf(i8));
        }
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            y.a.o(drawable, colorStateList);
            return;
        }
        C0049h hVar = this.f3357c;
        if (hVar.f3414c != colorStateList) {
            hVar.f3414c = colorStateList;
            this.f3358d = j(this.f3358d, colorStateList, hVar.f3415d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, y.b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            y.a.p(drawable, mode);
            return;
        }
        C0049h hVar = this.f3357c;
        if (hVar.f3415d != mode) {
            hVar.f3415d = mode;
            this.f3358d = j(this.f3358d, hVar.f3414c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        Drawable drawable = this.f3355a;
        return drawable != null ? drawable.setVisible(z7, z8) : super.setVisible(z7, z8);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f3355a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
