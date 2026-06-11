package f3;

import j3.a;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private static final p f6529a;

    /* renamed from: b  reason: collision with root package name */
    private static final a[] f6530b;

    static {
        p pVar = null;
        try {
            pVar = (p) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (pVar == null) {
            pVar = new p();
        }
        f6529a = pVar;
        f6530b = new a[0];
    }

    public static a a(Class cls) {
        return f6529a.a(cls);
    }

    public static String b(i iVar) {
        return f6529a.b(iVar);
    }

    public static String c(k kVar) {
        return f6529a.c(kVar);
    }
}
