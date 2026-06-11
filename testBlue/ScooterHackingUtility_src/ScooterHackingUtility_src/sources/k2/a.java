package k2;

import android.graphics.Canvas;
import android.graphics.PointF;
import com.jjoe64.graphview.GraphView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import k2.c;

/* loaded from: classes.dex */
public abstract class a<E extends c> implements f<E> {

    /* renamed from: c  reason: collision with root package name */
    private String f7313c;

    /* renamed from: g  reason: collision with root package name */
    protected e f7317g;

    /* renamed from: i  reason: collision with root package name */
    private Boolean f7319i;

    /* renamed from: a  reason: collision with root package name */
    private final List<E> f7311a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Map<PointF, E> f7312b = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private int f7314d = -16746548;

    /* renamed from: e  reason: collision with root package name */
    private double f7315e = Double.NaN;

    /* renamed from: f  reason: collision with root package name */
    private double f7316f = Double.NaN;

    /* renamed from: h  reason: collision with root package name */
    private List<WeakReference<GraphView>> f7318h = new ArrayList();

    /* renamed from: k2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0117a implements Iterator<E> {

        /* renamed from: a  reason: collision with root package name */
        Iterator<E> f7320a;

        /* renamed from: c  reason: collision with root package name */
        E f7321c;

        /* renamed from: d  reason: collision with root package name */
        E f7322d;

        /* renamed from: e  reason: collision with root package name */
        boolean f7323e = true;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ double f7324g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ double f7325h;

        /* WARN: Removed duplicated region for block: B:18:0x005f  */
        /* WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        C0117a(double r5, double r7) {
            /*
                r3 = this;
                k2.a.this = r4
                r3.f7324g = r5
                r3.f7325h = r7
                r3.<init>()
                java.util.List r4 = k2.a.j(r4)
                java.util.Iterator r4 = r4.iterator()
                r3.f7320a = r4
                r7 = 0
                r3.f7321c = r7
                r3.f7322d = r7
                r8 = 1
                r3.f7323e = r8
                boolean r4 = r4.hasNext()
                if (r4 == 0) goto L_0x002a
                java.util.Iterator<E extends k2.c> r4 = r3.f7320a
                java.lang.Object r4 = r4.next()
                k2.c r4 = (k2.c) r4
                goto L_0x002b
            L_0x002a:
                r4 = r7
            L_0x002b:
                if (r4 == 0) goto L_0x005c
                double r0 = r4.getX()
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 < 0) goto L_0x0038
            L_0x0035:
                r3.f7321c = r4
                goto L_0x005d
            L_0x0038:
                java.util.Iterator<E extends k2.c> r5 = r3.f7320a
                boolean r5 = r5.hasNext()
                if (r5 == 0) goto L_0x005c
                java.util.Iterator<E extends k2.c> r5 = r3.f7320a
                java.lang.Object r5 = r5.next()
                k2.c r5 = (k2.c) r5
                r3.f7321c = r5
                double r5 = r5.getX()
                double r0 = r3.f7324g
                int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r2 < 0) goto L_0x0059
                E extends k2.c r5 = r3.f7321c
                r3.f7322d = r5
                goto L_0x0035
            L_0x0059:
                E extends k2.c r4 = r3.f7321c
                goto L_0x0038
            L_0x005c:
                r8 = 0
            L_0x005d:
                if (r8 != 0) goto L_0x0061
                r3.f7321c = r7
            L_0x0061:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: k2.a.C0117a.<init>(k2.a, double, double):void");
        }

        /* renamed from: a */
        public E next() {
            if (hasNext()) {
                E e8 = this.f7321c;
                if (e8.getX() > this.f7325h) {
                    this.f7323e = false;
                }
                E e9 = this.f7322d;
                if (e9 != null) {
                    this.f7321c = e9;
                    this.f7322d = null;
                } else if (this.f7320a.hasNext()) {
                    this.f7321c = this.f7320a.next();
                } else {
                    this.f7321c = null;
                }
                return e8;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            E e8 = this.f7321c;
            return e8 != null && (e8.getX() <= this.f7325h || this.f7323e);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public a() {
    }

    public a(E[] eArr) {
        for (E e8 : eArr) {
            this.f7311a.add(e8);
        }
        k(null);
    }

    private boolean p() {
        Boolean bool = this.f7319i;
        if (bool != null) {
            return bool.booleanValue();
        }
        for (WeakReference<GraphView> weakReference : this.f7318h) {
            if (!(weakReference == null || weakReference.get() == null || !weakReference.get().e())) {
                this.f7319i = Boolean.TRUE;
                return true;
            }
        }
        this.f7319i = Boolean.FALSE;
        return false;
    }

    @Override // k2.f
    public double a() {
        if (this.f7311a.isEmpty()) {
            return 0.0d;
        }
        List<E> list = this.f7311a;
        return list.get(list.size() - 1).getX();
    }

    @Override // k2.f
    public double b() {
        if (this.f7311a.isEmpty()) {
            return 0.0d;
        }
        if (!Double.isNaN(this.f7315e)) {
            return this.f7315e;
        }
        double y7 = this.f7311a.get(0).getY();
        for (int i8 = 1; i8 < this.f7311a.size(); i8++) {
            double y8 = this.f7311a.get(i8).getY();
            if (y7 > y8) {
                y7 = y8;
            }
        }
        this.f7315e = y7;
        return y7;
    }

    @Override // k2.f
    public void d(GraphView graphView) {
        this.f7318h.add(new WeakReference<>(graphView));
    }

    @Override // k2.f
    public int e() {
        return this.f7314d;
    }

    @Override // k2.f
    public Iterator<E> f(double d8, double d9) {
        return (d8 > i() || d9 < a()) ? new C0117a(d8, d9) : this.f7311a.iterator();
    }

    @Override // k2.f
    public double g() {
        if (this.f7311a.isEmpty()) {
            return 0.0d;
        }
        if (!Double.isNaN(this.f7316f)) {
            return this.f7316f;
        }
        double y7 = this.f7311a.get(0).getY();
        for (int i8 = 1; i8 < this.f7311a.size(); i8++) {
            double y8 = this.f7311a.get(i8).getY();
            if (y7 < y8) {
                y7 = y8;
            }
        }
        this.f7316f = y7;
        return y7;
    }

    @Override // k2.f
    public String getTitle() {
        return this.f7313c;
    }

    @Override // k2.f
    public void h(float f8, float f9) {
        E n8;
        if (this.f7317g != null && (n8 = n(f8, f9)) != null) {
            this.f7317g.a(this, n8);
        }
    }

    @Override // k2.f
    public double i() {
        if (this.f7311a.isEmpty()) {
            return 0.0d;
        }
        return this.f7311a.get(0).getX();
    }

    @Override // k2.f
    public boolean isEmpty() {
        return this.f7311a.isEmpty();
    }

    protected void k(c cVar) {
        if (this.f7311a.size() <= 1) {
            return;
        }
        if (cVar != null) {
            double x7 = cVar.getX();
            List<E> list = this.f7311a;
            if (x7 < list.get(list.size() - 1).getX()) {
                throw new IllegalArgumentException("new x-value must be greater then the last value. x-values has to be ordered in ASC.");
            }
            return;
        }
        double x8 = this.f7311a.get(0).getX();
        for (int i8 = 1; i8 < this.f7311a.size(); i8++) {
            if (this.f7311a.get(i8).getX() != Double.NaN) {
                if (x8 <= this.f7311a.get(i8).getX()) {
                    x8 = this.f7311a.get(i8).getX();
                } else {
                    throw new IllegalArgumentException("The order of the values is not correct. X-Values have to be ordered ASC. First the lowest x value and at least the highest x value.");
                }
            }
        }
    }

    public void l() {
        this.f7319i = null;
    }

    public abstract void m(GraphView graphView, Canvas canvas, boolean z7, c cVar);

    protected E n(float f8, float f9) {
        float f10 = Float.NaN;
        E e8 = null;
        for (Map.Entry<PointF, E> entry : this.f7312b.entrySet()) {
            float f11 = entry.getKey().x - f8;
            float f12 = entry.getKey().y - f9;
            float sqrt = (float) Math.sqrt((f11 * f11) + (f12 * f12));
            if (e8 == null || sqrt < f10) {
                e8 = entry.getValue();
                f10 = sqrt;
            }
        }
        if (e8 == null || f10 >= 120.0f) {
            return null;
        }
        return e8;
    }

    public E o(float f8) {
        float f9 = Float.NaN;
        E e8 = null;
        for (Map.Entry<PointF, E> entry : this.f7312b.entrySet()) {
            float abs = Math.abs(entry.getKey().x - f8);
            if (e8 == null || abs < f9) {
                e8 = entry.getValue();
                f9 = abs;
            }
        }
        if (e8 == null || f9 >= 200.0f) {
            return null;
        }
        return e8;
    }

    /* INFO: Access modifiers changed from: protected */
    public void q(float f8, float f9, E e8) {
        if (this.f7317g != null || p()) {
            this.f7312b.put(new PointF(f8, f9), e8);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void r() {
        this.f7312b.clear();
    }
}
