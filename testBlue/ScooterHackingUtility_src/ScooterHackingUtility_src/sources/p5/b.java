package p5;

import d5.d;
import java.io.IOException;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import l4.k;
import w5.f;
import x4.a;
import y5.i;

/* loaded from: classes.dex */
public class b implements f, DHPublicKey {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f9382a;

    /* renamed from: c  reason: collision with root package name */
    private transient i f9383c;

    /* INFO: Access modifiers changed from: package-private */
    public b(d dVar) {
        a g8 = a.g(dVar.f().h());
        try {
            this.f9382a = ((k) dVar.j()).o();
            this.f9383c = new i(g8.h(), g8.f());
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(DHPublicKey dHPublicKey) {
        this.f9382a = dHPublicKey.getY();
        this.f9383c = new i(dHPublicKey.getParams().getP(), dHPublicKey.getParams().getG());
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(DHPublicKeySpec dHPublicKeySpec) {
        this.f9382a = dHPublicKeySpec.getY();
        this.f9383c = new i(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(f fVar) {
        this.f9382a = fVar.getY();
        this.f9383c = fVar.getParameters();
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(y5.k kVar) {
        this.f9382a = kVar.b();
        this.f9383c = new i(kVar.a().b(), kVar.a().a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d(new d5.a(x4.b.f11113l, new a(this.f9383c.b(), this.f9383c.a())), new k(this.f9382a)).e("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // w5.d
    public i getParameters() {
        return this.f9383c;
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.f9383c.b(), this.f9383c.a());
    }

    @Override // w5.f, javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.f9382a;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }
}
