package n;

/* loaded from: classes.dex */
public class d<E> implements Cloneable {

    /* renamed from: g  reason: collision with root package name */
    private static final Object f8555g = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f8556a;

    /* renamed from: c  reason: collision with root package name */
    private long[] f8557c;

    /* renamed from: d  reason: collision with root package name */
    private Object[] f8558d;

    /* renamed from: e  reason: collision with root package name */
    private int f8559e;

    public d() {
        this(10);
    }

    public d(int i8) {
        this.f8556a = false;
        if (i8 == 0) {
            this.f8557c = c.f8553b;
            this.f8558d = c.f8554c;
            return;
        }
        int f8 = c.f(i8);
        this.f8557c = new long[f8];
        this.f8558d = new Object[f8];
    }

    private void e() {
        int i8 = this.f8559e;
        long[] jArr = this.f8557c;
        Object[] objArr = this.f8558d;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != f8555g) {
                if (i10 != i9) {
                    jArr[i9] = jArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.f8556a = false;
        this.f8559e = i9;
    }

    public void a(long j8, E e8) {
        int i8 = this.f8559e;
        if (i8 == 0 || j8 > this.f8557c[i8 - 1]) {
            if (this.f8556a && i8 >= this.f8557c.length) {
                e();
            }
            int i9 = this.f8559e;
            if (i9 >= this.f8557c.length) {
                int f8 = c.f(i9 + 1);
                long[] jArr = new long[f8];
                Object[] objArr = new Object[f8];
                long[] jArr2 = this.f8557c;
                System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
                Object[] objArr2 = this.f8558d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f8557c = jArr;
                this.f8558d = objArr;
            }
            this.f8557c[i9] = j8;
            this.f8558d[i9] = e8;
            this.f8559e = i9 + 1;
            return;
        }
        l(j8, e8);
    }

    public void b() {
        int i8 = this.f8559e;
        Object[] objArr = this.f8558d;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f8559e = 0;
        this.f8556a = false;
    }

    /* renamed from: c */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.f8557c = (long[]) this.f8557c.clone();
            dVar.f8558d = (Object[]) this.f8558d.clone();
            return dVar;
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    public boolean d(long j8) {
        return i(j8) >= 0;
    }

    public E f(long j8) {
        return h(j8, null);
    }

    public E h(long j8, E e8) {
        int b8 = c.b(this.f8557c, this.f8559e, j8);
        if (b8 >= 0) {
            Object[] objArr = this.f8558d;
            if (objArr[b8] != f8555g) {
                return (E) objArr[b8];
            }
        }
        return e8;
    }

    public int i(long j8) {
        if (this.f8556a) {
            e();
        }
        return c.b(this.f8557c, this.f8559e, j8);
    }

    public boolean j() {
        return o() == 0;
    }

    public long k(int i8) {
        if (this.f8556a) {
            e();
        }
        return this.f8557c[i8];
    }

    public void l(long j8, E e8) {
        int b8 = c.b(this.f8557c, this.f8559e, j8);
        if (b8 >= 0) {
            this.f8558d[b8] = e8;
            return;
        }
        int i8 = ~b8;
        int i9 = this.f8559e;
        if (i8 < i9) {
            Object[] objArr = this.f8558d;
            if (objArr[i8] == f8555g) {
                this.f8557c[i8] = j8;
                objArr[i8] = e8;
                return;
            }
        }
        if (this.f8556a && i9 >= this.f8557c.length) {
            e();
            i8 = ~c.b(this.f8557c, this.f8559e, j8);
        }
        int i10 = this.f8559e;
        if (i10 >= this.f8557c.length) {
            int f8 = c.f(i10 + 1);
            long[] jArr = new long[f8];
            Object[] objArr2 = new Object[f8];
            long[] jArr2 = this.f8557c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f8558d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f8557c = jArr;
            this.f8558d = objArr2;
        }
        int i11 = this.f8559e;
        if (i11 - i8 != 0) {
            long[] jArr3 = this.f8557c;
            int i12 = i8 + 1;
            System.arraycopy(jArr3, i8, jArr3, i12, i11 - i8);
            Object[] objArr4 = this.f8558d;
            System.arraycopy(objArr4, i8, objArr4, i12, this.f8559e - i8);
        }
        this.f8557c[i8] = j8;
        this.f8558d[i8] = e8;
        this.f8559e++;
    }

    public void m(long j8) {
        int b8 = c.b(this.f8557c, this.f8559e, j8);
        if (b8 >= 0) {
            Object[] objArr = this.f8558d;
            Object obj = objArr[b8];
            Object obj2 = f8555g;
            if (obj != obj2) {
                objArr[b8] = obj2;
                this.f8556a = true;
            }
        }
    }

    public void n(int i8) {
        Object[] objArr = this.f8558d;
        Object obj = objArr[i8];
        Object obj2 = f8555g;
        if (obj != obj2) {
            objArr[i8] = obj2;
            this.f8556a = true;
        }
    }

    public int o() {
        if (this.f8556a) {
            e();
        }
        return this.f8559e;
    }

    public E p(int i8) {
        if (this.f8556a) {
            e();
        }
        return (E) this.f8558d[i8];
    }

    public String toString() {
        if (o() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8559e * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.f8559e; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(k(i8));
            sb.append('=');
            E p8 = p(i8);
            if (p8 != this) {
                sb.append(p8);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
