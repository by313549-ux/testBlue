package s;

import r.e;
import r.g;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j extends p {
    public j(e eVar) {
        super(eVar);
        eVar.f9577e.f();
        eVar.f9579f.f();
        this.f9859f = ((g) eVar).p1();
    }

    private void q(f fVar) {
        this.f9861h.f9811k.add(fVar);
        fVar.f9812l.add(this.f9861h);
    }

    @Override // s.p, s.d
    public void a(d dVar) {
        f fVar = this.f9861h;
        if (fVar.f9803c && !fVar.f9810j) {
            this.f9861h.d((int) ((fVar.f9812l.get(0).f9807g * ((g) this.f9855b).s1()) + 0.5f));
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void d() {
        p pVar;
        f fVar;
        f fVar2;
        g gVar = (g) this.f9855b;
        int q12 = gVar.q1();
        int r12 = gVar.r1();
        gVar.s1();
        if (gVar.p1() == 1) {
            f fVar3 = this.f9861h;
            if (q12 != -1) {
                fVar3.f9812l.add(this.f9855b.f9570a0.f9577e.f9861h);
                this.f9855b.f9570a0.f9577e.f9861h.f9811k.add(this.f9861h);
                fVar2 = this.f9861h;
            } else if (r12 != -1) {
                fVar3.f9812l.add(this.f9855b.f9570a0.f9577e.f9862i);
                this.f9855b.f9570a0.f9577e.f9862i.f9811k.add(this.f9861h);
                fVar2 = this.f9861h;
                q12 = -r12;
            } else {
                fVar3.f9802b = true;
                fVar3.f9812l.add(this.f9855b.f9570a0.f9577e.f9862i);
                this.f9855b.f9570a0.f9577e.f9862i.f9811k.add(this.f9861h);
                q(this.f9855b.f9577e.f9861h);
                pVar = this.f9855b.f9577e;
            }
            fVar2.f9806f = q12;
            q(this.f9855b.f9577e.f9861h);
            pVar = this.f9855b.f9577e;
        } else {
            f fVar4 = this.f9861h;
            if (q12 != -1) {
                fVar4.f9812l.add(this.f9855b.f9570a0.f9579f.f9861h);
                this.f9855b.f9570a0.f9579f.f9861h.f9811k.add(this.f9861h);
                fVar = this.f9861h;
            } else if (r12 != -1) {
                fVar4.f9812l.add(this.f9855b.f9570a0.f9579f.f9862i);
                this.f9855b.f9570a0.f9579f.f9862i.f9811k.add(this.f9861h);
                fVar = this.f9861h;
                q12 = -r12;
            } else {
                fVar4.f9802b = true;
                fVar4.f9812l.add(this.f9855b.f9570a0.f9579f.f9862i);
                this.f9855b.f9570a0.f9579f.f9862i.f9811k.add(this.f9861h);
                q(this.f9855b.f9579f.f9861h);
                pVar = this.f9855b.f9579f;
            }
            fVar.f9806f = q12;
            q(this.f9855b.f9579f.f9861h);
            pVar = this.f9855b.f9579f;
        }
        q(pVar.f9862i);
    }

    @Override // s.p
    public void e() {
        if (((g) this.f9855b).p1() == 1) {
            this.f9855b.j1(this.f9861h.f9807g);
        } else {
            this.f9855b.k1(this.f9861h.f9807g);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void f() {
        this.f9861h.c();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public boolean m() {
        return false;
    }
}
