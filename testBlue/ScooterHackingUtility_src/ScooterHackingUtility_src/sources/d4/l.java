package d4;

import f3.h;
import f3.j;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class l extends f {

    /* renamed from: j  reason: collision with root package name */
    public static final a f5772j = new a(null);

    /* renamed from: h  reason: collision with root package name */
    private final Class<? super SSLSocketFactory> f5773h;

    /* renamed from: i  reason: collision with root package name */
    private final Class<?> f5774i;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public static /* synthetic */ k b(a aVar, String str, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final k a(String str) {
            j.d(str, "packageName");
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                j.c(cls3, "paramsClass");
                return new l(cls, cls2, cls3);
            } catch (Exception e8) {
                c4.h.f4052c.g().j("unable to load android socket classes", 5, e8);
                return null;
            }
        }
    }

    /* WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Class<? super SSLSocket> cls, Class<? super SSLSocketFactory> cls2, Class<?> cls3) {
        super(cls);
        j.d(cls, "sslSocketClass");
        j.d(cls2, "sslSocketFactoryClass");
        j.d(cls3, "paramClass");
        this.f5773h = cls2;
        this.f5774i = cls3;
    }
}
