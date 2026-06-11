package u6;

import java.math.BigInteger;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final BigInteger f10520a = BigInteger.valueOf(0);

    /* renamed from: b  reason: collision with root package name */
    private static final BigInteger f10521b = BigInteger.valueOf(1);

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger f10522c = BigInteger.valueOf(2);

    /* renamed from: d  reason: collision with root package name */
    private static final BigInteger f10523d = BigInteger.valueOf(4);

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f10524e = {3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41};

    /* renamed from: f  reason: collision with root package name */
    private static SecureRandom f10525f = null;

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f10526g = {0, 1, 0, -1, 0, -1, 0, 1};

    public static int a(int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i8 < 0) {
            i8 = -i8;
        }
        int i9 = 0;
        while (i8 > 0) {
            i9++;
            i8 >>>= 8;
        }
        return i9;
    }
}
