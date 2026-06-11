package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.o0;
import d.c;
import d.d;
import d.e;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    private static final PorterDuff.Mode f1008b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    private static j f1009c;

    /* renamed from: a  reason: collision with root package name */
    private o0 f1010a;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements o0.f {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f1011a = {e.R, e.P, e.f5442a};

        /* renamed from: b  reason: collision with root package name */
        private final int[] f1012b = {e.f5450o, e.B, e.f5455t, e.f5451p, e.f5452q, e.f5454s, e.f5453r};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f1013c = {e.O, e.Q, e.f5446k, e.K, e.L, e.M, e.N};

        /* renamed from: d  reason: collision with root package name */
        private final int[] f1014d = {e.f5458w, e.f5444i, e.f5457v};

        /* renamed from: e  reason: collision with root package name */
        private final int[] f1015e = {e.J, e.S};

        /* renamed from: f  reason: collision with root package name */
        private final int[] f1016f = {e.c_res_0x7f080009, e.g_res_0x7f08000f, e.d_res_0x7f08000a, e.f5443h};

        a() {
        }

        private boolean f(int[] iArr, int i8) {
            for (int i9 : iArr) {
                if (i9 == i8) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i8) {
            int c8 = t0.c(context, d.a.f5440w);
            return new ColorStateList(new int[][]{t0.f1149b, t0.f1152e, t0.f1150c, t0.f1156i}, new int[]{t0.b(context, d.a.u_res_0x7f0400dc), x.a.c(c8, i8), x.a.c(c8, i8), i8});
        }

        private ColorStateList i(Context context) {
            return h(context, t0.c(context, d.a.t_res_0x7f0400da));
        }

        private ColorStateList j(Context context) {
            return h(context, t0.c(context, d.a.u_res_0x7f0400dc));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i8 = d.a.y_res_0x7f0400fe;
            ColorStateList e8 = t0.e(context, i8);
            if (e8 == null || !e8.isStateful()) {
                iArr[0] = t0.f1149b;
                iArr2[0] = t0.b(context, i8);
                iArr[1] = t0.f1153f;
                iArr2[1] = t0.c(context, d.a.f5439v);
                iArr[2] = t0.f1156i;
                iArr2[2] = t0.c(context, i8);
            } else {
                iArr[0] = t0.f1149b;
                iArr2[0] = e8.getColorForState(iArr[0], 0);
                iArr[1] = t0.f1153f;
                iArr2[1] = t0.c(context, d.a.f5439v);
                iArr[2] = t0.f1156i;
                iArr2[2] = e8.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(o0 o0Var, Context context, int i8) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i8);
            Drawable j8 = o0Var.j(context, e.F);
            Drawable j9 = o0Var.j(context, e.G);
            if ((j8 instanceof BitmapDrawable) && j8.getIntrinsicWidth() == dimensionPixelSize && j8.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable2 = (BitmapDrawable) j8;
                bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j8.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j8.draw(canvas);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
            if ((j9 instanceof BitmapDrawable) && j9.getIntrinsicWidth() == dimensionPixelSize && j9.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j9;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j9.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j9.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i8, PorterDuff.Mode mode) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f1008b;
            }
            drawable.setColorFilter(j.e(i8, mode));
        }

        @Override // androidx.appcompat.widget.o0.f
        public Drawable a(o0 o0Var, Context context, int i8) {
            int i9;
            if (i8 == e.f5445j) {
                return new LayerDrawable(new Drawable[]{o0Var.j(context, e.f5444i), o0Var.j(context, e.f5446k)});
            }
            if (i8 == e.f5460y) {
                i9 = d.i_res_0x7f07003b;
            } else if (i8 == e.f5459x) {
                i9 = d.j_res_0x7f07003c;
            } else if (i8 != e.f5461z) {
                return null;
            } else {
                i9 = d.k_res_0x7f07003d;
            }
            return l(o0Var, context, i9);
        }

        /* WARN: Removed duplicated region for block: B:20:0x0046  */
        /* WARN: Removed duplicated region for block: B:27:0x0061 A[RETURN] */
        @Override // androidx.appcompat.widget.o0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.j.a()
                int[] r1 = r6.f1011a
                boolean r1 = r6.f(r1, r8)
                r2 = 16842801(0x1010031, float:2.3693695E-38)
                r3 = -1
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0017
                int r2 = d.a.x_res_0x7f0400e0
            L_0x0014:
                r8 = -1
            L_0x0015:
                r1 = 1
                goto L_0x0044
            L_0x0017:
                int[] r1 = r6.f1013c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L_0x0022
                int r2 = d.a.f5439v
                goto L_0x0014
            L_0x0022:
                int[] r1 = r6.f1014d
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L_0x002d
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                goto L_0x0014
            L_0x002d:
                int r1 = d.e.f5456u
                if (r8 != r1) goto L_0x003c
                r2 = 16842800(0x1010030, float:2.3693693E-38)
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                goto L_0x0015
            L_0x003c:
                int r1 = d.e.f5447l
                if (r8 != r1) goto L_0x0041
                goto L_0x0014
            L_0x0041:
                r8 = -1
                r1 = 0
                r2 = 0
            L_0x0044:
                if (r1 == 0) goto L_0x0061
                boolean r1 = androidx.appcompat.widget.g0.a(r9)
                if (r1 == 0) goto L_0x0050
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L_0x0050:
                int r7 = androidx.appcompat.widget.t0.c(r7, r2)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.j.e(r7, r0)
                r9.setColorFilter(r7)
                if (r8 == r3) goto L_0x0060
                r9.setAlpha(r8)
            L_0x0060:
                return r5
            L_0x0061:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.j.a.b(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.o0.f
        public ColorStateList c(Context context, int i8) {
            if (i8 == e.f5448m) {
                return f.a.a(context, c.e_res_0x7f060015);
            }
            if (i8 == e.I) {
                return f.a.a(context, c.h_res_0x7f060018);
            }
            if (i8 == e.H) {
                return k(context);
            }
            if (i8 == e.f_res_0x7f08000e) {
                return j(context);
            }
            if (i8 == e.b_res_0x7f080008) {
                return g(context);
            }
            if (i8 == e.e_res_0x7f08000d) {
                return i(context);
            }
            if (i8 == e.D || i8 == e.E) {
                return f.a.a(context, c.g_res_0x7f060017);
            }
            if (f(this.f1012b, i8)) {
                return t0.e(context, d.a.x_res_0x7f0400e0);
            }
            if (f(this.f1015e, i8)) {
                return f.a.a(context, c.d_res_0x7f060014);
            }
            if (f(this.f1016f, i8)) {
                return f.a.a(context, c.c_res_0x7f060013);
            }
            if (i8 == e.A) {
                return f.a.a(context, c.f_res_0x7f060016);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.o0.f
        public boolean d(Context context, int i8, Drawable drawable) {
            Drawable findDrawableByLayerId;
            int c8;
            if (i8 == e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i9 = d.a.x_res_0x7f0400e0;
                m(findDrawableByLayerId2, t0.c(context, i9), j.f1008b);
                m(layerDrawable.findDrawableByLayerId(16908303), t0.c(context, i9), j.f1008b);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                c8 = t0.c(context, d.a.f5439v);
            } else if (i8 != e.f5460y && i8 != e.f5459x && i8 != e.f5461z) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m(layerDrawable2.findDrawableByLayerId(16908288), t0.b(context, d.a.x_res_0x7f0400e0), j.f1008b);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i10 = d.a.f5439v;
                m(findDrawableByLayerId3, t0.c(context, i10), j.f1008b);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                c8 = t0.c(context, i10);
            }
            m(findDrawableByLayerId, c8, j.f1008b);
            return true;
        }

        @Override // androidx.appcompat.widget.o0.f
        public PorterDuff.Mode e(int i8) {
            if (i8 == e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }
    }

    public static synchronized j b() {
        j jVar;
        synchronized (j.class) {
            if (f1009c == null) {
                h();
            }
            jVar = f1009c;
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter e(int i8, PorterDuff.Mode mode) {
        PorterDuffColorFilter l8;
        synchronized (j.class) {
            l8 = o0.l(i8, mode);
        }
        return l8;
    }

    public static synchronized void h() {
        synchronized (j.class) {
            if (f1009c == null) {
                j jVar = new j();
                f1009c = jVar;
                jVar.f1010a = o0.h();
                f1009c.f1010a.u(new a());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void i(Drawable drawable, w0 w0Var, int[] iArr) {
        o0.w(drawable, w0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i8) {
        return this.f1010a.j(context, i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized Drawable d(Context context, int i8, boolean z7) {
        return this.f1010a.k(context, i8, z7);
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList f(Context context, int i8) {
        return this.f1010a.m(context, i8);
    }

    public synchronized void g(Context context) {
        this.f1010a.s(context);
    }
}
