package b2;

import d2.g;
import d2.l;
import e2.h;
import e2.i;
import e2.j;
import e2.k;
import e2.n;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: y  reason: collision with root package name */
    static final String f3597y = null;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<Map<i2.a<?>, f<?>>> f3599a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<i2.a<?>, v<?>> f3600b;

    /* renamed from: c  reason: collision with root package name */
    private final d2.c f3601c;

    /* renamed from: d  reason: collision with root package name */
    private final e2.e f3602d;

    /* renamed from: e  reason: collision with root package name */
    final List<w> f3603e;

    /* renamed from: f  reason: collision with root package name */
    final d2.d f3604f;

    /* renamed from: g  reason: collision with root package name */
    final d f3605g;

    /* renamed from: h  reason: collision with root package name */
    final Map<Type, f<?>> f3606h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f3607i;

    /* renamed from: j  reason: collision with root package name */
    final boolean f3608j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f3609k;

    /* renamed from: l  reason: collision with root package name */
    final boolean f3610l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f3611m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f3612n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f3613o;

    /* renamed from: p  reason: collision with root package name */
    final boolean f3614p;

    /* renamed from: q  reason: collision with root package name */
    final String f3615q;

    /* renamed from: r  reason: collision with root package name */
    final int f3616r;

    /* renamed from: s  reason: collision with root package name */
    final int f3617s;

    /* renamed from: t  reason: collision with root package name */
    final s f3618t;

    /* renamed from: u  reason: collision with root package name */
    final List<w> f3619u;

    /* renamed from: v  reason: collision with root package name */
    final List<w> f3620v;

    /* renamed from: w  reason: collision with root package name */
    final u f3621w;

    /* renamed from: x  reason: collision with root package name */
    final u f3622x;

    /* renamed from: z  reason: collision with root package name */
    static final d f3598z = c.f3589a;
    static final u A = t.f3635a;
    static final u B = t.f3636c;
    private static final i2.a<?> C = i2.a.a(Object.class);

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends v<Number> {
        a() {
        }

        /* renamed from: e */
        public Double b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return Double.valueOf(aVar.Q());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            if (number == null) {
                cVar.N();
                return;
            }
            e.d(number.doubleValue());
            cVar.Z(number);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends v<Number> {
        b() {
        }

        /* renamed from: e */
        public Float b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return Float.valueOf((float) aVar.Q());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            if (number == null) {
                cVar.N();
                return;
            }
            e.d(number.floatValue());
            cVar.Z(number);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends v<Number> {
        c() {
        }

        /* renamed from: e */
        public Number b(j2.a aVar) {
            if (aVar.Z() != j2.b.NULL) {
                return Long.valueOf(aVar.S());
            }
            aVar.V();
            return null;
        }

        /* renamed from: f */
        public void d(j2.c cVar, Number number) {
            if (number == null) {
                cVar.N();
            } else {
                cVar.a0(number.toString());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends v<AtomicLong> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f3625a;

        d(v vVar) {
            this.f3625a = vVar;
        }

        /* renamed from: e */
        public AtomicLong b(j2.a aVar) {
            return new AtomicLong(((Number) this.f3625a.b(aVar)).longValue());
        }

        /* renamed from: f */
        public void d(j2.c cVar, AtomicLong atomicLong) {
            this.f3625a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: b2.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0053e extends v<AtomicLongArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ v f3626a;

        C0053e(v vVar) {
            this.f3626a = vVar;
        }

        /* renamed from: e */
        public AtomicLongArray b(j2.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.a();
            while (aVar.H()) {
                arrayList.add(Long.valueOf(((Number) this.f3626a.b(aVar)).longValue()));
            }
            aVar.k();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i8 = 0; i8 < size; i8++) {
                atomicLongArray.set(i8, ((Long) arrayList.get(i8)).longValue());
            }
            return atomicLongArray;
        }

        /* renamed from: f */
        public void d(j2.c cVar, AtomicLongArray atomicLongArray) {
            cVar.g();
            int length = atomicLongArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                this.f3626a.d(cVar, Long.valueOf(atomicLongArray.get(i8)));
            }
            cVar.k();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class f<T> extends v<T> {

        /* renamed from: a  reason: collision with root package name */
        private v<T> f3627a;

        f() {
        }

        @Override // b2.v
        public T b(j2.a aVar) {
            v<T> vVar = this.f3627a;
            if (vVar != null) {
                return vVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // b2.v
        public void d(j2.c cVar, T t8) {
            v<T> vVar = this.f3627a;
            if (vVar != null) {
                vVar.d(cVar, t8);
                return;
            }
            throw new IllegalStateException();
        }

        public void e(v<T> vVar) {
            if (this.f3627a == null) {
                this.f3627a = vVar;
                return;
            }
            throw new AssertionError();
        }
    }

    public e() {
        this(d2.d.f5698j, f3598z, Collections.emptyMap(), false, false, false, true, false, false, false, true, s.f3632a, f3597y, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), A, B);
    }

    e(d2.d dVar, d dVar2, Map<Type, f<?>> map, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, s sVar, String str, int i8, int i9, List<w> list, List<w> list2, List<w> list3, u uVar, u uVar2) {
        this.f3599a = new ThreadLocal<>();
        this.f3600b = new ConcurrentHashMap();
        this.f3604f = dVar;
        this.f3605g = dVar2;
        this.f3606h = map;
        d2.c cVar = new d2.c(map, z14);
        this.f3601c = cVar;
        this.f3607i = z7;
        this.f3608j = z8;
        this.f3609k = z9;
        this.f3610l = z10;
        this.f3611m = z11;
        this.f3612n = z12;
        this.f3613o = z13;
        this.f3614p = z14;
        this.f3618t = sVar;
        this.f3615q = str;
        this.f3616r = i8;
        this.f3617s = i9;
        this.f3619u = list;
        this.f3620v = list2;
        this.f3621w = uVar;
        this.f3622x = uVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(n.W);
        arrayList.add(j.e(uVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(n.C);
        arrayList.add(n.f6362m);
        arrayList.add(n.f6356g);
        arrayList.add(n.f6358i);
        arrayList.add(n.f6360k);
        v<Number> m8 = m(sVar);
        arrayList.add(n.b(Long.TYPE, Long.class, m8));
        arrayList.add(n.b(Double.TYPE, Double.class, e(z13)));
        arrayList.add(n.b(Float.TYPE, Float.class, f(z13)));
        arrayList.add(i.e(uVar2));
        arrayList.add(n.f6364o);
        arrayList.add(n.f6366q);
        arrayList.add(n.a(AtomicLong.class, b(m8)));
        arrayList.add(n.a(AtomicLongArray.class, c(m8)));
        arrayList.add(n.f6368s);
        arrayList.add(n.f6373x);
        arrayList.add(n.E);
        arrayList.add(n.G);
        arrayList.add(n.a(BigDecimal.class, n.f6375z));
        arrayList.add(n.a(BigInteger.class, n.A));
        arrayList.add(n.a(g.class, n.B));
        arrayList.add(n.I);
        arrayList.add(n.K);
        arrayList.add(n.O);
        arrayList.add(n.Q);
        arrayList.add(n.U);
        arrayList.add(n.M);
        arrayList.add(n.f6353d);
        arrayList.add(e2.c.f6300b);
        arrayList.add(n.S);
        if (h2.d.f6859a) {
            arrayList.add(h2.d.f6863e);
            arrayList.add(h2.d.f6862d);
            arrayList.add(h2.d.f6864f);
        }
        arrayList.add(e2.a.f6294c);
        arrayList.add(n.f6351b);
        arrayList.add(new e2.b(cVar));
        arrayList.add(new h(cVar, z8));
        e2.e eVar = new e2.e(cVar);
        this.f3602d = eVar;
        arrayList.add(eVar);
        arrayList.add(n.X);
        arrayList.add(new k(cVar, dVar2, dVar, eVar));
        this.f3603e = Collections.unmodifiableList(arrayList);
    }

    private static void a(Object obj, j2.a aVar) {
        if (obj != null) {
            try {
                if (aVar.Z() != j2.b.END_DOCUMENT) {
                    throw new k("JSON document was not fully consumed.");
                }
            } catch (j2.d e8) {
                throw new r(e8);
            } catch (IOException e9) {
                throw new k(e9);
            }
        }
    }

    private static v<AtomicLong> b(v<Number> vVar) {
        return new d(vVar).a();
    }

    private static v<AtomicLongArray> c(v<Number> vVar) {
        return new C0053e(vVar).a();
    }

    static void d(double d8) {
        if (Double.isNaN(d8) || Double.isInfinite(d8)) {
            throw new IllegalArgumentException(d8 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private v<Number> e(boolean z7) {
        return z7 ? n.f6371v : new a();
    }

    private v<Number> f(boolean z7) {
        return z7 ? n.f6370u : new b();
    }

    private static v<Number> m(s sVar) {
        return sVar == s.f3632a ? n.f6369t : new c();
    }

    public <T> T g(j2.a aVar, Type type) {
        boolean J = aVar.J();
        boolean z7 = true;
        aVar.e0(true);
        try {
            try {
                try {
                    aVar.Z();
                    z7 = false;
                    T b8 = j(i2.a.b(type)).b(aVar);
                    aVar.e0(J);
                    return b8;
                } catch (AssertionError e8) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.0): " + e8.getMessage());
                    assertionError.initCause(e8);
                    throw assertionError;
                } catch (IllegalStateException e9) {
                    throw new r(e9);
                }
            } catch (EOFException e10) {
                if (z7) {
                    aVar.e0(J);
                    return null;
                }
                throw new r(e10);
            } catch (IOException e11) {
                throw new r(e11);
            }
        } catch (Throwable th) {
            aVar.e0(J);
            throw th;
        }
    }

    public <T> T h(Reader reader, Type type) {
        j2.a n8 = n(reader);
        T t8 = (T) g(n8, type);
        a(t8, n8);
        return t8;
    }

    public <T> T i(String str, Type type) {
        if (str == null) {
            return null;
        }
        return (T) h(new StringReader(str), type);
    }

    /* WARN: Multi-variable type inference failed */
    public <T> v<T> j(i2.a<T> aVar) {
        v<T> vVar = (v<T>) this.f3600b.get(aVar == null ? C : aVar);
        if (vVar != null) {
            return vVar;
        }
        Map<i2.a<?>, f<?>> map = this.f3599a.get();
        boolean z7 = false;
        if (map == null) {
            map = new HashMap<>();
            this.f3599a.set(map);
            z7 = true;
        }
        f<?> fVar = map.get(aVar);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(aVar, fVar2);
            for (w wVar : this.f3603e) {
                v vVar2 = (v<T>) wVar.a(this, aVar);
                if (vVar2 != null) {
                    fVar2.e(vVar2);
                    this.f3600b.put(aVar, vVar2);
                    return vVar2;
                }
            }
            throw new IllegalArgumentException("GSON (2.9.0) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z7) {
                this.f3599a.remove();
            }
        }
    }

    public <T> v<T> k(Class<T> cls) {
        return j(i2.a.a(cls));
    }

    public <T> v<T> l(w wVar, i2.a<T> aVar) {
        if (!this.f3603e.contains(wVar)) {
            wVar = this.f3602d;
        }
        boolean z7 = false;
        for (w wVar2 : this.f3603e) {
            if (z7) {
                v<T> a8 = wVar2.a(this, aVar);
                if (a8 != null) {
                    return a8;
                }
            } else if (wVar2 == wVar) {
                z7 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public j2.a n(Reader reader) {
        j2.a aVar = new j2.a(reader);
        aVar.e0(this.f3612n);
        return aVar;
    }

    public j2.c o(Writer writer) {
        if (this.f3609k) {
            writer.write(")]}'\n");
        }
        j2.c cVar = new j2.c(writer);
        if (this.f3611m) {
            cVar.T("  ");
        }
        cVar.S(this.f3610l);
        cVar.U(this.f3612n);
        cVar.V(this.f3607i);
        return cVar;
    }

    public String p(j jVar) {
        StringWriter stringWriter = new StringWriter();
        t(jVar, stringWriter);
        return stringWriter.toString();
    }

    public String q(Object obj) {
        return obj == null ? p(l.f3629a) : r(obj, obj.getClass());
    }

    public String r(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        v(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void s(j jVar, j2.c cVar) {
        boolean C2 = cVar.C();
        cVar.U(true);
        boolean w7 = cVar.w();
        cVar.S(this.f3610l);
        boolean t8 = cVar.t();
        cVar.V(this.f3607i);
        try {
            try {
                l.b(jVar, cVar);
            } catch (IOException e8) {
                throw new k(e8);
            } catch (AssertionError e9) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.0): " + e9.getMessage());
                assertionError.initCause(e9);
                throw assertionError;
            }
        } finally {
            cVar.U(C2);
            cVar.S(w7);
            cVar.V(t8);
        }
    }

    public void t(j jVar, Appendable appendable) {
        try {
            s(jVar, o(l.c(appendable)));
        } catch (IOException e8) {
            throw new k(e8);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f3607i + ",factories:" + this.f3603e + ",instanceCreators:" + this.f3601c + "}";
    }

    public void u(Object obj, Type type, j2.c cVar) {
        v j8 = j(i2.a.b(type));
        boolean C2 = cVar.C();
        cVar.U(true);
        boolean w7 = cVar.w();
        cVar.S(this.f3610l);
        boolean t8 = cVar.t();
        cVar.V(this.f3607i);
        try {
            try {
                j8.d(cVar, obj);
            } catch (IOException e8) {
                throw new k(e8);
            } catch (AssertionError e9) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.9.0): " + e9.getMessage());
                assertionError.initCause(e9);
                throw assertionError;
            }
        } finally {
            cVar.U(C2);
            cVar.S(w7);
            cVar.V(t8);
        }
    }

    public void v(Object obj, Type type, Appendable appendable) {
        try {
            u(obj, type, o(l.c(appendable)));
        } catch (IOException e8) {
            throw new k(e8);
        }
    }
}
