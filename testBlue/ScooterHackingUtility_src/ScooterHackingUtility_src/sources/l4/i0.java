package l4;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class i0 extends x {
    public i0(boolean z7, int i8, e eVar) {
        super(z7, i8, eVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        Enumeration enumeration;
        qVar.k(160, this.f7679a);
        qVar.c(128);
        if (!this.f7680c) {
            if (!this.f7681d) {
                e eVar = this.f7682e;
                if (eVar instanceof o) {
                    enumeration = eVar instanceof c0 ? ((c0) eVar).s() : new c0(((o) eVar).o()).s();
                } else if (eVar instanceof t) {
                    enumeration = ((t) eVar).p();
                } else if (eVar instanceof v) {
                    enumeration = ((v) eVar).q();
                } else {
                    throw new h("not implemented: " + this.f7682e.getClass().getName());
                }
                while (enumeration.hasMoreElements()) {
                    qVar.j((e) enumeration.nextElement());
                }
            } else {
                qVar.j(this.f7682e);
            }
        }
        qVar.c(0);
        qVar.c(0);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int b8;
        if (this.f7680c) {
            return w1.b(this.f7679a) + 1;
        }
        int h8 = this.f7682e.c().h();
        if (this.f7681d) {
            b8 = w1.b(this.f7679a) + w1.a(h8);
        } else {
            h8--;
            b8 = w1.b(this.f7679a);
        }
        return b8 + h8;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        if (this.f7680c || this.f7681d) {
            return true;
        }
        return this.f7682e.c().k().j();
    }
}
