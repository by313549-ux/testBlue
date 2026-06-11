package n5;

import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import l4.e;
import l4.n0;
import org.spongycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.spongycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.spongycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import w5.b;
import w5.n;
import y4.c;
import y5.f;

/* loaded from: classes.dex */
public class a implements ECPrivateKey, b, n {

    /* renamed from: c  reason: collision with root package name */
    private boolean f8647c;

    /* renamed from: d  reason: collision with root package name */
    private transient e f8648d;

    /* renamed from: e  reason: collision with root package name */
    private transient BigInteger f8649e;

    /* renamed from: g  reason: collision with root package name */
    private transient ECParameterSpec f8650g;

    /* renamed from: h  reason: collision with root package name */
    private transient n0 f8651h;

    /* renamed from: a  reason: collision with root package name */
    private String f8646a = "ECGOST3410";

    /* renamed from: j  reason: collision with root package name */
    private transient PKCS12BagAttributeCarrierImpl f8652j = new PKCS12BagAttributeCarrierImpl();

    protected a() {
    }

    public a(ECPrivateKeySpec eCPrivateKeySpec) {
        this.f8649e = eCPrivateKeySpec.getS();
        this.f8650g = eCPrivateKeySpec.getParams();
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(c cVar) {
        d(cVar);
    }

    public a(f fVar) {
        this.f8649e = fVar.b();
        this.f8650g = fVar.a() != null ? EC5Util.convertSpec(EC5Util.convertCurve(fVar.a().a(), fVar.a().e()), fVar.a()) : null;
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

    /* WARN: Removed duplicated region for block: B:29:0x01a7  */
    /* WARN: Removed duplicated region for block: B:31:0x01b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(y4.c r11) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.a.d(y4.c):void");
    }

    y5.e a() {
        ECParameterSpec eCParameterSpec = this.f8650g;
        return eCParameterSpec != null ? EC5Util.convertSpec(eCParameterSpec, this.f8647c) : x5.a.f11115c.b();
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
        return this.f8646a;
    }

    @Override // w5.b
    public BigInteger getD() {
        return this.f8649e;
    }

    /* WARN: Removed duplicated region for block: B:20:0x00b3  */
    /* WARN: Removed duplicated region for block: B:21:0x00bf  */
    @Override // java.security.Key
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] getEncoded() {
        /*
            r9 = this;
            l4.e r0 = r9.f8648d
            java.lang.String r1 = "DER"
            r2 = 0
            if (r0 == 0) goto L_0x002c
            r0 = 32
            byte[] r0 = new byte[r0]
            r3 = 0
            java.math.BigInteger r4 = r9.getS()
            r9.c(r0, r3, r4)
            y4.c r3 = new y4.c     // Catch: IOException -> 0x002b
            d5.a r4 = new d5.a     // Catch: IOException -> 0x002b
            l4.n r5 = p4.a.f9349m     // Catch: IOException -> 0x002b
            l4.e r6 = r9.f8648d     // Catch: IOException -> 0x002b
            r4.<init>(r5, r6)     // Catch: IOException -> 0x002b
            l4.w0 r5 = new l4.w0     // Catch: IOException -> 0x002b
            r5.<init>(r0)     // Catch: IOException -> 0x002b
            r3.<init>(r4, r5)     // Catch: IOException -> 0x002b
            byte[] r0 = r3.e(r1)     // Catch: IOException -> 0x002b
            return r0
        L_0x002b:
            return r2
        L_0x002c:
            java.security.spec.ECParameterSpec r0 = r9.f8650g
            boolean r3 = r0 instanceof y5.d
            if (r3 == 0) goto L_0x0051
            y5.d r0 = (y5.d) r0
            java.lang.String r0 = r0.d()
            l4.n r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getNamedCurveOid(r0)
            if (r0 != 0) goto L_0x004b
            l4.n r0 = new l4.n
            java.security.spec.ECParameterSpec r3 = r9.f8650g
            y5.d r3 = (y5.d) r3
            java.lang.String r3 = r3.d()
            r0.<init>(r3)
        L_0x004b:
            org.spongycastle.asn1.x9.e r3 = new org.spongycastle.asn1.x9.e
            r3.<init>(r0)
            goto L_0x009f
        L_0x0051:
            if (r0 != 0) goto L_0x0065
            org.spongycastle.asn1.x9.e r3 = new org.spongycastle.asn1.x9.e
            l4.u0 r0 = l4.u0.f7666a
            r3.<init>(r0)
            s5.b r0 = x5.a.f11115c
            java.math.BigInteger r4 = r9.getS()
            int r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r2, r4)
            goto L_0x00af
        L_0x0065:
            java.security.spec.EllipticCurve r0 = r0.getCurve()
            z5.d r4 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertCurve(r0)
            org.spongycastle.asn1.x9.g r0 = new org.spongycastle.asn1.x9.g
            java.security.spec.ECParameterSpec r3 = r9.f8650g
            java.security.spec.ECPoint r3 = r3.getGenerator()
            boolean r5 = r9.f8647c
            z5.g r5 = org.spongycastle.jcajce.provider.asymmetric.util.EC5Util.convertPoint(r4, r3, r5)
            java.security.spec.ECParameterSpec r3 = r9.f8650g
            java.math.BigInteger r6 = r3.getOrder()
            java.security.spec.ECParameterSpec r3 = r9.f8650g
            int r3 = r3.getCofactor()
            long r7 = (long) r3
            java.math.BigInteger r7 = java.math.BigInteger.valueOf(r7)
            java.security.spec.ECParameterSpec r3 = r9.f8650g
            java.security.spec.EllipticCurve r3 = r3.getCurve()
            byte[] r8 = r3.getSeed()
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8)
            org.spongycastle.asn1.x9.e r3 = new org.spongycastle.asn1.x9.e
            r3.<init>(r0)
        L_0x009f:
            s5.b r0 = x5.a.f11115c
            java.security.spec.ECParameterSpec r4 = r9.f8650g
            java.math.BigInteger r4 = r4.getOrder()
            java.math.BigInteger r5 = r9.getS()
            int r0 = org.spongycastle.jcajce.provider.asymmetric.util.ECUtil.getOrderBitLength(r0, r4, r5)
        L_0x00af:
            l4.n0 r4 = r9.f8651h
            if (r4 == 0) goto L_0x00bf
            a5.a r4 = new a5.a
            java.math.BigInteger r5 = r9.getS()
            l4.n0 r6 = r9.f8651h
            r4.<init>(r0, r5, r6, r3)
            goto L_0x00c8
        L_0x00bf:
            a5.a r4 = new a5.a
            java.math.BigInteger r5 = r9.getS()
            r4.<init>(r0, r5, r3)
        L_0x00c8:
            y4.c r0 = new y4.c     // Catch: IOException -> 0x00e1
            d5.a r5 = new d5.a     // Catch: IOException -> 0x00e1
            l4.n r6 = p4.a.f9349m     // Catch: IOException -> 0x00e1
            l4.s r3 = r3.c()     // Catch: IOException -> 0x00e1
            r5.<init>(r6, r3)     // Catch: IOException -> 0x00e1
            l4.s r3 = r4.c()     // Catch: IOException -> 0x00e1
            r0.<init>(r5, r3)     // Catch: IOException -> 0x00e1
            byte[] r0 = r0.e(r1)     // Catch: IOException -> 0x00e1
            return r0
        L_0x00e1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.a.getEncoded():byte[]");
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // w5.a
    public y5.e getParameters() {
        ECParameterSpec eCParameterSpec = this.f8650g;
        if (eCParameterSpec == null) {
            return null;
        }
        return EC5Util.convertSpec(eCParameterSpec, this.f8647c);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.f8650g;
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f8649e;
    }

    public int hashCode() {
        return getD().hashCode() ^ a().hashCode();
    }

    public String toString() {
        return ECUtil.privateKeyToString(this.f8646a, this.f8649e, a());
    }
}
