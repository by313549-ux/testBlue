package d4;

import c4.d;
import d4.j;
import f3.h;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import t3.b0;

/* loaded from: classes.dex */
public final class i implements k {

    /* renamed from: b  reason: collision with root package name */
    public static final b f5769b = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private static final j.a f5768a = new a();

    /* loaded from: classes.dex */
    public static final class a implements j.a {
        a() {
        }

        @Override // d4.j.a
        public boolean a(SSLSocket sSLSocket) {
            f3.j.d(sSLSocket, "sslSocket");
            return d.f4033f.c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // d4.j.a
        public k b(SSLSocket sSLSocket) {
            f3.j.d(sSLSocket, "sslSocket");
            return new i();
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(h hVar) {
            this();
        }

        public final j.a a() {
            return i.f5768a;
        }
    }

    @Override // d4.k
    public boolean a(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // d4.k
    public String b(SSLSocket sSLSocket) {
        f3.j.d(sSLSocket, "sslSocket");
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // d4.k
    public boolean c() {
        return d.f4033f.c();
    }

    @Override // d4.k
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        f3.j.d(sSLSocket, "sslSocket");
        f3.j.d(list, "protocols");
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = c4.h.f4052c.b(list).toArray(new String[0]);
            Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
        }
    }
}
