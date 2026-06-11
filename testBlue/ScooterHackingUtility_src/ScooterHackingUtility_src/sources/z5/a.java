package z5;

import java.math.BigInteger;

/* loaded from: classes.dex */
public abstract class a implements f {
    @Override // z5.f
    public g a(g gVar, BigInteger bigInteger) {
        int signum = bigInteger.signum();
        if (signum == 0 || gVar.t()) {
            return gVar.i().u();
        }
        g b8 = b(gVar, bigInteger.abs());
        if (signum <= 0) {
            b8 = b8.x();
        }
        return b.p(b8);
    }

    protected abstract g b(g gVar, BigInteger bigInteger);
}
