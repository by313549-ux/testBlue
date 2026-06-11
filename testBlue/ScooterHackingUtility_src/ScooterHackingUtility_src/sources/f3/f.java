package f3;

import e3.b;
import e3.d;
import e3.e;
import e3.g;
import e3.h;
import e3.i;
import e3.j;
import e3.k;
import e3.l;
import e3.m;
import e3.o;
import e3.p;
import e3.q;
import e3.r;
import e3.s;
import e3.t;
import e3.u;
import e3.v;
import e3.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import u2.c;
import v2.d0;
import v2.e0;
import v2.n;

/* loaded from: classes.dex */
public final class f implements j3.a<Object>, e {

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Class<? extends c<?>>, Integer> f6517b;

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<String, String> f6518c;

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<String, String> f6519d;

    /* renamed from: e  reason: collision with root package name */
    private static final HashMap<String, String> f6520e;

    /* renamed from: f  reason: collision with root package name */
    private static final Map<String, String> f6521f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f6522g = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f6523a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        /* WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
            if (r1 != null) goto L_0x0066;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String a(java.lang.Class<?> r8) {
            /*
                r7 = this;
                java.lang.String r0 = "jClass"
                f3.j.d(r8, r0)
                boolean r0 = r8.isAnonymousClass()
                java.lang.String r1 = "Array"
                r2 = 0
                if (r0 == 0) goto L_0x0011
            L_0x000e:
                r1 = r2
                goto L_0x00c1
            L_0x0011:
                boolean r0 = r8.isLocalClass()
                if (r0 == 0) goto L_0x0073
                java.lang.String r0 = r8.getSimpleName()
                java.lang.reflect.Method r1 = r8.getEnclosingMethod()
                java.lang.String r3 = "$"
                r4 = 2
                java.lang.String r5 = "name"
                if (r1 == 0) goto L_0x0043
                f3.j.c(r0, r5)
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                r6.<init>()
                java.lang.String r1 = r1.getName()
                r6.append(r1)
                r6.append(r3)
                java.lang.String r1 = r6.toString()
                java.lang.String r1 = l3.g.p0(r0, r1, r2, r4, r2)
                if (r1 == 0) goto L_0x0043
                goto L_0x0066
            L_0x0043:
                java.lang.reflect.Constructor r8 = r8.getEnclosingConstructor()
                if (r8 == 0) goto L_0x0065
                f3.j.c(r0, r5)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r8 = r8.getName()
                r1.append(r8)
                r1.append(r3)
                java.lang.String r8 = r1.toString()
                java.lang.String r8 = l3.g.p0(r0, r8, r2, r4, r2)
                r1 = r8
                goto L_0x0066
            L_0x0065:
                r1 = r2
            L_0x0066:
                if (r1 == 0) goto L_0x0069
                goto L_0x00c1
            L_0x0069:
                f3.j.c(r0, r5)
                r8 = 36
                java.lang.String r1 = l3.g.o0(r0, r8, r2, r4, r2)
                goto L_0x00c1
            L_0x0073:
                boolean r0 = r8.isArray()
                if (r0 == 0) goto L_0x00ab
                java.lang.Class r8 = r8.getComponentType()
                java.lang.String r0 = "componentType"
                f3.j.c(r8, r0)
                boolean r0 = r8.isPrimitive()
                if (r0 == 0) goto L_0x00a7
                java.util.Map r0 = f3.f.c()
                java.lang.String r8 = r8.getName()
                java.lang.Object r8 = r0.get(r8)
                java.lang.String r8 = (java.lang.String) r8
                if (r8 == 0) goto L_0x00a7
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r8)
                r0.append(r1)
                java.lang.String r2 = r0.toString()
            L_0x00a7:
                if (r2 == 0) goto L_0x00c1
                goto L_0x000e
            L_0x00ab:
                java.util.Map r0 = f3.f.c()
                java.lang.String r1 = r8.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 == 0) goto L_0x00bd
                goto L_0x00c1
            L_0x00bd:
                java.lang.String r1 = r8.getSimpleName()
            L_0x00c1:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: f3.f.a.a(java.lang.Class):java.lang.String");
        }
    }

    /* WARN: Multi-variable type inference failed */
    static {
        List h8;
        int n8;
        Map<Class<? extends c<?>>, Integer> g8;
        int a8;
        String r02;
        String r03;
        int i8 = 0;
        h8 = n.h(e3.a.class, l.class, p.class, q.class, r.class, s.class, t.class, u.class, v.class, w.class, b.class, e3.c.class, d.class, e.class, e3.f.class, g.class, h.class, i.class, j.class, k.class, m.class, e3.n.class, o.class);
        n8 = v2.o.n(h8, 10);
        ArrayList arrayList = new ArrayList(n8);
        for (Object obj : h8) {
            i8++;
            if (i8 < 0) {
                n.m();
            }
            arrayList.add(u2.n.a((Class) obj, Integer.valueOf(i8)));
        }
        g8 = e0.g(arrayList);
        f6517b = g8;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f6518c = hashMap;
        HashMap<String, String> hashMap2 = new HashMap<>();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f6519d = hashMap2;
        HashMap<String, String> hashMap3 = new HashMap<>();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        j.c(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            j.c(str, "kotlinName");
            r03 = l3.q.r0(str, '.', null, 2, null);
            sb.append(r03);
            sb.append("CompanionObject");
            u2.j a9 = u2.n.a(sb.toString(), str + ".Companion");
            hashMap3.put(a9.d(), a9.e());
        }
        for (Map.Entry<Class<? extends c<?>>, Integer> entry : f6517b.entrySet()) {
            int intValue = entry.getValue().intValue();
            hashMap3.put(entry.getKey().getName(), "kotlin.Function" + intValue);
        }
        f6520e = hashMap3;
        a8 = d0.a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(a8);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            r02 = l3.q.r0((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, r02);
        }
        f6521f = linkedHashMap;
    }

    public f(Class<?> cls) {
        j.d(cls, "jClass");
        this.f6523a = cls;
    }

    @Override // j3.a
    public String a() {
        return f6522g.a(b());
    }

    @Override // f3.e
    public Class<?> b() {
        return this.f6523a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && j.a(d3.a.a(this), d3.a.a((j3.a) obj));
    }

    public int hashCode() {
        return d3.a.a(this).hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
