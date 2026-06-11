package c4;

import f3.h;
import f3.j;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import t3.b0;

/* loaded from: classes.dex */
public class f extends h {

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f4045d;

    /* renamed from: e  reason: collision with root package name */
    public static final a f4046e = new a(null);

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final f a() {
            if (b()) {
                return new f();
            }
            return null;
        }

        public final boolean b() {
            return f.f4045d;
        }
    }

    /* WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
        if (r1.intValue() >= 9) goto L_0x002c;
     */
    static {
        /*
            c4.f$a r0 = new c4.f$a
            r1 = 0
            r0.<init>(r1)
            c4.f.f4046e = r0
            java.lang.String r0 = "java.specification.version"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            if (r0 == 0) goto L_0x0014
            java.lang.Integer r1 = l3.g.f(r0)
        L_0x0014:
            r0 = 1
            r2 = 0
            if (r1 == 0) goto L_0x0023
            int r1 = r1.intValue()
            r3 = 9
            if (r1 < r3) goto L_0x0021
            goto L_0x002c
        L_0x0021:
            r0 = 0
            goto L_0x002c
        L_0x0023:
            java.lang.Class<javax.net.ssl.SSLSocket> r1 = javax.net.ssl.SSLSocket.class
            java.lang.String r3 = "getApplicationProtocol"
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch: NoSuchMethodException -> 0x0021
            r1.getMethod(r3, r4)     // Catch: NoSuchMethodException -> 0x0021
        L_0x002c:
            c4.f.f4045d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c4.f.<clinit>():void");
    }

    @Override // c4.h
    public void e(SSLSocket sSLSocket, String str, List<b0> list) {
        j.d(sSLSocket, "sslSocket");
        j.d(list, "protocols");
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        List<String> b8 = h.f4052c.b(list);
        j.c(sSLParameters, "sslParameters");
        Object[] array = b8.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket.setSSLParameters(sSLParameters);
    }

    @Override // c4.h
    public String g(SSLSocket sSLSocket) {
        j.d(sSLSocket, "sslSocket");
        try {
            String applicationProtocol = sSLSocket.getApplicationProtocol();
            if (applicationProtocol == null) {
                return null;
            }
            if (applicationProtocol.hashCode() == 0) {
                if (applicationProtocol.equals("")) {
                    return null;
                }
            }
            return applicationProtocol;
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }
}
