package z5;

import java.math.BigInteger;

/* loaded from: classes.dex */
class p {

    /* renamed from: a  reason: collision with root package name */
    private final BigInteger f11550a;

    /* renamed from: b  reason: collision with root package name */
    private final int f11551b;

    public p(BigInteger bigInteger, int i8) {
        if (i8 >= 0) {
            this.f11550a = bigInteger;
            this.f11551b = i8;
            return;
        }
        throw new IllegalArgumentException("scale may not be negative");
    }

    private void c(p pVar) {
        if (this.f11551b != pVar.f11551b) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public p a(p pVar) {
        c(pVar);
        return new p(this.f11550a.add(pVar.f11550a), this.f11551b);
    }

    public p b(int i8) {
        if (i8 >= 0) {
            int i9 = this.f11551b;
            return i8 == i9 ? this : new p(this.f11550a.shiftLeft(i8 - i9), i8);
        }
        throw new IllegalArgumentException("scale may not be negative");
    }

    public int d(BigInteger bigInteger) {
        return this.f11550a.compareTo(bigInteger.shiftLeft(this.f11551b));
    }

    public BigInteger e() {
        return this.f11550a.shiftRight(this.f11551b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f11550a.equals(pVar.f11550a) && this.f11551b == pVar.f11551b;
    }

    public int f() {
        return this.f11551b;
    }

    public p g() {
        return new p(this.f11550a.negate(), this.f11551b);
    }

    public BigInteger h() {
        return a(new p(c.f11497b, 1).b(this.f11551b)).e();
    }

    public int hashCode() {
        return this.f11550a.hashCode() ^ this.f11551b;
    }

    public p i(BigInteger bigInteger) {
        return new p(this.f11550a.subtract(bigInteger.shiftLeft(this.f11551b)), this.f11551b);
    }

    public p j(p pVar) {
        return a(pVar.g());
    }

    public String toString() {
        if (this.f11551b == 0) {
            return this.f11550a.toString();
        }
        BigInteger e8 = e();
        BigInteger subtract = this.f11550a.subtract(e8.shiftLeft(this.f11551b));
        if (this.f11550a.signum() == -1) {
            subtract = c.f11497b.shiftLeft(this.f11551b).subtract(subtract);
        }
        if (e8.signum() == -1 && !subtract.equals(c.f11496a)) {
            e8 = e8.add(c.f11497b);
        }
        String bigInteger = e8.toString();
        char[] cArr = new char[this.f11551b];
        String bigInteger2 = subtract.toString(2);
        int length = bigInteger2.length();
        int i8 = this.f11551b - length;
        for (int i9 = 0; i9 < i8; i9++) {
            cArr[i9] = '0';
        }
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i8 + i10] = bigInteger2.charAt(i10);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(bigInteger);
        stringBuffer.append(".");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
