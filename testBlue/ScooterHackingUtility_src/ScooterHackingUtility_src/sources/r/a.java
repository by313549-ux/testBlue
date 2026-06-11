package r;

import o.d;
import o.i;
import r.d;
import r.e;

/* loaded from: classes.dex */
public class a extends i {
    private int M0 = 0;
    private boolean N0 = true;
    private int O0 = 0;
    boolean P0 = false;

    @Override // r.e
    public void g(d dVar, boolean z7) {
        Object[] objArr;
        boolean z8;
        i iVar;
        d dVar2;
        int i8;
        int i9;
        int i10;
        i iVar2;
        int i11;
        d[] dVarArr = this.W;
        dVarArr[0] = this.O;
        dVarArr[2] = this.P;
        dVarArr[1] = this.Q;
        dVarArr[3] = this.R;
        int i12 = 0;
        while (true) {
            objArr = this.W;
            if (i12 >= objArr.length) {
                break;
            }
            objArr[i12].f9557i = dVar.q(objArr[i12]);
            i12++;
        }
        int i13 = this.M0;
        if (i13 >= 0 && i13 < 4) {
            d dVar3 = objArr[i13];
            if (!this.P0) {
                q1();
            }
            if (this.P0) {
                this.P0 = false;
                int i14 = this.M0;
                if (i14 == 0 || i14 == 1) {
                    dVar.f(this.O.f9557i, this.f9580f0);
                    iVar2 = this.Q.f9557i;
                    i11 = this.f9580f0;
                } else if (i14 == 2 || i14 == 3) {
                    dVar.f(this.P.f9557i, this.f9582g0);
                    iVar2 = this.R.f9557i;
                    i11 = this.f9582g0;
                } else {
                    return;
                }
                dVar.f(iVar2, i11);
                return;
            }
            for (int i15 = 0; i15 < this.L0; i15++) {
                e eVar = this.K0[i15];
                if ((this.N0 || eVar.h()) && ((((i9 = this.M0) == 0 || i9 == 1) && eVar.y() == e.b.MATCH_CONSTRAINT && eVar.O.f9554f != null && eVar.Q.f9554f != null) || (((i10 = this.M0) == 2 || i10 == 3) && eVar.R() == e.b.MATCH_CONSTRAINT && eVar.P.f9554f != null && eVar.R.f9554f != null))) {
                    z8 = true;
                    break;
                }
            }
            z8 = false;
            boolean z9 = this.O.k() || this.Q.k();
            boolean z10 = this.P.k() || this.R.k();
            boolean z11 = !z8 && (((i8 = this.M0) == 0 && z9) || ((i8 == 2 && z10) || ((i8 == 1 && z9) || (i8 == 3 && z10))));
            int i16 = 5;
            if (!z11) {
                i16 = 4;
            }
            for (int i17 = 0; i17 < this.L0; i17++) {
                e eVar2 = this.K0[i17];
                if (this.N0 || eVar2.h()) {
                    i q8 = dVar.q(eVar2.W[this.M0]);
                    d[] dVarArr2 = eVar2.W;
                    int i18 = this.M0;
                    dVarArr2[i18].f9557i = q8;
                    int i19 = (dVarArr2[i18].f9554f == null || dVarArr2[i18].f9554f.f9552d != this) ? 0 : dVarArr2[i18].f9555g + 0;
                    if (i18 == 0 || i18 == 2) {
                        dVar.i(dVar3.f9557i, q8, this.O0 - i19, z8);
                    } else {
                        dVar.g(dVar3.f9557i, q8, this.O0 + i19, z8);
                    }
                    dVar.e(dVar3.f9557i, q8, this.O0 + i19, i16);
                }
            }
            int i20 = this.M0;
            if (i20 == 0) {
                dVar.e(this.Q.f9557i, this.O.f9557i, 0, 8);
                dVar.e(this.O.f9557i, this.f9570a0.Q.f9557i, 0, 4);
                iVar = this.O.f9557i;
                dVar2 = this.f9570a0.O;
            } else if (i20 == 1) {
                dVar.e(this.O.f9557i, this.Q.f9557i, 0, 8);
                dVar.e(this.O.f9557i, this.f9570a0.O.f9557i, 0, 4);
                iVar = this.O.f9557i;
                dVar2 = this.f9570a0.Q;
            } else if (i20 == 2) {
                dVar.e(this.R.f9557i, this.P.f9557i, 0, 8);
                dVar.e(this.P.f9557i, this.f9570a0.R.f9557i, 0, 4);
                iVar = this.P.f9557i;
                dVar2 = this.f9570a0.P;
            } else if (i20 == 3) {
                dVar.e(this.P.f9557i, this.R.f9557i, 0, 8);
                dVar.e(this.P.f9557i, this.f9570a0.P.f9557i, 0, 4);
                iVar = this.P.f9557i;
                dVar2 = this.f9570a0.R;
            } else {
                return;
            }
            dVar.e(iVar, dVar2.f9557i, 0, 0);
        }
    }

    @Override // r.e
    public boolean h() {
        return true;
    }

    @Override // r.e
    public boolean l0() {
        return this.P0;
    }

    @Override // r.e
    public boolean m0() {
        return this.P0;
    }

    public boolean q1() {
        int i8;
        d.b bVar;
        d.b bVar2;
        d.b bVar3;
        int i9;
        int i10;
        int i11 = 0;
        boolean z7 = true;
        while (true) {
            i8 = this.L0;
            if (i11 >= i8) {
                break;
            }
            e eVar = this.K0[i11];
            if ((this.N0 || eVar.h()) && ((((i9 = this.M0) == 0 || i9 == 1) && !eVar.l0()) || (((i10 = this.M0) == 2 || i10 == 3) && !eVar.m0()))) {
                z7 = false;
            }
            i11++;
        }
        if (!z7 || i8 <= 0) {
            return false;
        }
        int i12 = 0;
        boolean z8 = false;
        for (int i13 = 0; i13 < this.L0; i13++) {
            e eVar2 = this.K0[i13];
            if (this.N0 || eVar2.h()) {
                if (!z8) {
                    int i14 = this.M0;
                    if (i14 == 0) {
                        bVar3 = d.b.LEFT;
                    } else if (i14 == 1) {
                        bVar3 = d.b.RIGHT;
                    } else if (i14 == 2) {
                        bVar3 = d.b.TOP;
                    } else {
                        if (i14 == 3) {
                            bVar3 = d.b.BOTTOM;
                        }
                        z8 = true;
                    }
                    i12 = eVar2.m(bVar3).d();
                    z8 = true;
                }
                int i15 = this.M0;
                if (i15 == 0) {
                    bVar2 = d.b.LEFT;
                } else {
                    if (i15 == 1) {
                        bVar = d.b.RIGHT;
                    } else if (i15 == 2) {
                        bVar2 = d.b.TOP;
                    } else if (i15 == 3) {
                        bVar = d.b.BOTTOM;
                    }
                    i12 = Math.max(i12, eVar2.m(bVar).d());
                }
                i12 = Math.min(i12, eVar2.m(bVar2).d());
            }
        }
        int i16 = i12 + this.O0;
        int i17 = this.M0;
        if (i17 == 0 || i17 == 1) {
            C0(i16, i16);
        } else {
            F0(i16, i16);
        }
        this.P0 = true;
        return true;
    }

    public boolean r1() {
        return this.N0;
    }

    public int s1() {
        return this.M0;
    }

    public int t1() {
        return this.O0;
    }

    @Override // r.e
    public String toString() {
        String str = "[Barrier] " + r() + " {";
        for (int i8 = 0; i8 < this.L0; i8++) {
            e eVar = this.K0[i8];
            if (i8 > 0) {
                str = str + ", ";
            }
            str = str + eVar.r();
        }
        return str + "}";
    }

    public int u1() {
        int i8 = this.M0;
        if (i8 == 0 || i8 == 1) {
            return 0;
        }
        return (i8 == 2 || i8 == 3) ? 1 : -1;
    }

    /* INFO: Access modifiers changed from: protected */
    public void v1() {
        for (int i8 = 0; i8 < this.L0; i8++) {
            e eVar = this.K0[i8];
            if (this.N0 || eVar.h()) {
                int i9 = this.M0;
                if (i9 == 0 || i9 == 1) {
                    eVar.P0(0, true);
                } else if (i9 == 2 || i9 == 3) {
                    eVar.P0(1, true);
                }
            }
        }
    }

    public void w1(boolean z7) {
        this.N0 = z7;
    }

    public void x1(int i8) {
        this.M0 = i8;
    }

    public void y1(int i8) {
        this.O0 = i8;
    }
}
