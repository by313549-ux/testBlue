package org.spongycastle.asn1.x9;

import java.math.BigInteger;
import l4.k;
import l4.m;
import l4.n;
import l4.n0;
import l4.o;
import l4.t;
import z5.b;
import z5.d;

/* loaded from: classes.dex */
public class f extends m implements m {

    /* renamed from: a  reason: collision with root package name */
    private d f9095a;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f9096c;

    /* renamed from: d  reason: collision with root package name */
    private n f9097d;

    public f(k kVar, t tVar) {
        int i8;
        int i9;
        int i10;
        d dVar;
        this.f9097d = null;
        n f8 = kVar.f();
        this.f9097d = f8;
        if (f8.equals(m.f9131r)) {
            BigInteger o8 = ((k) kVar.h()).o();
            dVar = new d.e(o8, new j(o8, (o) tVar.o(0)).f().t(), new j(o8, (o) tVar.o(1)).f().t());
        } else if (this.f9097d.equals(m.f9133s)) {
            t m8 = t.m(kVar.h());
            int intValue = ((k) m8.o(0)).o().intValue();
            n nVar = (n) m8.o(1);
            if (nVar.equals(m.f9137u)) {
                i8 = k.m(m8.o(2)).o().intValue();
                i10 = 0;
                i9 = 0;
            } else if (nVar.equals(m.f9139v)) {
                t m9 = t.m(m8.o(2));
                i8 = k.m(m9.o(0)).o().intValue();
                i10 = k.m(m9.o(1)).o().intValue();
                i9 = k.m(m9.o(2)).o().intValue();
            } else {
                throw new IllegalArgumentException("This type of EC basis is not implemented");
            }
            dVar = new d.C0165d(intValue, i8, i10, i9, new j(intValue, i8, i10, i9, (o) tVar.o(0)).f().t(), new j(intValue, i8, i10, i9, (o) tVar.o(1)).f().t());
        } else {
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
        }
        this.f9095a = dVar;
        if (tVar.size() == 3) {
            this.f9096c = ((n0) tVar.o(2)).o();
        }
    }

    public f(d dVar, byte[] bArr) {
        this.f9097d = null;
        this.f9095a = dVar;
        this.f9096c = bArr;
        h();
    }

    private void h() {
        n nVar;
        if (b.k(this.f9095a)) {
            nVar = m.f9131r;
        } else if (b.i(this.f9095a)) {
            nVar = m.f9133s;
        } else {
            throw new IllegalArgumentException("This type of ECCurve is not implemented");
        }
        this.f9097d = nVar;
    }

    /* WARN: Removed duplicated region for block: B:11:0x0060  */
    @Override // l4.m, l4.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public l4.s c() {
        /*
            r3 = this;
            l4.f r0 = new l4.f
            r0.<init>()
            l4.n r1 = r3.f9097d
            l4.n r2 = org.spongycastle.asn1.x9.m.f9131r
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0034
            org.spongycastle.asn1.x9.j r1 = new org.spongycastle.asn1.x9.j
            z5.d r2 = r3.f9095a
            z5.e r2 = r2.n()
            r1.<init>(r2)
            l4.s r1 = r1.c()
            r0.a(r1)
            org.spongycastle.asn1.x9.j r1 = new org.spongycastle.asn1.x9.j
            z5.d r2 = r3.f9095a
            z5.e r2 = r2.o()
            r1.<init>(r2)
        L_0x002c:
            l4.s r1 = r1.c()
            r0.a(r1)
            goto L_0x005c
        L_0x0034:
            l4.n r1 = r3.f9097d
            l4.n r2 = org.spongycastle.asn1.x9.m.f9133s
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x005c
            org.spongycastle.asn1.x9.j r1 = new org.spongycastle.asn1.x9.j
            z5.d r2 = r3.f9095a
            z5.e r2 = r2.n()
            r1.<init>(r2)
            l4.s r1 = r1.c()
            r0.a(r1)
            org.spongycastle.asn1.x9.j r1 = new org.spongycastle.asn1.x9.j
            z5.d r2 = r3.f9095a
            z5.e r2 = r2.o()
            r1.<init>(r2)
            goto L_0x002c
        L_0x005c:
            byte[] r1 = r3.f9096c
            if (r1 == 0) goto L_0x006a
            l4.n0 r1 = new l4.n0
            byte[] r2 = r3.f9096c
            r1.<init>(r2)
            r0.a(r1)
        L_0x006a:
            l4.a1 r1 = new l4.a1
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.spongycastle.asn1.x9.f.c():l4.s");
    }

    public d f() {
        return this.f9095a;
    }

    public byte[] g() {
        return this.f9096c;
    }
}
