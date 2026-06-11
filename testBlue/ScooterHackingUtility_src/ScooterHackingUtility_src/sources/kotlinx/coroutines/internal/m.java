package kotlinx.coroutines.internal;

import java.util.Objects;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f7429a = new y("CONDITION_FALSE");

    /* renamed from: b  reason: collision with root package name */
    private static final Object f7430b = new y("LIST_EMPTY");

    public static final Object a() {
        return f7429a;
    }

    public static final n b(Object obj) {
        n nVar;
        v vVar = (v) (!(obj instanceof v) ? null : obj);
        if (vVar != null && (nVar = vVar.f7455a) != null) {
            return nVar;
        }
        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        return (n) obj;
    }
}
