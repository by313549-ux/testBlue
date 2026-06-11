package org.spongycastle.asn1.x9;

import e6.f;
import java.math.BigInteger;
import l4.a1;
import l4.e;
import l4.k;
import l4.m;
import l4.o;
import l4.s;
import l4.t;
import z5.b;
import z5.d;

/* loaded from: classes.dex */
public class g extends m implements m {

    /* renamed from: j  reason: collision with root package name */
    private static final BigInteger f9098j = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private k f9099a;

    /* renamed from: c  reason: collision with root package name */
    private d f9100c;

    /* renamed from: d  reason: collision with root package name */
    private i f9101d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f9102e;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f9103g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f9104h;

    private g(t tVar) {
        if (!(tVar.o(0) instanceof k) || !((k) tVar.o(0)).o().equals(f9098j)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        f fVar = new f(k.g(tVar.o(1)), t.m(tVar.o(2)));
        this.f9100c = fVar.f();
        e o8 = tVar.o(3);
        if (o8 instanceof i) {
            this.f9101d = (i) o8;
        } else {
            this.f9101d = new i(this.f9100c, (o) o8);
        }
        this.f9102e = ((k) tVar.o(4)).o();
        this.f9104h = fVar.g();
        if (tVar.size() == 6) {
            this.f9103g = ((k) tVar.o(5)).o();
        }
    }

    public g(d dVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(dVar, iVar, bigInteger, bigInteger2, (byte[]) null);
    }

    public g(d dVar, i iVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        k kVar;
        this.f9100c = dVar;
        this.f9101d = iVar;
        this.f9102e = bigInteger;
        this.f9103g = bigInteger2;
        this.f9104h = bArr;
        if (b.k(dVar)) {
            kVar = new k(dVar.s().c());
        } else if (b.i(dVar)) {
            int[] a8 = ((f) dVar.s()).a().a();
            if (a8.length == 3) {
                kVar = new k(a8[2], a8[1]);
            } else if (a8.length == 5) {
                kVar = new k(a8[4], a8[1], a8[2], a8[3]);
            } else {
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
        } else {
            throw new IllegalArgumentException("'curve' is of an unsupported type");
        }
        this.f9099a = kVar;
    }

    public g(d dVar, z5.g gVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this(dVar, new i(gVar), bigInteger, bigInteger2, bArr);
    }

    public static g i(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        l4.f fVar = new l4.f();
        fVar.a(new k(f9098j));
        fVar.a(this.f9099a);
        fVar.a(new f(this.f9100c, this.f9104h));
        fVar.a(this.f9101d);
        fVar.a(new k(this.f9102e));
        BigInteger bigInteger = this.f9103g;
        if (bigInteger != null) {
            fVar.a(new k(bigInteger));
        }
        return new a1(fVar);
    }

    public d f() {
        return this.f9100c;
    }

    public z5.g g() {
        return this.f9101d.f();
    }

    public BigInteger h() {
        return this.f9103g;
    }

    public BigInteger j() {
        return this.f9102e;
    }

    public byte[] k() {
        return this.f9104h;
    }
}
