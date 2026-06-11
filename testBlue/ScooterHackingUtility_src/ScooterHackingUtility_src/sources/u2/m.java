package u2;

import e3.a;
import f3.h;
import f3.j;
import java.io.Serializable;

/* loaded from: classes.dex */
final class m<T> implements e<T>, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private a<? extends T> f10470a;

    /* renamed from: c  reason: collision with root package name */
    private volatile Object f10471c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f10472d;

    public m(a<? extends T> aVar, Object obj) {
        j.d(aVar, "initializer");
        this.f10470a = aVar;
        this.f10471c = p.f10474a;
        this.f10472d = obj == null ? this : obj;
    }

    public /* synthetic */ m(a aVar, Object obj, int i8, h hVar) {
        this(aVar, (i8 & 2) != 0 ? null : obj);
    }

    public boolean a() {
        return this.f10471c != p.f10474a;
    }

    @Override // u2.e
    public T getValue() {
        T t8;
        T t9 = (T) this.f10471c;
        p pVar = p.f10474a;
        if (t9 != pVar) {
            return t9;
        }
        synchronized (this.f10472d) {
            t8 = (T) this.f10471c;
            if (t8 == pVar) {
                a<? extends T> aVar = this.f10470a;
                j.b(aVar);
                t8 = (T) aVar.c();
                this.f10471c = t8;
                this.f10470a = null;
            }
        }
        return t8;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
