package n5;

import d5.d;
import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import l4.e;
import l4.n;
import l4.n0;
import l4.o;
import l4.s;
import l4.w0;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import v5.a;
import w5.c;
import y5.g;

/* loaded from: classes.dex */
public class b implements ECPublicKey, c {

    /* renamed from: a  reason: collision with root package name */
    private String f8653a = "ECGOST3410";

    /* renamed from: c  reason: collision with root package name */
    private boolean f8654c;

    /* renamed from: d  reason: collision with root package name */
    private transient ECPublicKeyParameters f8655d;

    /* renamed from: e  reason: collision with root package name */
    private transient ECParameterSpec f8656e;

    /* renamed from: g  reason: collision with root package name */
    private transient e f8657g;

    /* INFO: Access modifiers changed from: package-private */
    public b(d dVar) {
        d(dVar);
    }

    public b(ECPublicKeySpec eCPublicKeySpec) {
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.f8656e = params;
        this.f8655d = new ECPublicKeyParameters(EC5Util.convertPoint(params, eCPublicKeySpec.getW(), false), EC5Util.getDomainParameters(null, eCPublicKeySpec.getParams()));
    }

    public b(g gVar, s5.b bVar) {
        if (gVar.a() != null) {
            EllipticCurve convertCurve = EC5Util.convertCurve(gVar.a().a(), gVar.a().e());
            this.f8655d = new ECPublicKeyParameters(gVar.b(), ECUtil.getDomainParameters(bVar, gVar.a()));
            this.f8656e = EC5Util.convertSpec(convertCurve, gVar.a());
            return;
        }
        this.f8655d = new ECPublicKeyParameters(bVar.b().a().f(gVar.b().f().t(), gVar.b().g().t()), EC5Util.getDomainParameters(bVar, null));
        this.f8656e = null;
    }

    private void c(byte[] bArr, int i8, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i9 = 0; i9 != 32; i9++) {
            bArr[i8 + i9] = byteArray[(byteArray.length - 1) - i9];
        }
    }

    private void d(d dVar) {
        n nVar;
        n0 i8 = dVar.i();
        this.f8653a = "ECGOST3410";
        try {
            byte[] o8 = ((o) s.i(i8.o())).o();
            byte[] bArr = new byte[32];
            byte[] bArr2 = new byte[32];
            for (int i9 = 0; i9 != 32; i9++) {
                bArr[i9] = o8[31 - i9];
            }
            for (int i10 = 0; i10 != 32; i10++) {
                bArr2[i10] = o8[63 - i10];
            }
            boolean z7 = dVar.f().h() instanceof n;
            e h8 = dVar.f().h();
            if (z7) {
                nVar = n.r(h8);
                this.f8657g = nVar;
            } else {
                p4.e h9 = p4.e.h(h8);
                this.f8657g = h9;
                nVar = h9.i();
            }
            y5.c a8 = a.a(p4.b.c(nVar));
            z5.d a9 = a8.a();
            EllipticCurve convertCurve = EC5Util.convertCurve(a9, a8.e());
            this.f8655d = new ECPublicKeyParameters(a9.f(new BigInteger(1, bArr), new BigInteger(1, bArr2)), ECUtil.getDomainParameters((s5.b) null, a8));
            this.f8656e = new y5.d(p4.b.c(nVar), convertCurve, new ECPoint(a8.b().f().t(), a8.b().g().t()), a8.d(), a8.c());
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    y5.e a() {
        ECParameterSpec eCParameterSpec = this.f8656e;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec, this.f8654c) : x5.a.f11115c.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8655d.getQ().e(bVar.f8655d.getQ()) && a().equals(bVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f8653a;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        e eVar = this.f8657g;
        if (eVar == null) {
            ECParameterSpec eCParameterSpec = this.f8656e;
            if (eCParameterSpec instanceof y5.d) {
                eVar = new p4.e(p4.b.d(((y5.d) eCParameterSpec).d()), p4.a.f9352p);
            } else {
                z5.d convertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                eVar = new org.spongycastle.asn1.x9.e(new org.spongycastle.asn1.x9.g(convertCurve, EC5Util.convertPoint(convertCurve, this.f8656e.getGenerator(), this.f8654c), this.f8656e.getOrder(), BigInteger.valueOf(this.f8656e.getCofactor()), this.f8656e.getCurve().getSeed()));
            }
        }
        BigInteger t8 = this.f8655d.getQ().f().t();
        BigInteger t9 = this.f8655d.getQ().g().t();
        byte[] bArr = new byte[64];
        c(bArr, 0, t8);
        c(bArr, 32, t9);
        try {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new d(new d5.a(p4.a.f9349m, eVar), new w0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // w5.a
    public y5.e getParameters() {
        ECParameterSpec eCParameterSpec = this.f8656e;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec, this.f8654c);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.f8656e;
    }

    @Override // w5.c
    public z5.g getQ() {
        return this.f8656e == null ? this.f8655d.getQ().k() : this.f8655d.getQ();
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return new ECPoint(this.f8655d.getQ().f().t(), this.f8655d.getQ().g().t());
    }

    public int hashCode() {
        return this.f8655d.getQ().hashCode() ^ a().hashCode();
    }

    public String toString() {
        return ECUtil.publicKeyToString(this.f8653a, this.f8655d.getQ(), a());
    }
}
