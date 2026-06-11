package l2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n2.f;
import n2.h;
import p2.b;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f7537a = new ArrayList();

    /* INFO: Access modifiers changed from: package-private */
    public final void a(b bVar) {
        this.f7537a.add(bVar);
    }

    public final List<h> b() {
        return e.f(this.f7537a);
    }

    public final void c(f fVar) {
        if (fVar != null) {
            for (b bVar : this.f7537a) {
                Collections.sort(bVar.f(), fVar);
            }
        }
    }
}
