package e2;

import b2.e;
import b2.h;
import b2.i;
import b2.j;
import b2.p;
import b2.q;
import b2.v;
import b2.w;
import j2.c;

/* loaded from: classes.dex */
public final class l<T> extends v<T> {

    /* renamed from: a  reason: collision with root package name */
    private final q<T> f6339a;

    /* renamed from: b  reason: collision with root package name */
    private final i<T> f6340b;

    /* renamed from: c  reason: collision with root package name */
    final e f6341c;

    /* renamed from: d  reason: collision with root package name */
    private final i2.a<T> f6342d;

    /* renamed from: e  reason: collision with root package name */
    private final w f6343e;

    /* renamed from: f  reason: collision with root package name */
    private final l<T>.b f6344f = new b();

    /* renamed from: g  reason: collision with root package name */
    private volatile v<T> f6345g;

    /* loaded from: classes.dex */
    private final class b implements p, h {
        private b() {
        }
    }

    public l(q<T> qVar, i<T> iVar, e eVar, i2.a<T> aVar, w wVar) {
        this.f6339a = qVar;
        this.f6340b = iVar;
        this.f6341c = eVar;
        this.f6342d = aVar;
        this.f6343e = wVar;
    }

    private v<T> e() {
        v<T> vVar = this.f6345g;
        if (vVar != null) {
            return vVar;
        }
        v<T> l8 = this.f6341c.l(this.f6343e, this.f6342d);
        this.f6345g = l8;
        return l8;
    }

    @Override // b2.v
    public T b(j2.a aVar) {
        if (this.f6340b == null) {
            return e().b(aVar);
        }
        j a8 = d2.l.a(aVar);
        if (a8.e()) {
            return null;
        }
        return this.f6340b.a(a8, this.f6342d.e(), this.f6344f);
    }

    @Override // b2.v
    public void d(c cVar, T t8) {
        q<T> qVar = this.f6339a;
        if (qVar == null) {
            e().d(cVar, t8);
        } else if (t8 == null) {
            cVar.N();
        } else {
            d2.l.b(qVar.a(t8, this.f6342d.e(), this.f6344f), cVar);
        }
    }
}
