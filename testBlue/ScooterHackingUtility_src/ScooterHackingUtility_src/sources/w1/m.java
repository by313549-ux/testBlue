package w1;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import e1.l;

/* loaded from: classes.dex */
public class m {

    /* renamed from: m  reason: collision with root package name */
    public static final c f10933m = new k(0.5f);

    /* renamed from: a  reason: collision with root package name */
    d f10934a;

    /* renamed from: b  reason: collision with root package name */
    d f10935b;

    /* renamed from: c  reason: collision with root package name */
    d f10936c;

    /* renamed from: d  reason: collision with root package name */
    d f10937d;

    /* renamed from: e  reason: collision with root package name */
    c f10938e;

    /* renamed from: f  reason: collision with root package name */
    c f10939f;

    /* renamed from: g  reason: collision with root package name */
    c f10940g;

    /* renamed from: h  reason: collision with root package name */
    c f10941h;

    /* renamed from: i  reason: collision with root package name */
    f f10942i;

    /* renamed from: j  reason: collision with root package name */
    f f10943j;

    /* renamed from: k  reason: collision with root package name */
    f f10944k;

    /* renamed from: l  reason: collision with root package name */
    f f10945l;

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private d f10946a;

        /* renamed from: b  reason: collision with root package name */
        private d f10947b;

        /* renamed from: c  reason: collision with root package name */
        private d f10948c;

        /* renamed from: d  reason: collision with root package name */
        private d f10949d;

        /* renamed from: e  reason: collision with root package name */
        private c f10950e;

        /* renamed from: f  reason: collision with root package name */
        private c f10951f;

        /* renamed from: g  reason: collision with root package name */
        private c f10952g;

        /* renamed from: h  reason: collision with root package name */
        private c f10953h;

        /* renamed from: i  reason: collision with root package name */
        private f f10954i;

        /* renamed from: j  reason: collision with root package name */
        private f f10955j;

        /* renamed from: k  reason: collision with root package name */
        private f f10956k;

        /* renamed from: l  reason: collision with root package name */
        private f f10957l;

        public b() {
            this.f10946a = i.b();
            this.f10947b = i.b();
            this.f10948c = i.b();
            this.f10949d = i.b();
            this.f10950e = new a(0.0f);
            this.f10951f = new a(0.0f);
            this.f10952g = new a(0.0f);
            this.f10953h = new a(0.0f);
            this.f10954i = i.c();
            this.f10955j = i.c();
            this.f10956k = i.c();
            this.f10957l = i.c();
        }

        public b(m mVar) {
            this.f10946a = i.b();
            this.f10947b = i.b();
            this.f10948c = i.b();
            this.f10949d = i.b();
            this.f10950e = new a(0.0f);
            this.f10951f = new a(0.0f);
            this.f10952g = new a(0.0f);
            this.f10953h = new a(0.0f);
            this.f10954i = i.c();
            this.f10955j = i.c();
            this.f10956k = i.c();
            this.f10957l = i.c();
            this.f10946a = mVar.f10934a;
            this.f10947b = mVar.f10935b;
            this.f10948c = mVar.f10936c;
            this.f10949d = mVar.f10937d;
            this.f10950e = mVar.f10938e;
            this.f10951f = mVar.f10939f;
            this.f10952g = mVar.f10940g;
            this.f10953h = mVar.f10941h;
            this.f10954i = mVar.f10942i;
            this.f10955j = mVar.f10943j;
            this.f10956k = mVar.f10944k;
            this.f10957l = mVar.f10945l;
        }

        private static float n(d dVar) {
            if (dVar instanceof l) {
                return ((l) dVar).f10932a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f10887a;
            }
            return -1.0f;
        }

        public b A(c cVar) {
            this.f10952g = cVar;
            return this;
        }

        public b B(int i8, c cVar) {
            return C(i.a(i8)).E(cVar);
        }

        public b C(d dVar) {
            this.f10946a = dVar;
            float n8 = n(dVar);
            if (n8 != -1.0f) {
                D(n8);
            }
            return this;
        }

        public b D(float f8) {
            this.f10950e = new a(f8);
            return this;
        }

        public b E(c cVar) {
            this.f10950e = cVar;
            return this;
        }

        public b F(int i8, c cVar) {
            return G(i.a(i8)).I(cVar);
        }

        public b G(d dVar) {
            this.f10947b = dVar;
            float n8 = n(dVar);
            if (n8 != -1.0f) {
                H(n8);
            }
            return this;
        }

        public b H(float f8) {
            this.f10951f = new a(f8);
            return this;
        }

        public b I(c cVar) {
            this.f10951f = cVar;
            return this;
        }

        public m m() {
            return new m(this);
        }

        public b o(float f8) {
            return D(f8).H(f8).z(f8).v(f8);
        }

        public b p(c cVar) {
            return E(cVar).I(cVar).A(cVar).w(cVar);
        }

        public b q(int i8, float f8) {
            return r(i.a(i8)).o(f8);
        }

        public b r(d dVar) {
            return C(dVar).G(dVar).y(dVar).u(dVar);
        }

        public b s(f fVar) {
            this.f10956k = fVar;
            return this;
        }

        public b t(int i8, c cVar) {
            return u(i.a(i8)).w(cVar);
        }

        public b u(d dVar) {
            this.f10949d = dVar;
            float n8 = n(dVar);
            if (n8 != -1.0f) {
                v(n8);
            }
            return this;
        }

        public b v(float f8) {
            this.f10953h = new a(f8);
            return this;
        }

        public b w(c cVar) {
            this.f10953h = cVar;
            return this;
        }

        public b x(int i8, c cVar) {
            return y(i.a(i8)).A(cVar);
        }

        public b y(d dVar) {
            this.f10948c = dVar;
            float n8 = n(dVar);
            if (n8 != -1.0f) {
                z(n8);
            }
            return this;
        }

        public b z(float f8) {
            this.f10952g = new a(f8);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        c a(c cVar);
    }

    public m() {
        this.f10934a = i.b();
        this.f10935b = i.b();
        this.f10936c = i.b();
        this.f10937d = i.b();
        this.f10938e = new a(0.0f);
        this.f10939f = new a(0.0f);
        this.f10940g = new a(0.0f);
        this.f10941h = new a(0.0f);
        this.f10942i = i.c();
        this.f10943j = i.c();
        this.f10944k = i.c();
        this.f10945l = i.c();
    }

    private m(b bVar) {
        this.f10934a = bVar.f10946a;
        this.f10935b = bVar.f10947b;
        this.f10936c = bVar.f10948c;
        this.f10937d = bVar.f10949d;
        this.f10938e = bVar.f10950e;
        this.f10939f = bVar.f10951f;
        this.f10940g = bVar.f10952g;
        this.f10941h = bVar.f10953h;
        this.f10942i = bVar.f10954i;
        this.f10943j = bVar.f10955j;
        this.f10944k = bVar.f10956k;
        this.f10945l = bVar.f10957l;
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i8, int i9) {
        return c(context, i8, i9, 0);
    }

    private static b c(Context context, int i8, int i9, int i10) {
        return d(context, i8, i9, new a(i10));
    }

    private static b d(Context context, int i8, int i9, c cVar) {
        if (i9 != 0) {
            context = new ContextThemeWrapper(context, i8);
            i8 = i9;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i8, l.J4);
        try {
            int i10 = obtainStyledAttributes.getInt(l.K4, 0);
            int i11 = obtainStyledAttributes.getInt(l.N4, i10);
            int i12 = obtainStyledAttributes.getInt(l.O4, i10);
            int i13 = obtainStyledAttributes.getInt(l.M4, i10);
            int i14 = obtainStyledAttributes.getInt(l.L4, i10);
            c m8 = m(obtainStyledAttributes, l.P4, cVar);
            c m9 = m(obtainStyledAttributes, l.S4, m8);
            c m10 = m(obtainStyledAttributes, l.T4, m8);
            c m11 = m(obtainStyledAttributes, l.R4, m8);
            return new b().B(i11, m9).F(i12, m10).x(i13, m11).t(i14, m(obtainStyledAttributes, l.Q4, m8));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i8, int i9) {
        return f(context, attributeSet, i8, i9, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i8, int i9, int i10) {
        return g(context, attributeSet, i8, i9, new a(i10));
    }

    public static b g(Context context, AttributeSet attributeSet, int i8, int i9, c cVar) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.S3, i8, i9);
        int resourceId = obtainStyledAttributes.getResourceId(l.T3, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(l.U3, 0);
        obtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static c m(TypedArray typedArray, int i8, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i8);
        if (peekValue == null) {
            return cVar;
        }
        int i9 = peekValue.type;
        return i9 == 5 ? new a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i9 == 6 ? new k(peekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.f10944k;
    }

    public d i() {
        return this.f10937d;
    }

    public c j() {
        return this.f10941h;
    }

    public d k() {
        return this.f10936c;
    }

    public c l() {
        return this.f10940g;
    }

    public f n() {
        return this.f10945l;
    }

    public f o() {
        return this.f10943j;
    }

    public f p() {
        return this.f10942i;
    }

    public d q() {
        return this.f10934a;
    }

    public c r() {
        return this.f10938e;
    }

    public d s() {
        return this.f10935b;
    }

    public c t() {
        return this.f10939f;
    }

    public boolean u(RectF rectF) {
        boolean z7 = this.f10945l.getClass().equals(f.class) && this.f10943j.getClass().equals(f.class) && this.f10942i.getClass().equals(f.class) && this.f10944k.getClass().equals(f.class);
        float a8 = this.f10938e.a(rectF);
        return z7 && ((this.f10939f.a(rectF) > a8 ? 1 : (this.f10939f.a(rectF) == a8 ? 0 : -1)) == 0 && (this.f10941h.a(rectF) > a8 ? 1 : (this.f10941h.a(rectF) == a8 ? 0 : -1)) == 0 && (this.f10940g.a(rectF) > a8 ? 1 : (this.f10940g.a(rectF) == a8 ? 0 : -1)) == 0) && ((this.f10935b instanceof l) && (this.f10934a instanceof l) && (this.f10936c instanceof l) && (this.f10937d instanceof l));
    }

    public b v() {
        return new b(this);
    }

    public m w(float f8) {
        return v().o(f8).m();
    }

    public m x(c cVar) {
        return v().p(cVar).m();
    }

    public m y(c cVar) {
        return v().E(cVar.a(r())).I(cVar.a(t())).w(cVar.a(j())).A(cVar.a(l())).m();
    }
}
