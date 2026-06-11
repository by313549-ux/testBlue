package t3;

import f3.j;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import v2.h;

/* loaded from: classes.dex */
public interface s {

    /* renamed from: b  reason: collision with root package name */
    public static final a f10352b = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public static final s f10351a = new a.C0145a();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: t3.s$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0145a implements s {
            @Override // t3.s
            public List<InetAddress> a(String str) {
                List<InetAddress> D;
                j.d(str, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str);
                    j.c(allByName, "InetAddress.getAllByName(hostname)");
                    D = h.D(allByName);
                    return D;
                } catch (NullPointerException e8) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + str);
                    unknownHostException.initCause(e8);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }

        public /* synthetic */ a(f3.h hVar) {
            this();
        }
    }

    List<InetAddress> a(String str);
}
