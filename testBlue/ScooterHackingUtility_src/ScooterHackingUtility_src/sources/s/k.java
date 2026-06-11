package s;

import r.a;
import r.e;
import s.f;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k extends p {
    public k(e eVar) {
        super(eVar);
    }

    private void q(f fVar) {
        this.f9861h.f9811k.add(fVar);
        fVar.f9812l.add(this.f9861h);
    }

    @Override // s.p, s.d
    public void a(d dVar) {
        a aVar = (a) this.f9855b;
        int s12 = aVar.s1();
        int i8 = 0;
        int i9 = -1;
        for (f fVar : this.f9861h.f9812l) {
            int i10 = fVar.f9807g;
            if (i9 == -1 || i10 < i9) {
                i9 = i10;
            }
            if (i8 < i10) {
                i8 = i10;
            }
        }
        if (s12 == 0 || s12 == 2) {
            this.f9861h.d(i9 + aVar.t1());
        } else {
            this.f9861h.d(i8 + aVar.t1());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void d() {
        p pVar;
        e eVar = this.f9855b;
        if (eVar instanceof a) {
            this.f9861h.f9802b = true;
            a aVar = (a) eVar;
            int s12 = aVar.s1();
            boolean r12 = aVar.r1();
            int i8 = 0;
            if (s12 == 0) {
                this.f9861h.f9805e = f.a.LEFT;
                while (i8 < aVar.L0) {
                    e eVar2 = aVar.K0[i8];
                    if (r12 || eVar2.T() != 8) {
                        f fVar = eVar2.f9577e.f9861h;
                        fVar.f9811k.add(this.f9861h);
                        this.f9861h.f9812l.add(fVar);
                    }
                    i8++;
                }
            } else if (s12 != 1) {
                if (s12 == 2) {
                    this.f9861h.f9805e = f.a.TOP;
                    while (i8 < aVar.L0) {
                        e eVar3 = aVar.K0[i8];
                        if (r12 || eVar3.T() != 8) {
                            f fVar2 = eVar3.f9579f.f9861h;
                            fVar2.f9811k.add(this.f9861h);
                            this.f9861h.f9812l.add(fVar2);
                        }
                        i8++;
                    }
                } else if (s12 == 3) {
                    this.f9861h.f9805e = f.a.BOTTOM;
                    while (i8 < aVar.L0) {
                        e eVar4 = aVar.K0[i8];
                        if (r12 || eVar4.T() != 8) {
                            f fVar3 = eVar4.f9579f.f9862i;
                            fVar3.f9811k.add(this.f9861h);
                            this.f9861h.f9812l.add(fVar3);
                        }
                        i8++;
                    }
                } else {
                    return;
                }
                q(this.f9855b.f9579f.f9861h);
                pVar = this.f9855b.f9579f;
                q(pVar.f9862i);
            } else {
                this.f9861h.f9805e = f.a.RIGHT;
                while (i8 < aVar.L0) {
                    e eVar5 = aVar.K0[i8];
                    if (r12 || eVar5.T() != 8) {
                        f fVar4 = eVar5.f9577e.f9862i;
                        fVar4.f9811k.add(this.f9861h);
                        this.f9861h.f9812l.add(fVar4);
                    }
                    i8++;
                }
            }
            q(this.f9855b.f9577e.f9861h);
            pVar = this.f9855b.f9577e;
            q(pVar.f9862i);
        }
    }

    @Override // s.p
    public void e() {
        e eVar = this.f9855b;
        if (eVar instanceof a) {
            int s12 = ((a) eVar).s1();
            if (s12 == 0 || s12 == 1) {
                this.f9855b.j1(this.f9861h.f9807g);
            } else {
                this.f9855b.k1(this.f9861h.f9807g);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void f() {
        this.f9856c = null;
        this.f9861h.c();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public boolean m() {
        return false;
    }
}
