package w1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class o {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public float f10976a;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public float f10977b;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public float f10978c;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public float f10979d;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public float f10980e;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public float f10981f;

    /* renamed from: g  reason: collision with root package name */
    private final List<f> f10982g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<g> f10983h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private boolean f10984i;

    /* loaded from: classes.dex */
    class a extends g {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f10985b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Matrix f10986c;

        a(List list, Matrix matrix) {
            this.f10985b = list;
            this.f10986c = matrix;
        }

        @Override // w1.o.g
        public void a(Matrix matrix, v1.a aVar, int i8, Canvas canvas) {
            for (g gVar : this.f10985b) {
                gVar.a(this.f10986c, aVar, i8, canvas);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends g {

        /* renamed from: b  reason: collision with root package name */
        private final d f10988b;

        public b(d dVar) {
            this.f10988b = dVar;
        }

        @Override // w1.o.g
        public void a(Matrix matrix, v1.a aVar, int i8, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f10988b.k(), this.f10988b.o(), this.f10988b.l(), this.f10988b.j()), i8, this.f10988b.m(), this.f10988b.n());
        }
    }

    /* loaded from: classes.dex */
    static class c extends g {

        /* renamed from: b  reason: collision with root package name */
        private final e f10989b;

        /* renamed from: c  reason: collision with root package name */
        private final float f10990c;

        /* renamed from: d  reason: collision with root package name */
        private final float f10991d;

        public c(e eVar, float f8, float f9) {
            this.f10989b = eVar;
            this.f10990c = f8;
            this.f10991d = f9;
        }

        @Override // w1.o.g
        public void a(Matrix matrix, v1.a aVar, int i8, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f10989b.f11000c - this.f10991d, this.f10989b.f10999b - this.f10990c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f10990c, this.f10991d);
            matrix2.preRotate(c());
            aVar.b(canvas, matrix2, rectF, i8);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f10989b.f11000c - this.f10991d) / (this.f10989b.f10999b - this.f10990c)));
        }
    }

    /* loaded from: classes.dex */
    public static class d extends f {

        /* renamed from: h  reason: collision with root package name */
        private static final RectF f10992h = new RectF();
        @Deprecated

        /* renamed from: b  reason: collision with root package name */
        public float f10993b;
        @Deprecated

        /* renamed from: c  reason: collision with root package name */
        public float f10994c;
        @Deprecated

        /* renamed from: d  reason: collision with root package name */
        public float f10995d;
        @Deprecated

        /* renamed from: e  reason: collision with root package name */
        public float f10996e;
        @Deprecated

        /* renamed from: f  reason: collision with root package name */
        public float f10997f;
        @Deprecated

        /* renamed from: g  reason: collision with root package name */
        public float f10998g;

        public d(float f8, float f9, float f10, float f11) {
            q(f8);
            u(f9);
            r(f10);
            p(f11);
        }

        /* INFO: Access modifiers changed from: private */
        public float j() {
            return this.f10996e;
        }

        /* INFO: Access modifiers changed from: private */
        public float k() {
            return this.f10993b;
        }

        /* INFO: Access modifiers changed from: private */
        public float l() {
            return this.f10995d;
        }

        /* INFO: Access modifiers changed from: private */
        public float m() {
            return this.f10997f;
        }

        /* INFO: Access modifiers changed from: private */
        public float n() {
            return this.f10998g;
        }

        /* INFO: Access modifiers changed from: private */
        public float o() {
            return this.f10994c;
        }

        private void p(float f8) {
            this.f10996e = f8;
        }

        private void q(float f8) {
            this.f10993b = f8;
        }

        private void r(float f8) {
            this.f10995d = f8;
        }

        /* INFO: Access modifiers changed from: private */
        public void s(float f8) {
            this.f10997f = f8;
        }

        /* INFO: Access modifiers changed from: private */
        public void t(float f8) {
            this.f10998g = f8;
        }

        private void u(float f8) {
            this.f10994c = f8;
        }

        @Override // w1.o.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11001a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f10992h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static class e extends f {

        /* renamed from: b  reason: collision with root package name */
        private float f10999b;

        /* renamed from: c  reason: collision with root package name */
        private float f11000c;

        @Override // w1.o.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f11001a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f10999b, this.f11000c);
            path.transform(matrix);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {

        /* renamed from: a  reason: collision with root package name */
        protected final Matrix f11001a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class g {

        /* renamed from: a  reason: collision with root package name */
        static final Matrix f11002a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, v1.a aVar, int i8, Canvas canvas);

        public final void b(v1.a aVar, int i8, Canvas canvas) {
            a(f11002a, aVar, i8, canvas);
        }
    }

    public o() {
        n(0.0f, 0.0f);
    }

    private void b(float f8) {
        if (g() != f8) {
            float g8 = ((f8 - g()) + 360.0f) % 360.0f;
            if (g8 <= 180.0f) {
                d dVar = new d(i(), j(), i(), j());
                dVar.s(g());
                dVar.t(g8);
                this.f10983h.add(new b(dVar));
                p(f8);
            }
        }
    }

    private void c(g gVar, float f8, float f9) {
        b(f8);
        this.f10983h.add(gVar);
        p(f9);
    }

    private float g() {
        return this.f10980e;
    }

    private float h() {
        return this.f10981f;
    }

    private void p(float f8) {
        this.f10980e = f8;
    }

    private void q(float f8) {
        this.f10981f = f8;
    }

    private void r(float f8) {
        this.f10978c = f8;
    }

    private void s(float f8) {
        this.f10979d = f8;
    }

    private void t(float f8) {
        this.f10976a = f8;
    }

    private void u(float f8) {
        this.f10977b = f8;
    }

    public void a(float f8, float f9, float f10, float f11, float f12, float f13) {
        d dVar = new d(f8, f9, f10, f11);
        dVar.s(f12);
        dVar.t(f13);
        this.f10982g.add(dVar);
        b bVar = new b(dVar);
        float f14 = f12 + f13;
        boolean z7 = f13 < 0.0f;
        if (z7) {
            f12 = (f12 + 180.0f) % 360.0f;
        }
        c(bVar, f12, z7 ? (180.0f + f14) % 360.0f : f14);
        double d8 = f14;
        r(((f8 + f10) * 0.5f) + (((f10 - f8) / 2.0f) * ((float) Math.cos(Math.toRadians(d8)))));
        s(((f9 + f11) * 0.5f) + (((f11 - f9) / 2.0f) * ((float) Math.sin(Math.toRadians(d8)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f10982g.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f10982g.get(i8).a(matrix, path);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f10984i;
    }

    /* INFO: Access modifiers changed from: package-private */
    public g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f10983h), new Matrix(matrix));
    }

    /* INFO: Access modifiers changed from: package-private */
    public float i() {
        return this.f10978c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float j() {
        return this.f10979d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float k() {
        return this.f10976a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public float l() {
        return this.f10977b;
    }

    public void m(float f8, float f9) {
        e eVar = new e();
        eVar.f10999b = f8;
        eVar.f11000c = f9;
        this.f10982g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f8);
        s(f9);
    }

    public void n(float f8, float f9) {
        o(f8, f9, 270.0f, 0.0f);
    }

    public void o(float f8, float f9, float f10, float f11) {
        t(f8);
        u(f9);
        r(f8);
        s(f9);
        p(f10);
        q((f10 + f11) % 360.0f);
        this.f10982g.clear();
        this.f10983h.clear();
        this.f10984i = false;
    }
}
