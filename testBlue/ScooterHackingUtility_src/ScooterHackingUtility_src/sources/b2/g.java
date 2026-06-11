package b2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class g extends j implements Iterable<j> {

    /* renamed from: a  reason: collision with root package name */
    private final List<j> f3628a = new ArrayList();

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof g) && ((g) obj).f3628a.equals(this.f3628a));
    }

    public void h(j jVar) {
        if (jVar == null) {
            jVar = l.f3629a;
        }
        this.f3628a.add(jVar);
    }

    public int hashCode() {
        return this.f3628a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<j> iterator() {
        return this.f3628a.iterator();
    }
}
