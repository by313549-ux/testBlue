package x2;

import e3.p;
import f3.j;
import f3.k;
import java.io.Serializable;
import java.util.Objects;
import x2.g;

/* loaded from: classes.dex */
public final class c implements g, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final g f11069a;

    /* renamed from: c  reason: collision with root package name */
    private final g.b f11070c;

    /* loaded from: classes.dex */
    static final class a extends k implements p<String, g.b, String> {

        /* renamed from: c  reason: collision with root package name */
        public static final a f11071c = new a();

        a() {
            super(2);
        }

        /* renamed from: a */
        public final String k(String str, g.b bVar) {
            j.d(str, "acc");
            j.d(bVar, "element");
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public c(g gVar, g.b bVar) {
        j.d(gVar, "left");
        j.d(bVar, "element");
        this.f11069a = gVar;
        this.f11070c = bVar;
    }

    private final boolean c(g.b bVar) {
        return j.a(get(bVar.getKey()), bVar);
    }

    private final boolean d(c cVar) {
        while (c(cVar.f11070c)) {
            g gVar = cVar.f11069a;
            if (gVar instanceof c) {
                cVar = (c) gVar;
            } else {
                Objects.requireNonNull(gVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return c((g.b) gVar);
            }
        }
        return false;
    }

    private final int i() {
        int i8 = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.f11069a;
            if (!(gVar instanceof c)) {
                gVar = null;
            }
            cVar = (c) gVar;
            if (cVar == null) {
                return i8;
            }
            i8++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.i() != i() || !cVar.d(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // x2.g
    public <R> R fold(R r8, p<? super R, ? super g.b, ? extends R> pVar) {
        j.d(pVar, "operation");
        return (R) pVar.k((Object) this.f11069a.fold(r8, pVar), this.f11070c);
    }

    @Override // x2.g
    public <E extends g.b> E get(g.c<E> cVar) {
        j.d(cVar, "key");
        c cVar2 = this;
        while (true) {
            E e8 = (E) cVar2.f11070c.get(cVar);
            if (e8 != null) {
                return e8;
            }
            g gVar = cVar2.f11069a;
            if (!(gVar instanceof c)) {
                return (E) gVar.get(cVar);
            }
            cVar2 = (c) gVar;
        }
    }

    public int hashCode() {
        return this.f11069a.hashCode() + this.f11070c.hashCode();
    }

    @Override // x2.g
    public g minusKey(g.c<?> cVar) {
        j.d(cVar, "key");
        if (this.f11070c.get(cVar) != null) {
            return this.f11069a;
        }
        g minusKey = this.f11069a.minusKey(cVar);
        return minusKey == this.f11069a ? this : minusKey == h.f11074a ? this.f11070c : new c(minusKey, this.f11070c);
    }

    @Override // x2.g
    public g plus(g gVar) {
        j.d(gVar, "context");
        return g.a.a(this, gVar);
    }

    public String toString() {
        return "[" + ((String) fold("", a.f11071c)) + "]";
    }
}
