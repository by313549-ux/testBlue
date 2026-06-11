package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f235a;

    /* renamed from: b  reason: collision with root package name */
    private CopyOnWriteArrayList<a> f236b = new CopyOnWriteArrayList<>();

    public b(boolean z7) {
        this.f235a = z7;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a(a aVar) {
        this.f236b.add(aVar);
    }

    public abstract void b();

    public final boolean c() {
        return this.f235a;
    }

    public final void d() {
        Iterator<a> it = this.f236b.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(a aVar) {
        this.f236b.remove(aVar);
    }

    public final void f(boolean z7) {
        this.f235a = z7;
    }
}
