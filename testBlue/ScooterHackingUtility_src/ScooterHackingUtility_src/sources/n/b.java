package n;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f8541g = new int[0];

    /* renamed from: h  reason: collision with root package name */
    private static final Object[] f8542h = new Object[0];

    /* renamed from: j  reason: collision with root package name */
    private static Object[] f8543j;

    /* renamed from: l  reason: collision with root package name */
    private static int f8544l;

    /* renamed from: m  reason: collision with root package name */
    private static Object[] f8545m;

    /* renamed from: n  reason: collision with root package name */
    private static int f8546n;

    /* renamed from: a  reason: collision with root package name */
    private int[] f8547a;

    /* renamed from: c  reason: collision with root package name */
    Object[] f8548c;

    /* renamed from: d  reason: collision with root package name */
    int f8549d;

    /* renamed from: e  reason: collision with root package name */
    private f<E, E> f8550e;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends f<E, E> {
        a() {
        }

        @Override // n.f
        protected void a() {
            b.this.clear();
        }

        @Override // n.f
        protected Object b(int i8, int i9) {
            return b.this.f8548c[i8];
        }

        @Override // n.f
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // n.f
        protected int d() {
            return b.this.f8549d;
        }

        @Override // n.f
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // n.f
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // n.f
        protected void g(E e8, E e9) {
            b.this.add(e8);
        }

        @Override // n.f
        protected void h(int i8) {
            b.this.g(i8);
        }

        @Override // n.f
        protected E i(int i8, E e8) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    public b(int i8) {
        if (i8 == 0) {
            this.f8547a = f8541g;
            this.f8548c = f8542h;
        } else {
            a(i8);
        }
        this.f8549d = 0;
    }

    private void a(int i8) {
        if (i8 == 8) {
            synchronized (b.class) {
                Object[] objArr = f8545m;
                if (objArr != null) {
                    this.f8548c = objArr;
                    f8545m = (Object[]) objArr[0];
                    this.f8547a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f8546n--;
                    return;
                }
            }
        } else if (i8 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f8543j;
                if (objArr2 != null) {
                    this.f8548c = objArr2;
                    f8543j = (Object[]) objArr2[0];
                    this.f8547a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f8544l--;
                    return;
                }
            }
        }
        this.f8547a = new int[i8];
        this.f8548c = new Object[i8];
    }

    private static void c(int[] iArr, Object[] objArr, int i8) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f8546n < 10) {
                    objArr[0] = f8545m;
                    objArr[1] = iArr;
                    for (int i9 = i8 - 1; i9 >= 2; i9--) {
                        objArr[i9] = null;
                    }
                    f8545m = objArr;
                    f8546n++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (f8544l < 10) {
                    objArr[0] = f8543j;
                    objArr[1] = iArr;
                    for (int i10 = i8 - 1; i10 >= 2; i10--) {
                        objArr[i10] = null;
                    }
                    f8543j = objArr;
                    f8544l++;
                }
            }
        }
    }

    private f<E, E> d() {
        if (this.f8550e == null) {
            this.f8550e = new a();
        }
        return this.f8550e;
    }

    private int e(Object obj, int i8) {
        int i9 = this.f8549d;
        if (i9 == 0) {
            return -1;
        }
        int a8 = c.a(this.f8547a, i9, i8);
        if (a8 < 0 || obj.equals(this.f8548c[a8])) {
            return a8;
        }
        int i10 = a8 + 1;
        while (i10 < i9 && this.f8547a[i10] == i8) {
            if (obj.equals(this.f8548c[i10])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = a8 - 1; i11 >= 0 && this.f8547a[i11] == i8; i11--) {
            if (obj.equals(this.f8548c[i11])) {
                return i11;
            }
        }
        return ~i10;
    }

    private int f() {
        int i8 = this.f8549d;
        if (i8 == 0) {
            return -1;
        }
        int a8 = c.a(this.f8547a, i8, 0);
        if (a8 < 0 || this.f8548c[a8] == null) {
            return a8;
        }
        int i9 = a8 + 1;
        while (i9 < i8 && this.f8547a[i9] == 0) {
            if (this.f8548c[i9] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = a8 - 1; i10 >= 0 && this.f8547a[i10] == 0; i10--) {
            if (this.f8548c[i10] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e8) {
        int i8;
        int i9;
        if (e8 == null) {
            i9 = f();
            i8 = 0;
        } else {
            int hashCode = e8.hashCode();
            i9 = e(e8, hashCode);
            i8 = hashCode;
        }
        if (i9 >= 0) {
            return false;
        }
        int i10 = ~i9;
        int i11 = this.f8549d;
        int[] iArr = this.f8547a;
        if (i11 >= iArr.length) {
            int i12 = 4;
            if (i11 >= 8) {
                i12 = (i11 >> 1) + i11;
            } else if (i11 >= 4) {
                i12 = 8;
            }
            Object[] objArr = this.f8548c;
            a(i12);
            int[] iArr2 = this.f8547a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f8548c, 0, objArr.length);
            }
            c(iArr, objArr, this.f8549d);
        }
        int i13 = this.f8549d;
        if (i10 < i13) {
            int[] iArr3 = this.f8547a;
            int i14 = i10 + 1;
            System.arraycopy(iArr3, i10, iArr3, i14, i13 - i10);
            Object[] objArr2 = this.f8548c;
            System.arraycopy(objArr2, i10, objArr2, i14, this.f8549d - i10);
        }
        this.f8547a[i10] = i8;
        this.f8548c[i10] = e8;
        this.f8549d++;
        return true;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        b(this.f8549d + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean z7 = false;
        while (it.hasNext()) {
            z7 |= add(it.next());
        }
        return z7;
    }

    public void b(int i8) {
        int[] iArr = this.f8547a;
        if (iArr.length < i8) {
            Object[] objArr = this.f8548c;
            a(i8);
            int i9 = this.f8549d;
            if (i9 > 0) {
                System.arraycopy(iArr, 0, this.f8547a, 0, i9);
                System.arraycopy(objArr, 0, this.f8548c, 0, this.f8549d);
            }
            c(iArr, objArr, this.f8549d);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i8 = this.f8549d;
        if (i8 != 0) {
            c(this.f8547a, this.f8548c, i8);
            this.f8547a = f8541g;
            this.f8548c = f8542h;
            this.f8549d = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f8549d; i8++) {
                try {
                    if (!set.contains(h(i8))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public E g(int i8) {
        Object[] objArr = this.f8548c;
        E e8 = (E) objArr[i8];
        int i9 = this.f8549d;
        if (i9 <= 1) {
            c(this.f8547a, objArr, i9);
            this.f8547a = f8541g;
            this.f8548c = f8542h;
            this.f8549d = 0;
        } else {
            int[] iArr = this.f8547a;
            int i10 = 8;
            if (iArr.length <= 8 || i9 >= iArr.length / 3) {
                int i11 = i9 - 1;
                this.f8549d = i11;
                if (i8 < i11) {
                    int i12 = i8 + 1;
                    System.arraycopy(iArr, i12, iArr, i8, i11 - i8);
                    Object[] objArr2 = this.f8548c;
                    System.arraycopy(objArr2, i12, objArr2, i8, this.f8549d - i8);
                }
                this.f8548c[this.f8549d] = null;
            } else {
                if (i9 > 8) {
                    i10 = i9 + (i9 >> 1);
                }
                a(i10);
                this.f8549d--;
                if (i8 > 0) {
                    System.arraycopy(iArr, 0, this.f8547a, 0, i8);
                    System.arraycopy(objArr, 0, this.f8548c, 0, i8);
                }
                int i13 = this.f8549d;
                if (i8 < i13) {
                    int i14 = i8 + 1;
                    System.arraycopy(iArr, i14, this.f8547a, i8, i13 - i8);
                    System.arraycopy(objArr, i14, this.f8548c, i8, this.f8549d - i8);
                }
            }
        }
        return e8;
    }

    public E h(int i8) {
        return (E) this.f8548c[i8];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f8547a;
        int i8 = this.f8549d;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            i9 += iArr[i10];
        }
        return i9;
    }

    public int indexOf(Object obj) {
        return obj == null ? f() : e(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f8549d <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return d().m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        g(indexOf);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z7 = false;
        while (it.hasNext()) {
            z7 |= remove(it.next());
        }
        return z7;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z7 = false;
        for (int i8 = this.f8549d - 1; i8 >= 0; i8--) {
            if (!collection.contains(this.f8548c[i8])) {
                g(i8);
                z7 = true;
            }
        }
        return z7;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f8549d;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i8 = this.f8549d;
        Object[] objArr = new Object[i8];
        System.arraycopy(this.f8548c, 0, objArr, 0, i8);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f8549d) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f8549d));
        }
        System.arraycopy(this.f8548c, 0, tArr, 0, this.f8549d);
        int length = tArr.length;
        int i8 = this.f8549d;
        if (length > i8) {
            tArr[i8] = null;
        }
        return tArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8549d * 14);
        sb.append('{');
        for (int i8 = 0; i8 < this.f8549d; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            E h8 = h(i8);
            if (h8 != this) {
                sb.append(h8);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
