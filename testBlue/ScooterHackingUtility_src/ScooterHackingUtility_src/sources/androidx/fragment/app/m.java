package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.n;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f2462a = new CopyOnWriteArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final n f2463b;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final n.l f2464a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f2465b;

        a(n.l lVar, boolean z7) {
            this.f2464a = lVar;
            this.f2465b = z7;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public m(n nVar) {
        this.f2463b = nVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a(Fragment fragment, Bundle bundle, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().a(fragment, bundle, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.a(this.f2463b, fragment, bundle);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(Fragment fragment, boolean z7) {
        Context i8 = this.f2463b.u0().i();
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().b(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.b(this.f2463b, fragment, i8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(Fragment fragment, Bundle bundle, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().c(fragment, bundle, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.c(this.f2463b, fragment, bundle);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().d(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.d(this.f2463b, fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().e(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.e(this.f2463b, fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().f(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.f(this.f2463b, fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void g(Fragment fragment, boolean z7) {
        Context i8 = this.f2463b.u0().i();
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().g(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.g(this.f2463b, fragment, i8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void h(Fragment fragment, Bundle bundle, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().h(fragment, bundle, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.h(this.f2463b, fragment, bundle);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().i(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.i(this.f2463b, fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j(Fragment fragment, Bundle bundle, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().j(fragment, bundle, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.j(this.f2463b, fragment, bundle);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().k(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.k(this.f2463b, fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void l(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().l(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.l(this.f2463b, fragment);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void m(Fragment fragment, View view, Bundle bundle, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().m(fragment, view, bundle, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.m(this.f2463b, fragment, view, bundle);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void n(Fragment fragment, boolean z7) {
        Fragment x02 = this.f2463b.x0();
        if (x02 != null) {
            x02.F().w0().n(fragment, true);
        }
        Iterator<a> it = this.f2462a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z7 || next.f2465b) {
                next.f2464a.n(this.f2463b, fragment);
            }
        }
    }

    public void o(n.l lVar, boolean z7) {
        this.f2462a.add(new a(lVar, z7));
    }

    public void p(n.l lVar) {
        synchronized (this.f2462a) {
            int i8 = 0;
            int size = this.f2462a.size();
            while (true) {
                if (i8 >= size) {
                    break;
                } else if (this.f2462a.get(i8).f2464a == lVar) {
                    this.f2462a.remove(i8);
                    break;
                } else {
                    i8++;
                }
            }
        }
    }
}
