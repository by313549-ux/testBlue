package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import e0.e;
import e0.f;
import n.d;
import n.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    final g<RecyclerView.e0, a> f3232a = new g<>();

    /* renamed from: b  reason: collision with root package name */
    final d<RecyclerView.e0> f3233b = new d<>();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: d  reason: collision with root package name */
        static e<a> f3234d = new f(20);

        /* renamed from: a  reason: collision with root package name */
        int f3235a;

        /* renamed from: b  reason: collision with root package name */
        RecyclerView.m.c f3236b;

        /* renamed from: c  reason: collision with root package name */
        RecyclerView.m.c f3237c;

        private a() {
        }

        static void a() {
            do {
            } while (f3234d.b() != null);
        }

        static a b() {
            a b8 = f3234d.b();
            return b8 == null ? new a() : b8;
        }

        static void c(a aVar) {
            aVar.f3235a = 0;
            aVar.f3236b = null;
            aVar.f3237c = null;
            f3234d.a(aVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a(RecyclerView.e0 e0Var);

        void b(RecyclerView.e0 e0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void c(RecyclerView.e0 e0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);

        void d(RecyclerView.e0 e0Var, RecyclerView.m.c cVar, RecyclerView.m.c cVar2);
    }

    private RecyclerView.m.c l(RecyclerView.e0 e0Var, int i8) {
        a m8;
        RecyclerView.m.c cVar;
        int f8 = this.f3232a.f(e0Var);
        if (f8 >= 0 && (m8 = this.f3232a.m(f8)) != null) {
            int i9 = m8.f3235a;
            if ((i9 & i8) != 0) {
                int i10 = (~i8) & i9;
                m8.f3235a = i10;
                if (i8 == 4) {
                    cVar = m8.f3236b;
                } else if (i8 == 8) {
                    cVar = m8.f3237c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i10 & 12) == 0) {
                    this.f3232a.k(f8);
                    a.c(m8);
                }
                return cVar;
            }
        }
        return null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void a(RecyclerView.e0 e0Var, RecyclerView.m.c cVar) {
        a aVar = this.f3232a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f3232a.put(e0Var, aVar);
        }
        aVar.f3235a |= 2;
        aVar.f3236b = cVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void b(RecyclerView.e0 e0Var) {
        a aVar = this.f3232a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f3232a.put(e0Var, aVar);
        }
        aVar.f3235a |= 1;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void c(long j8, RecyclerView.e0 e0Var) {
        this.f3233b.l(j8, e0Var);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(RecyclerView.e0 e0Var, RecyclerView.m.c cVar) {
        a aVar = this.f3232a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f3232a.put(e0Var, aVar);
        }
        aVar.f3237c = cVar;
        aVar.f3235a |= 8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(RecyclerView.e0 e0Var, RecyclerView.m.c cVar) {
        a aVar = this.f3232a.get(e0Var);
        if (aVar == null) {
            aVar = a.b();
            this.f3232a.put(e0Var, aVar);
        }
        aVar.f3236b = cVar;
        aVar.f3235a |= 4;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f3232a.clear();
        this.f3233b.b();
    }

    /* INFO: Access modifiers changed from: package-private */
    public RecyclerView.e0 g(long j8) {
        return this.f3233b.f(j8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean h(RecyclerView.e0 e0Var) {
        a aVar = this.f3232a.get(e0Var);
        return (aVar == null || (aVar.f3235a & 1) == 0) ? false : true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean i(RecyclerView.e0 e0Var) {
        a aVar = this.f3232a.get(e0Var);
        return (aVar == null || (aVar.f3235a & 4) == 0) ? false : true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void j() {
        a.a();
    }

    public void k(RecyclerView.e0 e0Var) {
        p(e0Var);
    }

    /* INFO: Access modifiers changed from: package-private */
    public RecyclerView.m.c m(RecyclerView.e0 e0Var) {
        return l(e0Var, 8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public RecyclerView.m.c n(RecyclerView.e0 e0Var) {
        return l(e0Var, 4);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void o(b bVar) {
        RecyclerView.m.c cVar;
        RecyclerView.m.c cVar2;
        for (int size = this.f3232a.size() - 1; size >= 0; size--) {
            RecyclerView.e0 i8 = this.f3232a.i(size);
            a k8 = this.f3232a.k(size);
            int i9 = k8.f3235a;
            if ((i9 & 3) != 3) {
                if ((i9 & 1) != 0) {
                    cVar = k8.f3236b;
                    if (cVar != null) {
                        cVar2 = k8.f3237c;
                    }
                } else {
                    if ((i9 & 14) != 14) {
                        if ((i9 & 12) == 12) {
                            bVar.d(i8, k8.f3236b, k8.f3237c);
                        } else if ((i9 & 4) != 0) {
                            cVar = k8.f3236b;
                            cVar2 = null;
                        } else if ((i9 & 8) == 0) {
                        }
                        a.c(k8);
                    }
                    bVar.b(i8, k8.f3236b, k8.f3237c);
                    a.c(k8);
                }
                bVar.c(i8, cVar, cVar2);
                a.c(k8);
            }
            bVar.a(i8);
            a.c(k8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void p(RecyclerView.e0 e0Var) {
        a aVar = this.f3232a.get(e0Var);
        if (aVar != null) {
            aVar.f3235a &= -2;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q(RecyclerView.e0 e0Var) {
        int o8 = this.f3233b.o() - 1;
        while (true) {
            if (o8 < 0) {
                break;
            } else if (e0Var == this.f3233b.p(o8)) {
                this.f3233b.n(o8);
                break;
            } else {
                o8--;
            }
        }
        a remove = this.f3232a.remove(e0Var);
        if (remove != null) {
            a.c(remove);
        }
    }
}
