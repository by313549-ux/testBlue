package w1;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final o[] f10958a = new o[4];

    /* renamed from: b  reason: collision with root package name */
    private final Matrix[] f10959b = new Matrix[4];

    /* renamed from: c  reason: collision with root package name */
    private final Matrix[] f10960c = new Matrix[4];

    /* renamed from: d  reason: collision with root package name */
    private final PointF f10961d = new PointF();

    /* renamed from: e  reason: collision with root package name */
    private final Path f10962e = new Path();

    /* renamed from: f  reason: collision with root package name */
    private final Path f10963f = new Path();

    /* renamed from: g  reason: collision with root package name */
    private final o f10964g = new o();

    /* renamed from: h  reason: collision with root package name */
    private final float[] f10965h = new float[2];

    /* renamed from: i  reason: collision with root package name */
    private final float[] f10966i = new float[2];

    /* renamed from: j  reason: collision with root package name */
    private final Path f10967j = new Path();

    /* renamed from: k  reason: collision with root package name */
    private final Path f10968k = new Path();

    /* renamed from: l  reason: collision with root package name */
    private boolean f10969l = true;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static final n f10970a = new n();
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(o oVar, Matrix matrix, int i8);

        void b(o oVar, Matrix matrix, int i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final m f10971a;

        /* renamed from: b  reason: collision with root package name */
        public final Path f10972b;

        /* renamed from: c  reason: collision with root package name */
        public final RectF f10973c;

        /* renamed from: d  reason: collision with root package name */
        public final b f10974d;

        /* renamed from: e  reason: collision with root package name */
        public final float f10975e;

        c(m mVar, float f8, RectF rectF, b bVar, Path path) {
            this.f10974d = bVar;
            this.f10971a = mVar;
            this.f10975e = f8;
            this.f10973c = rectF;
            this.f10972b = path;
        }
    }

    public n() {
        for (int i8 = 0; i8 < 4; i8++) {
            this.f10958a[i8] = new o();
            this.f10959b[i8] = new Matrix();
            this.f10960c[i8] = new Matrix();
        }
    }

    private float a(int i8) {
        return (i8 + 1) * 90;
    }

    private void b(c cVar, int i8) {
        this.f10965h[0] = this.f10958a[i8].k();
        this.f10965h[1] = this.f10958a[i8].l();
        this.f10959b[i8].mapPoints(this.f10965h);
        Path path = cVar.f10972b;
        float[] fArr = this.f10965h;
        if (i8 == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f10958a[i8].d(this.f10959b[i8], cVar.f10972b);
        b bVar = cVar.f10974d;
        if (bVar != null) {
            bVar.b(this.f10958a[i8], this.f10959b[i8], i8);
        }
    }

    private void c(c cVar, int i8) {
        Path path;
        Matrix matrix;
        o oVar;
        int i9 = (i8 + 1) % 4;
        this.f10965h[0] = this.f10958a[i8].i();
        this.f10965h[1] = this.f10958a[i8].j();
        this.f10959b[i8].mapPoints(this.f10965h);
        this.f10966i[0] = this.f10958a[i9].k();
        this.f10966i[1] = this.f10958a[i9].l();
        this.f10959b[i9].mapPoints(this.f10966i);
        float[] fArr = this.f10965h;
        float f8 = fArr[0];
        float[] fArr2 = this.f10966i;
        float max = Math.max(((float) Math.hypot(f8 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float i10 = i(cVar.f10973c, i8);
        this.f10964g.n(0.0f, 0.0f);
        f j8 = j(i8, cVar.f10971a);
        j8.b(max, i10, cVar.f10975e, this.f10964g);
        this.f10967j.reset();
        this.f10964g.d(this.f10960c[i8], this.f10967j);
        if (!this.f10969l || Build.VERSION.SDK_INT < 19 || (!j8.a() && !l(this.f10967j, i8) && !l(this.f10967j, i9))) {
            oVar = this.f10964g;
            matrix = this.f10960c[i8];
            path = cVar.f10972b;
        } else {
            Path path2 = this.f10967j;
            path2.op(path2, this.f10963f, Path.Op.DIFFERENCE);
            this.f10965h[0] = this.f10964g.k();
            this.f10965h[1] = this.f10964g.l();
            this.f10960c[i8].mapPoints(this.f10965h);
            Path path3 = this.f10962e;
            float[] fArr3 = this.f10965h;
            path3.moveTo(fArr3[0], fArr3[1]);
            oVar = this.f10964g;
            matrix = this.f10960c[i8];
            path = this.f10962e;
        }
        oVar.d(matrix, path);
        b bVar = cVar.f10974d;
        if (bVar != null) {
            bVar.a(this.f10964g, this.f10960c[i8], i8);
        }
    }

    private void f(int i8, RectF rectF, PointF pointF) {
        float f8;
        float f9;
        if (i8 == 1) {
            f8 = rectF.right;
        } else if (i8 != 2) {
            f8 = i8 != 3 ? rectF.right : rectF.left;
            f9 = rectF.top;
            pointF.set(f8, f9);
        } else {
            f8 = rectF.left;
        }
        f9 = rectF.bottom;
        pointF.set(f8, f9);
    }

    private c g(int i8, m mVar) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? mVar.t() : mVar.r() : mVar.j() : mVar.l();
    }

    private d h(int i8, m mVar) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? mVar.s() : mVar.q() : mVar.i() : mVar.k();
    }

    private float i(RectF rectF, int i8) {
        float centerX;
        float f8;
        float[] fArr = this.f10965h;
        o[] oVarArr = this.f10958a;
        fArr[0] = oVarArr[i8].f10978c;
        fArr[1] = oVarArr[i8].f10979d;
        this.f10959b[i8].mapPoints(fArr);
        if (i8 == 1 || i8 == 3) {
            centerX = rectF.centerX();
            f8 = this.f10965h[0];
        } else {
            centerX = rectF.centerY();
            f8 = this.f10965h[1];
        }
        return Math.abs(centerX - f8);
    }

    private f j(int i8, m mVar) {
        return i8 != 1 ? i8 != 2 ? i8 != 3 ? mVar.o() : mVar.p() : mVar.n() : mVar.h();
    }

    public static n k() {
        return a.f10970a;
    }

    private boolean l(Path path, int i8) {
        this.f10968k.reset();
        this.f10958a[i8].d(this.f10959b[i8], this.f10968k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f10968k.computeBounds(rectF, true);
        path.op(this.f10968k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(c cVar, int i8) {
        h(i8, cVar.f10971a).b(this.f10958a[i8], 90.0f, cVar.f10975e, cVar.f10973c, g(i8, cVar.f10971a));
        float a8 = a(i8);
        this.f10959b[i8].reset();
        f(i8, cVar.f10973c, this.f10961d);
        Matrix matrix = this.f10959b[i8];
        PointF pointF = this.f10961d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f10959b[i8].preRotate(a8);
    }

    private void n(int i8) {
        this.f10965h[0] = this.f10958a[i8].i();
        this.f10965h[1] = this.f10958a[i8].j();
        this.f10959b[i8].mapPoints(this.f10965h);
        float a8 = a(i8);
        this.f10960c[i8].reset();
        Matrix matrix = this.f10960c[i8];
        float[] fArr = this.f10965h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f10960c[i8].preRotate(a8);
    }

    public void d(m mVar, float f8, RectF rectF, Path path) {
        e(mVar, f8, rectF, null, path);
    }

    public void e(m mVar, float f8, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f10962e.rewind();
        this.f10963f.rewind();
        this.f10963f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(mVar, f8, rectF, bVar, path);
        for (int i8 = 0; i8 < 4; i8++) {
            m(cVar, i8);
            n(i8);
        }
        for (int i9 = 0; i9 < 4; i9++) {
            b(cVar, i9);
            c(cVar, i9);
        }
        path.close();
        this.f10962e.close();
        if (Build.VERSION.SDK_INT >= 19 && !this.f10962e.isEmpty()) {
            path.op(this.f10962e, Path.Op.UNION);
        }
    }
}
