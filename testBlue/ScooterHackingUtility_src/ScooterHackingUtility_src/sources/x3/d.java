package x3;

import f3.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import u2.r;
import u3.b;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f11082a;

    /* renamed from: b  reason: collision with root package name */
    private a f11083b;

    /* renamed from: c  reason: collision with root package name */
    private final List<a> f11084c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private boolean f11085d;

    /* renamed from: e  reason: collision with root package name */
    private final e f11086e;

    /* renamed from: f  reason: collision with root package name */
    private final String f11087f;

    public d(e eVar, String str) {
        j.d(eVar, "taskRunner");
        j.d(str, "name");
        this.f11086e = eVar;
        this.f11087f = str;
    }

    public static /* synthetic */ void j(d dVar, a aVar, long j8, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            j8 = 0;
        }
        dVar.i(aVar, j8);
    }

    public final void a() {
        if (!b.f10483h || !Thread.holdsLock(this)) {
            synchronized (this.f11086e) {
                if (b()) {
                    this.f11086e.h(this);
                }
                r rVar = r.f10475a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public final boolean b() {
        a aVar = this.f11083b;
        if (aVar != null) {
            j.b(aVar);
            if (aVar.a()) {
                this.f11085d = true;
            }
        }
        boolean z7 = false;
        for (int size = this.f11084c.size() - 1; size >= 0; size--) {
            if (this.f11084c.get(size).a()) {
                a aVar2 = this.f11084c.get(size);
                if (e.f11090j.a().isLoggable(Level.FINE)) {
                    b.a(aVar2, this, "canceled");
                }
                this.f11084c.remove(size);
                z7 = true;
            }
        }
        return z7;
    }

    public final a c() {
        return this.f11083b;
    }

    public final boolean d() {
        return this.f11085d;
    }

    public final List<a> e() {
        return this.f11084c;
    }

    public final String f() {
        return this.f11087f;
    }

    public final boolean g() {
        return this.f11082a;
    }

    public final e h() {
        return this.f11086e;
    }

    public final void i(a aVar, long j8) {
        j.d(aVar, "task");
        synchronized (this.f11086e) {
            if (!this.f11082a) {
                if (k(aVar, j8, false)) {
                    this.f11086e.h(this);
                }
                r rVar = r.f10475a;
            } else if (aVar.a()) {
                if (e.f11090j.a().isLoggable(Level.FINE)) {
                    b.a(aVar, this, "schedule canceled (queue is shutdown)");
                }
            } else {
                if (e.f11090j.a().isLoggable(Level.FINE)) {
                    b.a(aVar, this, "schedule failed (queue is shutdown)");
                }
                throw new RejectedExecutionException();
            }
        }
    }

    public final boolean k(a aVar, long j8, boolean z7) {
        StringBuilder sb;
        String str;
        j.d(aVar, "task");
        aVar.e(this);
        long a8 = this.f11086e.g().a();
        long j9 = a8 + j8;
        int indexOf = this.f11084c.indexOf(aVar);
        if (indexOf != -1) {
            if (aVar.c() <= j9) {
                if (e.f11090j.a().isLoggable(Level.FINE)) {
                    b.a(aVar, this, "already scheduled");
                }
                return false;
            }
            this.f11084c.remove(indexOf);
        }
        aVar.g(j9);
        if (e.f11090j.a().isLoggable(Level.FINE)) {
            if (z7) {
                sb = new StringBuilder();
                str = "run again after ";
            } else {
                sb = new StringBuilder();
                str = "scheduled after ";
            }
            sb.append(str);
            sb.append(b.b(j9 - a8));
            b.a(aVar, this, sb.toString());
        }
        Iterator<a> it = this.f11084c.iterator();
        int i8 = 0;
        while (true) {
            if (!it.hasNext()) {
                i8 = -1;
                break;
            }
            if (it.next().c() - a8 > j8) {
                break;
            }
            i8++;
        }
        if (i8 == -1) {
            i8 = this.f11084c.size();
        }
        this.f11084c.add(i8, aVar);
        return i8 == 0;
    }

    public final void l(a aVar) {
        this.f11083b = aVar;
    }

    public final void m(boolean z7) {
        this.f11085d = z7;
    }

    public final void n() {
        if (!b.f10483h || !Thread.holdsLock(this)) {
            synchronized (this.f11086e) {
                this.f11082a = true;
                if (b()) {
                    this.f11086e.h(this);
                }
                r rVar = r.f10475a;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread currentThread = Thread.currentThread();
        j.c(currentThread, "Thread.currentThread()");
        sb.append(currentThread.getName());
        sb.append(" MUST NOT hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    public String toString() {
        return this.f11087f;
    }
}
