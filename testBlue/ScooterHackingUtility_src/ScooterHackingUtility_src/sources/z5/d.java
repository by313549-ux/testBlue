package z5;

import java.math.BigInteger;
import java.util.Hashtable;
import java.util.Random;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    protected e6.a f11502a;

    /* renamed from: b  reason: collision with root package name */
    protected e f11503b;

    /* renamed from: c  reason: collision with root package name */
    protected e f11504c;

    /* renamed from: d  reason: collision with root package name */
    protected BigInteger f11505d;

    /* renamed from: e  reason: collision with root package name */
    protected BigInteger f11506e;

    /* renamed from: f  reason: collision with root package name */
    protected int f11507f = 0;

    /* renamed from: g  reason: collision with root package name */
    protected d6.a f11508g = null;

    /* renamed from: h  reason: collision with root package name */
    protected f f11509h = null;

    /* loaded from: classes.dex */
    public static abstract class a extends d {

        /* renamed from: i  reason: collision with root package name */
        private BigInteger[] f11510i = null;

        /* INFO: Access modifiers changed from: protected */
        public a(int i8, int i9, int i10, int i11) {
            super(G(i8, i9, i10, i11));
        }

        private static e6.a G(int i8, int i9, int i10, int i11) {
            if (i9 == 0) {
                throw new IllegalArgumentException("k1 must be > 0");
            } else if (i10 == 0) {
                if (i11 == 0) {
                    return e6.b.a(new int[]{0, i9, i8});
                }
                throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            } else if (i10 <= i9) {
                throw new IllegalArgumentException("k2 must be > k1");
            } else if (i11 > i10) {
                return e6.b.a(new int[]{0, i9, i10, i11, i8});
            } else {
                throw new IllegalArgumentException("k3 must be > k2");
            }
        }

        private e J(e eVar) {
            if (eVar.i()) {
                return eVar;
            }
            e m8 = m(c.f11496a);
            int t8 = t();
            Random random = new Random();
            do {
                e m9 = m(new BigInteger(t8, random));
                e eVar2 = eVar;
                for (int i8 = 1; i8 < t8; i8++) {
                    e o8 = eVar2.o();
                    m8 = m8.o().a(o8.j(m9));
                    eVar2 = o8.a(eVar);
                }
                if (!eVar2.i()) {
                    return null;
                }
            } while (m8.o().a(m8).i());
            return m8;
        }

        /* INFO: Access modifiers changed from: package-private */
        public synchronized BigInteger[] H() {
            if (this.f11510i == null) {
                this.f11510i = q.f(this);
            }
            return this.f11510i;
        }

        public boolean I() {
            return this.f11505d != null && this.f11506e != null && this.f11504c.h() && (this.f11503b.i() || this.f11503b.h());
        }

        @Override // z5.d
        public g g(BigInteger bigInteger, BigInteger bigInteger2, boolean z7) {
            e m8 = m(bigInteger);
            e m9 = m(bigInteger2);
            int q8 = q();
            if (q8 == 5 || q8 == 6) {
                if (!m8.i()) {
                    m9 = m9.d(m8).a(m8);
                } else if (!m9.o().equals(o())) {
                    throw new IllegalArgumentException();
                }
            }
            return h(m8, m9, z7);
        }

        @Override // z5.d
        protected g k(int i8, BigInteger bigInteger) {
            e eVar;
            e m8 = m(bigInteger);
            if (m8.i()) {
                eVar = o().n();
            } else {
                e J = J(m8.o().g().j(o()).a(n()).a(m8));
                if (J != null) {
                    if (J.s() != (i8 == 1)) {
                        J = J.b();
                    }
                    int q8 = q();
                    eVar = (q8 == 5 || q8 == 6) ? J.a(m8) : J.j(m8);
                } else {
                    eVar = null;
                }
            }
            if (eVar != null) {
                return h(m8, eVar, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        @Override // z5.d
        public boolean z(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.bitLength() <= t();
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b extends d {
        /* INFO: Access modifiers changed from: protected */
        public b(BigInteger bigInteger) {
            super(e6.b.b(bigInteger));
        }

        @Override // z5.d
        protected g k(int i8, BigInteger bigInteger) {
            e m8 = m(bigInteger);
            e n8 = m8.o().a(this.f11503b).j(m8).a(this.f11504c).n();
            if (n8 != null) {
                if (n8.s() != (i8 == 1)) {
                    n8 = n8.m();
                }
                return h(m8, n8, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }

        @Override // z5.d
        public boolean z(BigInteger bigInteger) {
            return bigInteger != null && bigInteger.signum() >= 0 && bigInteger.compareTo(s().c()) < 0;
        }
    }

    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        protected int f11511a;

        /* renamed from: b  reason: collision with root package name */
        protected d6.a f11512b;

        /* renamed from: c  reason: collision with root package name */
        protected f f11513c;

        c(int i8, d6.a aVar, f fVar) {
            this.f11511a = i8;
            this.f11512b = aVar;
            this.f11513c = fVar;
        }

        public d a() {
            if (d.this.D(this.f11511a)) {
                d c8 = d.this.c();
                if (c8 != d.this) {
                    synchronized (c8) {
                        c8.f11507f = this.f11511a;
                        c8.f11508g = this.f11512b;
                        c8.f11509h = this.f11513c;
                    }
                    return c8;
                }
                throw new IllegalStateException("implementation returned current curve");
            }
            throw new IllegalStateException("unsupported coordinate system");
        }

        public c b(d6.a aVar) {
            this.f11512b = aVar;
            return this;
        }
    }

    /* renamed from: z5.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0165d extends a {

        /* renamed from: j  reason: collision with root package name */
        private int f11515j;

        /* renamed from: k  reason: collision with root package name */
        private int f11516k;

        /* renamed from: l  reason: collision with root package name */
        private int f11517l;

        /* renamed from: m  reason: collision with root package name */
        private int f11518m;

        /* renamed from: n  reason: collision with root package name */
        private g.c f11519n;

        public C0165d(int i8, int i9, int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i8, i9, i10, i11, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        public C0165d(int i8, int i9, int i10, int i11, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i8, i9, i10, i11);
            this.f11515j = i8;
            this.f11516k = i9;
            this.f11517l = i10;
            this.f11518m = i11;
            this.f11505d = bigInteger3;
            this.f11506e = bigInteger4;
            this.f11519n = new g.c(this, null, null);
            this.f11503b = m(bigInteger);
            this.f11504c = m(bigInteger2);
            this.f11507f = 6;
        }

        protected C0165d(int i8, int i9, int i10, int i11, e eVar, e eVar2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i8, i9, i10, i11);
            this.f11515j = i8;
            this.f11516k = i9;
            this.f11517l = i10;
            this.f11518m = i11;
            this.f11505d = bigInteger;
            this.f11506e = bigInteger2;
            this.f11519n = new g.c(this, null, null);
            this.f11503b = eVar;
            this.f11504c = eVar2;
            this.f11507f = 6;
        }

        public C0165d(int i8, int i9, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i8, i9, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }

        @Override // z5.d
        public boolean D(int i8) {
            return i8 == 0 || i8 == 1 || i8 == 6;
        }

        @Override // z5.d
        protected d c() {
            return new C0165d(this.f11515j, this.f11516k, this.f11517l, this.f11518m, this.f11503b, this.f11504c, this.f11505d, this.f11506e);
        }

        @Override // z5.d
        protected f e() {
            return I() ? new u() : d.super.e();
        }

        @Override // z5.d
        protected g h(e eVar, e eVar2, boolean z7) {
            return new g.c(this, eVar, eVar2, z7);
        }

        @Override // z5.d
        protected g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
            return new g.c(this, eVar, eVar2, eVarArr, z7);
        }

        @Override // z5.d
        public e m(BigInteger bigInteger) {
            return new e.a(this.f11515j, this.f11516k, this.f11517l, this.f11518m, bigInteger);
        }

        @Override // z5.d
        public int t() {
            return this.f11515j;
        }

        @Override // z5.d
        public g u() {
            return this.f11519n;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends b {

        /* renamed from: i  reason: collision with root package name */
        BigInteger f11520i;

        /* renamed from: j  reason: collision with root package name */
        BigInteger f11521j;

        /* renamed from: k  reason: collision with root package name */
        g.d f11522k;

        public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, null, null);
        }

        public e(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            super(bigInteger);
            this.f11520i = bigInteger;
            this.f11521j = e.b.u(bigInteger);
            this.f11522k = new g.d(this, null, null);
            this.f11503b = m(bigInteger2);
            this.f11504c = m(bigInteger3);
            this.f11505d = bigInteger4;
            this.f11506e = bigInteger5;
            this.f11507f = 4;
        }

        protected e(BigInteger bigInteger, BigInteger bigInteger2, e eVar, e eVar2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.f11520i = bigInteger;
            this.f11521j = bigInteger2;
            this.f11522k = new g.d(this, null, null);
            this.f11503b = eVar;
            this.f11504c = eVar2;
            this.f11505d = bigInteger3;
            this.f11506e = bigInteger4;
            this.f11507f = 4;
        }

        @Override // z5.d
        public boolean D(int i8) {
            return i8 == 0 || i8 == 1 || i8 == 2 || i8 == 4;
        }

        @Override // z5.d
        protected d c() {
            return new e(this.f11520i, this.f11521j, this.f11503b, this.f11504c, this.f11505d, this.f11506e);
        }

        @Override // z5.d
        protected g h(e eVar, e eVar2, boolean z7) {
            return new g.d(this, eVar, eVar2, z7);
        }

        @Override // z5.d
        protected g i(e eVar, e eVar2, e[] eVarArr, boolean z7) {
            return new g.d(this, eVar, eVar2, eVarArr, z7);
        }

        @Override // z5.d
        public e m(BigInteger bigInteger) {
            return new e.b(this.f11520i, this.f11521j, bigInteger);
        }

        @Override // z5.d
        public int t() {
            return this.f11520i.bitLength();
        }

        @Override // z5.d
        public g u() {
            return this.f11522k;
        }

        @Override // z5.d
        public g y(g gVar) {
            int q8;
            return (this == gVar.i() || q() != 2 || gVar.t() || !((q8 = gVar.i().q()) == 2 || q8 == 3 || q8 == 4)) ? d.super.y(gVar) : new g.d(this, m(gVar.f11532b.t()), m(gVar.f11533c.t()), new e[]{m(gVar.f11534d[0].t())}, gVar.f11535e);
        }
    }

    protected d(e6.a aVar) {
        this.f11502a = aVar;
    }

    public void A(g[] gVarArr) {
        B(gVarArr, 0, gVarArr.length, null);
    }

    public void B(g[] gVarArr, int i8, int i9, e eVar) {
        b(gVarArr, i8, i9);
        int q8 = q();
        if (q8 != 0 && q8 != 5) {
            e[] eVarArr = new e[i9];
            int[] iArr = new int[i9];
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                int i12 = i8 + i11;
                g gVar = gVarArr[i12];
                if (gVar != null && (eVar != null || !gVar.u())) {
                    eVarArr[i10] = gVar.s(0);
                    i10++;
                    iArr[i10] = i12;
                }
            }
            if (i10 != 0) {
                b.m(eVarArr, 0, i10, eVar);
                for (int i13 = 0; i13 < i10; i13++) {
                    int i14 = iArr[i13];
                    gVarArr[i14] = gVarArr[i14].z(eVarArr[i13]);
                }
            }
        } else if (eVar != null) {
            throw new IllegalArgumentException("'iso' not valid for affine coordinates");
        }
    }

    public void C(g gVar, String str, n nVar) {
        a(gVar);
        synchronized (gVar) {
            Hashtable hashtable = gVar.f11536f;
            if (hashtable == null) {
                hashtable = new Hashtable(4);
                gVar.f11536f = hashtable;
            }
            hashtable.put(str, nVar);
        }
    }

    public boolean D(int i8) {
        return i8 == 0;
    }

    public g E(BigInteger bigInteger, BigInteger bigInteger2) {
        g f8 = f(bigInteger, bigInteger2);
        if (f8.v()) {
            return f8;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    public g F(BigInteger bigInteger, BigInteger bigInteger2, boolean z7) {
        g g8 = g(bigInteger, bigInteger2, z7);
        if (g8.v()) {
            return g8;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    protected void a(g gVar) {
        if (gVar == null || this != gVar.i()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    protected void b(g[] gVarArr, int i8, int i9) {
        if (gVarArr == null) {
            throw new IllegalArgumentException("'points' cannot be null");
        } else if (i8 < 0 || i9 < 0 || i8 > gVarArr.length - i9) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        } else {
            for (int i10 = 0; i10 < i9; i10++) {
                g gVar = gVarArr[i8 + i10];
                if (gVar != null && this != gVar.i()) {
                    throw new IllegalArgumentException("'points' entries must be null or on this curve");
                }
            }
        }
    }

    protected abstract d c();

    public synchronized c d() {
        return new c(this.f11507f, this.f11508g, this.f11509h);
    }

    protected f e() {
        d6.a aVar = this.f11508g;
        return aVar instanceof d6.b ? new l(this, (d6.b) aVar) : new r();
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof d) && l((d) obj));
    }

    public g f(BigInteger bigInteger, BigInteger bigInteger2) {
        return g(bigInteger, bigInteger2, false);
    }

    public g g(BigInteger bigInteger, BigInteger bigInteger2, boolean z7) {
        return h(m(bigInteger), m(bigInteger2), z7);
    }

    /* INFO: Access modifiers changed from: protected */
    public abstract g h(e eVar, e eVar2, boolean z7);

    public int hashCode() {
        return (s().hashCode() ^ v6.d.a(n().t().hashCode(), 8)) ^ v6.d.a(o().t().hashCode(), 16);
    }

    /* INFO: Access modifiers changed from: protected */
    public abstract g i(e eVar, e eVar2, e[] eVarArr, boolean z7);

    public g j(byte[] bArr) {
        g gVar;
        int t8 = (t() + 7) / 8;
        boolean z7 = false;
        byte b8 = bArr[0];
        if (b8 != 0) {
            if (b8 == 2 || b8 == 3) {
                if (bArr.length == t8 + 1) {
                    gVar = k(b8 & 1, v6.b.d(bArr, 1, t8));
                    if (!gVar.A()) {
                        throw new IllegalArgumentException("Invalid point");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
            } else if (b8 != 4) {
                if (b8 != 6 && b8 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b8, 16));
                } else if (bArr.length == (t8 * 2) + 1) {
                    BigInteger d8 = v6.b.d(bArr, 1, t8);
                    BigInteger d9 = v6.b.d(bArr, t8 + 1, t8);
                    boolean testBit = d9.testBit(0);
                    if (b8 == 7) {
                        z7 = true;
                    }
                    if (testBit == z7) {
                        gVar = E(d8, d9);
                    } else {
                        throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                    }
                } else {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
            } else if (bArr.length == (t8 * 2) + 1) {
                gVar = E(v6.b.d(bArr, 1, t8), v6.b.d(bArr, t8 + 1, t8));
            } else {
                throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
            }
        } else if (bArr.length == 1) {
            gVar = u();
        } else {
            throw new IllegalArgumentException("Incorrect length for infinity encoding");
        }
        if (b8 == 0 || !gVar.t()) {
            return gVar;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    protected abstract g k(int i8, BigInteger bigInteger);

    public boolean l(d dVar) {
        return this == dVar || (dVar != null && s().equals(dVar.s()) && n().t().equals(dVar.n().t()) && o().t().equals(dVar.o().t()));
    }

    public abstract e m(BigInteger bigInteger);

    public e n() {
        return this.f11503b;
    }

    public e o() {
        return this.f11504c;
    }

    public BigInteger p() {
        return this.f11506e;
    }

    public int q() {
        return this.f11507f;
    }

    public d6.a r() {
        return this.f11508g;
    }

    public e6.a s() {
        return this.f11502a;
    }

    public abstract int t();

    public abstract g u();

    public synchronized f v() {
        if (this.f11509h == null) {
            this.f11509h = e();
        }
        return this.f11509h;
    }

    public BigInteger w() {
        return this.f11505d;
    }

    public n x(g gVar, String str) {
        n nVar;
        a(gVar);
        synchronized (gVar) {
            Hashtable hashtable = gVar.f11536f;
            nVar = hashtable == null ? null : (n) hashtable.get(str);
        }
        return nVar;
    }

    public g y(g gVar) {
        if (this == gVar.i()) {
            return gVar;
        }
        if (gVar.t()) {
            return u();
        }
        g y7 = gVar.y();
        return F(y7.q().t(), y7.r().t(), y7.f11535e);
    }

    public abstract boolean z(BigInteger bigInteger);
}
