package m4;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import l4.n;
import org.spongycastle.asn1.x9.g;
import org.spongycastle.asn1.x9.h;
import org.spongycastle.asn1.x9.i;
import z5.d;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static h f8339a = new C0127a();

    /* renamed from: b  reason: collision with root package name */
    static final Hashtable f8340b = new Hashtable();

    /* renamed from: c  reason: collision with root package name */
    static final Hashtable f8341c = new Hashtable();

    /* renamed from: d  reason: collision with root package name */
    static final Hashtable f8342d = new Hashtable();

    /* renamed from: m4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0127a extends h {
        C0127a() {
        }

        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            BigInteger e8 = a.e("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C03");
            BigInteger e9 = a.e("F1FD178C0B3AD58F10126DE8CE42435B3961ADBCABC8CA6DE8FCF353D86E9C00");
            BigInteger e10 = a.e("EE353FCA5428A9300D4ABA754A44C00FDFEC0C9AE4B1A1803075ED967B7BB73F");
            BigInteger e11 = a.e("F1FD178C0B3AD58F10126DE8CE42435B53DC67E140D2BF941FFDD459C6D655E1");
            BigInteger valueOf = BigInteger.valueOf(1L);
            d c8 = a.c(new d.e(e8, e9, e10, e11, valueOf));
            return new g(c8, new i(c8, w6.d.a("04B6B3D4C356C139EB31183D4749D423958C27D2DCAF98B70164C97A2DD98F5CFF6142E0F7C8B204911F9271F0F3ECEF8C2701C307E8E4C9E183115A1554062CFB")), e11, valueOf, (byte[]) null);
        }
    }

    static {
        d("FRP256v1", b.f8343a, f8339a);
    }

    /* INFO: Access modifiers changed from: private */
    public static d c(d dVar) {
        return dVar;
    }

    static void d(String str, n nVar, h hVar) {
        f8340b.put(v6.i.f(str), nVar);
        f8342d.put(nVar, str);
        f8341c.put(nVar, hVar);
    }

    /* INFO: Access modifiers changed from: private */
    public static BigInteger e(String str) {
        return new BigInteger(1, w6.d.a(str));
    }

    public static g f(String str) {
        n j8 = j(str);
        if (j8 == null) {
            return null;
        }
        return g(j8);
    }

    public static g g(n nVar) {
        h hVar = (h) f8341c.get(nVar);
        if (hVar == null) {
            return null;
        }
        return hVar.getParameters();
    }

    public static String h(n nVar) {
        return (String) f8342d.get(nVar);
    }

    public static Enumeration i() {
        return f8342d.elements();
    }

    public static n j(String str) {
        return (n) f8340b.get(v6.i.f(str));
    }
}
