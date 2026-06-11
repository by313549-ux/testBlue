package n;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public class g<K, V> {

    /* renamed from: e  reason: collision with root package name */
    static Object[] f8583e;

    /* renamed from: g  reason: collision with root package name */
    static int f8584g;

    /* renamed from: h  reason: collision with root package name */
    static Object[] f8585h;

    /* renamed from: j  reason: collision with root package name */
    static int f8586j;

    /* renamed from: a  reason: collision with root package name */
    int[] f8587a;

    /* renamed from: c  reason: collision with root package name */
    Object[] f8588c;

    /* renamed from: d  reason: collision with root package name */
    int f8589d;

    public g() {
        this.f8587a = c.f8552a;
        this.f8588c = c.f8554c;
        this.f8589d = 0;
    }

    public g(int i8) {
        if (i8 == 0) {
            this.f8587a = c.f8552a;
            this.f8588c = c.f8554c;
        } else {
            a(i8);
        }
        this.f8589d = 0;
    }

    /* WARN: Multi-variable type inference failed */
    public g(g<K, V> gVar) {
        this();
        if (gVar != 0) {
            j(gVar);
        }
    }

    private void a(int i8) {
        if (i8 == 8) {
            synchronized (g.class) {
                Object[] objArr = f8585h;
                if (objArr != null) {
                    this.f8588c = objArr;
                    f8585h = (Object[]) objArr[0];
                    this.f8587a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f8586j--;
                    return;
                }
            }
        } else if (i8 == 4) {
            synchronized (g.class) {
                Object[] objArr2 = f8583e;
                if (objArr2 != null) {
                    this.f8588c = objArr2;
                    f8583e = (Object[]) objArr2[0];
                    this.f8587a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f8584g--;
                    return;
                }
            }
        }
        this.f8587a = new int[i8];
        this.f8588c = new Object[i8 << 1];
    }

    private static int b(int[] iArr, int i8, int i9) {
        try {
            return c.a(iArr, i8, i9);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i8) {
        if (iArr.length == 8) {
            synchronized (g.class) {
                if (f8586j < 10) {
                    objArr[0] = f8585h;
                    objArr[1] = iArr;
                    for (int i9 = (i8 << 1) - 1; i9 >= 2; i9--) {
                        objArr[i9] = null;
                    }
                    f8585h = objArr;
                    f8586j++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (g.class) {
                if (f8584g < 10) {
                    objArr[0] = f8583e;
                    objArr[1] = iArr;
                    for (int i10 = (i8 << 1) - 1; i10 >= 2; i10--) {
                        objArr[i10] = null;
                    }
                    f8583e = objArr;
                    f8584g++;
                }
            }
        }
    }

    public void c(int i8) {
        int i9 = this.f8589d;
        int[] iArr = this.f8587a;
        if (iArr.length < i8) {
            Object[] objArr = this.f8588c;
            a(i8);
            if (this.f8589d > 0) {
                System.arraycopy(iArr, 0, this.f8587a, 0, i9);
                System.arraycopy(objArr, 0, this.f8588c, 0, i9 << 1);
            }
            d(iArr, objArr, i9);
        }
        if (this.f8589d != i9) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        int i8 = this.f8589d;
        if (i8 > 0) {
            int[] iArr = this.f8587a;
            Object[] objArr = this.f8588c;
            this.f8587a = c.f8552a;
            this.f8588c = c.f8554c;
            this.f8589d = 0;
            d(iArr, objArr, i8);
        }
        if (this.f8589d > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    int e(Object obj, int i8) {
        int i9 = this.f8589d;
        if (i9 == 0) {
            return -1;
        }
        int b8 = b(this.f8587a, i9, i8);
        if (b8 < 0 || obj.equals(this.f8588c[b8 << 1])) {
            return b8;
        }
        int i10 = b8 + 1;
        while (i10 < i9 && this.f8587a[i10] == i8) {
            if (obj.equals(this.f8588c[i10 << 1])) {
                return i10;
            }
            i10++;
        }
        for (int i11 = b8 - 1; i11 >= 0 && this.f8587a[i11] == i8; i11--) {
            if (obj.equals(this.f8588c[i11 << 1])) {
                return i11;
            }
        }
        return ~i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (size() != gVar.size()) {
                return false;
            }
            for (int i8 = 0; i8 < this.f8589d; i8++) {
                try {
                    K i9 = i(i8);
                    V m8 = m(i8);
                    Object obj2 = gVar.get(i9);
                    if (m8 == null) {
                        if (obj2 != null || !gVar.containsKey(i9)) {
                            return false;
                        }
                    } else if (!m8.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f8589d; i10++) {
                try {
                    K i11 = i(i10);
                    V m9 = m(i10);
                    Object obj3 = map.get(i11);
                    if (m9 == null) {
                        if (obj3 != null || !map.containsKey(i11)) {
                            return false;
                        }
                    } else if (!m9.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    public int f(Object obj) {
        return obj == null ? g() : e(obj, obj.hashCode());
    }

    int g() {
        int i8 = this.f8589d;
        if (i8 == 0) {
            return -1;
        }
        int b8 = b(this.f8587a, i8, 0);
        if (b8 < 0 || this.f8588c[b8 << 1] == null) {
            return b8;
        }
        int i9 = b8 + 1;
        while (i9 < i8 && this.f8587a[i9] == 0) {
            if (this.f8588c[i9 << 1] == null) {
                return i9;
            }
            i9++;
        }
        for (int i10 = b8 - 1; i10 >= 0 && this.f8587a[i10] == 0; i10--) {
            if (this.f8588c[i10 << 1] == null) {
                return i10;
            }
        }
        return ~i9;
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v7) {
        int f8 = f(obj);
        return f8 >= 0 ? (V) this.f8588c[(f8 << 1) + 1] : v7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int h(Object obj) {
        int i8 = this.f8589d * 2;
        Object[] objArr = this.f8588c;
        if (obj == null) {
            for (int i9 = 1; i9 < i8; i9 += 2) {
                if (objArr[i9] == null) {
                    return i9 >> 1;
                }
            }
            return -1;
        }
        for (int i10 = 1; i10 < i8; i10 += 2) {
            if (obj.equals(objArr[i10])) {
                return i10 >> 1;
            }
        }
        return -1;
    }

    public int hashCode() {
        int[] iArr = this.f8587a;
        Object[] objArr = this.f8588c;
        int i8 = this.f8589d;
        int i9 = 1;
        int i10 = 0;
        int i11 = 0;
        while (i10 < i8) {
            Object obj = objArr[i9];
            i11 += (obj == null ? 0 : obj.hashCode()) ^ iArr[i10];
            i10++;
            i9 += 2;
        }
        return i11;
    }

    public K i(int i8) {
        return (K) this.f8588c[i8 << 1];
    }

    public boolean isEmpty() {
        return this.f8589d <= 0;
    }

    /* WARN: Multi-variable type inference failed */
    public void j(g<? extends K, ? extends V> gVar) {
        int i8 = gVar.f8589d;
        c(this.f8589d + i8);
        if (this.f8589d != 0) {
            for (int i9 = 0; i9 < i8; i9++) {
                put(gVar.i(i9), gVar.m(i9));
            }
        } else if (i8 > 0) {
            System.arraycopy(gVar.f8587a, 0, this.f8587a, 0, i8);
            System.arraycopy(gVar.f8588c, 0, this.f8588c, 0, i8 << 1);
            this.f8589d = i8;
        }
    }

    public V k(int i8) {
        Object[] objArr = this.f8588c;
        int i9 = i8 << 1;
        V v7 = (V) objArr[i9 + 1];
        int i10 = this.f8589d;
        int i11 = 0;
        if (i10 <= 1) {
            d(this.f8587a, objArr, i10);
            this.f8587a = c.f8552a;
            this.f8588c = c.f8554c;
        } else {
            int i12 = i10 - 1;
            int[] iArr = this.f8587a;
            int i13 = 8;
            if (iArr.length <= 8 || i10 >= iArr.length / 3) {
                if (i8 < i12) {
                    int i14 = i8 + 1;
                    int i15 = i12 - i8;
                    System.arraycopy(iArr, i14, iArr, i8, i15);
                    Object[] objArr2 = this.f8588c;
                    System.arraycopy(objArr2, i14 << 1, objArr2, i9, i15 << 1);
                }
                Object[] objArr3 = this.f8588c;
                int i16 = i12 << 1;
                objArr3[i16] = null;
                objArr3[i16 + 1] = null;
            } else {
                if (i10 > 8) {
                    i13 = i10 + (i10 >> 1);
                }
                a(i13);
                if (i10 == this.f8589d) {
                    if (i8 > 0) {
                        System.arraycopy(iArr, 0, this.f8587a, 0, i8);
                        System.arraycopy(objArr, 0, this.f8588c, 0, i9);
                    }
                    if (i8 < i12) {
                        int i17 = i8 + 1;
                        int i18 = i12 - i8;
                        System.arraycopy(iArr, i17, this.f8587a, i8, i18);
                        System.arraycopy(objArr, i17 << 1, this.f8588c, i9, i18 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            i11 = i12;
        }
        if (i10 == this.f8589d) {
            this.f8589d = i11;
            return v7;
        }
        throw new ConcurrentModificationException();
    }

    public V l(int i8, V v7) {
        int i9 = (i8 << 1) + 1;
        Object[] objArr = this.f8588c;
        V v8 = (V) objArr[i9];
        objArr[i9] = v7;
        return v8;
    }

    public V m(int i8) {
        return (V) this.f8588c[(i8 << 1) + 1];
    }

    public V put(K k8, V v7) {
        int i8;
        int i9;
        int i10 = this.f8589d;
        if (k8 == null) {
            i9 = g();
            i8 = 0;
        } else {
            int hashCode = k8.hashCode();
            i9 = e(k8, hashCode);
            i8 = hashCode;
        }
        if (i9 >= 0) {
            int i11 = (i9 << 1) + 1;
            Object[] objArr = this.f8588c;
            V v8 = (V) objArr[i11];
            objArr[i11] = v7;
            return v8;
        }
        int i12 = ~i9;
        int[] iArr = this.f8587a;
        if (i10 >= iArr.length) {
            int i13 = 4;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 >= 4) {
                i13 = 8;
            }
            Object[] objArr2 = this.f8588c;
            a(i13);
            if (i10 == this.f8589d) {
                int[] iArr2 = this.f8587a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f8588c, 0, objArr2.length);
                }
                d(iArr, objArr2, i10);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr3 = this.f8587a;
            int i14 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i14, i10 - i12);
            Object[] objArr3 = this.f8588c;
            System.arraycopy(objArr3, i12 << 1, objArr3, i14 << 1, (this.f8589d - i12) << 1);
        }
        int i15 = this.f8589d;
        if (i10 == i15) {
            int[] iArr4 = this.f8587a;
            if (i12 < iArr4.length) {
                iArr4[i12] = i8;
                Object[] objArr4 = this.f8588c;
                int i16 = i12 << 1;
                objArr4[i16] = k8;
                objArr4[i16 + 1] = v7;
                this.f8589d = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k8, V v7) {
        V v8 = get(k8);
        return v8 == null ? put(k8, v7) : v8;
    }

    public V remove(Object obj) {
        int f8 = f(obj);
        if (f8 >= 0) {
            return k(f8);
        }
        return null;
    }

    public boolean remove(Object obj, Object obj2) {
        int f8 = f(obj);
        if (f8 < 0) {
            return false;
        }
        V m8 = m(f8);
        if (obj2 != m8 && (obj2 == null || !obj2.equals(m8))) {
            return false;
        }
        k(f8);
        return true;
    }

    public V replace(K k8, V v7) {
        int f8 = f(k8);
        if (f8 >= 0) {
            return l(f8, v7);
        }
        return null;
    }

    public boolean replace(K k8, V v7, V v8) {
        int f8 = f(k8);
        if (f8 < 0) {
            return false;
        }
        V m8 = m(f8);
        if (m8 != v7 && (v7 == null || !v7.equals(m8))) {
            return false;
        }
        l(f8, v8);
        return true;
    }

    public int size() {
        return this.f8589d;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f8589d * 28);
        sb.append('{');
        for (int i8 = 0; i8 < this.f8589d; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            K i9 = i(i8);
            if (i9 != this) {
                sb.append(i9);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V m8 = m(i8);
            if (m8 != this) {
                sb.append(m8);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
