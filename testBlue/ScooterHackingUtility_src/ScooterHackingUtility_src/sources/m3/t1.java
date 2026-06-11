package m3;

import kotlinx.coroutines.internal.y;

/* loaded from: classes.dex */
public final class t1 {

    /* renamed from: a  reason: collision with root package name */
    private static final y f8316a = new y("COMPLETING_ALREADY");

    /* renamed from: b  reason: collision with root package name */
    public static final y f8317b = new y("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c  reason: collision with root package name */
    private static final y f8318c = new y("COMPLETING_RETRY");

    /* renamed from: d  reason: collision with root package name */
    private static final y f8319d = new y("TOO_LATE_TO_CANCEL");

    /* renamed from: e  reason: collision with root package name */
    private static final y f8320e = new y("SEALED");

    /* renamed from: f  reason: collision with root package name */
    private static final y0 f8321f = new y0(false);

    /* renamed from: g  reason: collision with root package name */
    private static final y0 f8322g = new y0(true);

    public static final Object g(Object obj) {
        return obj instanceof g1 ? new h1((g1) obj) : obj;
    }

    public static final Object h(Object obj) {
        g1 g1Var;
        h1 h1Var = (h1) (!(obj instanceof h1) ? null : obj);
        return (h1Var == null || (g1Var = h1Var.f8252a) == null) ? obj : g1Var;
    }
}
