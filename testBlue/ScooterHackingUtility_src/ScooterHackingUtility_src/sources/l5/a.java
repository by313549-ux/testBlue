package l5;

import d5.b;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import l4.k;
import org.spongycastle.asn1.x9.m;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import v6.i;
import w5.n;
import y4.c;

/* loaded from: classes.dex */
public class a implements DSAPrivateKey, n {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f7686a;

    /* renamed from: c  reason: collision with root package name */
    private transient DSAParams f7687c;

    /* renamed from: d  reason: collision with root package name */
    private transient PKCS12BagAttributeCarrierImpl f7688d = new PKCS12BagAttributeCarrierImpl();

    /* INFO: Access modifiers changed from: package-private */
    public a(DSAPrivateKey dSAPrivateKey) {
        this.f7686a = dSAPrivateKey.getX();
        this.f7687c = dSAPrivateKey.getParams();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(DSAPrivateKeySpec dSAPrivateKeySpec) {
        this.f7686a = dSAPrivateKeySpec.getX();
        this.f7687c = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
    }

    public a(c cVar) {
        b g8 = b.g(cVar.h().h());
        this.f7686a = ((k) cVar.i()).o();
        this.f7687c = new DSAParameterSpec(g8.h(), g8.i(), g8.f());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPrivateKey)) {
            return false;
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) obj;
        return getX().equals(dSAPrivateKey.getX()) && getParams().getG().equals(dSAPrivateKey.getParams().getG()) && getParams().getP().equals(dSAPrivateKey.getParams().getP()) && getParams().getQ().equals(dSAPrivateKey.getParams().getQ());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return KeyUtil.getEncodedPrivateKeyInfo(new d5.a(m.f9128o0, new b(this.f7687c.getP(), this.f7687c.getQ(), this.f7687c.getG()).c()), new k(getX()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.f7687c;
    }

    @Override // java.security.interfaces.DSAPrivateKey
    public BigInteger getX() {
        return this.f7686a;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        BigInteger modPow = getParams().getG().modPow(this.f7686a, getParams().getP());
        stringBuffer.append("DSA Private Key [");
        stringBuffer.append(c.a(modPow, getParams()));
        stringBuffer.append("]");
        stringBuffer.append(d8);
        stringBuffer.append("            y: ");
        stringBuffer.append(modPow.toString(16));
        stringBuffer.append(d8);
        return stringBuffer.toString();
    }
}
