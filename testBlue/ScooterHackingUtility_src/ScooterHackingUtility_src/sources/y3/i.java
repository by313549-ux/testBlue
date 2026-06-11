package y3;

import f3.j;
import java.util.LinkedHashSet;
import java.util.Set;
import t3.g0;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final Set<g0> f11260a = new LinkedHashSet();

    public final synchronized void a(g0 g0Var) {
        j.d(g0Var, "route");
        this.f11260a.remove(g0Var);
    }

    public final synchronized void b(g0 g0Var) {
        j.d(g0Var, "failedRoute");
        this.f11260a.add(g0Var);
    }

    public final synchronized boolean c(g0 g0Var) {
        j.d(g0Var, "route");
        return this.f11260a.contains(g0Var);
    }
}
