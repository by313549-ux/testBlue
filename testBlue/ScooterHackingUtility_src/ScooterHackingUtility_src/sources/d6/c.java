package d6;

import java.math.BigInteger;
import z5.d;
import z5.h;
import z5.o;

/* loaded from: classes.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    protected final d f5805a;

    /* renamed from: b  reason: collision with root package name */
    protected final d f5806b;

    /* renamed from: c  reason: collision with root package name */
    protected final h f5807c;

    public c(d dVar, d dVar2) {
        this.f5805a = dVar;
        this.f5806b = dVar2;
        this.f5807c = new o(dVar.m(dVar2.b()));
    }

    @Override // d6.a
    public boolean a() {
        return true;
    }

    @Override // d6.b
    public BigInteger[] b(BigInteger bigInteger) {
        int c8 = this.f5806b.c();
        BigInteger d8 = d(bigInteger, this.f5806b.d(), c8);
        BigInteger d9 = d(bigInteger, this.f5806b.e(), c8);
        d dVar = this.f5806b;
        return new BigInteger[]{bigInteger.subtract(d8.multiply(dVar.f()).add(d9.multiply(dVar.h()))), d8.multiply(dVar.g()).add(d9.multiply(dVar.i())).negate()};
    }

    @Override // d6.a
    public h c() {
        return this.f5807c;
    }

    protected BigInteger d(BigInteger bigInteger, BigInteger bigInteger2, int i8) {
        boolean z7 = bigInteger2.signum() < 0;
        BigInteger multiply = bigInteger.multiply(bigInteger2.abs());
        boolean testBit = multiply.testBit(i8 - 1);
        BigInteger shiftRight = multiply.shiftRight(i8);
        if (testBit) {
            shiftRight = shiftRight.add(z5.c.f11497b);
        }
        return z7 ? shiftRight.negate() : shiftRight;
    }
}
