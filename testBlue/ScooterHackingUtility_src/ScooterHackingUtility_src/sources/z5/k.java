package z5;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class k {
    public static int a(d dVar) {
        BigInteger w7 = dVar.w();
        return w7 == null ? dVar.t() + 1 : w7.bitLength();
    }

    public static j b(n nVar) {
        return (nVar == null || !(nVar instanceof j)) ? new j() : (j) nVar;
    }

    public static j c(g gVar, int i8) {
        d i9 = gVar.i();
        int i10 = 1 << i8;
        j b8 = b(i9.x(gVar, "bc_fixed_point"));
        g[] b9 = b8.b();
        if (b9 == null || b9.length < i10) {
            int a8 = ((a(i9) + i8) - 1) / i8;
            g[] gVarArr = new g[i8 + 1];
            gVarArr[0] = gVar;
            for (int i11 = 1; i11 < i8; i11++) {
                gVarArr[i11] = gVarArr[i11 - 1].G(a8);
            }
            gVarArr[i8] = gVarArr[0].E(gVarArr[1]);
            i9.A(gVarArr);
            g[] gVarArr2 = new g[i10];
            gVarArr2[0] = gVarArr[0];
            for (int i12 = i8 - 1; i12 >= 0; i12--) {
                g gVar2 = gVarArr[i12];
                int i13 = 1 << i12;
                for (int i14 = i13; i14 < i10; i14 += i13 << 1) {
                    gVarArr2[i14] = gVarArr2[i14 - i13].a(gVar2);
                }
            }
            i9.A(gVarArr2);
            b8.d(gVarArr[i8]);
            b8.e(gVarArr2);
            b8.f(i8);
            i9.C(gVar, "bc_fixed_point", b8);
        }
        return b8;
    }
}
