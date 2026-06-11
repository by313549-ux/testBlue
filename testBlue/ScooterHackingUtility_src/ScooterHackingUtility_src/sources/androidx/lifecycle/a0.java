package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class a0 {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, y> f2686a = new HashMap<>();

    public final void a() {
        for (y yVar : this.f2686a.values()) {
            yVar.a();
        }
        this.f2686a.clear();
    }

    /* INFO: Access modifiers changed from: package-private */
    public final y b(String str) {
        return this.f2686a.get(str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public Set<String> c() {
        return new HashSet(this.f2686a.keySet());
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void d(String str, y yVar) {
        y put = this.f2686a.put(str, yVar);
        if (put != null) {
            put.d();
        }
    }
}
