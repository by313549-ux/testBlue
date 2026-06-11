package org.spongycastle.jcajce.provider.asymmetric.util;

import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.util.Enumeration;
import l4.n;
import org.spongycastle.crypto.ec.CustomNamedCurves;
import org.spongycastle.crypto.params.AsymmetricKeyParameter;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECNamedDomainParameters;
import org.spongycastle.crypto.params.ECPrivateKeyParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import v6.a;
import v6.c;
import v6.i;
import w5.b;
import y5.e;
import z5.d;
import z5.g;

/* loaded from: classes.dex */
public class ECUtil {
    private static g calculateQ(BigInteger bigInteger, e eVar) {
        return eVar.b().w(bigInteger).y();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static int[] convertMidTerms(int[] iArr) {
        int[] iArr2 = new int[3];
        if (iArr.length == 1) {
            iArr2[0] = iArr[0];
        } else if (iArr.length != 3) {
            throw new IllegalArgumentException("Only Trinomials and pentanomials supported");
        } else if (iArr[0] < iArr[1] && iArr[0] < iArr[2]) {
            iArr2[0] = iArr[0];
            if (iArr[1] < iArr[2]) {
                iArr2[1] = iArr[1];
                iArr2[2] = iArr[2];
            } else {
                iArr2[1] = iArr[2];
                iArr2[2] = iArr[1];
            }
        } else if (iArr[1] < iArr[2]) {
            iArr2[0] = iArr[1];
            if (iArr[0] < iArr[2]) {
                iArr2[1] = iArr[0];
                iArr2[2] = iArr[2];
            } else {
                iArr2[1] = iArr[2];
                iArr2[2] = iArr[0];
            }
        } else {
            iArr2[0] = iArr[2];
            if (iArr[0] < iArr[1]) {
                iArr2[1] = iArr[0];
                iArr2[2] = iArr[1];
            } else {
                iArr2[1] = iArr[1];
                iArr2[2] = iArr[0];
            }
        }
        return iArr2;
    }

    public static String generateKeyFingerprint(g gVar, e eVar) {
        d a8 = eVar.a();
        return a8 != null ? new c(a.n(gVar.l(false), a8.n().e(), a8.o().e(), eVar.b().l(false))).toString() : new c(gVar.l(false)).toString();
    }

    public static AsymmetricKeyParameter generatePrivateKeyParameter(PrivateKey privateKey) {
        if (privateKey instanceof b) {
            b bVar = (b) privateKey;
            e parameters = bVar.getParameters();
            if (parameters == null) {
                parameters = x5.a.f11115c.b();
            }
            return new ECPrivateKeyParameters(bVar.getD(), new ECDomainParameters(parameters.a(), parameters.b(), parameters.d(), parameters.c(), parameters.e()));
        } else if (privateKey instanceof ECPrivateKey) {
            ECPrivateKey eCPrivateKey = (ECPrivateKey) privateKey;
            e convertSpec = EC5Util.convertSpec(eCPrivateKey.getParams(), false);
            return new ECPrivateKeyParameters(eCPrivateKey.getS(), new ECDomainParameters(convertSpec.a(), convertSpec.b(), convertSpec.d(), convertSpec.c(), convertSpec.e()));
        } else {
            try {
                byte[] encoded = privateKey.getEncoded();
                if (encoded != null) {
                    PrivateKey l8 = x5.a.l(y4.c.g(encoded));
                    if (l8 instanceof ECPrivateKey) {
                        return generatePrivateKeyParameter(l8);
                    }
                    throw new InvalidKeyException("can't identify EC private key.");
                }
                throw new InvalidKeyException("no encoding for EC private key");
            } catch (Exception e8) {
                throw new InvalidKeyException("cannot identify EC private key: " + e8.toString());
            }
        }
    }

    public static AsymmetricKeyParameter generatePublicKeyParameter(PublicKey publicKey) {
        if (publicKey instanceof w5.c) {
            w5.c cVar = (w5.c) publicKey;
            e parameters = cVar.getParameters();
            return new ECPublicKeyParameters(cVar.getQ(), new ECDomainParameters(parameters.a(), parameters.b(), parameters.d(), parameters.c(), parameters.e()));
        } else if (publicKey instanceof ECPublicKey) {
            ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
            e convertSpec = EC5Util.convertSpec(eCPublicKey.getParams(), false);
            return new ECPublicKeyParameters(EC5Util.convertPoint(eCPublicKey.getParams(), eCPublicKey.getW(), false), new ECDomainParameters(convertSpec.a(), convertSpec.b(), convertSpec.d(), convertSpec.c(), convertSpec.e()));
        } else {
            try {
                byte[] encoded = publicKey.getEncoded();
                if (encoded != null) {
                    PublicKey m8 = x5.a.m(d5.d.h(encoded));
                    if (m8 instanceof ECPublicKey) {
                        return generatePublicKeyParameter(m8);
                    }
                    throw new InvalidKeyException("cannot identify EC public key.");
                }
                throw new InvalidKeyException("no encoding for EC public key");
            } catch (Exception e8) {
                throw new InvalidKeyException("cannot identify EC public key: " + e8.toString());
            }
        }
    }

    public static String getCurveName(n nVar) {
        String d8 = org.spongycastle.asn1.x9.d.d(nVar);
        if (d8 != null) {
            return d8;
        }
        String j8 = a5.b.j(nVar);
        if (j8 == null) {
            j8 = v4.a.d(nVar);
        }
        if (j8 == null) {
            j8 = b5.a.f(nVar);
        }
        if (j8 == null) {
            j8 = p4.b.c(nVar);
        }
        if (j8 == null) {
            j8 = m4.a.h(nVar);
        }
        return j8 == null ? r4.a.h(nVar) : j8;
    }

    public static ECDomainParameters getDomainParameters(s5.b bVar, org.spongycastle.asn1.x9.e eVar) {
        ECDomainParameters eCDomainParameters;
        if (eVar.i()) {
            n r8 = n.r(eVar.g());
            org.spongycastle.asn1.x9.g namedCurveByOid = getNamedCurveByOid(r8);
            if (namedCurveByOid == null) {
                namedCurveByOid = (org.spongycastle.asn1.x9.g) bVar.c().get(r8);
            }
            return new ECNamedDomainParameters(r8, namedCurveByOid.f(), namedCurveByOid.g(), namedCurveByOid.j(), namedCurveByOid.h(), namedCurveByOid.k());
        }
        if (eVar.h()) {
            e b8 = bVar.b();
            eCDomainParameters = new ECDomainParameters(b8.a(), b8.b(), b8.d(), b8.c(), b8.e());
        } else {
            org.spongycastle.asn1.x9.g i8 = org.spongycastle.asn1.x9.g.i(eVar.g());
            eCDomainParameters = new ECDomainParameters(i8.f(), i8.g(), i8.j(), i8.h(), i8.k());
        }
        return eCDomainParameters;
    }

    public static ECDomainParameters getDomainParameters(s5.b bVar, e eVar) {
        if (eVar instanceof y5.c) {
            y5.c cVar = (y5.c) eVar;
            return new ECNamedDomainParameters(getNamedCurveOid(cVar.f()), cVar.a(), cVar.b(), cVar.d(), cVar.c(), cVar.e());
        } else if (eVar != null) {
            return new ECDomainParameters(eVar.a(), eVar.b(), eVar.d(), eVar.c(), eVar.e());
        } else {
            e b8 = bVar.b();
            return new ECDomainParameters(b8.a(), b8.b(), b8.d(), b8.c(), b8.e());
        }
    }

    public static org.spongycastle.asn1.x9.g getNamedCurveByName(String str) {
        org.spongycastle.asn1.x9.g byName = CustomNamedCurves.getByName(str);
        if (byName != null) {
            return byName;
        }
        org.spongycastle.asn1.x9.g b8 = org.spongycastle.asn1.x9.d.b(str);
        if (b8 == null) {
            b8 = a5.b.h(str);
        }
        if (b8 == null) {
            b8 = v4.a.b(str);
        }
        if (b8 == null) {
            b8 = b5.a.d(str);
        }
        if (b8 == null) {
            b8 = m4.a.f(str);
        }
        return b8 == null ? r4.a.f(str) : b8;
    }

    public static org.spongycastle.asn1.x9.g getNamedCurveByOid(n nVar) {
        org.spongycastle.asn1.x9.g byOID = CustomNamedCurves.getByOID(nVar);
        if (byOID != null) {
            return byOID;
        }
        org.spongycastle.asn1.x9.g c8 = org.spongycastle.asn1.x9.d.c(nVar);
        if (c8 == null) {
            c8 = a5.b.i(nVar);
        }
        if (c8 == null) {
            c8 = v4.a.c(nVar);
        }
        if (c8 == null) {
            c8 = b5.a.e(nVar);
        }
        if (c8 == null) {
            c8 = m4.a.g(nVar);
        }
        return c8 == null ? r4.a.g(nVar) : c8;
    }

    public static n getNamedCurveOid(String str) {
        if (str.indexOf(32) > 0) {
            str = str.substring(str.indexOf(32) + 1);
        }
        try {
            return (str.charAt(0) < '0' || str.charAt(0) > '2') ? lookupOidByName(str) : new n(str);
        } catch (IllegalArgumentException unused) {
            return lookupOidByName(str);
        }
    }

    public static n getNamedCurveOid(e eVar) {
        Enumeration e8 = org.spongycastle.asn1.x9.b.e();
        while (e8.hasMoreElements()) {
            String str = (String) e8.nextElement();
            org.spongycastle.asn1.x9.g b8 = org.spongycastle.asn1.x9.b.b(str);
            if (b8.j().equals(eVar.d()) && b8.h().equals(eVar.c()) && b8.f().l(eVar.a()) && b8.g().e(eVar.b())) {
                return org.spongycastle.asn1.x9.b.f(str);
            }
        }
        return null;
    }

    public static int getOrderBitLength(s5.b bVar, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        e b8 = bVar.b();
        return b8 == null ? bigInteger2.bitLength() : b8.d().bitLength();
    }

    private static n lookupOidByName(String str) {
        n f8 = org.spongycastle.asn1.x9.d.f(str);
        if (f8 != null) {
            return f8;
        }
        n l8 = a5.b.l(str);
        if (l8 == null) {
            l8 = v4.a.f(str);
        }
        if (l8 == null) {
            l8 = b5.a.h(str);
        }
        if (l8 == null) {
            l8 = p4.b.d(str);
        }
        if (l8 == null) {
            l8 = m4.a.j(str);
        }
        return l8 == null ? r4.a.j(str) : l8;
    }

    public static String privateKeyToString(String str, BigInteger bigInteger, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        g calculateQ = calculateQ(bigInteger, eVar);
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(generateKeyFingerprint(calculateQ, eVar));
        stringBuffer.append("]");
        stringBuffer.append(d8);
        stringBuffer.append("            X: ");
        stringBuffer.append(calculateQ.f().t().toString(16));
        stringBuffer.append(d8);
        stringBuffer.append("            Y: ");
        stringBuffer.append(calculateQ.g().t().toString(16));
        stringBuffer.append(d8);
        return stringBuffer.toString();
    }

    public static String publicKeyToString(String str, g gVar, e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(generateKeyFingerprint(gVar, eVar));
        stringBuffer.append("]");
        stringBuffer.append(d8);
        stringBuffer.append("            X: ");
        stringBuffer.append(gVar.f().t().toString(16));
        stringBuffer.append(d8);
        stringBuffer.append("            Y: ");
        stringBuffer.append(gVar.g().t().toString(16));
        stringBuffer.append(d8);
        return stringBuffer.toString();
    }
}
