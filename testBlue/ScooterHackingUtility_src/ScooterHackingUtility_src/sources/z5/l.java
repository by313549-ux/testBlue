package z5;

import d6.b;
import java.math.BigInteger;

/* loaded from: classes.dex */
public class l extends a {

    /* renamed from: a  reason: collision with root package name */
    protected final d f11540a;

    /* renamed from: b  reason: collision with root package name */
    protected final b f11541b;

    public l(d dVar, b bVar) {
        if (dVar == null || dVar.w() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.f11540a = dVar;
        this.f11541b = bVar;
    }

    @Override // z5.a
    protected g b(g gVar, BigInteger bigInteger) {
        if (this.f11540a.l(gVar.i())) {
            BigInteger[] b8 = this.f11541b.b(bigInteger.mod(gVar.i().w()));
            BigInteger bigInteger2 = b8[0];
            BigInteger bigInteger3 = b8[1];
            h c8 = this.f11541b.c();
            return this.f11541b.a() ? b.b(gVar, bigInteger2, c8, bigInteger3) : b.a(gVar, bigInteger2, c8.a(gVar), bigInteger3);
        }
        throw new IllegalStateException();
    }
}
