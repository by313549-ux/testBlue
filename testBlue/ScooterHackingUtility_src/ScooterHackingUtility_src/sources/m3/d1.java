package m3;

import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: a  reason: collision with root package name */
    private static final y f8240a = new y("REMOVED_TASK");

    /* renamed from: b  reason: collision with root package name */
    private static final y f8241b = new y("CLOSED_EMPTY");

    public static final long c(long j8) {
        if (j8 <= 0) {
            return 0L;
        }
        if (j8 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j8;
    }
}
