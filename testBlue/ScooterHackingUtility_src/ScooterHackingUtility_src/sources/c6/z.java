package c6;

import f6.f;
import f6.m;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class z extends g.b {
    public z(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public z(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public z(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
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
        y yVar = (y) this.f11533c;
        if (yVar.i()) {
            return i8.u();
        }
        y yVar2 = (y) this.f11532b;
        y yVar3 = (y) this.f11534d[0];
        int[] d8 = f.d();
        x.i(yVar.f4205g, d8);
        int[] d9 = f.d();
        x.i(d8, d9);
        int[] d10 = f.d();
        x.i(yVar2.f4205g, d10);
        x.h(f.b(d10, d10, d10), d10);
        x.d(d8, yVar2.f4205g, d8);
        x.h(m.F(7, d8, 2, 0), d8);
        int[] d11 = f.d();
        x.h(m.G(7, d9, 3, 0, d11), d11);
        y yVar4 = new y(d9);
        x.i(d10, yVar4.f4205g);
        int[] iArr = yVar4.f4205g;
        x.k(iArr, d8, iArr);
        int[] iArr2 = yVar4.f4205g;
        x.k(iArr2, d8, iArr2);
        y yVar5 = new y(d8);
        x.k(d8, yVar4.f4205g, yVar5.f4205g);
        int[] iArr3 = yVar5.f4205g;
        x.d(iArr3, d10, iArr3);
        int[] iArr4 = yVar5.f4205g;
        x.k(iArr4, d11, iArr4);
        y yVar6 = new y(d10);
        x.l(yVar.f4205g, yVar6.f4205g);
        if (!yVar3.h()) {
            int[] iArr5 = yVar6.f4205g;
            x.d(iArr5, yVar3.f4205g, iArr5);
        }
        return new z(i8, yVar4, yVar5, new e[]{yVar6}, this.f11535e);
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
        y yVar = (y) this.f11532b;
        y yVar2 = (y) this.f11533c;
        y yVar3 = (y) gVar.q();
        y yVar4 = (y) gVar.r();
        y yVar5 = (y) this.f11534d[0];
        y yVar6 = (y) gVar.s(0);
        int[] e8 = f.e();
        int[] d8 = f.d();
        int[] d9 = f.d();
        int[] d10 = f.d();
        boolean h8 = yVar5.h();
        if (h8) {
            iArr2 = yVar3.f4205g;
            iArr = yVar4.f4205g;
        } else {
            x.i(yVar5.f4205g, d9);
            x.d(d9, yVar3.f4205g, d8);
            x.d(d9, yVar5.f4205g, d9);
            x.d(d9, yVar4.f4205g, d9);
            iArr2 = d8;
            iArr = d9;
        }
        boolean h9 = yVar6.h();
        if (h9) {
            iArr4 = yVar.f4205g;
            iArr3 = yVar2.f4205g;
        } else {
            x.i(yVar6.f4205g, d10);
            x.d(d10, yVar.f4205g, e8);
            x.d(d10, yVar6.f4205g, d10);
            x.d(d10, yVar2.f4205g, d10);
            iArr4 = e8;
            iArr3 = d10;
        }
        int[] d11 = f.d();
        x.k(iArr4, iArr2, d11);
        x.k(iArr3, iArr, d8);
        if (f.k(d11)) {
            return f.k(d8) ? H() : i8.u();
        }
        x.i(d11, d9);
        int[] d12 = f.d();
        x.d(d9, d11, d12);
        x.d(d9, iArr4, d9);
        x.f(d12, d12);
        f.l(iArr3, d12, e8);
        x.h(f.b(d9, d9, d12), d12);
        y yVar7 = new y(d10);
        x.i(d8, yVar7.f4205g);
        int[] iArr5 = yVar7.f4205g;
        x.k(iArr5, d12, iArr5);
        y yVar8 = new y(d12);
        x.k(d9, yVar7.f4205g, yVar8.f4205g);
        x.e(yVar8.f4205g, d8, e8);
        x.g(e8, yVar8.f4205g);
        y yVar9 = new y(d11);
        if (!h8) {
            int[] iArr6 = yVar9.f4205g;
            x.d(iArr6, yVar5.f4205g, iArr6);
        }
        if (!h9) {
            int[] iArr7 = yVar9.f4205g;
            x.d(iArr7, yVar6.f4205g, iArr7);
        }
        return new z(i8, yVar7, yVar8, new e[]{yVar9}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new z(null, f(), g());
    }

    @Override // z5.g
    public g x() {
        return t() ? this : new z(this.f11531a, this.f11532b, this.f11533c.m(), this.f11534d, this.f11535e);
    }
}
