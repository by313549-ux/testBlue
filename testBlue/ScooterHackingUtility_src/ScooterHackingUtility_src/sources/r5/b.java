package r5;

import d5.a;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import l4.u0;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import w5.n;
import y4.d;

/* loaded from: classes.dex */
public class b implements RSAPrivateKey, n {

    /* renamed from: e  reason: collision with root package name */
    private static BigInteger f9757e = BigInteger.valueOf(0);

    /* renamed from: a  reason: collision with root package name */
    protected BigInteger f9758a;

    /* renamed from: c  reason: collision with root package name */
    protected BigInteger f9759c;

    /* renamed from: d  reason: collision with root package name */
    private transient PKCS12BagAttributeCarrierImpl f9760d = new PKCS12BagAttributeCarrierImpl();

    /* INFO: Access modifiers changed from: protected */
    public b() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(RSAPrivateKey rSAPrivateKey) {
        this.f9758a = rSAPrivateKey.getModulus();
        this.f9759c = rSAPrivateKey.getPrivateExponent();
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(RSAPrivateKeySpec rSAPrivateKeySpec) {
        this.f9758a = rSAPrivateKeySpec.getModulus();
        this.f9759c = rSAPrivateKeySpec.getPrivateExponent();
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(d dVar) {
        this.f9758a = dVar.j();
        this.f9759c = dVar.m();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RSAPrivateKey)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) obj;
        return getModulus().equals(rSAPrivateKey.getModulus()) && getPrivateExponent().equals(rSAPrivateKey.getPrivateExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        a aVar = new a(y4.b.f11334w, u0.f7666a);
        BigInteger modulus = getModulus();
        BigInteger bigInteger = f9757e;
        BigInteger privateExponent = getPrivateExponent();
        BigInteger bigInteger2 = f9757e;
        return KeyUtil.getEncodedPrivateKeyInfo(aVar, new d(modulus, bigInteger, privateExponent, bigInteger2, bigInteger2, bigInteger2, bigInteger2, bigInteger2));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.f9758a;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public BigInteger getPrivateExponent() {
        return this.f9759c;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPrivateExponent().hashCode();
    }
}
