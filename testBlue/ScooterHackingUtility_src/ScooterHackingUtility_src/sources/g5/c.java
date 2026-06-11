package g5;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.spongycastle.crypto.params.DHParameters;
import v6.b;
import z5.t;

/* loaded from: classes.dex */
class c {

    /* renamed from: a  reason: collision with root package name */
    static final c f6721a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f6722b = BigInteger.valueOf(1);

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f6723c = BigInteger.valueOf(2);

    private c() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public BigInteger a(DHParameters dHParameters, SecureRandom secureRandom) {
        BigInteger c8;
        BigInteger bit;
        int l8 = dHParameters.getL();
        if (l8 != 0) {
            int i8 = l8 >>> 2;
            do {
                bit = new BigInteger(l8, secureRandom).setBit(l8 - 1);
            } while (t.e(bit) < i8);
            return bit;
        }
        BigInteger bigInteger = f6723c;
        int m8 = dHParameters.getM();
        BigInteger shiftLeft = m8 != 0 ? f6722b.shiftLeft(m8 - 1) : bigInteger;
        BigInteger q8 = dHParameters.getQ();
        if (q8 == null) {
            q8 = dHParameters.getP();
        }
        BigInteger subtract = q8.subtract(bigInteger);
        int bitLength = subtract.bitLength() >>> 2;
        do {
            c8 = b.c(shiftLeft, subtract, secureRandom);
        } while (t.e(c8) < bitLength);
        return c8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public BigInteger b(DHParameters dHParameters, BigInteger bigInteger) {
        return dHParameters.getG().modPow(bigInteger, dHParameters.getP());
    }
}
