package o5;

import d5.d;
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
import l4.w0;
import org.spongycastle.crypto.params.ECPublicKeyParameters;
import org.spongycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.KeyUtil;
import p4.e;
import w5.c;
import y5.g;
import z4.a;

/* loaded from: classes.dex */
public class b implements ECPublicKey, c {

    /* renamed from: a  reason: collision with root package name */
    private String f9035a = "ECGOST3410-2012";

    /* renamed from: c  reason: collision with root package name */
    private boolean f9036c;

    /* renamed from: d  reason: collision with root package name */
    private transient ECPublicKeyParameters f9037d;

    /* renamed from: e  reason: collision with root package name */
    private transient ECParameterSpec f9038e;

    /* renamed from: g  reason: collision with root package name */
    private transient e f9039g;

    /* INFO: Access modifiers changed from: package-private */
    public b(d dVar) {
        d(dVar);
    }

    public b(ECPublicKeySpec eCPublicKeySpec) {
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.f9038e = params;
        this.f9037d = new ECPublicKeyParameters(EC5Util.convertPoint(params, eCPublicKeySpec.getW(), false), EC5Util.getDomainParameters(null, eCPublicKeySpec.getParams()));
    }

    public b(g gVar, s5.b bVar) {
        if (gVar.a() != null) {
            EllipticCurve convertCurve = EC5Util.convertCurve(gVar.a().a(), gVar.a().e());
            this.f9037d = new ECPublicKeyParameters(gVar.b(), ECUtil.getDomainParameters(bVar, gVar.a()));
            this.f9038e = EC5Util.convertSpec(convertCurve, gVar.a());
            return;
        }
        this.f9037d = new ECPublicKeyParameters(bVar.b().a().f(gVar.b().f().t(), gVar.b().g().t()), EC5Util.getDomainParameters(bVar, null));
        this.f9038e = null;
    }

    private void c(byte[] bArr, int i8, int i9, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i8) {
            byte[] bArr2 = new byte[i8];
            System.arraycopy(byteArray, 0, bArr2, i8 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i10 = 0; i10 != i8; i10++) {
            bArr[i9 + i10] = byteArray[(byteArray.length - 1) - i10];
        }
    }

    private void d(d dVar) {
        n f8 = dVar.f().f();
        n0 i8 = dVar.i();
        this.f9035a = "ECGOST3410-2012";
        try {
            byte[] o8 = ((o) s.i(i8.o())).o();
            int i9 = 64;
            if (f8.equals(a.f11485h)) {
                i9 = 128;
            }
            int i10 = i9 / 2;
            byte[] bArr = new byte[i10];
            byte[] bArr2 = new byte[i10];
            for (int i11 = 0; i11 != i10; i11++) {
                bArr[i11] = o8[(i10 - 1) - i11];
            }
            for (int i12 = 0; i12 != i10; i12++) {
                bArr2[i12] = o8[(i9 - 1) - i12];
            }
            e h8 = e.h(dVar.f().h());
            this.f9039g = h8;
            y5.c a8 = v5.a.a(p4.b.c(h8.i()));
            z5.d a9 = a8.a();
            EllipticCurve convertCurve = EC5Util.convertCurve(a9, a8.e());
            this.f9037d = new ECPublicKeyParameters(a9.f(new BigInteger(1, bArr), new BigInteger(1, bArr2)), ECUtil.getDomainParameters((s5.b) null, a8));
            this.f9038e = new y5.d(p4.b.c(this.f9039g.i()), convertCurve, new ECPoint(a8.b().f().t(), a8.b().g().t()), a8.d(), a8.c());
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    y5.e a() {
        ECParameterSpec eCParameterSpec = this.f9038e;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec, this.f9036c) : x5.a.f11115c.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9037d.getQ().e(bVar.f9037d.getQ()) && a().equals(bVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f9035a;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // java.security.Key
    public byte[] getEncoded() {
        n nVar;
        int i8;
        e eVar;
        BigInteger t8 = this.f9037d.getQ().f().t();
        BigInteger t9 = this.f9037d.getQ().g().t();
        boolean z7 = t8.bitLength() > 256;
        e eVar2 = this.f9039g;
        e eVar3 = eVar2;
        if (eVar2 == null) {
            ECParameterSpec eCParameterSpec = this.f9038e;
            if (eCParameterSpec instanceof y5.d) {
                n d8 = p4.b.d(((y5.d) eCParameterSpec).d());
                if (z7) {
                    new e(d8, a.f11485h);
                    eVar = d8;
                } else {
                    new e(d8, a.f11484g);
                    eVar = d8;
                }
            } else {
                z5.d convertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
                org.spongycastle.asn1.x9.g gVar = new org.spongycastle.asn1.x9.g(convertCurve, EC5Util.convertPoint(convertCurve, this.f9038e.getGenerator(), this.f9036c), this.f9038e.getOrder(), BigInteger.valueOf(this.f9038e.getCofactor()), this.f9038e.getCurve().getSeed());
                new org.spongycastle.asn1.x9.e(gVar);
                eVar = gVar;
            }
            eVar3 = eVar;
        }
        int i9 = 64;
        if (z7) {
            nVar = a.f11485h;
            i8 = 64;
            i9 = 128;
        } else {
            i8 = 32;
            nVar = a.f11484g;
        }
        byte[] bArr = new byte[i9];
        int i10 = i9 / 2;
        c(bArr, i10, 0, t8);
        c(bArr, i10, i8, t9);
        try {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(new d(new d5.a(nVar, eVar3), new w0(bArr)));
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
        ECParameterSpec eCParameterSpec = this.f9038e;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec, this.f9036c);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.f9038e;
    }

    @Override // w5.c
    public z5.g getQ() {
        return this.f9038e == null ? this.f9037d.getQ().k() : this.f9037d.getQ();
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return new ECPoint(this.f9037d.getQ().f().t(), this.f9037d.getQ().g().t());
    }

    public int hashCode() {
        return this.f9037d.getQ().hashCode() ^ a().hashCode();
    }

    public String toString() {
        return ECUtil.publicKeyToString(this.f9035a, this.f9037d.getQ(), a());
    }
}
