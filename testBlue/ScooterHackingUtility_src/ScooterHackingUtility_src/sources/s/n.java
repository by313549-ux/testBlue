package s;

import r.e;
import s.f;
import s.p;

/* loaded from: classes.dex */
public class n extends p {

    /* renamed from: k  reason: collision with root package name */
    public f f9836k;

    /* renamed from: l  reason: collision with root package name */
    g f9837l = null;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9838a;

        static {
            int[] iArr = new int[p.b.values().length];
            f9838a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9838a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9838a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f9836k = fVar;
        this.f9861h.f9805e = f.a.TOP;
        this.f9862i.f9805e = f.a.BOTTOM;
        fVar.f9805e = f.a.BASELINE;
        this.f9859f = 1;
    }

    @Override // s.p, s.d
    public void a(d dVar) {
        int i8;
        float f8;
        int i9 = a.f9838a[this.f9863j.ordinal()];
        if (i9 == 1) {
            p(dVar);
        } else if (i9 == 2) {
            o(dVar);
        } else if (i9 == 3) {
            e eVar = this.f9855b;
            n(dVar, eVar.P, eVar.R, 1);
            return;
        }
        g gVar = this.f9858e;
        if (gVar.f9803c && !gVar.f9810j && this.f9857d == e.b.MATCH_CONSTRAINT) {
            e eVar2 = this.f9855b;
            int i10 = eVar2.f9615x;
            if (i10 == 2) {
                e I = eVar2.I();
                if (I != null) {
                    g gVar2 = I.f9579f.f9858e;
                    if (gVar2.f9810j) {
                        i8 = (int) ((gVar2.f9807g * this.f9855b.E) + 0.5f);
                        this.f9858e.d(i8);
                    }
                }
            } else if (i10 == 3 && eVar2.f9577e.f9858e.f9810j) {
                int u8 = eVar2.u();
                if (u8 != -1) {
                    if (u8 == 0) {
                        e eVar3 = this.f9855b;
                        f8 = eVar3.f9577e.f9858e.f9807g * eVar3.t();
                        i8 = (int) (f8 + 0.5f);
                        this.f9858e.d(i8);
                    } else if (u8 != 1) {
                        i8 = 0;
                        this.f9858e.d(i8);
                    }
                }
                e eVar4 = this.f9855b;
                f8 = eVar4.f9577e.f9858e.f9807g / eVar4.t();
                i8 = (int) (f8 + 0.5f);
                this.f9858e.d(i8);
            }
        }
        f fVar = this.f9861h;
        if (fVar.f9803c) {
            f fVar2 = this.f9862i;
            if (fVar2.f9803c) {
                if (!fVar.f9810j || !fVar2.f9810j || !this.f9858e.f9810j) {
                    if (!this.f9858e.f9810j && this.f9857d == e.b.MATCH_CONSTRAINT) {
                        e eVar5 = this.f9855b;
                        if (eVar5.f9613w == 0 && !eVar5.i0()) {
                            int i11 = this.f9861h.f9812l.get(0).f9807g;
                            f fVar3 = this.f9861h;
                            int i12 = i11 + fVar3.f9806f;
                            int i13 = this.f9862i.f9812l.get(0).f9807g + this.f9862i.f9806f;
                            fVar3.d(i12);
                            this.f9862i.d(i13);
                            this.f9858e.d(i13 - i12);
                            return;
                        }
                    }
                    if (!this.f9858e.f9810j && this.f9857d == e.b.MATCH_CONSTRAINT && this.f9854a == 1 && this.f9861h.f9812l.size() > 0 && this.f9862i.f9812l.size() > 0) {
                        int i14 = (this.f9862i.f9812l.get(0).f9807g + this.f9862i.f9806f) - (this.f9861h.f9812l.get(0).f9807g + this.f9861h.f9806f);
                        g gVar3 = this.f9858e;
                        int i15 = gVar3.f9822m;
                        if (i14 < i15) {
                            gVar3.d(i14);
                        } else {
                            gVar3.d(i15);
                        }
                    }
                    if (this.f9858e.f9810j && this.f9861h.f9812l.size() > 0 && this.f9862i.f9812l.size() > 0) {
                        f fVar4 = this.f9861h.f9812l.get(0);
                        f fVar5 = this.f9862i.f9812l.get(0);
                        int i16 = fVar4.f9807g + this.f9861h.f9806f;
                        int i17 = fVar5.f9807g + this.f9862i.f9806f;
                        float P = this.f9855b.P();
                        if (fVar4 == fVar5) {
                            i16 = fVar4.f9807g;
                            i17 = fVar5.f9807g;
                            P = 0.5f;
                        }
                        this.f9861h.d((int) (i16 + 0.5f + (((i17 - i16) - this.f9858e.f9807g) * P)));
                        this.f9862i.d(this.f9861h.f9807g + this.f9858e.f9807g);
                    }
                }
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* WARN: Code restructure failed: missing block: B:109:0x02e7, code lost:
        if (r9.f9855b.X() != false) goto L_0x02e9;
     */
    /* WARN: Code restructure failed: missing block: B:110:0x02e9, code lost:
        r0 = r9.f9836k;
        r1 = r9.f9861h;
        r2 = r9.f9837l;
     */
    /* WARN: Code restructure failed: missing block: B:124:0x0342, code lost:
        if (r0.f9857d == r1) goto L_0x03ed;
     */
    /* WARN: Code restructure failed: missing block: B:130:0x0374, code lost:
        if (r9.f9855b.X() != false) goto L_0x02e9;
     */
    /* WARN: Code restructure failed: missing block: B:148:0x03eb, code lost:
        if (r0.f9857d == r1) goto L_0x03ed;
     */
    /* WARN: Code restructure failed: missing block: B:149:0x03ed, code lost:
        r0.f9858e.f9811k.add(r9.f9858e);
        r9.f9858e.f9812l.add(r9.f9855b.f9577e.f9858e);
        r9.f9858e.f9801a = r9;
     */
    /* WARN: Removed duplicated region for block: B:152:0x0411  */
    /* WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    @Override // s.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 1046
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.n.d():void");
    }

    @Override // s.p
    public void e() {
        f fVar = this.f9861h;
        if (fVar.f9810j) {
            this.f9855b.k1(fVar.f9807g);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public void f() {
        this.f9856c = null;
        this.f9861h.c();
        this.f9862i.c();
        this.f9836k.c();
        this.f9858e.c();
        this.f9860g = false;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // s.p
    public boolean m() {
        return this.f9857d != e.b.MATCH_CONSTRAINT || this.f9855b.f9615x == 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void q() {
        this.f9860g = false;
        this.f9861h.c();
        this.f9861h.f9810j = false;
        this.f9862i.c();
        this.f9862i.f9810j = false;
        this.f9836k.c();
        this.f9836k.f9810j = false;
        this.f9858e.f9810j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f9855b.r();
    }
}
