package d2;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Type, b2.f<?>> f5668a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5669b;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f5670a;

        a(Type type) {
            this.f5670a = type;
        }

        /* WARN: Type inference failed for: r1v7, types: [T, java.util.EnumMap] */
        @Override // d2.i
        public T a() {
            Type type = this.f5670a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return new EnumMap((Class) type2);
                }
                throw new b2.k("Invalid EnumMap type: " + this.f5670a.toString());
            }
            throw new b2.k("Invalid EnumMap type: " + this.f5670a.toString());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements i<T> {
        b() {
        }

        /* WARN: Type inference failed for: r0v0, types: [java.util.concurrent.ConcurrentSkipListMap, T] */
        @Override // d2.i
        public T a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* renamed from: d2.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0083c implements i<T> {
        C0083c() {
        }

        /* WARN: Type inference failed for: r0v0, types: [T, java.util.concurrent.ConcurrentHashMap] */
        @Override // d2.i
        public T a() {
            return new ConcurrentHashMap();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements i<T> {
        d() {
        }

        /* WARN: Type inference failed for: r0v0, types: [java.util.TreeMap, T] */
        @Override // d2.i
        public T a() {
            return new TreeMap();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements i<T> {
        e() {
        }

        /* WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, T] */
        @Override // d2.i
        public T a() {
            return new LinkedHashMap();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f implements i<T> {
        f() {
        }

        /* WARN: Type inference failed for: r0v0, types: [T, d2.h] */
        @Override // d2.i
        public T a() {
            return new h();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class g implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        private final m f5677a = m.b();

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f5678b;

        g(Class cls) {
            this.f5678b = cls;
        }

        /* WARN: Type inference failed for: r0v2, types: [T, java.lang.Object] */
        @Override // d2.i
        public T a() {
            try {
                return this.f5677a.c(this.f5678b);
            } catch (Exception e8) {
                throw new RuntimeException("Unable to create instance of " + this.f5678b + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f5680a;

        h(String str) {
            this.f5680a = str;
        }

        @Override // d2.i
        public T a() {
            throw new b2.k(this.f5680a);
        }
    }

    /* loaded from: classes.dex */
    class i implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b2.f f5682a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f5683b;

        i(b2.f fVar, Type type) {
            this.f5682a = fVar;
            this.f5683b = type;
        }

        /* WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // d2.i
        public T a() {
            return this.f5682a.a(this.f5683b);
        }
    }

    /* loaded from: classes.dex */
    class j implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b2.f f5685a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Type f5686b;

        j(b2.f fVar, Type type) {
            this.f5685a = fVar;
            this.f5686b = type;
        }

        /* WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
        @Override // d2.i
        public T a() {
            return this.f5685a.a(this.f5686b);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class k implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f5688a;

        k(String str) {
            this.f5688a = str;
        }

        @Override // d2.i
        public T a() {
            throw new b2.k(this.f5688a);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class l implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Constructor f5690a;

        l(Constructor constructor) {
            this.f5690a = constructor;
        }

        /* WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
        @Override // d2.i
        public T a() {
            try {
                return this.f5690a.newInstance(new Object[0]);
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            } catch (InstantiationException e9) {
                throw new RuntimeException("Failed to invoke " + this.f5690a + " with no args", e9);
            } catch (InvocationTargetException e10) {
                throw new RuntimeException("Failed to invoke " + this.f5690a + " with no args", e10.getTargetException());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class m implements i<T> {
        m() {
        }

        /* WARN: Type inference failed for: r0v0, types: [T, java.util.TreeSet] */
        @Override // d2.i
        public T a() {
            return new TreeSet();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class n implements i<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Type f5693a;

        n(Type type) {
            this.f5693a = type;
        }

        /* WARN: Type inference failed for: r0v7, types: [T, java.util.EnumSet] */
        @Override // d2.i
        public T a() {
            Type type = this.f5693a;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return EnumSet.noneOf((Class) type2);
                }
                throw new b2.k("Invalid EnumSet type: " + this.f5693a.toString());
            }
            throw new b2.k("Invalid EnumSet type: " + this.f5693a.toString());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class o implements i<T> {
        o() {
        }

        /* WARN: Type inference failed for: r0v0, types: [T, java.util.LinkedHashSet] */
        @Override // d2.i
        public T a() {
            return new LinkedHashSet();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class p implements i<T> {
        p() {
        }

        /* WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayDeque] */
        @Override // d2.i
        public T a() {
            return new ArrayDeque();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class q implements i<T> {
        q() {
        }

        /* WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        @Override // d2.i
        public T a() {
            return new ArrayList();
        }
    }

    public c(Map<Type, b2.f<?>> map, boolean z7) {
        this.f5668a = map;
        this.f5669b = z7;
    }

    private <T> i<T> b(Class<? super T> cls) {
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            String c8 = g2.a.c(declaredConstructor);
            return c8 != null ? new k(c8) : new l(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> i<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new m() : EnumSet.class.isAssignableFrom(cls) ? new n(type) : Set.class.isAssignableFrom(cls) ? new o() : Queue.class.isAssignableFrom(cls) ? new p() : new q();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return cls == EnumMap.class ? new a(type) : ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new b() : ConcurrentMap.class.isAssignableFrom(cls) ? new C0083c() : SortedMap.class.isAssignableFrom(cls) ? new d() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(i2.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new f() : new e();
        }
        return null;
    }

    private <T> i<T> d(Class<? super T> cls) {
        if (this.f5669b) {
            return new g(cls);
        }
        return new h("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> i<T> a(i2.a<T> aVar) {
        Type e8 = aVar.e();
        Class<? super T> c8 = aVar.c();
        b2.f<?> fVar = this.f5668a.get(e8);
        if (fVar != null) {
            return new i(fVar, e8);
        }
        b2.f<?> fVar2 = this.f5668a.get(c8);
        if (fVar2 != null) {
            return new j(fVar2, e8);
        }
        i<T> b8 = b(c8);
        if (b8 != null) {
            return b8;
        }
        i<T> c9 = c(e8, c8);
        return c9 != null ? c9 : d(c8);
    }

    public String toString() {
        return this.f5668a.toString();
    }
}
