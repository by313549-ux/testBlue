package b2;

import d2.h;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class m extends j {

    /* renamed from: a  reason: collision with root package name */
    private final h<String, j> f3630a = new h<>();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof m) && ((m) obj).f3630a.equals(this.f3630a));
    }

    public void h(String str, j jVar) {
        h<String, j> hVar = this.f3630a;
        if (jVar == null) {
            jVar = l.f3629a;
        }
        hVar.put(str, jVar);
    }

    public int hashCode() {
        return this.f3630a.hashCode();
    }

    public Set<Map.Entry<String, j>> i() {
        return this.f3630a.entrySet();
    }
}
