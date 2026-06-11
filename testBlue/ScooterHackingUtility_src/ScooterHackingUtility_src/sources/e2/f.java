package e2;

import b2.g;
import b2.j;
import b2.l;
import b2.m;
import b2.o;
import j2.b;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class f extends j2.a {
    private static final Reader M0 = new a();
    private static final Object N0 = new Object();
    private Object[] H;
    private String[] K0;
    private int[] L0;
    private int Q;

    /* loaded from: classes.dex */
    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i8, int i9) {
            throw new AssertionError();
        }
    }

    private String C(boolean z7) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i8 = 0;
        while (true) {
            int i9 = this.Q;
            if (i8 >= i9) {
                return sb.toString();
            }
            Object[] objArr = this.H;
            if (objArr[i8] instanceof g) {
                i8++;
                if (i8 < i9 && (objArr[i8] instanceof Iterator)) {
                    int i10 = this.L0[i8];
                    if (z7 && i10 > 0 && (i8 == i9 - 1 || i8 == i9 - 2)) {
                        i10--;
                    }
                    sb.append('[');
                    sb.append(i10);
                    sb.append(']');
                }
            } else if ((objArr[i8] instanceof m) && (i8 = i8 + 1) < i9 && (objArr[i8] instanceof Iterator)) {
                sb.append('.');
                String[] strArr = this.K0;
                if (strArr[i8] != null) {
                    sb.append(strArr[i8]);
                }
            }
            i8++;
        }
    }

    private String O() {
        return " at path " + w();
    }

    private void l0(b bVar) {
        if (Z() != bVar) {
            throw new IllegalStateException("Expected " + bVar + " but was " + Z() + O());
        }
    }

    private Object n0() {
        return this.H[this.Q - 1];
    }

    private Object o0() {
        Object[] objArr = this.H;
        int i8 = this.Q - 1;
        this.Q = i8;
        Object obj = objArr[i8];
        objArr[i8] = null;
        return obj;
    }

    private void q0(Object obj) {
        int i8 = this.Q;
        Object[] objArr = this.H;
        if (i8 == objArr.length) {
            int i9 = i8 * 2;
            this.H = Arrays.copyOf(objArr, i9);
            this.L0 = Arrays.copyOf(this.L0, i9);
            this.K0 = (String[]) Arrays.copyOf(this.K0, i9);
        }
        Object[] objArr2 = this.H;
        int i10 = this.Q;
        this.Q = i10 + 1;
        objArr2[i10] = obj;
    }

    @Override // j2.a
    public String F() {
        return C(true);
    }

    @Override // j2.a
    public boolean H() {
        b Z = Z();
        return (Z == b.END_OBJECT || Z == b.END_ARRAY || Z == b.END_DOCUMENT) ? false : true;
    }

    @Override // j2.a
    public boolean P() {
        l0(b.BOOLEAN);
        boolean h8 = ((o) o0()).h();
        int i8 = this.Q;
        if (i8 > 0) {
            int[] iArr = this.L0;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return h8;
    }

    @Override // j2.a
    public double Q() {
        b Z = Z();
        b bVar = b.NUMBER;
        if (Z == bVar || Z == b.STRING) {
            double i8 = ((o) n0()).i();
            if (J() || (!Double.isNaN(i8) && !Double.isInfinite(i8))) {
                o0();
                int i9 = this.Q;
                if (i9 > 0) {
                    int[] iArr = this.L0;
                    int i10 = i9 - 1;
                    iArr[i10] = iArr[i10] + 1;
                }
                return i8;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + i8);
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + Z + O());
    }

    @Override // j2.a
    public int R() {
        b Z = Z();
        b bVar = b.NUMBER;
        if (Z == bVar || Z == b.STRING) {
            int j8 = ((o) n0()).j();
            o0();
            int i8 = this.Q;
            if (i8 > 0) {
                int[] iArr = this.L0;
                int i9 = i8 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return j8;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + Z + O());
    }

    @Override // j2.a
    public long S() {
        b Z = Z();
        b bVar = b.NUMBER;
        if (Z == bVar || Z == b.STRING) {
            long k8 = ((o) n0()).k();
            o0();
            int i8 = this.Q;
            if (i8 > 0) {
                int[] iArr = this.L0;
                int i9 = i8 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return k8;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + Z + O());
    }

    @Override // j2.a
    public String T() {
        l0(b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) n0()).next();
        String str = (String) entry.getKey();
        this.K0[this.Q - 1] = str;
        q0(entry.getValue());
        return str;
    }

    @Override // j2.a
    public void V() {
        l0(b.NULL);
        o0();
        int i8 = this.Q;
        if (i8 > 0) {
            int[] iArr = this.L0;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // j2.a
    public String X() {
        b Z = Z();
        b bVar = b.STRING;
        if (Z == bVar || Z == b.NUMBER) {
            String m8 = ((o) o0()).m();
            int i8 = this.Q;
            if (i8 > 0) {
                int[] iArr = this.L0;
                int i9 = i8 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return m8;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + Z + O());
    }

    @Override // j2.a
    public b Z() {
        if (this.Q == 0) {
            return b.END_DOCUMENT;
        }
        Object n02 = n0();
        if (n02 instanceof Iterator) {
            boolean z7 = this.H[this.Q - 2] instanceof m;
            Iterator it = (Iterator) n02;
            if (!it.hasNext()) {
                return z7 ? b.END_OBJECT : b.END_ARRAY;
            }
            if (z7) {
                return b.NAME;
            }
            q0(it.next());
            return Z();
        } else if (n02 instanceof m) {
            return b.BEGIN_OBJECT;
        } else {
            if (n02 instanceof g) {
                return b.BEGIN_ARRAY;
            }
            if (n02 instanceof o) {
                o oVar = (o) n02;
                if (oVar.q()) {
                    return b.STRING;
                }
                if (oVar.n()) {
                    return b.BOOLEAN;
                }
                if (oVar.p()) {
                    return b.NUMBER;
                }
                throw new AssertionError();
            } else if (n02 instanceof l) {
                return b.NULL;
            } else {
                if (n02 == N0) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    @Override // j2.a
    public void a() {
        l0(b.BEGIN_ARRAY);
        q0(((g) n0()).iterator());
        this.L0[this.Q - 1] = 0;
    }

    @Override // j2.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.H = new Object[]{N0};
        this.Q = 1;
    }

    @Override // j2.a
    public void e() {
        l0(b.BEGIN_OBJECT);
        q0(((m) n0()).i().iterator());
    }

    @Override // j2.a
    public void j0() {
        if (Z() == b.NAME) {
            T();
            this.K0[this.Q - 2] = "null";
        } else {
            o0();
            int i8 = this.Q;
            if (i8 > 0) {
                this.K0[i8 - 1] = "null";
            }
        }
        int i9 = this.Q;
        if (i9 > 0) {
            int[] iArr = this.L0;
            int i10 = i9 - 1;
            iArr[i10] = iArr[i10] + 1;
        }
    }

    @Override // j2.a
    public void k() {
        l0(b.END_ARRAY);
        o0();
        o0();
        int i8 = this.Q;
        if (i8 > 0) {
            int[] iArr = this.L0;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // j2.a
    public void m() {
        l0(b.END_OBJECT);
        o0();
        o0();
        int i8 = this.Q;
        if (i8 > 0) {
            int[] iArr = this.L0;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public j m0() {
        b Z = Z();
        if (Z == b.NAME || Z == b.END_ARRAY || Z == b.END_OBJECT || Z == b.END_DOCUMENT) {
            throw new IllegalStateException("Unexpected " + Z + " when reading a JsonElement.");
        }
        j jVar = (j) n0();
        j0();
        return jVar;
    }

    public void p0() {
        l0(b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) n0()).next();
        q0(entry.getValue());
        q0(new o((String) entry.getKey()));
    }

    @Override // j2.a
    public String toString() {
        return f.class.getSimpleName() + O();
    }

    @Override // j2.a
    public String w() {
        return C(false);
    }
}
