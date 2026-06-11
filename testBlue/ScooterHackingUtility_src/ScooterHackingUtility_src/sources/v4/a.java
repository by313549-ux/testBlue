package v4;

import a5.b;
import a5.c;
import java.util.Enumeration;
import java.util.Hashtable;
import l4.n;
import org.spongycastle.asn1.x9.g;
import v6.i;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static final Hashtable f10784a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    static final Hashtable f10785b = new Hashtable();

    static {
        a("B-571", c.F);
        a("B-409", c.D);
        a("B-283", c.f90n);
        a("B-233", c.f96t);
        a("B-163", c.f88l);
        a("K-571", c.E);
        a("K-409", c.C);
        a("K-283", c.f89m);
        a("K-233", c.f95s);
        a("K-163", c.f78b);
        a("P-521", c.B);
        a("P-384", c.A);
        a("P-256", c.H);
        a("P-224", c.f102z);
        a("P-192", c.G);
    }

    static void a(String str, n nVar) {
        f10784a.put(str, nVar);
        f10785b.put(nVar, str);
    }

    public static g b(String str) {
        n nVar = (n) f10784a.get(i.i(str));
        if (nVar != null) {
            return c(nVar);
        }
        return null;
    }

    public static g c(n nVar) {
        return b.i(nVar);
    }

    public static String d(n nVar) {
        return (String) f10785b.get(nVar);
    }

    public static Enumeration e() {
        return f10784a.keys();
    }

    public static n f(String str) {
        return (n) f10784a.get(i.i(str));
    }
}
