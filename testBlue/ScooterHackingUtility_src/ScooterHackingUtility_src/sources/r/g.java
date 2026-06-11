package r;

import o.i;
import r.d;
import r.e;

/* loaded from: classes.dex */
public class g extends e {
    protected float K0 = -1.0f;
    protected int L0 = -1;
    protected int M0 = -1;
    protected boolean N0 = true;
    private d O0 = this.P;
    private int P0 = 0;
    private int Q0 = 0;
    private boolean R0;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9643a;

        static {
            int[] iArr = new int[d.b.values().length];
            f9643a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9643a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9643a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9643a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9643a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9643a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9643a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9643a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9643a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public g() {
        this.X.clear();
        this.X.add(this.O0);
        int length = this.W.length;
        for (int i8 = 0; i8 < length; i8++) {
            this.W[i8] = this.O0;
        }
    }

    @Override // r.e
    public void g(o.d dVar, boolean z7) {
        f fVar = (f) I();
        if (fVar != null) {
            d m8 = fVar.m(d.b.LEFT);
            d m9 = fVar.m(d.b.RIGHT);
            e eVar = this.f9570a0;
            boolean z8 = true;
            z8 = eVar != null && eVar.Z[0] == e.b.WRAP_CONTENT;
            if (this.P0 == 0) {
                m8 = fVar.m(d.b.TOP);
                m9 = fVar.m(d.b.BOTTOM);
                e eVar2 = this.f9570a0;
                if (eVar2 == null || eVar2.Z[1] != e.b.WRAP_CONTENT) {
                    z8 = false;
                }
            }
            if (this.R0 && this.O0.m()) {
                i q8 = dVar.q(this.O0);
                dVar.f(q8, this.O0.d());
                if (this.L0 != -1) {
                    if (z8) {
                        dVar.h(dVar.q(m9), q8, 0, 5);
                    }
                } else if (this.M0 != -1 && z8) {
                    i q9 = dVar.q(m9);
                    dVar.h(q8, dVar.q(m8), 0, 5);
                    dVar.h(q9, q8, 0, 5);
                }
                this.R0 = false;
            } else if (this.L0 != -1) {
                i q10 = dVar.q(this.O0);
                dVar.e(q10, dVar.q(m8), this.L0, 8);
                if (z8) {
                    dVar.h(dVar.q(m9), q10, 0, 5);
                }
            } else if (this.M0 != -1) {
                i q11 = dVar.q(this.O0);
                i q12 = dVar.q(m9);
                dVar.e(q11, q12, -this.M0, 8);
                if (z8) {
                    dVar.h(q11, dVar.q(m8), 0, 5);
                    dVar.h(q12, q11, 0, 5);
                }
            } else if (this.K0 != -1.0f) {
                dVar.d(o.d.s(dVar, dVar.q(this.O0), dVar.q(m9), this.K0));
            }
        }
    }

    @Override // r.e
    public boolean h() {
        return true;
    }

    @Override // r.e
    public boolean l0() {
        return this.R0;
    }

    @Override // r.e
    public d m(d.b bVar) {
        int i8 = a.f9643a[bVar.ordinal()];
        if (i8 == 1 || i8 == 2) {
            if (this.P0 == 1) {
                return this.O0;
            }
            return null;
        } else if ((i8 == 3 || i8 == 4) && this.P0 == 0) {
            return this.O0;
        } else {
            return null;
        }
    }

    @Override // r.e
    public boolean m0() {
        return this.R0;
    }

    @Override // r.e
    public void n1(o.d dVar, boolean z7) {
        if (I() != null) {
            int x7 = dVar.x(this.O0);
            if (this.P0 == 1) {
                j1(x7);
                k1(0);
                I0(I().v());
                h1(0);
                return;
            }
            j1(0);
            k1(x7);
            h1(I().U());
            I0(0);
        }
    }

    public d o1() {
        return this.O0;
    }

    public int p1() {
        return this.P0;
    }

    public int q1() {
        return this.L0;
    }

    public int r1() {
        return this.M0;
    }

    public float s1() {
        return this.K0;
    }

    public void t1(int i8) {
        this.O0.s(i8);
        this.R0 = true;
    }

    public void u1(int i8) {
        if (i8 > -1) {
            this.K0 = -1.0f;
            this.L0 = i8;
            this.M0 = -1;
        }
    }

    public void v1(int i8) {
        if (i8 > -1) {
            this.K0 = -1.0f;
            this.L0 = -1;
            this.M0 = i8;
        }
    }

    public void w1(float f8) {
        if (f8 > -1.0f) {
            this.K0 = f8;
            this.L0 = -1;
            this.M0 = -1;
        }
    }

    public void x1(int i8) {
        if (this.P0 != i8) {
            this.P0 = i8;
            this.X.clear();
            this.O0 = this.P0 == 1 ? this.O : this.P;
            this.X.add(this.O0);
            int length = this.W.length;
            for (int i9 = 0; i9 < length; i9++) {
                this.W[i9] = this.O0;
            }
        }
    }
}
