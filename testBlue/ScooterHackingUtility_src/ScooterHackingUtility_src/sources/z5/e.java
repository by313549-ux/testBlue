package z5;

import f6.m;
import java.math.BigInteger;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class e implements c {

    /* loaded from: classes.dex */
    public static class a extends e {

        /* renamed from: g  reason: collision with root package name */
        private int f11523g;

        /* renamed from: h  reason: collision with root package name */
        private int f11524h;

        /* renamed from: i  reason: collision with root package name */
        private int[] f11525i;

        /* renamed from: j  reason: collision with root package name */
        private m f11526j;

        public a(int i8, int i9, int i10, int i11, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i8) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i10 == 0 && i11 == 0) {
                this.f11523g = 2;
                this.f11525i = new int[]{i9};
            } else if (i10 >= i11) {
                throw new IllegalArgumentException("k2 must be smaller than k3");
            } else if (i10 > 0) {
                this.f11523g = 3;
                this.f11525i = new int[]{i9, i10, i11};
            } else {
                throw new IllegalArgumentException("k2 must be larger than 0");
            }
            this.f11524h = i8;
            this.f11526j = new m(bigInteger);
        }

        private a(int i8, int[] iArr, m mVar) {
            this.f11524h = i8;
            this.f11523g = iArr.length == 1 ? 2 : 3;
            this.f11525i = iArr;
            this.f11526j = mVar;
        }

        public static void u(e eVar, e eVar2) {
            if (!(eVar instanceof a) || !(eVar2 instanceof a)) {
                throw new IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            }
            a aVar = (a) eVar;
            a aVar2 = (a) eVar2;
            if (aVar.f11523g != aVar2.f11523g) {
                throw new IllegalArgumentException("One of the F2m field elements has incorrect representation");
            } else if (aVar.f11524h != aVar2.f11524h || !v6.a.c(aVar.f11525i, aVar2.f11525i)) {
                throw new IllegalArgumentException("Field elements are not elements of the same field F2m");
            }
        }

        @Override // z5.e
        public e a(e eVar) {
            m mVar = (m) this.f11526j.clone();
            mVar.f(((a) eVar).f11526j, 0);
            return new a(this.f11524h, this.f11525i, mVar);
        }

        @Override // z5.e
        public e b() {
            return new a(this.f11524h, this.f11525i, this.f11526j.d());
        }

        @Override // z5.e
        public int c() {
            return this.f11526j.k();
        }

        @Override // z5.e
        public e d(e eVar) {
            return j(eVar.g());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11524h == aVar.f11524h && this.f11523g == aVar.f11523g && v6.a.c(this.f11525i, aVar.f11525i) && this.f11526j.equals(aVar.f11526j);
        }

        @Override // z5.e
        public int f() {
            return this.f11524h;
        }

        @Override // z5.e
        public e g() {
            int i8 = this.f11524h;
            int[] iArr = this.f11525i;
            return new a(i8, iArr, this.f11526j.u(i8, iArr));
        }

        @Override // z5.e
        public boolean h() {
            return this.f11526j.s();
        }

        public int hashCode() {
            return (this.f11526j.hashCode() ^ this.f11524h) ^ v6.a.y(this.f11525i);
        }

        @Override // z5.e
        public boolean i() {
            return this.f11526j.t();
        }

        @Override // z5.e
        public e j(e eVar) {
            int i8 = this.f11524h;
            int[] iArr = this.f11525i;
            return new a(i8, iArr, this.f11526j.v(((a) eVar).f11526j, i8, iArr));
        }

        @Override // z5.e
        public e k(e eVar, e eVar2, e eVar3) {
            return l(eVar, eVar2, eVar3);
        }

        @Override // z5.e
        public e l(e eVar, e eVar2, e eVar3) {
            m mVar = this.f11526j;
            m mVar2 = ((a) eVar).f11526j;
            m mVar3 = ((a) eVar2).f11526j;
            m mVar4 = ((a) eVar3).f11526j;
            m y7 = mVar.y(mVar2, this.f11524h, this.f11525i);
            m y8 = mVar3.y(mVar4, this.f11524h, this.f11525i);
            if (y7 == mVar || y7 == mVar2) {
                y7 = (m) y7.clone();
            }
            y7.f(y8, 0);
            y7.A(this.f11524h, this.f11525i);
            return new a(this.f11524h, this.f11525i, y7);
        }

        @Override // z5.e
        public e m() {
            return this;
        }

        @Override // z5.e
        public e n() {
            return (this.f11526j.t() || this.f11526j.s()) ? this : q(this.f11524h - 1);
        }

        @Override // z5.e
        public e o() {
            int i8 = this.f11524h;
            int[] iArr = this.f11525i;
            return new a(i8, iArr, this.f11526j.w(i8, iArr));
        }

        @Override // z5.e
        public e p(e eVar, e eVar2) {
            m mVar = this.f11526j;
            m mVar2 = ((a) eVar).f11526j;
            m mVar3 = ((a) eVar2).f11526j;
            m K = mVar.K(this.f11524h, this.f11525i);
            m y7 = mVar2.y(mVar3, this.f11524h, this.f11525i);
            if (K == mVar) {
                K = (m) K.clone();
            }
            K.f(y7, 0);
            K.A(this.f11524h, this.f11525i);
            return new a(this.f11524h, this.f11525i, K);
        }

        @Override // z5.e
        public e q(int i8) {
            if (i8 < 1) {
                return this;
            }
            int i9 = this.f11524h;
            int[] iArr = this.f11525i;
            return new a(i9, iArr, this.f11526j.x(i8, i9, iArr));
        }

        @Override // z5.e
        public e r(e eVar) {
            return a(eVar);
        }

        @Override // z5.e
        public boolean s() {
            return this.f11526j.N();
        }

        @Override // z5.e
        public BigInteger t() {
            return this.f11526j.O();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends e {

        /* renamed from: g  reason: collision with root package name */
        BigInteger f11527g;

        /* renamed from: h  reason: collision with root package name */
        BigInteger f11528h;

        /* renamed from: i  reason: collision with root package name */
        BigInteger f11529i;

        public b(BigInteger bigInteger, BigInteger bigInteger2) {
            this(bigInteger, u(bigInteger), bigInteger2);
        }

        /* INFO: Access modifiers changed from: package-private */
        public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f11527g = bigInteger;
            this.f11528h = bigInteger2;
            this.f11529i = bigInteger3;
        }

        /* INFO: Access modifiers changed from: package-private */
        public static BigInteger u(BigInteger bigInteger) {
            int bitLength = bigInteger.bitLength();
            if (bitLength < 96 || bigInteger.shiftRight(bitLength - 64).longValue() != -1) {
                return null;
            }
            return c.f11497b.shiftLeft(bitLength).subtract(bigInteger);
        }

        private e v(e eVar) {
            if (eVar.o().equals(this)) {
                return eVar;
            }
            return null;
        }

        private BigInteger[] w(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int bitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigInteger4 = c.f11497b;
            BigInteger bigInteger5 = c.f11498c;
            BigInteger bigInteger6 = bigInteger;
            BigInteger bigInteger7 = bigInteger4;
            BigInteger bigInteger8 = bigInteger7;
            for (int i8 = bitLength - 1; i8 >= lowestSetBit + 1; i8--) {
                bigInteger4 = B(bigInteger4, bigInteger8);
                if (bigInteger3.testBit(i8)) {
                    bigInteger8 = B(bigInteger4, bigInteger2);
                    bigInteger7 = B(bigInteger7, bigInteger6);
                    bigInteger5 = C(bigInteger6.multiply(bigInteger5).subtract(bigInteger.multiply(bigInteger4)));
                    bigInteger6 = C(bigInteger6.multiply(bigInteger6).subtract(bigInteger8.shiftLeft(1)));
                } else {
                    bigInteger7 = C(bigInteger7.multiply(bigInteger5).subtract(bigInteger4));
                    bigInteger6 = C(bigInteger6.multiply(bigInteger5).subtract(bigInteger.multiply(bigInteger4)));
                    bigInteger5 = C(bigInteger5.multiply(bigInteger5).subtract(bigInteger4.shiftLeft(1)));
                    bigInteger8 = bigInteger4;
                }
            }
            BigInteger B = B(bigInteger4, bigInteger8);
            BigInteger B2 = B(B, bigInteger2);
            BigInteger C = C(bigInteger7.multiply(bigInteger5).subtract(B));
            BigInteger C2 = C(bigInteger6.multiply(bigInteger5).subtract(bigInteger.multiply(B)));
            BigInteger B3 = B(B, B2);
            for (int i9 = 1; i9 <= lowestSetBit; i9++) {
                C = B(C, C2);
                C2 = C(C2.multiply(C2).subtract(B3.shiftLeft(1)));
                B3 = B(B3, B3);
            }
            return new BigInteger[]{C, C2};
        }

        protected BigInteger A(BigInteger bigInteger) {
            int f8 = f();
            int i8 = (f8 + 31) >> 5;
            int[] n8 = m.n(f8, this.f11527g);
            int[] n9 = m.n(f8, bigInteger);
            int[] i9 = m.i(i8);
            f6.b.d(n8, n9, i9);
            return m.O(i8, i9);
        }

        protected BigInteger B(BigInteger bigInteger, BigInteger bigInteger2) {
            return C(bigInteger.multiply(bigInteger2));
        }

        protected BigInteger C(BigInteger bigInteger) {
            if (this.f11528h == null) {
                return bigInteger.mod(this.f11527g);
            }
            boolean z7 = bigInteger.signum() < 0;
            if (z7) {
                bigInteger = bigInteger.abs();
            }
            int bitLength = this.f11527g.bitLength();
            boolean equals = this.f11528h.equals(c.f11497b);
            while (bigInteger.bitLength() > bitLength + 1) {
                BigInteger shiftRight = bigInteger.shiftRight(bitLength);
                BigInteger subtract = bigInteger.subtract(shiftRight.shiftLeft(bitLength));
                if (!equals) {
                    shiftRight = shiftRight.multiply(this.f11528h);
                }
                bigInteger = shiftRight.add(subtract);
            }
            while (bigInteger.compareTo(this.f11527g) >= 0) {
                bigInteger = bigInteger.subtract(this.f11527g);
            }
            return (!z7 || bigInteger.signum() == 0) ? bigInteger : this.f11527g.subtract(bigInteger);
        }

        protected BigInteger D(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger subtract = bigInteger.subtract(bigInteger2);
            return subtract.signum() < 0 ? subtract.add(this.f11527g) : subtract;
        }

        @Override // z5.e
        public e a(e eVar) {
            return new b(this.f11527g, this.f11528h, x(this.f11529i, eVar.t()));
        }

        @Override // z5.e
        public e b() {
            BigInteger add = this.f11529i.add(c.f11497b);
            if (add.compareTo(this.f11527g) == 0) {
                add = c.f11496a;
            }
            return new b(this.f11527g, this.f11528h, add);
        }

        @Override // z5.e
        public e d(e eVar) {
            return new b(this.f11527g, this.f11528h, B(this.f11529i, A(eVar.t())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f11527g.equals(bVar.f11527g) && this.f11529i.equals(bVar.f11529i);
        }

        @Override // z5.e
        public int f() {
            return this.f11527g.bitLength();
        }

        @Override // z5.e
        public e g() {
            return new b(this.f11527g, this.f11528h, A(this.f11529i));
        }

        public int hashCode() {
            return this.f11527g.hashCode() ^ this.f11529i.hashCode();
        }

        @Override // z5.e
        public e j(e eVar) {
            return new b(this.f11527g, this.f11528h, B(this.f11529i, eVar.t()));
        }

        @Override // z5.e
        public e k(e eVar, e eVar2, e eVar3) {
            BigInteger bigInteger = this.f11529i;
            BigInteger t8 = eVar.t();
            BigInteger t9 = eVar2.t();
            BigInteger t10 = eVar3.t();
            return new b(this.f11527g, this.f11528h, C(bigInteger.multiply(t8).subtract(t9.multiply(t10))));
        }

        @Override // z5.e
        public e l(e eVar, e eVar2, e eVar3) {
            BigInteger bigInteger = this.f11529i;
            BigInteger t8 = eVar.t();
            BigInteger t9 = eVar2.t();
            BigInteger t10 = eVar3.t();
            return new b(this.f11527g, this.f11528h, C(bigInteger.multiply(t8).add(t9.multiply(t10))));
        }

        @Override // z5.e
        public e m() {
            if (this.f11529i.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f11527g;
            return new b(bigInteger, this.f11528h, bigInteger.subtract(this.f11529i));
        }

        @Override // z5.e
        public e n() {
            if (i() || h()) {
                return this;
            }
            if (!this.f11527g.testBit(0)) {
                throw new RuntimeException("not done yet");
            } else if (this.f11527g.testBit(1)) {
                BigInteger add = this.f11527g.shiftRight(2).add(c.f11497b);
                BigInteger bigInteger = this.f11527g;
                return v(new b(bigInteger, this.f11528h, this.f11529i.modPow(add, bigInteger)));
            } else if (this.f11527g.testBit(2)) {
                BigInteger modPow = this.f11529i.modPow(this.f11527g.shiftRight(3), this.f11527g);
                BigInteger B = B(modPow, this.f11529i);
                if (B(B, modPow).equals(c.f11497b)) {
                    return v(new b(this.f11527g, this.f11528h, B));
                }
                return v(new b(this.f11527g, this.f11528h, B(B, c.f11498c.modPow(this.f11527g.shiftRight(2), this.f11527g))));
            } else {
                BigInteger shiftRight = this.f11527g.shiftRight(1);
                BigInteger modPow2 = this.f11529i.modPow(shiftRight, this.f11527g);
                BigInteger bigInteger2 = c.f11497b;
                if (!modPow2.equals(bigInteger2)) {
                    return null;
                }
                BigInteger bigInteger3 = this.f11529i;
                BigInteger y7 = y(y(bigInteger3));
                BigInteger add2 = shiftRight.add(bigInteger2);
                BigInteger subtract = this.f11527g.subtract(bigInteger2);
                Random random = new Random();
                while (true) {
                    BigInteger bigInteger4 = new BigInteger(this.f11527g.bitLength(), random);
                    if (bigInteger4.compareTo(this.f11527g) < 0 && C(bigInteger4.multiply(bigInteger4).subtract(y7)).modPow(shiftRight, this.f11527g).equals(subtract)) {
                        BigInteger[] w7 = w(bigInteger4, bigInteger3, add2);
                        BigInteger bigInteger5 = w7[0];
                        BigInteger bigInteger6 = w7[1];
                        if (B(bigInteger6, bigInteger6).equals(y7)) {
                            return new b(this.f11527g, this.f11528h, z(bigInteger6));
                        }
                        if (!bigInteger5.equals(c.f11497b) && !bigInteger5.equals(subtract)) {
                            return null;
                        }
                    }
                }
            }
        }

        @Override // z5.e
        public e o() {
            BigInteger bigInteger = this.f11527g;
            BigInteger bigInteger2 = this.f11528h;
            BigInteger bigInteger3 = this.f11529i;
            return new b(bigInteger, bigInteger2, B(bigInteger3, bigInteger3));
        }

        @Override // z5.e
        public e p(e eVar, e eVar2) {
            BigInteger bigInteger = this.f11529i;
            BigInteger t8 = eVar.t();
            BigInteger t9 = eVar2.t();
            return new b(this.f11527g, this.f11528h, C(bigInteger.multiply(bigInteger).add(t8.multiply(t9))));
        }

        @Override // z5.e
        public e r(e eVar) {
            return new b(this.f11527g, this.f11528h, D(this.f11529i, eVar.t()));
        }

        @Override // z5.e
        public BigInteger t() {
            return this.f11529i;
        }

        protected BigInteger x(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger add = bigInteger.add(bigInteger2);
            return add.compareTo(this.f11527g) >= 0 ? add.subtract(this.f11527g) : add;
        }

        protected BigInteger y(BigInteger bigInteger) {
            BigInteger shiftLeft = bigInteger.shiftLeft(1);
            return shiftLeft.compareTo(this.f11527g) >= 0 ? shiftLeft.subtract(this.f11527g) : shiftLeft;
        }

        protected BigInteger z(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f11527g.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }
    }

    public abstract e a(e eVar);

    public abstract e b();

    public int c() {
        return t().bitLength();
    }

    public abstract e d(e eVar);

    public byte[] e() {
        return v6.b.a((f() + 7) / 8, t());
    }

    public abstract int f();

    public abstract e g();

    public boolean h() {
        return c() == 1;
    }

    public boolean i() {
        return t().signum() == 0;
    }

    public abstract e j(e eVar);

    public e k(e eVar, e eVar2, e eVar3) {
        return j(eVar).r(eVar2.j(eVar3));
    }

    public e l(e eVar, e eVar2, e eVar3) {
        return j(eVar).a(eVar2.j(eVar3));
    }

    public abstract e m();

    public abstract e n();

    public abstract e o();

    public e p(e eVar, e eVar2) {
        return o().a(eVar.j(eVar2));
    }

    public e q(int i8) {
        e eVar = this;
        for (int i9 = 0; i9 < i8; i9++) {
            eVar = eVar.o();
        }
        return eVar;
    }

    public abstract e r(e eVar);

    public boolean s() {
        return t().testBit(0);
    }

    public abstract BigInteger t();

    public String toString() {
        return t().toString(16);
    }
}
