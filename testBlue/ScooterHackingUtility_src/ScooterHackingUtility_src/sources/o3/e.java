package o3;

import e3.l;
import f3.j;
import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.y;
import m3.k;
import m3.l0;
import u2.i;
import u2.r;
import v2.g;

/* loaded from: classes.dex */
public class e<E> extends a<E> {

    /* renamed from: e  reason: collision with root package name */
    private final ReentrantLock f9001e;

    /* renamed from: f  reason: collision with root package name */
    private Object[] f9002f;

    /* renamed from: g  reason: collision with root package name */
    private int f9003g;

    /* renamed from: h  reason: collision with root package name */
    private final int f9004h;

    /* renamed from: i  reason: collision with root package name */
    private final f f9005i;
    private volatile /* synthetic */ int size;

    public e(int i8, f fVar, l<? super E, r> lVar) {
        super(lVar);
        this.f9004h = i8;
        this.f9005i = fVar;
        if (i8 < 1 ? false : true) {
            this.f9001e = new ReentrantLock();
            Object[] objArr = new Object[Math.min(i8, 8)];
            g.i(objArr, b.f8990a, 0, 0, 6, null);
            r rVar = r.f10475a;
            this.f9002f = objArr;
            this.size = 0;
            return;
        }
        throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + i8 + " was specified").toString());
    }

    private final void A(int i8) {
        Object[] objArr = this.f9002f;
        if (i8 >= objArr.length) {
            int min = Math.min(objArr.length * 2, this.f9004h);
            Object[] objArr2 = new Object[min];
            for (int i9 = 0; i9 < i8; i9++) {
                Object[] objArr3 = this.f9002f;
                objArr2[i9] = objArr3[(this.f9003g + i9) % objArr3.length];
            }
            g.h(objArr2, b.f8990a, i8, min);
            this.f9002f = objArr2;
            this.f9003g = 0;
        }
    }

    private final y B(int i8) {
        if (i8 < this.f9004h) {
            this.size = i8 + 1;
            return null;
        }
        int i9 = d.f9000a[this.f9005i.ordinal()];
        if (i9 == 1) {
            return b.f8992c;
        }
        if (i9 == 2) {
            return b.f8991b;
        }
        if (i9 == 3) {
            return null;
        }
        throw new i();
    }

    private final void z(int i8, E e8) {
        if (i8 < this.f9004h) {
            A(i8);
            Object[] objArr = this.f9002f;
            objArr[(this.f9003g + i8) % objArr.length] = e8;
            return;
        }
        if (l0.a()) {
            if (!(this.f9005i == f.DROP_OLDEST)) {
                throw new AssertionError();
            }
        }
        Object[] objArr2 = this.f9002f;
        int i9 = this.f9003g;
        objArr2[i9 % objArr2.length] = null;
        objArr2[(i8 + i9) % objArr2.length] = e8;
        this.f9003g = (i9 + 1) % objArr2.length;
    }

    @Override // o3.c
    protected String d() {
        return "(buffer:capacity=" + this.f9004h + ",size=" + this.size + ')';
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // o3.c
    public Object j(E e8) {
        p<E> m8;
        y g8;
        ReentrantLock reentrantLock = this.f9001e;
        reentrantLock.lock();
        try {
            int i8 = this.size;
            i<?> e9 = e();
            if (e9 != null) {
                return e9;
            }
            y B = B(i8);
            if (B != null) {
                return B;
            }
            if (i8 == 0) {
                do {
                    m8 = m();
                    if (m8 != null) {
                        if (m8 instanceof i) {
                            this.size = i8;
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
                this.size = i8;
                r rVar = r.f10475a;
                reentrantLock.unlock();
                j.b(m8);
                m8.i(e8);
                j.b(m8);
                return m8.b();
            }
            z(i8, e8);
            return b.f8991b;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // o3.a
    public boolean r(n<? super E> nVar) {
        ReentrantLock reentrantLock = this.f9001e;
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
        return this.size == 0;
    }

    @Override // o3.a
    protected Object w() {
        ReentrantLock reentrantLock = this.f9001e;
        reentrantLock.lock();
        try {
            int i8 = this.size;
            if (i8 == 0) {
                Object e8 = e();
                if (e8 == null) {
                    e8 = b.f8993d;
                }
                return e8;
            }
            Object[] objArr = this.f9002f;
            int i9 = this.f9003g;
            Object obj = objArr[i9];
            r rVar = null;
            objArr[i9] = null;
            this.size = i8 - 1;
            Object obj2 = b.f8993d;
            boolean z7 = false;
            if (i8 == this.f9004h) {
                rVar = null;
                while (true) {
                    r n8 = n();
                    if (n8 == null) {
                        break;
                    }
                    j.b(n8);
                    y D = n8.D(null);
                    if (D != null) {
                        if (l0.a()) {
                            if (D == k.f8275a) {
                                z7 = true;
                            }
                            if (!z7) {
                                throw new AssertionError();
                            }
                        }
                        j.b(n8);
                        obj2 = n8.C();
                        rVar = n8;
                        z7 = true;
                    } else {
                        j.b(n8);
                        n8.E();
                        rVar = n8;
                    }
                }
            }
            if (obj2 != b.f8993d && !(obj2 instanceof i)) {
                this.size = i8;
                Object[] objArr2 = this.f9002f;
                objArr2[(this.f9003g + i8) % objArr2.length] = obj2;
            }
            this.f9003g = (this.f9003g + 1) % this.f9002f.length;
            r rVar2 = r.f10475a;
            if (z7) {
                j.b(rVar);
                rVar.B();
            }
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }
}
