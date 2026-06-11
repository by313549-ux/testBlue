package r5;

import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import l4.u0;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import v6.i;
import y4.b;
import y4.c;
import y4.d;

/* loaded from: classes.dex */
public class a extends b implements RSAPrivateCrtKey {

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9751g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f9752h;

    /* renamed from: j  reason: collision with root package name */
    private BigInteger f9753j;

    /* renamed from: l  reason: collision with root package name */
    private BigInteger f9754l;

    /* renamed from: m  reason: collision with root package name */
    private BigInteger f9755m;

    /* renamed from: n  reason: collision with root package name */
    private BigInteger f9756n;

    /* INFO: Access modifiers changed from: package-private */
    public a(RSAPrivateCrtKey rSAPrivateCrtKey) {
        this.f9758a = rSAPrivateCrtKey.getModulus();
        this.f9751g = rSAPrivateCrtKey.getPublicExponent();
        this.f9759c = rSAPrivateCrtKey.getPrivateExponent();
        this.f9752h = rSAPrivateCrtKey.getPrimeP();
        this.f9753j = rSAPrivateCrtKey.getPrimeQ();
        this.f9754l = rSAPrivateCrtKey.getPrimeExponentP();
        this.f9755m = rSAPrivateCrtKey.getPrimeExponentQ();
        this.f9756n = rSAPrivateCrtKey.getCrtCoefficient();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec) {
        this.f9758a = rSAPrivateCrtKeySpec.getModulus();
        this.f9751g = rSAPrivateCrtKeySpec.getPublicExponent();
        this.f9759c = rSAPrivateCrtKeySpec.getPrivateExponent();
        this.f9752h = rSAPrivateCrtKeySpec.getPrimeP();
        this.f9753j = rSAPrivateCrtKeySpec.getPrimeQ();
        this.f9754l = rSAPrivateCrtKeySpec.getPrimeExponentP();
        this.f9755m = rSAPrivateCrtKeySpec.getPrimeExponentQ();
        this.f9756n = rSAPrivateCrtKeySpec.getCrtCoefficient();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        this(d.i(cVar.i()));
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(d dVar) {
        this.f9758a = dVar.j();
        this.f9751g = dVar.n();
        this.f9759c = dVar.m();
        this.f9752h = dVar.k();
        this.f9753j = dVar.l();
        this.f9754l = dVar.g();
        this.f9755m = dVar.h();
        this.f9756n = dVar.f();
    }

    @Override // r5.b
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPrivateCrtKey)) {
            return false;
        }
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) obj;
        return getModulus().equals(rSAPrivateCrtKey.getModulus()) && getPublicExponent().equals(rSAPrivateCrtKey.getPublicExponent()) && getPrivateExponent().equals(rSAPrivateCrtKey.getPrivateExponent()) && getPrimeP().equals(rSAPrivateCrtKey.getPrimeP()) && getPrimeQ().equals(rSAPrivateCrtKey.getPrimeQ()) && getPrimeExponentP().equals(rSAPrivateCrtKey.getPrimeExponentP()) && getPrimeExponentQ().equals(rSAPrivateCrtKey.getPrimeExponentQ()) && getCrtCoefficient().equals(rSAPrivateCrtKey.getCrtCoefficient());
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getCrtCoefficient() {
        return this.f9756n;
    }

    @Override // r5.b, java.security.Key
    public byte[] getEncoded() {
        return KeyUtil.getEncodedPrivateKeyInfo(new d5.a(b.f11334w, u0.f7666a), new d(getModulus(), getPublicExponent(), getPrivateExponent(), getPrimeP(), getPrimeQ(), getPrimeExponentP(), getPrimeExponentQ(), getCrtCoefficient()));
    }

    @Override // r5.b, java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeExponentP() {
        return this.f9754l;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeExponentQ() {
        return this.f9755m;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeP() {
        return this.f9752h;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPrimeQ() {
        return this.f9753j;
    }

    @Override // java.security.interfaces.RSAPrivateCrtKey
    public BigInteger getPublicExponent() {
        return this.f9751g;
    }

    @Override // r5.b
    public int hashCode() {
        return (getModulus().hashCode() ^ getPublicExponent().hashCode()) ^ getPrivateExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        stringBuffer.append("RSA Private CRT Key [");
        stringBuffer.append(e.a(getModulus(), getPublicExponent()));
        stringBuffer.append("]");
        stringBuffer.append(d8);
        stringBuffer.append("            modulus: ");
        stringBuffer.append(getModulus().toString(16));
        stringBuffer.append(d8);
        stringBuffer.append("    public exponent: ");
        stringBuffer.append(getPublicExponent().toString(16));
        stringBuffer.append(d8);
        return stringBuffer.toString();
    }
}
