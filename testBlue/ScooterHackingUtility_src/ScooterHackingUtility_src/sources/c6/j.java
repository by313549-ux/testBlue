package c6;

import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class j extends g.b {
    public j(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public j(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public j(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f11535e = z7;
    }

    @Override // z5.g
    public g F() {
        return (t() || this.f11533c.i()) ? this : H().a(this);
    }

    @Override // z5.g
    public g H() {
        if (t()) {
            return this;
        }
        d i8 = i();
        i iVar = (i) this.f11533c;
        if (iVar.i()) {
            return i8.u();
        }
        i iVar2 = (i) this.f11532b;
        i iVar3 = (i) this.f11534d[0];
        int[] c8 = f6.d.c();
        int[] c9 = f6.d.c();
        int[] c10 = f6.d.c();
        h.i(iVar.f4138g, c10);
        int[] c11 = f6.d.c();
        h.i(c10, c11);
        boolean h8 = iVar3.h();
        int[] iArr = iVar3.f4138g;
        if (!h8) {
            h.i(iArr, c9);
            iArr = c9;
        }
        h.k(iVar2.f4138g, iArr, c8);
        h.a(iVar2.f4138g, iArr, c9);
        h.d(c9, c8, c9);
        h.h(f6.d.b(c9, c9, c9), c9);
        h.d(c10, iVar2.f4138g, c10);
        h.h(m.F(5, c10, 2, 0), c10);
        h.h(m.G(5, c11, 3, 0, c8), c8);
        i iVar4 = new i(c11);
        h.i(c9, iVar4.f4138g);
        int[] iArr2 = iVar4.f4138g;
        h.k(iArr2, c10, iArr2);
        int[] iArr3 = iVar4.f4138g;
        h.k(iArr3, c10, iArr3);
        i iVar5 = new i(c10);
        h.k(c10, iVar4.f4138g, iVar5.f4138g);
        int[] iArr4 = iVar5.f4138g;
        h.d(iArr4, c9, iArr4);
        int[] iArr5 = iVar5.f4138g;
        h.k(iArr5, c8, iArr5);
        i iVar6 = new i(c9);
        h.l(iVar.f4138g, iVar6.f4138g);
        if (!h8) {
            int[] iArr6 = iVar6.f4138g;
            h.d(iArr6, iVar3.f4138g, iArr6);
        }
        return new j(i8, iVar4, iVar5, new e[]{iVar6}, this.f11535e);
    }

    @Override // z5.g
    public g I(g gVar) {
        return this == gVar ? F() : t() ? gVar : gVar.t() ? H() : this.f11533c.i() ? gVar : H().a(gVar);
    }

    @Override // z5.g
    public g a(g gVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (t()) {
            return gVar;
        }
        if (gVar.t()) {
            return this;
        }
        if (this == gVar) {
            return H();
        }
        d i8 = i();
        i iVar = (i) this.f11532b;
        i iVar2 = (i) this.f11533c;
        i iVar3 = (i) gVar.q();
        i iVar4 = (i) gVar.r();
        i iVar5 = (i) this.f11534d[0];
        i iVar6 = (i) gVar.s(0);
        int[] d8 = f6.d.d();
        int[] c8 = f6.d.c();
        int[] c9 = f6.d.c();
        int[] c10 = f6.d.c();
        boolean h8 = iVar5.h();
        if (h8) {
            iArr2 = iVar3.f4138g;
            iArr = iVar4.f4138g;
        } else {
            h.i(iVar5.f4138g, c9);
            h.d(c9, iVar3.f4138g, c8);
            h.d(c9, iVar5.f4138g, c9);
            h.d(c9, iVar4.f4138g, c9);
            iArr2 = c8;
            iArr = c9;
        }
        boolean h9 = iVar6.h();
        if (h9) {
            iArr4 = iVar.f4138g;
            iArr3 = iVar2.f4138g;
        } else {
            h.i(iVar6.f4138g, c10);
            h.d(c10, iVar.f4138g, d8);
            h.d(c10, iVar6.f4138g, c10);
            h.d(c10, iVar2.f4138g, c10);
            iArr4 = d8;
            iArr3 = c10;
        }
        int[] c11 = f6.d.c();
        h.k(iArr4, iArr2, c11);
        h.k(iArr3, iArr, c8);
        if (f6.d.j(c11)) {
            return f6.d.j(c8) ? H() : i8.u();
        }
        h.i(c11, c9);
        int[] c12 = f6.d.c();
        h.d(c9, c11, c12);
        h.d(c9, iArr4, c9);
        h.f(c12, c12);
        f6.d.k(iArr3, c12, d8);
        h.h(f6.d.b(c9, c9, c12), c12);
        i iVar7 = new i(c10);
        h.i(c8, iVar7.f4138g);
        int[] iArr5 = iVar7.f4138g;
        h.k(iArr5, c12, iArr5);
        i iVar8 = new i(c12);
        h.k(c9, iVar7.f4138g, iVar8.f4138g);
        h.e(iVar8.f4138g, c8, d8);
        h.g(d8, iVar8.f4138g);
        i iVar9 = new i(c11);
        if (!h8) {
            int[] iArr6 = iVar9.f4138g;
            h.d(iArr6, iVar5.f4138g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = iVar9.f4138g;
            h.d(iArr7, iVar6.f4138g, iArr7);
        }
        return new j(i8, iVar7, iVar8, new e[]{iVar9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new j(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new j(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
