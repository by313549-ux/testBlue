package o3;

import f3.j;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.g0;
import kotlinx.coroutines.internal.t;
import kotlinx.coroutines.internal.y;
import m3.k;
import m3.l0;
import u2.r;

/* loaded from: classes.dex */
public class l<E> extends a<E> {

    /* renamed from: e  reason: collision with root package name */
    private final ReentrantLock f9014e = new ReentrantLock();

    /* renamed from: f  reason: collision with root package name */
    private Object f9015f = b.f8990a;

    public l(e3.l<? super E, r> lVar) {
        super(lVar);
    }

    private final g0 z(Object obj) {
        e3.l<E, r> lVar;
        Object obj2 = this.f9015f;
        g0 g0Var = null;
        if (!(obj2 == b.f8990a || (lVar = this.f8998c) == null)) {
            g0Var = t.d(lVar, obj2, null, 2, null);
        }
        this.f9015f = obj;
        return g0Var;
    }

    @Override // o3.c
    protected String d() {
        return "(value=" + this.f9015f + ')';
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // o3.c
    public Object j(E e8) {
        p<E> m8;
        y g8;
        ReentrantLock reentrantLock = this.f9014e;
        reentrantLock.lock();
        try {
            i<?> e9 = e();
            if (e9 != null) {
                return e9;
            }
            if (this.f9015f == b.f8990a) {
                do {
                    m8 = m();
                    if (m8 != null) {
                        if (m8 instanceof i) {
                            j.b(m8);
                            return m8;
                        }
                        j.b(m8);
                        g8 = m8.g(e8, null);
                    }
                } while (g8 == null);
                if (l0.a()) {
                    if (!(g8 == k.f8275a)) {
                        throw new AssertionError();
                    }
                }
                r rVar = r.f10475a;
                reentrantLock.unlock();
                j.b(m8);
                m8.i(e8);
                j.b(m8);
                return m8.b();
            }
            g0 z7 = z(e8);
            if (z7 == null) {
                return b.f8991b;
            }
            throw z7;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // o3.a
    public boolean r(n<? super E> nVar) {
        ReentrantLock reentrantLock = this.f9014e;
        reentrantLock.lock();
        try {
            return super.r(nVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // o3.a
    protected final boolean s() {
        return false;
    }

    @Override // o3.a
    protected final boolean t() {
        return this.f9015f == b.f8990a;
    }

    @Override // o3.a
    protected Object w() {
        ReentrantLock reentrantLock = this.f9014e;
        reentrantLock.lock();
        try {
            Object obj = this.f9015f;
            y yVar = b.f8990a;
            if (obj == yVar) {
                Object e8 = e();
                if (e8 == null) {
                    e8 = b.f8993d;
                }
                return e8;
            }
            this.f9015f = yVar;
            r rVar = r.f10475a;
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }
}
