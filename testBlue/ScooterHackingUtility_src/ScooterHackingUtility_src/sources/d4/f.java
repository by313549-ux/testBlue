package d4;

import c4.b;
import d4.j;
import f3.h;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import l3.p;
import t3.b0;

/* loaded from: classes.dex */
public class f implements k {

    /* renamed from: f  reason: collision with root package name */
    private static final j.a f5754f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f5755g;

    /* renamed from: a  reason: collision with root package name */
    private final Method f5756a;

    /* renamed from: b  reason: collision with root package name */
    private final Method f5757b;

    /* renamed from: c  reason: collision with root package name */
    private final Method f5758c;

    /* renamed from: d  reason: collision with root package name */
    private final Method f5759d;

    /* renamed from: e  reason: collision with root package name */
    private final Class<? super SSLSocket> f5760e;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: d4.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0086a implements j.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ String f5761a;

            C0086a(String str) {
                this.f5761a = str;
            }

            @Override // d4.j.a
            public boolean a(SSLSocket sSLSocket) {
                boolean x7;
                f3.j.d(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                f3.j.c(name, "sslSocket.javaClass.name");
                x7 = p.x(name, this.f5761a + '.', false, 2, null);
                return x7;
            }

            @Override // d4.j.a
            public k b(SSLSocket sSLSocket) {
                f3.j.d(sSLSocket, "sslSocket");
                return f.f5755g.b(sSLSocket.getClass());
            }
        }

        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        /* INFO: Access modifiers changed from: private */
        public final f b(Class<? super SSLSocket> cls) {
            Class<? super SSLSocket> cls2 = cls;
            while (cls2 != null && (!f3.j.a(cls2.getSimpleName(), "OpenSSLSocketImpl"))) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            f3.j.b(cls2);
            return new f(cls2);
        }

        public final j.a c(String str) {
            f3.j.d(str, "packageName");
            return new C0086a(str);
        }

        public final j.a d() {
            return f.f5754f;
        }
    }

    static {
        a aVar = new a(null);
        f5755g = aVar;
        f5754f = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public f(Class<? super SSLSocket> cls) {
        f3.j.d(cls, "sslSocketClass");
        this.f5760e = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        f3.j.c(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f5756a = declaredMethod;
        this.f5757b = cls.getMethod("setHostname", String.class);
        this.f5758c = cls.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.f5759d = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // d4.k
    public boolean a(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        return this.f5760e.isInstance(sSLSocket);
    }

    @Override // d4.k
    public String b(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f5758c.invoke(sSLSocket, new Object[0]);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            f3.j.c(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e8) {
            throw new AssertionError(e8);
        } catch (NullPointerException e9) {
            if (f3.j.a(e9.getMessage(), "ssl == null")) {
                return null;
            }
            throw e9;
        } catch (InvocationTargetException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // d4.k
    public boolean c() {
        return b.f4024g.b();
    }

    @Override // d4.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        f3.j.d(sSLSocket, "sslSocket");
        f3.j.d(list, "protocols");
        if (a(sSLSocket)) {
            try {
                this.f5756a.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f5757b.invoke(sSLSocket, str);
                }
                this.f5759d.invoke(sSLSocket, c4.h.f4052c.c(list));
            } catch (IllegalAccessException e8) {
                throw new AssertionError(e8);
            } catch (InvocationTargetException e9) {
                throw new AssertionError(e9);
            }
        }
    }
}
