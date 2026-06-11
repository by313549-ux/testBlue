package kotlinx.coroutines.internal;

import f3.j;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import l3.p;
import l3.q;
import u2.b;
import v2.o;
import v2.s;
import v2.v;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f7427a = new i();

    private i() {
    }

    private final <S> S a(String str, ClassLoader classLoader, Class<S> cls) {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    private final <S> List<S> b(Class<S> cls, ClassLoader classLoader) {
        List<S> M;
        try {
            return d(cls, classLoader);
        } catch (Throwable unused) {
            M = v.M(ServiceLoader.load(cls, classLoader));
            return M;
        }
    }

    /* WARN: Type inference failed for: r4v0, types: [java.lang.Throwable, java.lang.Object, java.lang.String] */
    private final List<String> e(URL url) {
        boolean x7;
        String p02;
        String u02;
        String p03;
        String url2 = url.toString();
        th = 0;
        x7 = p.x(url2, "jar", false, 2, th);
        if (x7) {
            p02 = q.p0(url2, "jar:file:", th, 2, th);
            u02 = q.u0(p02, '!', th, 2, th);
            p03 = q.p0(url2, "!/", th, 2, th);
            JarFile jarFile = new JarFile(u02, false);
            try {
                List<String> f8 = f7427a.f(new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(p03)), "UTF-8")));
                jarFile.close();
                return f8;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        jarFile.close();
                        throw th2;
                    } catch (Throwable th3) {
                        b.a(th, th3);
                        throw th;
                    }
                }
            }
        } else {
            try {
                return f7427a.f(new BufferedReader(new InputStreamReader(url.openStream())));
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    private final List<String> f(BufferedReader bufferedReader) {
        List<String> M;
        String v02;
        CharSequence w02;
        boolean z7;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                v02 = q.v0(readLine, "#", null, 2, null);
                Objects.requireNonNull(v02, "null cannot be cast to non-null type kotlin.CharSequence");
                w02 = q.w0(v02);
                String obj = w02.toString();
                boolean z8 = false;
                int i8 = 0;
                while (true) {
                    if (i8 >= obj.length()) {
                        z7 = true;
                        break;
                    }
                    char charAt = obj.charAt(i8);
                    if (!(charAt == '.' || Character.isJavaIdentifierPart(charAt))) {
                        z7 = false;
                        break;
                    }
                    i8++;
                }
                if (z7) {
                    if (obj.length() > 0) {
                        z8 = true;
                    }
                    if (z8) {
                        linkedHashSet.add(obj);
                    }
                } else {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + obj).toString());
                }
            } else {
                M = v.M(linkedHashSet);
                return M;
            }
        }
    }

    public final List<MainDispatcherFactory> c() {
        MainDispatcherFactory mainDispatcherFactory;
        if (!j.a()) {
            return b(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            MainDispatcherFactory mainDispatcherFactory2 = null;
            try {
                mainDispatcherFactory = (MainDispatcherFactory) MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.android.AndroidDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused) {
                mainDispatcherFactory = null;
            }
            if (mainDispatcherFactory != null) {
                arrayList.add(mainDispatcherFactory);
            }
            try {
                mainDispatcherFactory2 = (MainDispatcherFactory) MainDispatcherFactory.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, MainDispatcherFactory.class.getClassLoader()).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException unused2) {
            }
            if (mainDispatcherFactory2 == null) {
                return arrayList;
            }
            arrayList.add(mainDispatcherFactory2);
            return arrayList;
        } catch (Throwable unused3) {
            return b(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader());
        }
    }

    public final <S> List<S> d(Class<S> cls, ClassLoader classLoader) {
        Set<String> P;
        int n8;
        ArrayList<URL> list = Collections.list(classLoader.getResources("META-INF/services/" + cls.getName()));
        j.c(list, "java.util.Collections.list(this)");
        ArrayList arrayList = new ArrayList();
        for (URL url : list) {
            s.p(arrayList, f7427a.e(url));
        }
        P = v.P(arrayList);
        if (!P.isEmpty()) {
            n8 = o.n(P, 10);
            ArrayList arrayList2 = new ArrayList(n8);
            for (String str : P) {
                arrayList2.add(f7427a.a(str, classLoader, cls));
            }
            return arrayList2;
        }
        throw new IllegalArgumentException("No providers were loaded with FastServiceLoader".toString());
    }
}
