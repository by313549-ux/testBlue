package y5;

import e6.a;
import e6.e;
import e6.f;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import z5.b;
import z5.g;

/* loaded from: classes.dex */
public class d extends ECParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private String f11364a;

    public d(String str, EllipticCurve ellipticCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        super(ellipticCurve, eCPoint, bigInteger, bigInteger2.intValue());
        this.f11364a = str;
    }

    public d(String str, z5.d dVar, g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(a(dVar, bArr), c(gVar), bigInteger, bigInteger2.intValue());
        this.f11364a = str;
    }

    private static EllipticCurve a(z5.d dVar, byte[] bArr) {
        return new EllipticCurve(b(dVar.s()), dVar.n().t(), dVar.o().t(), bArr);
    }

    private static ECField b(a aVar) {
        if (b.l(aVar)) {
            return new ECFieldFp(aVar.c());
        }
        e a8 = ((f) aVar).a();
        int[] a9 = a8.a();
        return new ECFieldF2m(a8.b(), v6.a.F(v6.a.r(a9, 1, a9.length - 1)));
    }

    private static ECPoint c(g gVar) {
        g y7 = gVar.y();
        return new ECPoint(y7.f().t(), y7.g().t());
    }

    public String d() {
        return this.f11364a;
    }
}
