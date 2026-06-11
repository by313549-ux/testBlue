package org.spongycastle.crypto.ec;

import java.math.BigInteger;
import java.security.SecureRandom;
import z5.c;

/* loaded from: classes.dex */
class ECUtil {
    ECUtil() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public static BigInteger generateK(BigInteger bigInteger, SecureRandom secureRandom) {
        int bitLength = bigInteger.bitLength();
        while (true) {
            BigInteger bigInteger2 = new BigInteger(bitLength, secureRandom);
            if (!bigInteger2.equals(c.f11496a) && bigInteger2.compareTo(bigInteger) < 0) {
                return bigInteger2;
            }
        }
    }
}
