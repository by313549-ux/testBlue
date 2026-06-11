package org.spongycastle.jcajce.provider.asymmetric.util;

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
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import l4.n;
import org.spongycastle.asn1.x9.b;
import org.spongycastle.asn1.x9.g;
import org.spongycastle.crypto.ec.CustomNamedCurves;
import org.spongycastle.crypto.params.ECDomainParameters;
import y5.c;
import z5.d;

/* loaded from: classes.dex */
public class EC5Util {
    private static Map customCurves = new HashMap();

    static {
        Enumeration names = CustomNamedCurves.getNames();
        while (names.hasMoreElements()) {
            String str = (String) names.nextElement();
            g b8 = b.b(str);
            if (b8 != null) {
                customCurves.put(b8.f(), CustomNamedCurves.getByName(str).f());
            }
        }
        g byName = CustomNamedCurves.getByName("Curve25519");
        customCurves.put(new d.e(byName.f().s().c(), byName.f().n().t(), byName.f().o().t()), byName.f());
    }

    public static EllipticCurve convertCurve(d dVar, byte[] bArr) {
        return new EllipticCurve(convertField(dVar.s()), dVar.n().t(), dVar.o().t(), null);
    }

    public static d convertCurve(EllipticCurve ellipticCurve) {
        ECField field = ellipticCurve.getField();
        BigInteger a8 = ellipticCurve.getA();
        BigInteger b8 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            d.e eVar = new d.e(((ECFieldFp) field).getP(), a8, b8);
            return customCurves.containsKey(eVar) ? (d) customCurves.get(eVar) : eVar;
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m8 = eCFieldF2m.getM();
        int[] convertMidTerms = ECUtil.convertMidTerms(eCFieldF2m.getMidTermsOfReductionPolynomial());
        return new d.C0165d(m8, convertMidTerms[0], convertMidTerms[1], convertMidTerms[2], a8, b8);
    }

    public static ECField convertField(a aVar) {
        if (z5.b.l(aVar)) {
            return new ECFieldFp(aVar.c());
        }
        e a8 = ((f) aVar).a();
        int[] a9 = a8.a();
        return new ECFieldF2m(a8.b(), v6.a.F(v6.a.r(a9, 1, a9.length - 1)));
    }

    public static z5.g convertPoint(ECParameterSpec eCParameterSpec, ECPoint eCPoint, boolean z7) {
        return convertPoint(convertCurve(eCParameterSpec.getCurve()), eCPoint, z7);
    }

    public static z5.g convertPoint(d dVar, ECPoint eCPoint, boolean z7) {
        return dVar.f(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static ECParameterSpec convertSpec(EllipticCurve ellipticCurve, y5.e eVar) {
        return eVar instanceof c ? new y5.d(((c) eVar).f(), ellipticCurve, new ECPoint(eVar.b().f().t(), eVar.b().g().t()), eVar.d(), eVar.c()) : new ECParameterSpec(ellipticCurve, new ECPoint(eVar.b().f().t(), eVar.b().g().t()), eVar.d(), eVar.c().intValue());
    }

    public static y5.e convertSpec(ECParameterSpec eCParameterSpec, boolean z7) {
        d convertCurve = convertCurve(eCParameterSpec.getCurve());
        return new y5.e(convertCurve, convertPoint(convertCurve, eCParameterSpec.getGenerator(), z7), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed());
    }

    public static ECParameterSpec convertToSpec(org.spongycastle.asn1.x9.e eVar, d dVar) {
        if (eVar.i()) {
            n nVar = (n) eVar.g();
            g namedCurveByOid = ECUtil.getNamedCurveByOid(nVar);
            if (namedCurveByOid == null) {
                Map c8 = x5.a.f11115c.c();
                if (!c8.isEmpty()) {
                    namedCurveByOid = (g) c8.get(nVar);
                }
            }
            return new y5.d(ECUtil.getCurveName(nVar), convertCurve(dVar, namedCurveByOid.k()), new ECPoint(namedCurveByOid.g().f().t(), namedCurveByOid.g().g().t()), namedCurveByOid.j(), namedCurveByOid.h());
        } else if (eVar.h()) {
            return null;
        } else {
            g i8 = g.i(eVar.g());
            EllipticCurve convertCurve = convertCurve(dVar, i8.k());
            return i8.h() != null ? new ECParameterSpec(convertCurve, new ECPoint(i8.g().f().t(), i8.g().g().t()), i8.j(), i8.h().intValue()) : new ECParameterSpec(convertCurve, new ECPoint(i8.g().f().t(), i8.g().g().t()), i8.j(), 1);
        }
    }

    public static ECParameterSpec convertToSpec(g gVar) {
        return new ECParameterSpec(convertCurve(gVar.f(), null), new ECPoint(gVar.g().f().t(), gVar.g().g().t()), gVar.j(), gVar.h().intValue());
    }

    public static d getCurve(s5.b bVar, org.spongycastle.asn1.x9.e eVar) {
        Set a8 = bVar.a();
        if (eVar.i()) {
            n r8 = n.r(eVar.g());
            if (a8.isEmpty() || a8.contains(r8)) {
                g namedCurveByOid = ECUtil.getNamedCurveByOid(r8);
                if (namedCurveByOid == null) {
                    namedCurveByOid = (g) bVar.c().get(r8);
                }
                return namedCurveByOid.f();
            }
            throw new IllegalStateException("named curve not acceptable");
        } else if (eVar.h()) {
            return bVar.b().a();
        } else {
            if (a8.isEmpty()) {
                return g.i(eVar.g()).f();
            }
            throw new IllegalStateException("encoded parameters not acceptable");
        }
    }

    public static ECDomainParameters getDomainParameters(s5.b bVar, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return ECUtil.getDomainParameters(bVar, convertSpec(eCParameterSpec, false));
        }
        y5.e b8 = bVar.b();
        return new ECDomainParameters(b8.a(), b8.b(), b8.d(), b8.c(), b8.e());
    }
}
