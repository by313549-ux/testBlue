package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class o<E> {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f7436a = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur;

    public o(boolean z7) {
        this._cur = new p(8, z7);
    }

    public final boolean a(E e8) {
        while (true) {
            p pVar = (p) this._cur;
            int a8 = pVar.a(e8);
            if (a8 == 0) {
                return true;
            }
            if (a8 == 1) {
                c.a(f7436a, this, pVar, pVar.i());
            } else if (a8 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            p pVar = (p) this._cur;
            if (!pVar.d()) {
                c.a(f7436a, this, pVar, pVar.i());
            } else {
                return;
            }
        }
    }

    public final int c() {
        return ((p) this._cur).f();
    }

    public final E d() {
        while (true) {
            p pVar = (p) this._cur;
            E e8 = (E) pVar.j();
            if (e8 != p.f7439g) {
                return e8;
            }
            c.a(f7436a, this, pVar, pVar.i());
        }
    }
}
