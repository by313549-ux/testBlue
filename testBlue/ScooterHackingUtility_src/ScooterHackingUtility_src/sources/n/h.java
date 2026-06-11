package n;

/* loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* renamed from: g  reason: collision with root package name */
    private static final Object f8590g = new Object();

    /* renamed from: a  reason: collision with root package name */
    private boolean f8591a;

    /* renamed from: c  reason: collision with root package name */
    private int[] f8592c;

    /* renamed from: d  reason: collision with root package name */
    private Object[] f8593d;

    /* renamed from: e  reason: collision with root package name */
    private int f8594e;

    public h() {
        this(10);
    }

    public h(int i8) {
        this.f8591a = false;
        if (i8 == 0) {
            this.f8592c = c.f8552a;
            this.f8593d = c.f8554c;
            return;
        }
        int e8 = c.e(i8);
        this.f8592c = new int[e8];
        this.f8593d = new Object[e8];
    }

    private void d() {
        int i8 = this.f8594e;
        int[] iArr = this.f8592c;
        Object[] objArr = this.f8593d;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != f8590g) {
                if (i10 != i9) {
                    iArr[i9] = iArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        this.f8591a = false;
        this.f8594e = i9;
    }

    public void a(int i8, E e8) {
        int i9 = this.f8594e;
        if (i9 == 0 || i8 > this.f8592c[i9 - 1]) {
            if (this.f8591a && i9 >= this.f8592c.length) {
                d();
            }
            int i10 = this.f8594e;
            if (i10 >= this.f8592c.length) {
                int e9 = c.e(i10 + 1);
                int[] iArr = new int[e9];
                Object[] objArr = new Object[e9];
                int[] iArr2 = this.f8592c;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.f8593d;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.f8592c = iArr;
                this.f8593d = objArr;
            }
            this.f8592c[i10] = i8;
            this.f8593d[i10] = e8;
            this.f8594e = i10 + 1;
            return;
        }
        j(i8, e8);
    }

    public void b() {
        int i8 = this.f8594e;
        Object[] objArr = this.f8593d;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f8594e = 0;
        this.f8591a = false;
    }

    /* renamed from: c */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f8592c = (int[]) this.f8592c.clone();
            hVar.f8593d = (Object[]) this.f8593d.clone();
            return hVar;
        } catch (CloneNotSupportedException e8) {
            throw new AssertionError(e8);
        }
    }

    public E e(int i8) {
        return f(i8, null);
    }

    public E f(int i8, E e8) {
        int a8 = c.a(this.f8592c, this.f8594e, i8);
        if (a8 >= 0) {
            Object[] objArr = this.f8593d;
            if (objArr[a8] != f8590g) {
                return (E) objArr[a8];
            }
        }
        return e8;
    }

    public int h(E e8) {
        if (this.f8591a) {
            d();
        }
        for (int i8 = 0; i8 < this.f8594e; i8++) {
            if (this.f8593d[i8] == e8) {
                return i8;
            }
        }
        return -1;
    }

    public int i(int i8) {
        if (this.f8591a) {
            d();
        }
        return this.f8592c[i8];
    }

    public void j(int i8, E e8) {
        int a8 = c.a(this.f8592c, this.f8594e, i8);
        if (a8 >= 0) {
            this.f8593d[a8] = e8;
            return;
        }
        int i9 = ~a8;
        int i10 = this.f8594e;
        if (i9 < i10) {
            Object[] objArr = this.f8593d;
            if (objArr[i9] == f8590g) {
                this.f8592c[i9] = i8;
                objArr[i9] = e8;
                return;
            }
        }
        if (this.f8591a && i10 >= this.f8592c.length) {
            d();
            i9 = ~c.a(this.f8592c, this.f8594e, i8);
        }
        int i11 = this.f8594e;
        if (i11 >= this.f8592c.length) {
            int e9 = c.e(i11 + 1);
            int[] iArr = new int[e9];
            Object[] objArr2 = new Object[e9];
            int[] iArr2 = this.f8592c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f8593d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f8592c = iArr;
            this.f8593d = objArr2;
        }
        int i12 = this.f8594e;
        if (i12 - i9 != 0) {
            int[] iArr3 = this.f8592c;
            int i13 = i9 + 1;
            System.arraycopy(iArr3, i9, iArr3, i13, i12 - i9);
            Object[] objArr4 = this.f8593d;
            System.arraycopy(objArr4, i9, objArr4, i13, this.f8594e - i9);
        }
        this.f8592c[i9] = i8;
        this.f8593d[i9] = e8;
        this.f8594e++;
    }

    public int k() {
        if (this.f8591a) {
            d();
        }
        return this.f8594e;
    }

    public E l(int i8) {
        if (this.f8591a) {
            d();
        }
        return (E) this.f8593d[i8];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8594e * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.f8594e; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(i(i8));
            sb.append('=');
            E l8 = l(i8);
            if (l8 != this) {
                sb.append(l8);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
