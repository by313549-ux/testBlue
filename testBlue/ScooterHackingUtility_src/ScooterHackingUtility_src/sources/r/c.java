package r;

import java.util.ArrayList;
import r.e;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected e f9527a;

    /* renamed from: b  reason: collision with root package name */
    protected e f9528b;

    /* renamed from: c  reason: collision with root package name */
    protected e f9529c;

    /* renamed from: d  reason: collision with root package name */
    protected e f9530d;

    /* renamed from: e  reason: collision with root package name */
    protected e f9531e;

    /* renamed from: f  reason: collision with root package name */
    protected e f9532f;

    /* renamed from: g  reason: collision with root package name */
    protected e f9533g;

    /* renamed from: h  reason: collision with root package name */
    protected ArrayList<e> f9534h;

    /* renamed from: i  reason: collision with root package name */
    protected int f9535i;

    /* renamed from: j  reason: collision with root package name */
    protected int f9536j;

    /* renamed from: k  reason: collision with root package name */
    protected float f9537k = 0.0f;

    /* renamed from: l  reason: collision with root package name */
    int f9538l;

    /* renamed from: m  reason: collision with root package name */
    int f9539m;

    /* renamed from: n  reason: collision with root package name */
    int f9540n;

    /* renamed from: o  reason: collision with root package name */
    boolean f9541o;

    /* renamed from: p  reason: collision with root package name */
    private int f9542p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f9543q;

    /* renamed from: r  reason: collision with root package name */
    protected boolean f9544r;

    /* renamed from: s  reason: collision with root package name */
    protected boolean f9545s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f9546t;

    /* renamed from: u  reason: collision with root package name */
    protected boolean f9547u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f9548v;

    public c(e eVar, int i8, boolean z7) {
        this.f9543q = false;
        this.f9527a = eVar;
        this.f9542p = i8;
        this.f9543q = z7;
    }

    private void b() {
        int i8 = this.f9542p * 2;
        e eVar = this.f9527a;
        boolean z7 = true;
        this.f9541o = true;
        e eVar2 = eVar;
        boolean z8 = false;
        while (!z8) {
            this.f9535i++;
            e[] eVarArr = eVar.E0;
            int i9 = this.f9542p;
            eVar = null;
            eVarArr[i9] = null;
            eVar.D0[i9] = null;
            if (eVar.T() != 8) {
                this.f9538l++;
                e.b s8 = eVar.s(this.f9542p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (s8 != bVar) {
                    this.f9539m += eVar.C(this.f9542p);
                }
                int e8 = this.f9539m + eVar.W[i8].e();
                this.f9539m = e8;
                int i10 = i8 + 1;
                this.f9539m = e8 + eVar.W[i10].e();
                int e9 = this.f9540n + eVar.W[i8].e();
                this.f9540n = e9;
                this.f9540n = e9 + eVar.W[i10].e();
                if (this.f9528b == null) {
                    this.f9528b = eVar;
                }
                this.f9530d = eVar;
                e.b[] bVarArr = eVar.Z;
                int i11 = this.f9542p;
                if (bVarArr[i11] == bVar) {
                    int[] iArr = eVar.f9617y;
                    if (iArr[i11] == 0 || iArr[i11] == 3 || iArr[i11] == 2) {
                        this.f9536j++;
                        float[] fArr = eVar.C0;
                        float f8 = fArr[i11];
                        if (f8 > 0.0f) {
                            this.f9537k += fArr[i11];
                        }
                        if (c(eVar, i11)) {
                            if (f8 < 0.0f) {
                                this.f9544r = true;
                            } else {
                                this.f9545s = true;
                            }
                            if (this.f9534h == null) {
                                this.f9534h = new ArrayList<>();
                            }
                            this.f9534h.add(eVar);
                        }
                        if (this.f9532f == null) {
                            this.f9532f = eVar;
                        }
                        e eVar3 = this.f9533g;
                        if (eVar3 != null) {
                            eVar3.D0[this.f9542p] = eVar;
                        }
                        this.f9533g = eVar;
                    }
                    if (this.f9542p != 0 ? !(eVar.f9615x == 0 && eVar.C == 0 && eVar.D == 0) : !(eVar.f9613w == 0 && eVar.f9619z == 0 && eVar.A == 0)) {
                        this.f9541o = false;
                    }
                    if (eVar.f9576d0 != 0.0f) {
                        this.f9541o = false;
                        this.f9547u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.E0[this.f9542p] = eVar;
            }
            d dVar = eVar.W[i8 + 1].f9554f;
            if (dVar != null) {
                e eVar4 = dVar.f9552d;
                d[] dVarArr = eVar4.W;
                if (dVarArr[i8].f9554f != null && dVarArr[i8].f9554f.f9552d == eVar) {
                    eVar = eVar4;
                }
            }
            if (eVar == null) {
                eVar = eVar;
                z8 = true;
            }
            eVar2 = eVar;
        }
        e eVar5 = this.f9528b;
        if (eVar5 != null) {
            this.f9539m -= eVar5.W[i8].e();
        }
        e eVar6 = this.f9530d;
        if (eVar6 != null) {
            this.f9539m -= eVar6.W[i8 + 1].e();
        }
        this.f9529c = eVar;
        if (this.f9542p != 0 || !this.f9543q) {
            this.f9531e = this.f9527a;
        } else {
            this.f9531e = eVar;
        }
        if (!this.f9545s || !this.f9544r) {
            z7 = false;
        }
        this.f9546t = z7;
    }

    private static boolean c(e eVar, int i8) {
        if (eVar.T() != 8 && eVar.Z[i8] == e.b.MATCH_CONSTRAINT) {
            int[] iArr = eVar.f9617y;
            if (iArr[i8] == 0 || iArr[i8] == 3) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        if (!this.f9548v) {
            b();
        }
        this.f9548v = true;
    }
}
