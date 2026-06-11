package c6;

import f6.l;
import f6.m;
import z5.c;
import z5.d;
import z5.e;
import z5.g;

/* loaded from: classes.dex */
public class v2 extends g.a {
    public v2(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    public v2(d dVar, e eVar, e eVar2, boolean z7) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) == (eVar2 != null ? false : true)) {
            this.f11535e = z7;
            return;
        }
        throw new IllegalArgumentException("Exactly one of the field elements is null");
    }

    /* INFO: Access modifiers changed from: package-private */
    public v2(d dVar, e eVar, e eVar2, e[] eVarArr, boolean z7) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f11535e = z7;
    }

    @Override // z5.g
    public g H() {
        long[] jArr;
        if (t()) {
            return this;
        }
        d i8 = i();
        r2 r2Var = (r2) this.f11532b;
        if (r2Var.i()) {
            return i8.u();
        }
        r2 r2Var2 = (r2) this.f11533c;
        r2 r2Var3 = (r2) this.f11534d[0];
        long[] a8 = l.a();
        long[] a9 = l.a();
        long[] p8 = r2Var3.h() ? null : q2.p(r2Var3.f4179g);
        long[] jArr2 = r2Var2.f4179g;
        if (p8 == null) {
            jArr = r2Var3.f4179g;
        } else {
            q2.n(jArr2, p8, a8);
            q2.t(r2Var3.f4179g, a9);
            jArr2 = a8;
            jArr = a9;
        }
        long[] a10 = l.a();
        q2.t(r2Var2.f4179g, a10);
        q2.d(jArr2, jArr, a10);
        if (l.f(a10)) {
            return new v2(i8, new r2(a10), u2.f4192l, this.f11535e);
        }
        long[] b8 = l.b();
        q2.m(a10, jArr2, b8);
        r2 r2Var4 = new r2(a8);
        q2.t(a10, r2Var4.f4179g);
        r2 r2Var5 = new r2(a10);
        if (p8 != null) {
            long[] jArr3 = r2Var5.f4179g;
            q2.l(jArr3, jArr, jArr3);
        }
        long[] jArr4 = r2Var.f4179g;
        if (p8 != null) {
            q2.n(jArr4, p8, a9);
            jArr4 = a9;
        }
        q2.u(jArr4, b8);
        q2.q(b8, a9);
        q2.d(r2Var4.f4179g, r2Var5.f4179g, a9);
        return new v2(i8, r2Var4, new r2(a9), new e[]{r2Var5}, this.f11535e);
    }

    @Override // z5.g
    public g I(g gVar) {
        if (t()) {
            return gVar;
        }
        if (gVar.t()) {
            return H();
        }
        d i8 = i();
        r2 r2Var = (r2) this.f11532b;
        if (r2Var.i()) {
            return gVar;
        }
        r2 r2Var2 = (r2) gVar.n();
        r2 r2Var3 = (r2) gVar.s(0);
        if (r2Var2.i() || !r2Var3.h()) {
            return H().a(gVar);
        }
        r2 r2Var4 = (r2) this.f11533c;
        r2 r2Var5 = (r2) this.f11534d[0];
        r2 r2Var6 = (r2) gVar.o();
        long[] a8 = l.a();
        long[] a9 = l.a();
        long[] a10 = l.a();
        long[] a11 = l.a();
        q2.t(r2Var.f4179g, a8);
        q2.t(r2Var4.f4179g, a9);
        q2.t(r2Var5.f4179g, a10);
        q2.l(r2Var4.f4179g, r2Var5.f4179g, a11);
        q2.d(a10, a9, a11);
        long[] p8 = q2.p(a10);
        q2.n(r2Var6.f4179g, p8, a10);
        q2.b(a10, a9, a10);
        long[] b8 = l.b();
        q2.m(a10, a11, b8);
        q2.o(a8, p8, b8);
        q2.q(b8, a10);
        q2.n(r2Var2.f4179g, p8, a8);
        q2.b(a8, a11, a9);
        q2.t(a9, a9);
        if (l.f(a9)) {
            return l.f(a10) ? gVar.H() : i8.u();
        }
        if (l.f(a10)) {
            return new v2(i8, new r2(a10), u2.f4192l, this.f11535e);
        }
        r2 r2Var7 = new r2();
        q2.t(a10, r2Var7.f4179g);
        long[] jArr = r2Var7.f4179g;
        q2.l(jArr, a8, jArr);
        r2 r2Var8 = new r2(a8);
        q2.l(a10, a9, r2Var8.f4179g);
        long[] jArr2 = r2Var8.f4179g;
        q2.n(jArr2, p8, jArr2);
        r2 r2Var9 = new r2(a9);
        q2.b(a10, a9, r2Var9.f4179g);
        long[] jArr3 = r2Var9.f4179g;
        q2.t(jArr3, jArr3);
        m.Q(18, b8);
        q2.m(r2Var9.f4179g, a11, b8);
        q2.f(r2Var6.f4179g, a11);
        q2.m(a11, r2Var8.f4179g, b8);
        q2.q(b8, r2Var9.f4179g);
        return new v2(i8, r2Var7, r2Var9, new e[]{r2Var8}, this.f11535e);
    }

    @Override // z5.g
    public g a(g gVar) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        r2 r2Var;
        r2 r2Var2;
        r2 r2Var3;
        if (t()) {
            return gVar;
        }
        if (gVar.t()) {
            return this;
        }
        d i8 = i();
        r2 r2Var4 = (r2) this.f11532b;
        r2 r2Var5 = (r2) gVar.n();
        if (r2Var4.i()) {
            return r2Var5.i() ? i8.u() : gVar.a(this);
        }
        r2 r2Var6 = (r2) this.f11533c;
        r2 r2Var7 = (r2) this.f11534d[0];
        r2 r2Var8 = (r2) gVar.o();
        r2 r2Var9 = (r2) gVar.s(0);
        long[] a8 = l.a();
        long[] a9 = l.a();
        long[] a10 = l.a();
        long[] a11 = l.a();
        long[] p8 = r2Var7.h() ? null : q2.p(r2Var7.f4179g);
        if (p8 == null) {
            jArr = r2Var5.f4179g;
            jArr2 = r2Var8.f4179g;
        } else {
            q2.n(r2Var5.f4179g, p8, a9);
            q2.n(r2Var8.f4179g, p8, a11);
            jArr = a9;
            jArr2 = a11;
        }
        long[] p9 = r2Var9.h() ? null : q2.p(r2Var9.f4179g);
        long[] jArr4 = r2Var4.f4179g;
        if (p9 == null) {
            jArr3 = r2Var6.f4179g;
        } else {
            q2.n(jArr4, p9, a8);
            q2.n(r2Var6.f4179g, p9, a10);
            jArr4 = a8;
            jArr3 = a10;
        }
        q2.b(jArr3, jArr2, a10);
        q2.b(jArr4, jArr, a11);
        if (l.f(a11)) {
            return l.f(a10) ? H() : i8.u();
        }
        if (r2Var5.i()) {
            g y7 = y();
            r2 r2Var10 = (r2) y7.q();
            e r8 = y7.r();
            e d8 = r8.a(r2Var8).d(r2Var10);
            r2Var2 = (r2) d8.o().a(d8).a(r2Var10).b();
            if (r2Var2.i()) {
                return new v2(i8, r2Var2, u2.f4192l, this.f11535e);
            }
            r2Var = (r2) d8.j(r2Var10.a(r2Var2)).a(r2Var2).a(r8).d(r2Var2).a(r2Var2);
            r2Var3 = (r2) i8.m(c.f11497b);
        } else {
            q2.t(a11, a11);
            long[] p10 = q2.p(a10);
            q2.n(jArr4, p10, a8);
            q2.n(jArr, p10, a9);
            r2 r2Var11 = new r2(a8);
            q2.l(a8, a9, r2Var11.f4179g);
            if (r2Var11.i()) {
                return new v2(i8, r2Var11, u2.f4192l, this.f11535e);
            }
            r2 r2Var12 = new r2(a10);
            q2.n(a11, p10, r2Var12.f4179g);
            if (p9 != null) {
                long[] jArr5 = r2Var12.f4179g;
                q2.n(jArr5, p9, jArr5);
            }
            long[] b8 = l.b();
            q2.b(a9, a11, a11);
            q2.u(a11, b8);
            q2.b(r2Var6.f4179g, r2Var7.f4179g, a11);
            q2.m(a11, r2Var12.f4179g, b8);
            r2 r2Var13 = new r2(a11);
            q2.q(b8, r2Var13.f4179g);
            if (p8 != null) {
                long[] jArr6 = r2Var12.f4179g;
                q2.n(jArr6, p8, jArr6);
            }
            r2Var2 = r2Var11;
            r2Var = r2Var13;
            r2Var3 = r2Var12;
        }
        return new v2(i8, r2Var2, r2Var, new e[]{r2Var3}, this.f11535e);
    }

    @Override // z5.g
    protected g d() {
        return new v2(null, f(), g());
    }

    @Override // z5.g
    protected boolean h() {
        e n8 = n();
        return !n8.i() && o().s() != n8.s();
    }

    @Override // z5.g
    public e r() {
        e eVar = this.f11532b;
        e eVar2 = this.f11533c;
        if (t() || eVar.i()) {
            return eVar2;
        }
        e j8 = eVar2.a(eVar).j(eVar);
        e eVar3 = this.f11534d[0];
        return !eVar3.h() ? j8.d(eVar3) : j8;
    }

    @Override // z5.g
    public g x() {
        if (t()) {
            return this;
        }
        e eVar = this.f11532b;
        if (eVar.i()) {
            return this;
        }
        e eVar2 = this.f11533c;
        e eVar3 = this.f11534d[0];
        return new v2(this.f11531a, eVar, eVar2.a(eVar3), new e[]{eVar3}, this.f11535e);
    }
}
