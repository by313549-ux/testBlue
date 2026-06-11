package org.spongycastle.jcajce.provider.asymmetric.util;

/* loaded from: classes.dex */
public class PrimeCertaintyCalculator {
    private PrimeCertaintyCalculator() {
    }

    public static int getDefaultCertainty(int i8) {
        if (i8 <= 1024) {
            return 80;
        }
        return (((i8 - 1) / 1024) * 16) + 96;
    }
}
