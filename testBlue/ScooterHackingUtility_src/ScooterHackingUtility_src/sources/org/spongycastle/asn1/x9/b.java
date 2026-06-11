package org.spongycastle.asn1.x9;

import java.util.Enumeration;
import java.util.Vector;
import l4.n;
import v4.a;

/* loaded from: classes.dex */
public class b {
    private static void a(Vector vector, Enumeration enumeration) {
        while (enumeration.hasMoreElements()) {
            vector.addElement(enumeration.nextElement());
        }
    }

    public static g b(String str) {
        g b8 = d.b(str);
        if (b8 == null) {
            b8 = a5.b.h(str);
        }
        if (b8 == null) {
            b8 = a.b(str);
        }
        if (b8 == null) {
            b8 = b5.a.d(str);
        }
        if (b8 == null) {
            b8 = m4.a.f(str);
        }
        return b8 == null ? r4.a.f(str) : b8;
    }

    public static g c(n nVar) {
        g c8 = d.c(nVar);
        if (c8 == null) {
            c8 = a5.b.i(nVar);
        }
        if (c8 == null) {
            c8 = b5.a.e(nVar);
        }
        if (c8 == null) {
            c8 = m4.a.g(nVar);
        }
        return c8 == null ? r4.a.g(nVar) : c8;
    }

    public static String d(n nVar) {
        String d8 = a.d(nVar);
        if (d8 == null) {
            d8 = a5.b.j(nVar);
        }
        if (d8 == null) {
            d8 = b5.a.f(nVar);
        }
        if (d8 == null) {
            d8 = d.d(nVar);
        }
        if (d8 == null) {
            d8 = p4.b.c(nVar);
        }
        return d8 == null ? r4.a.h(nVar) : d8;
    }

    public static Enumeration e() {
        Vector vector = new Vector();
        a(vector, d.e());
        a(vector, a5.b.k());
        a(vector, a.e());
        a(vector, b5.a.g());
        a(vector, m4.a.i());
        a(vector, r4.a.i());
        return vector.elements();
    }

    public static n f(String str) {
        n f8 = d.f(str);
        if (f8 == null) {
            f8 = a5.b.l(str);
        }
        if (f8 == null) {
            f8 = a.f(str);
        }
        if (f8 == null) {
            f8 = b5.a.h(str);
        }
        if (f8 == null) {
            f8 = m4.a.j(str);
        }
        return f8 == null ? r4.a.j(str) : f8;
    }
}
