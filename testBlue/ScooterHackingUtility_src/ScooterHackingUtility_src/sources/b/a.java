package b;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final Set<b> f3577a = new CopyOnWriteArraySet();

    /* renamed from: b  reason: collision with root package name */
    private volatile Context f3578b;

    public void a(b bVar) {
        if (this.f3578b != null) {
            bVar.a(this.f3578b);
        }
        this.f3577a.add(bVar);
    }

    public void b() {
        this.f3578b = null;
    }

    public void c(Context context) {
        this.f3578b = context;
        for (b bVar : this.f3577a) {
            bVar.a(context);
        }
    }
}
