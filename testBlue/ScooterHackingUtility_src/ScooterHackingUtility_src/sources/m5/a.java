package m5;

import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import l4.n0;
import org.spongycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import w5.b;
import w5.n;
import y4.c;
import y5.e;
import y5.f;

/* loaded from: classes.dex */
public class a implements ECPrivateKey, b, n {

    /* renamed from: c  reason: collision with root package name */
    private boolean f8345c;

    /* renamed from: d  reason: collision with root package name */
    private transient BigInteger f8346d;

    /* renamed from: e  reason: collision with root package name */
    private transient ECParameterSpec f8347e;

    /* renamed from: g  reason: collision with root package name */
    private transient n0 f8348g;

    /* renamed from: a  reason: collision with root package name */
    private String f8344a = "DSTU4145";

    /* renamed from: h  reason: collision with root package name */
    private transient PKCS12BagAttributeCarrierImpl f8349h = new PKCS12BagAttributeCarrierImpl();

    protected a() {
    }

    public a(ECPrivateKeySpec eCPrivateKeySpec) {
        this.f8346d = eCPrivateKeySpec.getS();
        this.f8347e = eCPrivateKeySpec.getParams();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        c(cVar);
    }

    public a(f fVar) {
        this.f8346d = fVar.b();
        this.f8347e = fVar.a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
    }

    /* WARN: Removed duplicated region for block: B:15:0x00f6  */
    /* WARN: Removed duplicated region for block: B:16:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c(y4.c r11) {
        /*
            r10 = this;
            org.spongycastle.asn1.x9.e r0 = new org.spongycastle.asn1.x9.e
            d5.a r1 = r11.h()
            l4.e r1 = r1.h()
            l4.s r1 = (l4.s) r1
            r0.<init>(r1)
            boolean r1 = r0.i()
            if (r1 == 0) goto L_0x00a0
            l4.s r0 = r0.g()
            l4.n r0 = l4.n.r(r0)
            org.spongycastle.asn1.x9.g r1 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveByOid(r0)
            if (r1 != 0) goto L_0x0064
            org.spongycastle.crypto.params.ECDomainParameters r1 = c5.c.a(r0)
            z5.d r2 = r1.getCurve()
            byte[] r3 = r1.getSeed()
            java.security.spec.EllipticCurve r6 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r2, r3)
            y5.d r2 = new y5.d
            java.lang.String r5 = r0.q()
            java.security.spec.ECPoint r7 = new java.security.spec.ECPoint
            z5.g r0 = r1.getG()
            z5.e r0 = r0.f()
            java.math.BigInteger r0 = r0.t()
            z5.g r3 = r1.getG()
            z5.e r3 = r3.g()
            java.math.BigInteger r3 = r3.t()
            r7.<init>(r0, r3)
            java.math.BigInteger r8 = r1.getN()
            java.math.BigInteger r9 = r1.getH()
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            goto L_0x00ec
        L_0x0064:
            z5.d r2 = r1.f()
            byte[] r3 = r1.k()
            java.security.spec.EllipticCurve r6 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r2, r3)
            y5.d r2 = new y5.d
            java.lang.String r5 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getCurveName(r0)
            java.security.spec.ECPoint r7 = new java.security.spec.ECPoint
            z5.g r0 = r1.g()
            z5.e r0 = r0.f()
            java.math.BigInteger r0 = r0.t()
            z5.g r3 = r1.g()
            z5.e r3 = r3.g()
            java.math.BigInteger r3 = r3.t()
            r7.<init>(r0, r3)
            java.math.BigInteger r8 = r1.j()
            java.math.BigInteger r9 = r1.h()
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            goto L_0x00ec
        L_0x00a0:
            boolean r1 = r0.h()
            if (r1 == 0) goto L_0x00aa
            r0 = 0
            r10.f8347e = r0
            goto L_0x00ee
        L_0x00aa:
            l4.s r0 = r0.g()
            org.spongycastle.asn1.x9.g r0 = org.spongycastle.asn1.x9.g.i(r0)
            z5.d r1 = r0.f()
            byte[] r2 = r0.k()
            java.security.spec.EllipticCurve r1 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r1, r2)
            java.security.spec.ECParameterSpec r2 = new java.security.spec.ECParameterSpec
            java.security.spec.ECPoint r3 = new java.security.spec.ECPoint
            z5.g r4 = r0.g()
            z5.e r4 = r4.f()
            java.math.BigInteger r4 = r4.t()
            z5.g r5 = r0.g()
            z5.e r5 = r5.g()
            java.math.BigInteger r5 = r5.t()
            r3.<init>(r4, r5)
            java.math.BigInteger r4 = r0.j()
            java.math.BigInteger r0 = r0.h()
            int r0 = r0.intValue()
            r2.<init>(r1, r3, r4, r0)
        L_0x00ec:
            r10.f8347e = r2
        L_0x00ee:
            l4.e r11 = r11.i()
            boolean r0 = r11 instanceof l4.k
            if (r0 == 0) goto L_0x0101
            l4.k r11 = l4.k.m(r11)
            java.math.BigInteger r11 = r11.o()
            r10.f8346d = r11
            goto L_0x0111
        L_0x0101:
            a5.a r11 = a5.a.f(r11)
            java.math.BigInteger r0 = r11.g()
            r10.f8346d = r0
            l4.n0 r11 = r11.i()
            r10.f8348g = r11
        L_0x0111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m5.a.c(y4.c):void");
    }

    e a() {
        ECParameterSpec eCParameterSpec = this.f8347e;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec, this.f8345c) : x5.a.f11115c.b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return getD().equals(aVar.getD()) && a().equals(aVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.f8344a;
    }

    @Override // w5.b
    public BigInteger getD() {
        return this.f8346d;
    }

    /* WARN: Removed duplicated region for block: B:14:0x0088  */
    /* WARN: Removed duplicated region for block: B:15:0x0094  */
    /* WARN: Removed duplicated region for block: B:18:0x00a7 A[Catch: IOException -> 0x00d7, TryCatch #0 {IOException -> 0x00d7, blocks: (B:16:0x009d, B:18:0x00a7, B:19:0x00bc, B:20:0x00d0), top: B:23:0x009d }] */
    /* WARN: Removed duplicated region for block: B:19:0x00bc A[Catch: IOException -> 0x00d7, TryCatch #0 {IOException -> 0x00d7, blocks: (B:16:0x009d, B:18:0x00a7, B:19:0x00bc, B:20:0x00d0), top: B:23:0x009d }] */
    @Override // java.security.Key
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] getEncoded() {
        /*
            r9 = this;
            java.security.spec.ECParameterSpec r0 = r9.f8347e
            boolean r1 = r0 instanceof y5.d
            r2 = 0
            if (r1 == 0) goto L_0x0026
            y5.d r0 = (y5.d) r0
            java.lang.String r0 = r0.d()
            l4.n r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0)
            if (r0 != 0) goto L_0x0020
            l4.n r0 = new l4.n
            java.security.spec.ECParameterSpec r1 = r9.f8347e
            y5.d r1 = (y5.d) r1
            java.lang.String r1 = r1.d()
            r0.<init>(r1)
        L_0x0020:
            org.spongycastle.asn1.x9.e r1 = new org.spongycastle.asn1.x9.e
            r1.<init>(r0)
            goto L_0x0074
        L_0x0026:
            if (r0 != 0) goto L_0x003a
            org.spongycastle.asn1.x9.e r1 = new org.spongycastle.asn1.x9.e
            l4.u0 r0 = l4.u0.f7666a
            r1.<init>(r0)
            s5.b r0 = x5.a.f11115c
            java.math.BigInteger r3 = r9.getS()
            int r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r2, r3)
            goto L_0x0084
        L_0x003a:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            z5.d r4 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0)
            org.spongycastle.asn1.x9.g r0 = new org.spongycastle.asn1.x9.g
            java.security.spec.ECParameterSpec r1 = r9.f8347e
            java.security.spec.ECPoint r1 = r1.getGenerator()
            boolean r3 = r9.f8345c
            z5.g r5 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r4, r1, r3)
            java.security.spec.ECParameterSpec r1 = r9.f8347e
            java.math.BigInteger r6 = r1.getOrder()
            java.security.spec.ECParameterSpec r1 = r9.f8347e
            int r1 = r1.getCofactor()
            long r7 = (long) r1
            java.math.BigInteger r7 = java.math.BigInteger.valueOf(r7)
            java.security.spec.ECParameterSpec r1 = r9.f8347e
            java.security.spec.EllipticCurve r1 = r1.getCurve()
            byte[] r8 = r1.getSeed()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            org.spongycastle.asn1.x9.e r1 = new org.spongycastle.asn1.x9.e
            r1.<init>(r0)
        L_0x0074:
            s5.b r0 = x5.a.f11115c
            java.security.spec.ECParameterSpec r3 = r9.f8347e
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r4 = r9.getS()
            int r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r3, r4)
        L_0x0084:
            l4.n0 r3 = r9.f8348g
            if (r3 == 0) goto L_0x0094
            a5.a r3 = new a5.a
            java.math.BigInteger r4 = r9.getS()
            l4.n0 r5 = r9.f8348g
            r3.<init>(r0, r4, r5, r1)
            goto L_0x009d
        L_0x0094:
            a5.a r3 = new a5.a
            java.math.BigInteger r4 = r9.getS()
            r3.<init>(r0, r4, r1)
        L_0x009d:
            java.lang.String r0 = r9.f8344a     // Catch: IOException -> 0x00d7
            java.lang.String r4 = "DSTU4145"
            boolean r0 = r0.equals(r4)     // Catch: IOException -> 0x00d7
            if (r0 == 0) goto L_0x00bc
            y4.c r0 = new y4.c     // Catch: IOException -> 0x00d7
            d5.a r4 = new d5.a     // Catch: IOException -> 0x00d7
            l4.n r5 = c5.f.f4074c     // Catch: IOException -> 0x00d7
            l4.s r1 = r1.c()     // Catch: IOException -> 0x00d7
            r4.<init>(r5, r1)     // Catch: IOException -> 0x00d7
            l4.s r1 = r3.c()     // Catch: IOException -> 0x00d7
            r0.<init>(r4, r1)     // Catch: IOException -> 0x00d7
            goto L_0x00d0
        L_0x00bc:
            y4.c r0 = new y4.c     // Catch: IOException -> 0x00d7
            d5.a r4 = new d5.a     // Catch: IOException -> 0x00d7
            l4.n r5 = org.spongycastle.asn1.x9.m.C     // Catch: IOException -> 0x00d7
            l4.s r1 = r1.c()     // Catch: IOException -> 0x00d7
            r4.<init>(r5, r1)     // Catch: IOException -> 0x00d7
            l4.s r1 = r3.c()     // Catch: IOException -> 0x00d7
            r0.<init>(r4, r1)     // Catch: IOException -> 0x00d7
        L_0x00d0:
            java.lang.String r1 = "DER"
            byte[] r0 = r0.e(r1)     // Catch: IOException -> 0x00d7
            return r0
        L_0x00d7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m5.a.getEncoded():byte[]");
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // w5.a
    public e getParameters() {
        ECParameterSpec eCParameterSpec = this.f8347e;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec, this.f8345c);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.f8347e;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f8346d;
    }

    public int hashCode() {
        return getD().hashCode() ^ a().hashCode();
    }

    public String toString() {
        return ECUtil.privateKeyToString(this.f8344a, this.f8346d, a());
    }
}
