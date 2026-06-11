package m5;

import c5.a;
import c5.d;
import c5.f;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import l4.n;
import l4.n0;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import org.spongycastle.crypto.params.ECDomainParameters;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import w5.c;
import y5.e;
import y5.g;
import z5.d;

/* loaded from: classes.dex */
public class b implements ECPublicKey, c {

    /* renamed from: a  reason: collision with root package name */
    private String f8350a = "DSTU4145";

    /* renamed from: c  reason: collision with root package name */
    private boolean f8351c;

    /* renamed from: d  reason: collision with root package name */
    private transient ECPublicKeyParameters f8352d;

    /* renamed from: e  reason: collision with root package name */
    private transient ECParameterSpec f8353e;

    /* renamed from: g  reason: collision with root package name */
    private transient d f8354g;

    /* INFO: Access modifiers changed from: package-private */
    public b(d5.d dVar) {
        c(dVar);
    }

    public b(ECPublicKeySpec eCPublicKeySpec) {
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.f8353e = params;
        this.f8352d = new ECPublicKeyParameters(EC5Util.convertPoint(params, eCPublicKeySpec.getW(), false), EC5Util.getDomainParameters(null, this.f8353e));
    }

    public b(g gVar, s5.b bVar) {
        if (gVar.a() != null) {
            EllipticCurve convertCurve = EC5Util.convertCurve(gVar.a().a(), gVar.a().e());
            this.f8352d = new ECPublicKeyParameters(gVar.b(), ECUtil.getDomainParameters(bVar, gVar.a()));
            this.f8353e = EC5Util.convertSpec(convertCurve, gVar.a());
            return;
        }
        this.f8352d = new ECPublicKeyParameters(bVar.b().a().f(gVar.b().f().t(), gVar.b().g().t()), EC5Util.getDomainParameters(bVar, null));
        this.f8353e = null;
    }

    private void c(d5.d dVar) {
        e eVar;
        n0 i8 = dVar.i();
        this.f8350a = "DSTU4145";
        try {
            byte[] o8 = ((o) s.i(i8.o())).o();
            n f8 = dVar.f().f();
            n nVar = f.f4073b;
            if (f8.equals(nVar)) {
                d(o8);
            }
            d g8 = d.g((t) dVar.f().h());
            this.f8354g = g8;
            if (g8.i()) {
                n h8 = this.f8354g.h();
                ECDomainParameters a8 = c5.c.a(h8);
                eVar = new y5.c(h8.q(), a8.getCurve(), a8.getG(), a8.getN(), a8.getH(), a8.getSeed());
            } else {
                c5.b f9 = this.f8354g.f();
                byte[] g9 = f9.g();
                if (dVar.f().f().equals(nVar)) {
                    d(g9);
                }
                a h9 = f9.h();
                d.C0165d dVar2 = new d.C0165d(h9.j(), h9.g(), h9.h(), h9.i(), f9.f(), new BigInteger(1, g9));
                byte[] i9 = f9.i();
                if (dVar.f().f().equals(nVar)) {
                    d(i9);
                }
                eVar = new e(dVar2, c5.e.a(dVar2, i9), f9.k());
            }
            z5.d a9 = eVar.a();
            EllipticCurve convertCurve = EC5Util.convertCurve(a9, eVar.e());
            this.f8353e = this.f8354g.i() ? new y5.d(this.f8354g.h().q(), convertCurve, new ECPoint(eVar.b().f().t(), eVar.b().g().t()), eVar.d(), eVar.c()) : new ECParameterSpec(convertCurve, new ECPoint(eVar.b().f().t(), eVar.b().g().t()), eVar.d(), eVar.c().intValue());
            this.f8352d = new ECPublicKeyParameters(c5.e.a(a9, o8), EC5Util.getDomainParameters(null, this.f8353e));
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void d(byte[] bArr) {
        for (int i8 = 0; i8 < bArr.length / 2; i8++) {
            byte b8 = bArr[i8];
            bArr[i8] = bArr[(bArr.length - 1) - i8];
            bArr[(bArr.length - 1) - i8] = b8;
        }
    }

    e a() {
        ECParameterSpec eCParameterSpec = this.f8353e;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec, this.f8351c) : x5.a.f11115c.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8352d.getQ().e(bVar.f8352d.getQ()) && a().equals(bVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f8350a;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        l4.e eVar = this.f8354g;
        if (eVar == null) {
            ECParameterSpec eCParameterSpec = this.f8353e;
            if (eCParameterSpec instanceof y5.d) {
                eVar = new c5.d(new n(((y5.d) this.f8353e).d()));
            } else {
                z5.d convertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                eVar = new org.spongycastle.asn1.x9.e(new org.spongycastle.asn1.x9.g(convertCurve, EC5Util.convertPoint(convertCurve, this.f8353e.getGenerator(), this.f8351c), this.f8353e.getOrder(), BigInteger.valueOf(this.f8353e.getCofactor()), this.f8353e.getCurve().getSeed()));
            }
        }
        try {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new d5.d(new d5.a(f.f4074c, eVar), new w0(c5.e.b(this.f8352d.getQ()))));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // w5.a
    public e getParameters() {
        ECParameterSpec eCParameterSpec = this.f8353e;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec, this.f8351c);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.f8353e;
    }

    @Override // w5.c
    public z5.g getQ() {
        z5.g q8 = this.f8352d.getQ();
        return this.f8353e == null ? q8.k() : q8;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        z5.g q8 = this.f8352d.getQ();
        return new ECPoint(q8.f().t(), q8.g().t());
    }

    public int hashCode() {
        return this.f8352d.getQ().hashCode() ^ a().hashCode();
    }

    public String toString() {
        return ECUtil.publicKeyToString(this.f8350a, this.f8352d.getQ(), a());
    }
}
