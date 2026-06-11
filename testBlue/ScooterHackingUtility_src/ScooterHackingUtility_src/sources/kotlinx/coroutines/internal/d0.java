package kotlinx.coroutines.internal;

import f3.j;
import java.lang.Comparable;
import java.util.Arrays;
import kotlinx.coroutines.internal.e0;
import m3.l0;

/* loaded from: classes.dex */
public class d0<T extends e0 & Comparable<? super T>> {
    private volatile /* synthetic */ int _size = 0;

    /* renamed from: a  reason: collision with root package name */
    private T[] f7405a;

    private final T[] f() {
        T[] tArr = this.f7405a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new e0[4];
            this.f7405a = tArr2;
            return tArr2;
        } else if (c() < tArr.length) {
            return tArr;
        } else {
            Object[] copyOf = Arrays.copyOf(tArr, c() * 2);
            j.c(copyOf, "java.util.Arrays.copyOf(this, newSize)");
            T[] tArr3 = (T[]) ((e0[]) copyOf);
            this.f7405a = tArr3;
            return tArr3;
        }
    }

    private final void j(int i8) {
        this._size = i8;
    }

    private final void k(int i8) {
        while (true) {
            int i9 = (i8 * 2) + 1;
            if (i9 < c()) {
                T[] tArr = this.f7405a;
                j.b(tArr);
                int i10 = i9 + 1;
                if (i10 < c()) {
                    T t8 = tArr[i10];
                    j.b(t8);
                    T t9 = tArr[i9];
                    j.b(t9);
                    if (((Comparable) t8).compareTo(t9) < 0) {
                        i9 = i10;
                    }
                }
                T t10 = tArr[i8];
                j.b(t10);
                T t11 = tArr[i9];
                j.b(t11);
                if (((Comparable) t10).compareTo(t11) > 0) {
                    m(i8, i9);
                    i8 = i9;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void l(int i8) {
        while (i8 > 0) {
            T[] tArr = this.f7405a;
            j.b(tArr);
            int i9 = (i8 - 1) / 2;
            T t8 = tArr[i9];
            j.b(t8);
            T t9 = tArr[i8];
            j.b(t9);
            if (((Comparable) t8).compareTo(t9) > 0) {
                m(i8, i9);
                i8 = i9;
            } else {
                return;
            }
        }
    }

    private final void m(int i8, int i9) {
        T[] tArr = this.f7405a;
        j.b(tArr);
        T t8 = tArr[i9];
        j.b(t8);
        T t9 = tArr[i8];
        j.b(t9);
        tArr[i8] = t8;
        tArr[i9] = t9;
        t8.a(i8);
        t9.a(i9);
    }

    public final void a(T t8) {
        if (l0.a()) {
            if (!(t8.c() == null)) {
                throw new AssertionError();
            }
        }
        t8.b(this);
        T[] f8 = f();
        int c8 = c();
        j(c8 + 1);
        f8[c8] = t8;
        t8.a(c8);
        l(c8);
    }

    public final T b() {
        T[] tArr = this.f7405a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int c() {
        return this._size;
    }

    public final boolean d() {
        return c() == 0;
    }

    public final T e() {
        T b8;
        synchronized (this) {
            b8 = b();
        }
        return b8;
    }

    public final boolean g(T t8) {
        boolean z7;
        synchronized (this) {
            z7 = true;
            boolean z8 = false;
            if (t8.c() == null) {
                z7 = false;
            } else {
                int e8 = t8.e();
                if (l0.a()) {
                    if (e8 >= 0) {
                        z8 = true;
                    }
                    if (!z8) {
                        throw new AssertionError();
                    }
                }
                h(e8);
            }
        }
        return z7;
    }

    public final T h(int i8) {
        boolean z7 = false;
        if (l0.a()) {
            if (!(c() > 0)) {
                throw new AssertionError();
            }
        }
        T[] tArr = this.f7405a;
        j.b(tArr);
        j(c() - 1);
        if (i8 < c()) {
            m(i8, c());
            int i9 = (i8 - 1) / 2;
            if (i8 > 0) {
                T t8 = tArr[i8];
                j.b(t8);
                T t9 = tArr[i9];
                j.b(t9);
                if (((Comparable) t8).compareTo(t9) < 0) {
                    m(i8, i9);
                    l(i9);
                }
            }
            k(i8);
        }
        T t10 = tArr[c()];
        j.b(t10);
        if (l0.a()) {
            if (t10.c() == this) {
                z7 = true;
            }
            if (!z7) {
                throw new AssertionError();
            }
        }
        t10.b(null);
        t10.a(-1);
        tArr[c()] = null;
        return t10;
    }

    public final T i() {
        T h8;
        synchronized (this) {
            h8 = c() > 0 ? h(0) : null;
        }
        return h8;
    }
}
