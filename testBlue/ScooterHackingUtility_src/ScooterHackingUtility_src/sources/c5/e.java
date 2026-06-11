package c5;

import java.math.BigInteger;
import java.util.Random;
import z5.c;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public abstract class e {
    public static g a(d dVar, byte[] bArr) {
        z5.e m8 = dVar.m(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        z5.e m9 = dVar.m(new BigInteger(1, bArr));
        if (!d(m9).equals(dVar.n())) {
            m9 = m9.b();
        }
        z5.e eVar = null;
        if (m9.i()) {
            eVar = dVar.o().n();
        } else {
            z5.e c8 = c(dVar, m9.o().g().j(dVar.o()).a(dVar.n()).a(m9));
            if (c8 != null) {
                if (!d(c8).equals(m8)) {
                    c8 = c8.b();
                }
                eVar = m9.j(c8);
            }
        }
        if (eVar != null) {
            return dVar.E(m9.t(), eVar.t());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static byte[] b(g gVar) {
        g y7 = gVar.y();
        z5.e f8 = y7.f();
        byte[] e8 = f8.e();
        if (!f8.i()) {
            if (d(y7.g().d(f8)).h()) {
                int length = e8.length - 1;
                e8[length] = (byte) (e8[length] | 1);
            } else {
                int length2 = e8.length - 1;
                e8[length2] = (byte) (e8[length2] & 254);
            }
        }
        return e8;
    }

    private static z5.e c(d dVar, z5.e eVar) {
        if (eVar.i()) {
            return eVar;
        }
        z5.e m8 = dVar.m(c.f11496a);
        Random random = new Random();
        int f8 = eVar.f();
        do {
            z5.e m9 = dVar.m(new BigInteger(f8, random));
            z5.e eVar2 = eVar;
            for (int i8 = 1; i8 <= f8 - 1; i8++) {
                z5.e o8 = eVar2.o();
                m8 = m8.o().a(o8.j(m9));
                eVar2 = o8.a(eVar);
            }
            if (!eVar2.i()) {
                return null;
            }
        } while (m8.o().a(m8).i());
        return m8;
    }

    private static z5.e d(z5.e eVar) {
        z5.e eVar2 = eVar;
        for (int i8 = 1; i8 < eVar.f(); i8++) {
            eVar2 = eVar2.o().a(eVar);
        }
        return eVar2;
    }
}
