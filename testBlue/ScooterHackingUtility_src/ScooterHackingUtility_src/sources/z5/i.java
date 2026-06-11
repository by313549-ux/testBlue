package z5;

import java.math.BigInteger;

/* loaded from: classes.dex */
public class i extends a {
    @Override // z5.a
    protected g b(g gVar, BigInteger bigInteger) {
        d i8 = gVar.i();
        int a8 = k.a(i8);
        if (bigInteger.bitLength() <= a8) {
            j c8 = k.c(gVar, c(a8));
            g[] b8 = c8.b();
            int c9 = c8.c();
            int i9 = ((a8 + c9) - 1) / c9;
            g u8 = i8.u();
            int i10 = (c9 * i9) - 1;
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = 0;
                for (int i13 = i10 - i11; i13 >= 0; i13 -= i9) {
                    i12 <<= 1;
                    if (bigInteger.testBit(i13)) {
                        i12 |= 1;
                    }
                }
                u8 = u8.I(b8[i12]);
            }
            return u8.a(c8.a());
        }
        throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
    }

    protected int c(int i8) {
        return i8 > 257 ? 6 : 5;
    }
}
