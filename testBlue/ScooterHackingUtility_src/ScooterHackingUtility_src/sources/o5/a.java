package o5;

import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import l4.n0;
import org.spongycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import p4.e;
import w5.b;
import w5.n;
import y4.c;
import y5.f;

/* loaded from: classes.dex */
public class a implements ECPrivateKey, b, n {

    /* renamed from: c  reason: collision with root package name */
    private boolean f9029c;

    /* renamed from: d  reason: collision with root package name */
    private transient e f9030d;

    /* renamed from: e  reason: collision with root package name */
    private transient BigInteger f9031e;

    /* renamed from: g  reason: collision with root package name */
    private transient ECParameterSpec f9032g;

    /* renamed from: h  reason: collision with root package name */
    private transient n0 f9033h;

    /* renamed from: a  reason: collision with root package name */
    private String f9028a = "ECGOST3410-2012";

    /* renamed from: j  reason: collision with root package name */
    private transient PKCS12BagAttributeCarrierImpl f9034j = new PKCS12BagAttributeCarrierImpl();

    protected a() {
    }

    public a(ECPrivateKeySpec eCPrivateKeySpec) {
        this.f9031e = eCPrivateKeySpec.getS();
        this.f9032g = eCPrivateKeySpec.getParams();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        d(cVar);
    }

    public a(f fVar) {
        this.f9031e = fVar.b();
        this.f9032g = fVar.a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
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

    /* WARN: Removed duplicated region for block: B:29:0x01a9  */
    /* WARN: Removed duplicated region for block: B:31:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(y4.c r11) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.d(y4.c):void");
    }

    y5.e a() {
        ECParameterSpec eCParameterSpec = this.f9032g;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec, this.f9029c) : x5.a.f11115c.b();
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
        return this.f9028a;
    }

    @Override // w5.b
    public BigInteger getD() {
        return this.f9031e;
    }

    /* WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* WARN: Removed duplicated region for block: B:31:0x00d6  */
    @Override // java.security.Key
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] getEncoded() {
        /*
            r12 = this;
            java.math.BigInteger r0 = r12.f9031e
            int r0 = r0.bitLength()
            r1 = 0
            r2 = 256(0x100, float:3.59E-43)
            if (r0 <= r2) goto L_0x000d
            r0 = 1
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            if (r0 == 0) goto L_0x0013
            l4.n r2 = z4.a.f11485h
            goto L_0x0015
        L_0x0013:
            l4.n r2 = z4.a.f11484g
        L_0x0015:
            if (r0 == 0) goto L_0x001a
            r0 = 64
            goto L_0x001c
        L_0x001a:
            r0 = 32
        L_0x001c:
            p4.e r3 = r12.f9030d
            java.lang.String r4 = "DER"
            r5 = 0
            if (r3 == 0) goto L_0x0043
            byte[] r3 = new byte[r0]
            java.math.BigInteger r6 = r12.getS()
            r12.c(r3, r0, r1, r6)
            y4.c r0 = new y4.c     // Catch: IOException -> 0x0042
            d5.a r1 = new d5.a     // Catch: IOException -> 0x0042
            p4.e r6 = r12.f9030d     // Catch: IOException -> 0x0042
            r1.<init>(r2, r6)     // Catch: IOException -> 0x0042
            l4.w0 r2 = new l4.w0     // Catch: IOException -> 0x0042
            r2.<init>(r3)     // Catch: IOException -> 0x0042
            r0.<init>(r1, r2)     // Catch: IOException -> 0x0042
            byte[] r0 = r0.e(r4)     // Catch: IOException -> 0x0042
            return r0
        L_0x0042:
            return r5
        L_0x0043:
            java.security.spec.ECParameterSpec r0 = r12.f9032g
            boolean r1 = r0 instanceof y5.d
            if (r1 == 0) goto L_0x0068
            y5.d r0 = (y5.d) r0
            java.lang.String r0 = r0.d()
            l4.n r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0)
            if (r0 != 0) goto L_0x0062
            l4.n r0 = new l4.n
            java.security.spec.ECParameterSpec r1 = r12.f9032g
            y5.d r1 = (y5.d) r1
            java.lang.String r1 = r1.d()
            r0.<init>(r1)
        L_0x0062:
            org.spongycastle.asn1.x9.e r1 = new org.spongycastle.asn1.x9.e
            r1.<init>(r0)
            goto L_0x00b6
        L_0x0068:
            if (r0 != 0) goto L_0x007c
            org.spongycastle.asn1.x9.e r1 = new org.spongycastle.asn1.x9.e
            l4.u0 r0 = l4.u0.f7666a
            r1.<init>(r0)
            s5.b r0 = x5.a.f11115c
            java.math.BigInteger r3 = r12.getS()
            int r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r5, r3)
            goto L_0x00c6
        L_0x007c:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            z5.d r7 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0)
            org.spongycastle.asn1.x9.g r0 = new org.spongycastle.asn1.x9.g
            java.security.spec.ECParameterSpec r1 = r12.f9032g
            java.security.spec.ECPoint r1 = r1.getGenerator()
            boolean r3 = r12.f9029c
            z5.g r8 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r7, r1, r3)
            java.security.spec.ECParameterSpec r1 = r12.f9032g
            java.math.BigInteger r9 = r1.getOrder()
            java.security.spec.ECParameterSpec r1 = r12.f9032g
            int r1 = r1.getCofactor()
            long r10 = (long) r1
            java.math.BigInteger r10 = java.math.BigInteger.valueOf(r10)
            java.security.spec.ECParameterSpec r1 = r12.f9032g
            java.security.spec.EllipticCurve r1 = r1.getCurve()
            byte[] r11 = r1.getSeed()
            r6 = r0
            r6.<init>(r7, r8, r9, r10, r11)
            org.spongycastle.asn1.x9.e r1 = new org.spongycastle.asn1.x9.e
            r1.<init>(r0)
        L_0x00b6:
            s5.b r0 = x5.a.f11115c
            java.security.spec.ECParameterSpec r3 = r12.f9032g
            java.math.BigInteger r3 = r3.getOrder()
            java.math.BigInteger r6 = r12.getS()
            int r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r3, r6)
        L_0x00c6:
            l4.n0 r3 = r12.f9033h
            if (r3 == 0) goto L_0x00d6
            a5.a r3 = new a5.a
            java.math.BigInteger r6 = r12.getS()
            l4.n0 r7 = r12.f9033h
            r3.<init>(r0, r6, r7, r1)
            goto L_0x00df
        L_0x00d6:
            a5.a r3 = new a5.a
            java.math.BigInteger r6 = r12.getS()
            r3.<init>(r0, r6, r1)
        L_0x00df:
            y4.c r0 = new y4.c     // Catch: IOException -> 0x00f6
            d5.a r6 = new d5.a     // Catch: IOException -> 0x00f6
            l4.s r1 = r1.c()     // Catch: IOException -> 0x00f6
            r6.<init>(r2, r1)     // Catch: IOException -> 0x00f6
            l4.s r1 = r3.c()     // Catch: IOException -> 0x00f6
            r0.<init>(r6, r1)     // Catch: IOException -> 0x00f6
            byte[] r0 = r0.e(r4)     // Catch: IOException -> 0x00f6
            return r0
        L_0x00f6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: o5.a.getEncoded():byte[]");
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // w5.a
    public y5.e getParameters() {
        ECParameterSpec eCParameterSpec = this.f9032g;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec, this.f9029c);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.f9032g;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f9031e;
    }

    public int hashCode() {
        return getD().hashCode() ^ a().hashCode();
    }

    public String toString() {
        return ECUtil.privateKeyToString(this.f9028a, this.f9031e, a());
    }
}
