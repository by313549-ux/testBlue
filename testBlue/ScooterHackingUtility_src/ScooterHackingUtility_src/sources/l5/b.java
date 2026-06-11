package l5;

import d5.a;
import d5.d;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import l4.e;
import l4.k;
import l4.u0;
import org.spongycastle.asn1.x9.m;
import org.spongycastle.crypto.params.DSAPublicKeyParameters;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import v6.i;

/* loaded from: classes.dex */
public class b implements DSAPublicKey {

    /* renamed from: e  reason: collision with root package name */
    private static BigInteger f7689e = BigInteger.valueOf(0);

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f7690a;

    /* renamed from: c  reason: collision with root package name */
    private transient DSAPublicKeyParameters f7691c;

    /* renamed from: d  reason: collision with root package name */
    private transient DSAParams f7692d;

    public b(d dVar) {
        try {
            this.f7690a = ((k) dVar.j()).o();
            if (a(dVar.f().h())) {
                d5.b g8 = d5.b.g(dVar.f().h());
                this.f7692d = new DSAParameterSpec(g8.h(), g8.i(), g8.f());
            } else {
                this.f7692d = null;
            }
            this.f7691c = new DSAPublicKeyParameters(this.f7690a, c.c(this.f7692d));
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(DSAPublicKey dSAPublicKey) {
        this.f7690a = dSAPublicKey.getY();
        this.f7692d = dSAPublicKey.getParams();
        this.f7691c = new DSAPublicKeyParameters(this.f7690a, c.c(this.f7692d));
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(DSAPublicKeySpec dSAPublicKeySpec) {
        this.f7690a = dSAPublicKeySpec.getY();
        this.f7692d = new DSAParameterSpec(dSAPublicKeySpec.getP(), dSAPublicKeySpec.getQ(), dSAPublicKeySpec.getG());
        this.f7691c = new DSAPublicKeyParameters(this.f7690a, c.c(this.f7692d));
    }

    private boolean a(e eVar) {
        return eVar != null && !u0.f7666a.equals(eVar.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPublicKey)) {
            return false;
        }
        DSAPublicKey dSAPublicKey = (DSAPublicKey) obj;
        return this.f7692d != null ? getY().equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() != null && getParams().getG().equals(dSAPublicKey.getParams().getG()) && getParams().getP().equals(dSAPublicKey.getParams().getP()) && getParams().getQ().equals(dSAPublicKey.getParams().getQ()) : getY().equals(dSAPublicKey.getY()) && dSAPublicKey.getParams() == null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        DSAParams dSAParams = this.f7692d;
        return dSAParams == null ? KeyUtil.getEncodedSubjectPublicKeyInfo(new a(m.f9128o0), new k(this.f7690a)) : KeyUtil.getEncodedSubjectPublicKeyInfo(new a(m.f9128o0, new d5.b(dSAParams.getP(), this.f7692d.getQ(), this.f7692d.getG()).c()), new k(this.f7690a));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.f7692d;
    }

    @Override // java.security.interfaces.DSAPublicKey
    public BigInteger getY() {
        return this.f7690a;
    }

    public int hashCode() {
        return this.f7692d != null ? ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode() : getY().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        stringBuffer.append("DSA Public Key [");
        stringBuffer.append(c.a(this.f7690a, getParams()));
        stringBuffer.append("]");
        stringBuffer.append(d8);
        stringBuffer.append("            y: ");
        stringBuffer.append(getY().toString(16));
        stringBuffer.append(d8);
        return stringBuffer.toString();
    }
}
