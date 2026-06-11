package kotlinx.coroutines.internal;

import l3.o;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class b0 {
    public static final int a(String str, int i8, int i9, int i10) {
        return (int) z.c(str, i8, i9, i10);
    }

    public static final long b(String str, long j8, long j9, long j10) {
        Long h8;
        String d8 = z.d(str);
        if (d8 == null) {
            return j8;
        }
        h8 = o.h(d8);
        if (h8 != null) {
            long longValue = h8.longValue();
            if (j9 <= longValue && j10 >= longValue) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j9 + ".." + j10 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + d8 + '\'').toString());
    }

    public static final boolean c(String str, boolean z7) {
        String d8 = z.d(str);
        return d8 != null ? Boolean.parseBoolean(d8) : z7;
    }

    public static /* synthetic */ int d(String str, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i9 = 1;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return z.b(str, i8, i9, i10);
    }

    public static /* synthetic */ long e(String str, long j8, long j9, long j10, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            j9 = 1;
        }
        if ((i8 & 8) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return z.c(str, j8, j9, j10);
    }
}
