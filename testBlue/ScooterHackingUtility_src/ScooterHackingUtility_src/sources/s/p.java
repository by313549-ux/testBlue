package s;

import r.d;
import r.e;

/* loaded from: classes.dex */
public abstract class p implements d {

    /* renamed from: a  reason: collision with root package name */
    public int f9854a;

    /* renamed from: b  reason: collision with root package name */
    e f9855b;

    /* renamed from: c  reason: collision with root package name */
    m f9856c;

    /* renamed from: d  reason: collision with root package name */
    protected e.b f9857d;

    /* renamed from: e  reason: collision with root package name */
    g f9858e = new g(this);

    /* renamed from: f  reason: collision with root package name */
    public int f9859f = 0;

    /* renamed from: g  reason: collision with root package name */
    boolean f9860g = false;

    /* renamed from: h  reason: collision with root package name */
    public f f9861h = new f(this);

    /* renamed from: i  reason: collision with root package name */
    public f f9862i = new f(this);

    /* renamed from: j  reason: collision with root package name */
    protected b f9863j = b.NONE;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9864a;

        static {
            int[] iArr = new int[d.b.values().length];
            f9864a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9864a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9864a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9864a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9864a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(e eVar) {
        this.f9855b = eVar;
    }

    private void l(int i8, int i9) {
        int i10;
        g gVar;
        int i11 = this.f9854a;
        if (i11 != 0) {
            if (i11 == 1) {
                int g8 = g(this.f9858e.f9822m, i8);
                gVar = this.f9858e;
                i10 = Math.min(g8, i9);
                gVar.d(i10);
            } else if (i11 == 2) {
                e I = this.f9855b.I();
                if (I != null) {
                    g gVar2 = (i8 == 0 ? I.f9577e : I.f9579f).f9858e;
                    if (gVar2.f9810j) {
                        e eVar = this.f9855b;
                        i9 = (int) ((gVar2.f9807g * (i8 == 0 ? eVar.B : eVar.E)) + 0.5f);
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (i11 == 3) {
                e eVar2 = this.f9855b;
                p pVar = eVar2.f9577e;
                e.b bVar = pVar.f9857d;
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (bVar == bVar2 && pVar.f9854a == 3) {
                    n nVar = eVar2.f9579f;
                    if (nVar.f9857d == bVar2 && nVar.f9854a == 3) {
                        return;
                    }
                }
                if (i8 == 0) {
                    pVar = eVar2.f9579f;
                }
                if (pVar.f9858e.f9810j) {
                    float t8 = eVar2.t();
                    this.f9858e.d(i8 == 1 ? (int) ((pVar.f9858e.f9807g / t8) + 0.5f) : (int) ((t8 * pVar.f9858e.f9807g) + 0.5f));
                    return;
                }
                return;
            } else {
                return;
            }
        }
        gVar = this.f9858e;
        i10 = g(i9, i8);
        gVar.d(i10);
    }

    @Override // s.d
    public void a(d dVar) {
    }

    /* INFO: Access modifiers changed from: protected */
    public final void b(f fVar, f fVar2, int i8) {
        fVar.f9812l.add(fVar2);
        fVar.f9806f = i8;
        fVar2.f9811k.add(fVar);
    }

    /* INFO: Access modifiers changed from: protected */
    public final void c(f fVar, f fVar2, int i8, g gVar) {
        fVar.f9812l.add(fVar2);
        fVar.f9812l.add(this.f9858e);
        fVar.f9808h = i8;
        fVar.f9809i = gVar;
        fVar2.f9811k.add(fVar);
        gVar.f9811k.add(fVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public abstract void d();

    /* INFO: Access modifiers changed from: package-private */
    public abstract void e();

    /* INFO: Access modifiers changed from: package-private */
    public abstract void f();

    /* INFO: Access modifiers changed from: protected */
    public final int g(int i8, int i9) {
        int i10;
        if (i9 == 0) {
            e eVar = this.f9855b;
            int i11 = eVar.A;
            i10 = Math.max(eVar.f9619z, i8);
            if (i11 > 0) {
                i10 = Math.min(i11, i8);
            }
            if (i10 == i8) {
                return i8;
            }
        } else {
            e eVar2 = this.f9855b;
            int i12 = eVar2.D;
            i10 = Math.max(eVar2.C, i8);
            if (i12 > 0) {
                i10 = Math.min(i12, i8);
            }
            if (i10 == i8) {
                return i8;
            }
        }
        return i10;
    }

    /* INFO: Access modifiers changed from: protected */
    public final f h(d dVar) {
        p pVar;
        p pVar2;
        d dVar2 = dVar.f9554f;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f9552d;
        int i8 = a.f9864a[dVar2.f9553e.ordinal()];
        if (i8 != 1) {
            if (i8 == 2) {
                pVar2 = eVar.f9577e;
            } else if (i8 == 3) {
                pVar = eVar.f9579f;
            } else if (i8 == 4) {
                return eVar.f9579f.f9836k;
            } else {
                if (i8 != 5) {
                    return null;
                }
                pVar2 = eVar.f9579f;
            }
            return pVar2.f9862i;
        }
        pVar = eVar.f9577e;
        return pVar.f9861h;
    }

    /* INFO: Access modifiers changed from: protected */
    public final f i(d dVar, int i8) {
        d dVar2 = dVar.f9554f;
        if (dVar2 == null) {
            return null;
        }
        e eVar = dVar2.f9552d;
        p pVar = i8 == 0 ? eVar.f9577e : eVar.f9579f;
        int i9 = a.f9864a[dVar2.f9553e.ordinal()];
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f9862i;
        }
        return pVar.f9861h;
    }

    public long j() {
        g gVar = this.f9858e;
        if (gVar.f9810j) {
            return gVar.f9807g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f9860g;
    }

    /* INFO: Access modifiers changed from: package-private */
    public abstract boolean m();

    /* INFO: Access modifiers changed from: protected */
    public void n(d dVar, d dVar2, d dVar3, int i8) {
        f fVar;
        f h8 = h(dVar2);
        f h9 = h(dVar3);
        if (h8.f9810j && h9.f9810j) {
            int e8 = h8.f9807g + dVar2.e();
            int e9 = h9.f9807g - dVar3.e();
            int i9 = e9 - e8;
            if (!this.f9858e.f9810j && this.f9857d == e.b.MATCH_CONSTRAINT) {
                l(i8, i9);
            }
            g gVar = this.f9858e;
            if (gVar.f9810j) {
                if (gVar.f9807g == i9) {
                    this.f9861h.d(e8);
                    fVar = this.f9862i;
                } else {
                    e eVar = this.f9855b;
                    float w7 = i8 == 0 ? eVar.w() : eVar.P();
                    if (h8 == h9) {
                        e8 = h8.f9807g;
                        e9 = h9.f9807g;
                        w7 = 0.5f;
                    }
                    this.f9861h.d((int) (e8 + 0.5f + (((e9 - e8) - this.f9858e.f9807g) * w7)));
                    fVar = this.f9862i;
                    e9 = this.f9861h.f9807g + this.f9858e.f9807g;
                }
                fVar.d(e9);
            }
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public void o(d dVar) {
    }

    /* INFO: Access modifiers changed from: protected */
    public void p(d dVar) {
    }
}
