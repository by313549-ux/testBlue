package i2;

import d2.b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    final Class<? super T> f6985a;

    /* renamed from: b  reason: collision with root package name */
    final Type f6986b;

    /* renamed from: c  reason: collision with root package name */
    final int f6987c;

    /* INFO: Access modifiers changed from: protected */
    public a() {
        Type d8 = d(getClass());
        this.f6986b = d8;
        this.f6985a = (Class<? super T>) b.k(d8);
        this.f6987c = d8.hashCode();
    }

    a(Type type) {
        Type b8 = b.b((Type) d2.a.b(type));
        this.f6986b = b8;
        this.f6985a = (Class<? super T>) b.k(b8);
        this.f6987c = b8.hashCode();
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> b(Type type) {
        return new a<>(type);
    }

    static Type d(Class<?> cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            return b.b(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final Class<? super T> c() {
        return this.f6985a;
    }

    public final Type e() {
        return this.f6986b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.f(this.f6986b, ((a) obj).f6986b);
    }

    public final int hashCode() {
        return this.f6987c;
    }

    public final String toString() {
        return b.u(this.f6986b);
    }
}
