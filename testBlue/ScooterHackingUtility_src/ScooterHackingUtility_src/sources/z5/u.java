package z5;

import java.math.BigInteger;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public class u extends a {
    private static g.a c(g.a aVar, byte[] bArr, n nVar) {
        g.a[] aVarArr;
        d.a aVar2 = (d.a) aVar.i();
        byte byteValue = aVar2.n().t().byteValue();
        if (nVar == null || !(nVar instanceof v)) {
            aVarArr = q.d(aVar, byteValue);
            v vVar = new v();
            vVar.b(aVarArr);
            aVar2.C(aVar, "bc_wtnaf", vVar);
        } else {
            aVarArr = ((v) nVar).a();
        }
        g.a[] aVarArr2 = new g.a[aVarArr.length];
        for (int i8 = 0; i8 < aVarArr.length; i8++) {
            aVarArr2[i8] = (g.a) aVarArr[i8].x();
        }
        g.a aVar3 = (g.a) aVar.i().u();
        int i9 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            i9++;
            byte b8 = bArr[length];
            if (b8 != 0) {
                aVar3 = (g.a) aVar3.J(i9).a(b8 > 0 ? aVarArr[b8 >>> 1] : aVarArr2[(-b8) >>> 1]);
                i9 = 0;
            }
        }
        return i9 > 0 ? aVar3.J(i9) : aVar3;
    }

    private g.a d(g.a aVar, w wVar, n nVar, byte b8, byte b9) {
        return c(aVar, q.l(b9, wVar, (byte) 4, BigInteger.valueOf(16L), q.g(b9, 4), b8 == 0 ? q.f11555d : q.f11557f), nVar);
    }

    @Override // z5.a
    protected g b(g gVar, BigInteger bigInteger) {
        if (gVar instanceof g.a) {
            g.a aVar = (g.a) gVar;
            d.a aVar2 = (d.a) aVar.i();
            int t8 = aVar2.t();
            byte byteValue = aVar2.n().t().byteValue();
            byte c8 = q.c(byteValue);
            return d(aVar, q.j(bigInteger, t8, byteValue, aVar2.H(), c8, (byte) 10), aVar2.x(aVar, "bc_wtnaf"), byteValue, c8);
        }
        throw new IllegalArgumentException("Only ECPoint.AbstractF2m can be used in WTauNafMultiplier");
    }
}
