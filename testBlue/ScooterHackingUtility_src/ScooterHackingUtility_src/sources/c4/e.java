package c4;

import f3.h;
import f3.j;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import t3.b0;

/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: i  reason: collision with root package name */
    public static final b f4036i = new b(null);

    /* renamed from: d  reason: collision with root package name */
    private final Method f4037d;

    /* renamed from: e  reason: collision with root package name */
    private final Method f4038e;

    /* renamed from: f  reason: collision with root package name */
    private final Method f4039f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<?> f4040g;

    /* renamed from: h  reason: collision with root package name */
    private final Class<?> f4041h;

    /* loaded from: classes.dex */
    private static final class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private boolean f4042a;

        /* renamed from: b  reason: collision with root package name */
        private String f4043b;

        /* renamed from: c  reason: collision with root package name */
        private final List<String> f4044c;

        public a(List<String> list) {
            j.d(list, "protocols");
            this.f4044c = list;
        }

        public final String a() {
            return this.f4043b;
        }

        public final boolean b() {
            return this.f4042a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            j.d(obj, "proxy");
            j.d(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (j.a(name, "supports") && j.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (!j.a(name, "unsupported") || !j.a(Void.TYPE, returnType)) {
                if (j.a(name, "protocols")) {
                    if (objArr.length == 0) {
                        return this.f4044c;
                    }
                }
                if ((j.a(name, "selectProtocol") || j.a(name, "select")) && j.a(String.class, returnType) && objArr.length == 1 && (objArr[0] instanceof List)) {
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    List list = (List) obj2;
                    int size = list.size();
                    if (size >= 0) {
                        int i8 = 0;
                        while (true) {
                            Object obj3 = list.get(i8);
                            Objects.requireNonNull(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            if (!this.f4044c.contains(str)) {
                                if (i8 == size) {
                                    break;
                                }
                                i8++;
                            } else {
                                this.f4043b = str;
                                return str;
                            }
                        }
                    }
                    String str2 = this.f4044c.get(0);
                    this.f4043b = str2;
                    return str2;
                } else if ((!j.a(name, "protocolSelected") && !j.a(name, "selected")) || objArr.length != 1) {
                    return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                } else {
                    Object obj4 = objArr[0];
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type kotlin.String");
                    this.f4043b = (String) obj4;
                    return null;
                }
            } else {
                this.f4042a = true;
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public final h a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                j.c(property, "jvmVersion");
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                j.c(method, "putMethod");
                j.c(method2, "getMethod");
                j.c(method3, "removeMethod");
                j.c(cls3, "clientProviderClass");
                j.c(cls4, "serverProviderClass");
                return new e(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        j.d(method, "putMethod");
        j.d(method2, "getMethod");
        j.d(method3, "removeMethod");
        j.d(cls, "clientProviderClass");
        j.d(cls2, "serverProviderClass");
        this.f4037d = method;
        this.f4038e = method2;
        this.f4039f = method3;
        this.f4040g = cls;
        this.f4041h = cls2;
    }

    @Override // c4.h
    public void b(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
        try {
            this.f4039f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e8) {
            throw new AssertionError("failed to remove ALPN", e8);
        } catch (InvocationTargetException e9) {
            throw new AssertionError("failed to remove ALPN", e9);
        }
    }

    @Override // c4.h
    public void e(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        j.d(sSLSocket, "sslSocket");
        j.d(list, "protocols");
        try {
            this.f4037d.invoke(null, sSLSocket, Proxy.newProxyInstance(h.class.getClassLoader(), new Class[]{this.f4040g, this.f4041h}, new a(h.f4052c.b(list))));
        } catch (IllegalAccessException e8) {
            throw new AssertionError("failed to set ALPN", e8);
        } catch (InvocationTargetException e9) {
            throw new AssertionError("failed to set ALPN", e9);
        }
    }

    @Override // c4.h
    public String g(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f4038e.invoke(null, sSLSocket));
            if (invocationHandler != null) {
                a aVar = (a) invocationHandler;
                if (!aVar.b() && aVar.a() == null) {
                    h.k(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                    return null;
                } else if (aVar.b()) {
                    return null;
                } else {
                    return aVar.a();
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
        } catch (IllegalAccessException e8) {
            throw new AssertionError("failed to get ALPN selected protocol", e8);
        } catch (InvocationTargetException e9) {
            throw new AssertionError("failed to get ALPN selected protocol", e9);
        }
    }
}
