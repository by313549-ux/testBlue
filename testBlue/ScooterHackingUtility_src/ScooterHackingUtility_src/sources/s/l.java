package s;

import java.util.List;
import r.d;
import r.e;
import r.h;
import s.f;
import s.p;

/* loaded from: classes.dex */
public class l extends p {

    /* renamed from: k  reason: collision with root package name */
    private static int[] f9826k = new int[2];

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9827a;

        static {
            int[] iArr = new int[p.b.values().length];
            f9827a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9827a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9827a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(e eVar) {
        super(eVar);
        this.f9861h.f9805e = f.a.LEFT;
        this.f9862i.f9805e = f.a.RIGHT;
        this.f9859f = 0;
    }

    private void q(int[] iArr, int i8, int i9, int i10, int i11, float f8, int i12) {
        int i13 = i9 - i8;
        int i14 = i11 - i10;
        if (i12 == -1) {
            int i15 = (int) ((i14 * f8) + 0.5f);
            int i16 = (int) ((i13 / f8) + 0.5f);
            if (i15 <= i13) {
                iArr[0] = i15;
                iArr[1] = i14;
            } else if (i16 <= i14) {
                iArr[0] = i13;
                iArr[1] = i16;
            }
        } else if (i12 == 0) {
            iArr[0] = (int) ((i14 * f8) + 0.5f);
            iArr[1] = i14;
        } else if (i12 == 1) {
            iArr[0] = i13;
            iArr[1] = (int) ((i13 * f8) + 0.5f);
        }
    }

    /* WARN: Code restructure failed: missing block: B:108:0x0299, code lost:
        if (r14 != 1) goto L_0x02ee;
     */
    @Override // s.p, s.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(s.d r17) {
        /*
            Method dump skipped, instructions count: 1041
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.l.a(s.d):void");
    }

    @Override // s.p
    void d() {
        d dVar;
        f fVar;
        int i8;
        f fVar2;
        f fVar3;
        d dVar2;
        List<d> list;
        f fVar4;
        int i9;
        f fVar5;
        f fVar6;
        int i10;
        f fVar7;
        f fVar8;
        e I;
        e I2;
        e eVar = this.f9855b;
        if (eVar.f9569a) {
            this.f9858e.d(eVar.U());
        }
        if (!this.f9858e.f9810j) {
            e.b y7 = this.f9855b.y();
            this.f9857d = y7;
            if (y7 != e.b.MATCH_CONSTRAINT) {
                e.b bVar = e.b.MATCH_PARENT;
                if (y7 == bVar && (I2 = this.f9855b.I()) != null && (I2.y() == e.b.FIXED || I2.y() == bVar)) {
                    int U = (I2.U() - this.f9855b.O.e()) - this.f9855b.Q.e();
                    b(this.f9861h, I2.f9577e.f9861h, this.f9855b.O.e());
                    b(this.f9862i, I2.f9577e.f9862i, -this.f9855b.Q.e());
                    this.f9858e.d(U);
                    return;
                } else if (this.f9857d == e.b.FIXED) {
                    this.f9858e.d(this.f9855b.U());
                }
            }
        } else {
            e.b bVar2 = this.f9857d;
            e.b bVar3 = e.b.MATCH_PARENT;
            if (bVar2 == bVar3 && (I = this.f9855b.I()) != null && (I.y() == e.b.FIXED || I.y() == bVar3)) {
                b(this.f9861h, I.f9577e.f9861h, this.f9855b.O.e());
                b(this.f9862i, I.f9577e.f9862i, -this.f9855b.Q.e());
                return;
            }
        }
        g gVar = this.f9858e;
        if (gVar.f9810j) {
            e eVar2 = this.f9855b;
            if (eVar2.f9569a) {
                d[] dVarArr = eVar2.W;
                if (dVarArr[0].f9554f == null || dVarArr[1].f9554f == null) {
                    if (dVarArr[0].f9554f != null) {
                        fVar8 = h(dVarArr[0]);
                        if (fVar8 != null) {
                            fVar7 = this.f9861h;
                            i10 = this.f9855b.W[0].e();
                        } else {
                            return;
                        }
                    } else if (dVarArr[1].f9554f != null) {
                        f h8 = h(dVarArr[1]);
                        if (h8 != null) {
                            b(this.f9862i, h8, -this.f9855b.W[1].e());
                            fVar6 = this.f9861h;
                            fVar5 = this.f9862i;
                            i9 = -this.f9858e.f9807g;
                            b(fVar6, fVar5, i9);
                            return;
                        }
                        return;
                    } else if (!(eVar2 instanceof h) && eVar2.I() != null && this.f9855b.m(d.b.CENTER).f9554f == null) {
                        fVar8 = this.f9855b.I().f9577e.f9861h;
                        fVar7 = this.f9861h;
                        i10 = this.f9855b.V();
                    } else {
                        return;
                    }
                    b(fVar7, fVar8, i10);
                    fVar6 = this.f9862i;
                    fVar5 = this.f9861h;
                    i9 = this.f9858e.f9807g;
                    b(fVar6, fVar5, i9);
                    return;
                } else if (eVar2.g0()) {
                    this.f9861h.f9806f = this.f9855b.W[0].e();
                    fVar = this.f9862i;
                    dVar = this.f9855b.W[1];
                    fVar.f9806f = -dVar.e();
                } else {
                    f h9 = h(this.f9855b.W[0]);
                    if (h9 != null) {
                        b(this.f9861h, h9, this.f9855b.W[0].e());
                    }
                    f h10 = h(this.f9855b.W[1]);
                    if (h10 != null) {
                        b(this.f9862i, h10, -this.f9855b.W[1].e());
                    }
                    this.f9861h.f9802b = true;
                    this.f9862i.f9802b = true;
                    return;
                }
            }
        }
        if (this.f9857d == e.b.MATCH_CONSTRAINT) {
            e eVar3 = this.f9855b;
            int i11 = eVar3.f9613w;
            if (i11 == 2) {
                e I3 = eVar3.I();
                if (I3 != null) {
                    g gVar2 = I3.f9579f.f9858e;
                    this.f9858e.f9812l.add(gVar2);
                    gVar2.f9811k.add(this.f9858e);
                    g gVar3 = this.f9858e;
                    gVar3.f9802b = true;
                    gVar3.f9811k.add(this.f9861h);
                    list = this.f9858e.f9811k;
                    dVar2 = this.f9862i;
                    list.add(dVar2);
                }
            } else if (i11 == 3) {
                if (eVar3.f9615x == 3) {
                    this.f9861h.f9801a = this;
                    this.f9862i.f9801a = this;
                    n nVar = eVar3.f9579f;
                    nVar.f9861h.f9801a = this;
                    nVar.f9862i.f9801a = this;
                    gVar.f9801a = this;
                    if (eVar3.i0()) {
                        this.f9858e.f9812l.add(this.f9855b.f9579f.f9858e);
                        this.f9855b.f9579f.f9858e.f9811k.add(this.f9858e);
                        n nVar2 = this.f9855b.f9579f;
                        nVar2.f9858e.f9801a = this;
                        this.f9858e.f9812l.add(nVar2.f9861h);
                        this.f9858e.f9812l.add(this.f9855b.f9579f.f9862i);
                        this.f9855b.f9579f.f9861h.f9811k.add(this.f9858e);
                        list = this.f9855b.f9579f.f9862i.f9811k;
                        dVar2 = this.f9858e;
                        list.add(dVar2);
                    } else if (this.f9855b.g0()) {
                        this.f9855b.f9579f.f9858e.f9812l.add(this.f9858e);
                        list = this.f9858e.f9811k;
                        dVar2 = this.f9855b.f9579f.f9858e;
                        list.add(dVar2);
                    } else {
                        fVar4 = this.f9855b.f9579f.f9858e;
                    }
                } else {
                    g gVar4 = eVar3.f9579f.f9858e;
                    gVar.f9812l.add(gVar4);
                    gVar4.f9811k.add(this.f9858e);
                    this.f9855b.f9579f.f9861h.f9811k.add(this.f9858e);
                    this.f9855b.f9579f.f9862i.f9811k.add(this.f9858e);
                    g gVar5 = this.f9858e;
                    gVar5.f9802b = true;
                    gVar5.f9811k.add(this.f9861h);
                    this.f9858e.f9811k.add(this.f9862i);
                    this.f9861h.f9812l.add(this.f9858e);
                    fVar4 = this.f9862i;
                }
                list = fVar4.f9812l;
                dVar2 = this.f9858e;
                list.add(dVar2);
            }
            fVar.f9806f = -dVar.e();
        }
        e eVar4 = this.f9855b;
        d[] dVarArr2 = eVar4.W;
        if (dVarArr2[0].f9554f == null || dVarArr2[1].f9554f == null) {
            if (dVarArr2[0].f9554f != null) {
                fVar3 = h(dVarArr2[0]);
                if (fVar3 != null) {
                    fVar2 = this.f9861h;
                    i8 = this.f9855b.W[0].e();
                } else {
                    return;
                }
            } else if (dVarArr2[1].f9554f != null) {
                f h11 = h(dVarArr2[1]);
                if (h11 != null) {
                    b(this.f9862i, h11, -this.f9855b.W[1].e());
                    c(this.f9861h, this.f9862i, -1, this.f9858e);
                    return;
                }
                return;
            } else if (!(eVar4 instanceof h) && eVar4.I() != null) {
                fVar3 = this.f9855b.I().f9577e.f9861h;
                fVar2 = this.f9861h;
                i8 = this.f9855b.V();
            } else {
                return;
            }
            b(fVar2, fVar3, i8);
            c(this.f9862i, this.f9861h, 1, this.f9858e);
        } else if (eVar4.g0()) {
            this.f9861h.f9806f = this.f9855b.W[0].e();
            fVar = this.f9862i;
            dVar = this.f9855b.W[1];
            fVar.f9806f = -dVar.e();
        } else {
            f h12 = h(this.f9855b.W[0]);
            f h13 = h(this.f9855b.W[1]);
            if (h12 != null) {
                h12.b(this);
            }
            if (h13 != null) {
                h13.b(this);
            }
            this.f9863j = p.b.CENTER;
        }
    }

    @Override // s.p
    public void e() {
        f fVar = this.f9861h;
        if (fVar.f9810j) {
            this.f9855b.j1(fVar.f9807g);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void f() {
        this.f9856c = null;
        this.f9861h.c();
        this.f9862i.c();
        this.f9858e.c();
        this.f9860g = false;
    }

    @Override // s.p
    boolean m() {
        return this.f9857d != e.b.MATCH_CONSTRAINT || this.f9855b.f9613w == 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f9860g = false;
        this.f9861h.c();
        this.f9861h.f9810j = false;
        this.f9862i.c();
        this.f9862i.f9810j = false;
        this.f9858e.f9810j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f9855b.r();
    }
}
