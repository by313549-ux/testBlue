package org.spongycastle.jcajce.provider.asymmetric.util;

import java.util.HashSet;
import java.util.Set;
import l4.n;
import v6.i;
import x4.b;

/* loaded from: classes.dex */
public class DESUtil {
    private static final Set<String> des;

    static {
        HashSet hashSet = new HashSet();
        des = hashSet;
        hashSet.add("DES");
        hashSet.add("DESEDE");
        hashSet.add(b.f11106e.q());
        n nVar = y4.b.Y;
        hashSet.add(nVar.q());
        hashSet.add(nVar.q());
        hashSet.add(y4.b.f11297f2.q());
    }

    public static boolean isDES(String str) {
        return des.contains(i.i(str));
    }

    public static void setOddParity(byte[] bArr) {
        for (int i8 = 0; i8 < bArr.length; i8++) {
            byte b8 = bArr[i8];
            bArr[i8] = (byte) (((((b8 >> 7) ^ ((((((b8 >> 1) ^ (b8 >> 2)) ^ (b8 >> 3)) ^ (b8 >> 4)) ^ (b8 >> 5)) ^ (b8 >> 6))) ^ 1) & 1) | (b8 & 254));
        }
    }
}
