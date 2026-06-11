package r5;

import d5.a;
import d5.d;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import l4.u0;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import v6.i;
import y4.b;
import y4.e;

/* loaded from: classes.dex */
public class c implements RSAPublicKey {

    /* renamed from: e  reason: collision with root package name */
    private static final a f9761e = new a(b.f11334w, u0.f7666a);

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f9762a;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f9763c;

    /* renamed from: d  reason: collision with root package name */
    private transient a f9764d;

    /* INFO: Access modifiers changed from: package-private */
    public c(d dVar) {
        a(dVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(RSAPublicKey rSAPublicKey) {
        this.f9764d = f9761e;
        this.f9762a = rSAPublicKey.getModulus();
        this.f9763c = rSAPublicKey.getPublicExponent();
    }

    /* INFO: Access modifiers changed from: package-private */
    public c(RSAPublicKeySpec rSAPublicKeySpec) {
        this.f9764d = f9761e;
        this.f9762a = rSAPublicKeySpec.getModulus();
        this.f9763c = rSAPublicKeySpec.getPublicExponent();
    }

    private void a(d dVar) {
        try {
            e f8 = e.f(dVar.j());
            this.f9764d = dVar.f();
            this.f9762a = f8.g();
            this.f9763c = f8.h();
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RSAPublicKey)) {
            return false;
        }
        RSAPublicKey rSAPublicKey = (RSAPublicKey) obj;
        return getModulus().equals(rSAPublicKey.getModulus()) && getPublicExponent().equals(rSAPublicKey.getPublicExponent());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return KeyUtil.getEncodedSubjectPublicKeyInfo(this.f9764d, new e(getModulus(), getPublicExponent()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        return this.f9762a;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public BigInteger getPublicExponent() {
        return this.f9763c;
    }

    public int hashCode() {
        return getModulus().hashCode() ^ getPublicExponent().hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String d8 = i.d();
        stringBuffer.append("RSA Public Key [");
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
