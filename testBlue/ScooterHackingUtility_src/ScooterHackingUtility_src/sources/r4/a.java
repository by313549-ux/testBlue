package r4;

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
    static h f9707a = new C0136a();

    /* renamed from: b  reason: collision with root package name */
    static h f9708b = new b();

    /* renamed from: c  reason: collision with root package name */
    static final Hashtable f9709c = new Hashtable();

    /* renamed from: d  reason: collision with root package name */
    static final Hashtable f9710d = new Hashtable();

    /* renamed from: e  reason: collision with root package name */
    static final Hashtable f9711e = new Hashtable();

    /* renamed from: r4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0136a extends h {
        C0136a() {
        }

        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            BigInteger e8 = a.e("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF");
            BigInteger e9 = a.e("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC");
            BigInteger e10 = a.e("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93");
            BigInteger e11 = a.e("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123");
            BigInteger valueOf = BigInteger.valueOf(1L);
            d c8 = a.c(new d.e(e8, e9, e10, e11, valueOf));
            return new g(c8, new i(c8, w6.d.a("0432C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0")), e11, valueOf, (byte[]) null);
        }
    }

    /* loaded from: classes.dex */
    static class b extends h {
        b() {
        }

        @Override // org.spongycastle.asn1.x9.h
        protected g createParameters() {
            BigInteger e8 = a.e("BDB6F4FE3E8B1D9E0DA8C0D46F4C318CEFE4AFE3B6B8551F");
            BigInteger e9 = a.e("BB8E5E8FBC115E139FE6A814FE48AAA6F0ADA1AA5DF91985");
            BigInteger e10 = a.e("1854BEBDC31B21B7AEFC80AB0ECD10D5B1B3308E6DBF11C1");
            BigInteger e11 = a.e("BDB6F4FE3E8B1D9E0DA8C0D40FC962195DFAE76F56564677");
            BigInteger valueOf = BigInteger.valueOf(1L);
            d c8 = a.c(new d.e(e8, e9, e10, e11, valueOf));
            return new g(c8, new i(c8, w6.d.a("044AD5F7048DE709AD51236DE65E4D4B482C836DC6E410664002BB3A02D4AAADACAE24817A4CA3A1B014B5270432DB27D2")), e11, valueOf, (byte[]) null);
        }
    }

    static {
        d("wapip192v1", b.J, f9708b);
        d("sm2p256v1", b.F, f9707a);
    }

    /* INFO: Access modifiers changed from: private */
    public static d c(d dVar) {
        return dVar;
    }

    static void d(String str, n nVar, h hVar) {
        f9709c.put(v6.i.f(str), nVar);
        f9711e.put(nVar, str);
        f9710d.put(nVar, hVar);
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
        h hVar = (h) f9710d.get(nVar);
        if (hVar == null) {
            return null;
        }
        return hVar.getParameters();
    }

    public static String h(n nVar) {
        return (String) f9711e.get(nVar);
    }

    public static Enumeration i() {
        return f9711e.elements();
    }

    public static n j(String str) {
        return (n) f9709c.get(v6.i.f(str));
    }
}
