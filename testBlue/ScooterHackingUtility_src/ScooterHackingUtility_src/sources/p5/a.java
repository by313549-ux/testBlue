package p5;

import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import l4.k;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import w5.e;
import w5.n;
import x4.b;
import y4.c;
import y5.i;
import y5.j;

/* loaded from: classes.dex */
public class a implements e, DHPrivateKey, n {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f9379a;

    /* renamed from: c  reason: collision with root package name */
    private transient i f9380c;

    /* renamed from: d  reason: collision with root package name */
    private transient PKCS12BagAttributeCarrierImpl f9381d = new PKCS12BagAttributeCarrierImpl();

    /* INFO: Access modifiers changed from: package-private */
    public a(DHPrivateKey dHPrivateKey) {
        this.f9379a = dHPrivateKey.getX();
        this.f9380c = new i(dHPrivateKey.getParams().getP(), dHPrivateKey.getParams().getG());
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f9379a = dHPrivateKeySpec.getX();
        this.f9380c = new i(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(e eVar) {
        this.f9379a = eVar.getX();
        this.f9380c = eVar.getParameters();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        x4.a g8 = x4.a.g(cVar.h().h());
        this.f9379a = k.m(cVar.i()).o();
        this.f9380c = new i(g8.h(), g8.f());
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(j jVar) {
        this.f9379a = jVar.b();
        this.f9380c = new i(jVar.a().b(), jVar.a().a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new c(new d5.a(b.f11113l, new x4.a(this.f9380c.b(), this.f9380c.a())), new k(getX())).e("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // w5.d
    public i getParameters() {
        return this.f9380c;
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.f9380c.b(), this.f9380c.a());
    }

    @Override // w5.e, javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.f9379a;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }
}
