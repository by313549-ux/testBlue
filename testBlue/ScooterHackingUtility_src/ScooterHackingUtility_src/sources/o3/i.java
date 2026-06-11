package o3;

import kotlinx.coroutines.internal.n;
import kotlinx.coroutines.internal.y;
import m3.k;
import m3.m0;

/* loaded from: classes.dex */
public final class i<E> extends r implements p<E> {

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f9013e;

    @Override // o3.r
    public void B() {
    }

    @Override // o3.r
    public y D(n.b bVar) {
        return k.f8275a;
    }

    /* renamed from: F */
    public i<E> b() {
        return this;
    }

    /* renamed from: G */
    public i<E> C() {
        return this;
    }

    public final Throwable H() {
        Throwable th = this.f9013e;
        return th != null ? th : new j("Channel was closed");
    }

    public final Throwable I() {
        Throwable th = this.f9013e;
        return th != null ? th : new k("Channel was closed");
    }

    @Override // o3.p
    public y g(E e8, n.b bVar) {
        return k.f8275a;
    }

    @Override // o3.p
    public void i(E e8) {
    }

    @Override // kotlinx.coroutines.internal.n
    public String toString() {
        return "Closed@" + m0.b(this) + '[' + this.f9013e + ']';
    }
}
