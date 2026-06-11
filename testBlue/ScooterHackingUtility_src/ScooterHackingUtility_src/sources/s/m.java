package s;

import java.util.ArrayList;
import r.f;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m {

    /* renamed from: h  reason: collision with root package name */
    public static int f9828h;

    /* renamed from: c  reason: collision with root package name */
    p f9831c;

    /* renamed from: d  reason: collision with root package name */
    p f9832d;

    /* renamed from: f  reason: collision with root package name */
    int f9834f;

    /* renamed from: g  reason: collision with root package name */
    int f9835g;

    /* renamed from: a  reason: collision with root package name */
    public int f9829a = 0;

    /* renamed from: b  reason: collision with root package name */
    public boolean f9830b = false;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<p> f9833e = new ArrayList<>();

    public m(p pVar, int i8) {
        this.f9831c = null;
        this.f9832d = null;
        this.f9834f = 0;
        int i9 = f9828h;
        this.f9834f = i9;
        f9828h = i9 + 1;
        this.f9831c = pVar;
        this.f9832d = pVar;
        this.f9835g = i8;
    }

    private long c(f fVar, long j8) {
        p pVar = fVar.f9804d;
        if (pVar instanceof k) {
            return j8;
        }
        int size = fVar.f9811k.size();
        long j9 = j8;
        for (int i8 = 0; i8 < size; i8++) {
            d dVar = fVar.f9811k.get(i8);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f9804d != pVar) {
                    j9 = Math.min(j9, c(fVar2, fVar2.f9806f + j8));
                }
            }
        }
        if (fVar != pVar.f9862i) {
            return j9;
        }
        long j10 = j8 - pVar.j();
        return Math.min(Math.min(j9, c(pVar.f9861h, j10)), j10 - pVar.f9861h.f9806f);
    }

    private long d(f fVar, long j8) {
        p pVar = fVar.f9804d;
        if (pVar instanceof k) {
            return j8;
        }
        int size = fVar.f9811k.size();
        long j9 = j8;
        for (int i8 = 0; i8 < size; i8++) {
            d dVar = fVar.f9811k.get(i8);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f9804d != pVar) {
                    j9 = Math.max(j9, d(fVar2, fVar2.f9806f + j8));
                }
            }
        }
        if (fVar != pVar.f9861h) {
            return j9;
        }
        long j10 = j8 + pVar.j();
        return Math.max(Math.max(j9, d(pVar.f9862i, j10)), j10 - pVar.f9862i.f9806f);
    }

    public void a(p pVar) {
        this.f9833e.add(pVar);
        this.f9832d = pVar;
    }

    public long b(f fVar, int i8) {
        p pVar;
        long j8;
        p pVar2;
        f fVar2;
        long j9;
        long j10;
        f fVar3;
        p pVar3 = this.f9831c;
        long j11 = 0;
        if (pVar3 instanceof c) {
            if (((c) pVar3).f9859f != i8) {
                return 0L;
            }
        } else if (i8 == 0) {
            if (!(pVar3 instanceof l)) {
                return 0L;
            }
        } else if (!(pVar3 instanceof n)) {
            return 0L;
        }
        f fVar4 = (i8 == 0 ? fVar.f9577e : fVar.f9579f).f9861h;
        f fVar5 = (i8 == 0 ? fVar.f9577e : fVar.f9579f).f9862i;
        boolean contains = pVar3.f9861h.f9812l.contains(fVar4);
        boolean contains2 = this.f9831c.f9862i.f9812l.contains(fVar5);
        long j12 = this.f9831c.j();
        if (!contains || !contains2) {
            if (contains) {
                j10 = d(this.f9831c.f9861h, fVar3.f9806f);
                j9 = this.f9831c.f9861h.f9806f + j12;
            } else if (contains2) {
                j9 = (-this.f9831c.f9862i.f9806f) + j12;
                j10 = -c(this.f9831c.f9862i, fVar2.f9806f);
            } else {
                j8 = pVar2.f9861h.f9806f + this.f9831c.j();
                pVar = this.f9831c;
            }
            return Math.max(j10, j9);
        }
        long d8 = d(this.f9831c.f9861h, 0L);
        long c8 = c(this.f9831c.f9862i, 0L);
        long j13 = d8 - j12;
        p pVar4 = this.f9831c;
        int i9 = pVar4.f9862i.f9806f;
        if (j13 >= (-i9)) {
            j13 += i9;
        }
        int i10 = pVar4.f9861h.f9806f;
        long j14 = ((-c8) - j12) - i10;
        if (j14 >= i10) {
            j14 -= i10;
        }
        float o8 = pVar4.f9855b.o(i8);
        if (o8 > 0.0f) {
            j11 = (((float) j14) / o8) + (((float) j13) / (1.0f - o8));
        }
        float f8 = (float) j11;
        long j15 = (f8 * o8) + 0.5f + j12 + (f8 * (1.0f - o8)) + 0.5f;
        pVar = this.f9831c;
        j8 = pVar.f9861h.f9806f + j15;
        return j8 - pVar.f9862i.f9806f;
    }
}
