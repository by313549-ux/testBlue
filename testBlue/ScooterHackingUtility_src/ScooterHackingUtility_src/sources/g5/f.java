package g5;

import java.math.BigInteger;
import java.security.SecureRandom;
import v6.b;
import z5.t;

/* loaded from: classes.dex */
class f {

    /* renamed from: a  reason: collision with root package name */
    private static final BigInteger f6729a = BigInteger.valueOf(1);

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f6730b = BigInteger.valueOf(2);

    /* INFO: Access modifiers changed from: package-private */
    public static BigInteger[] a(int i8, int i9, SecureRandom secureRandom) {
        int i10 = i8 - 1;
        int i11 = i8 >>> 2;
        while (true) {
            BigInteger bigInteger = new BigInteger(i10, 2, secureRandom);
            BigInteger add = bigInteger.shiftLeft(1).add(f6729a);
            if (add.isProbablePrime(i9) && (i9 <= 2 || bigInteger.isProbablePrime(i9 - 2))) {
                if (t.e(add) >= i11) {
                    return new BigInteger[]{add, bigInteger};
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static BigInteger b(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger modPow;
        BigInteger subtract = bigInteger.subtract(f6730b);
        do {
            BigInteger bigInteger3 = f6730b;
            modPow = b.c(bigInteger3, subtract, secureRandom).modPow(bigInteger3, bigInteger);
        } while (modPow.equals(f6729a));
        return modPow;
    }
}
