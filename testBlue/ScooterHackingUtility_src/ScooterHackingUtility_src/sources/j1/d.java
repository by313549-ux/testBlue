package j1;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* loaded from: classes.dex */
public interface d {

    /* loaded from: classes.dex */
    public static class b implements TypeEvaluator<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final TypeEvaluator<e> f7145b = new b();

        /* renamed from: a  reason: collision with root package name */
        private final e f7146a = new e();

        /* renamed from: a */
        public e evaluate(float f8, e eVar, e eVar2) {
            this.f7146a.a(q1.a.c(eVar.f7149a, eVar2.f7149a, f8), q1.a.c(eVar.f7150b, eVar2.f7150b, f8), q1.a.c(eVar.f7151c, eVar2.f7151c, f8));
            return this.f7146a;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends Property<d, e> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, e> f7147a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        /* renamed from: a */
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        /* renamed from: b */
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* renamed from: j1.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0111d extends Property<d, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, Integer> f7148a = new C0111d("circularRevealScrimColor");

        private C0111d(String str) {
            super(Integer.class, str);
        }

        /* renamed from: a */
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        /* renamed from: b */
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public float f7149a;

        /* renamed from: b  reason: collision with root package name */
        public float f7150b;

        /* renamed from: c  reason: collision with root package name */
        public float f7151c;

        private e() {
        }

        public e(float f8, float f9, float f10) {
            this.f7149a = f8;
            this.f7150b = f9;
            this.f7151c = f10;
        }

        public void a(float f8, float f9, float f10) {
            this.f7149a = f8;
            this.f7150b = f9;
            this.f7151c = f10;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i8);

    void setRevealInfo(e eVar);
}
