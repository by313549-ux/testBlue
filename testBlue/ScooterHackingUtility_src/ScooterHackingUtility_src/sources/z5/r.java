package z5;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class r extends a {
    @Override // z5.a
    protected g b(g gVar, BigInteger bigInteger) {
        g gVar2;
        int max = Math.max(2, Math.min(16, c(bigInteger.bitLength())));
        s k8 = t.k(gVar, max, true);
        g[] a8 = k8.a();
        g[] b8 = k8.b();
        int[] b9 = t.b(max, bigInteger);
        g u8 = gVar.i().u();
        int length = b9.length;
        if (length > 1) {
            length--;
            int i8 = b9[length];
            int i9 = i8 >> 16;
            int i10 = i8 & 65535;
            int abs = Math.abs(i9);
            g[] gVarArr = i9 < 0 ? b8 : a8;
            if ((abs << 2) < (1 << max)) {
                byte b10 = m.f11547j[abs];
                int i11 = max - b10;
                gVar2 = gVarArr[((1 << (max - 1)) - 1) >>> 1].a(gVarArr[(((abs ^ (1 << (b10 - 1))) << i11) + 1) >>> 1]);
                i10 -= i11;
            } else {
                gVar2 = gVarArr[abs >>> 1];
            }
            u8 = gVar2.G(i10);
        }
        while (length > 0) {
            length--;
            int i12 = b9[length];
            int i13 = i12 >> 16;
            u8 = u8.I((i13 < 0 ? b8 : a8)[Math.abs(i13) >>> 1]).G(i12 & 65535);
        }
        return u8;
    }

    protected int c(int i8) {
        return t.h(i8);
    }
}
