package g4;

import f3.h;
import java.util.List;
import java.util.RandomAccess;
import v2.b;

/* loaded from: classes.dex */
public final class r extends b<h> implements RandomAccess {

    /* renamed from: e  reason: collision with root package name */
    public static final a f6689e = new a(null);

    /* renamed from: c  reason: collision with root package name */
    private final h[] f6690c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f6691d;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        private final void a(long j8, e eVar, int i8, List<? extends h> list, int i9, int i10, List<Integer> list2) {
            int i11;
            int i12;
            int i13;
            int i14 = i8;
            if (i9 < i10) {
                for (int i15 = i9; i15 < i10; i15++) {
                    if (!(((h) list.get(i15)).y() >= i14)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                h hVar = (h) list.get(i9);
                h hVar2 = (h) list.get(i10 - 1);
                if (i14 == hVar.y()) {
                    i12 = list2.get(i9).intValue();
                    int i16 = i9 + 1;
                    hVar = (h) list.get(i16);
                    i11 = i16;
                } else {
                    i11 = i9;
                    i12 = -1;
                }
                if (hVar.e(i14) != hVar2.e(i14)) {
                    int i17 = 1;
                    for (int i18 = i11 + 1; i18 < i10; i18++) {
                        if (((h) list.get(i18 - 1)).e(i14) != ((h) list.get(i18)).e(i14)) {
                            i17++;
                        }
                    }
                    long c8 = j8 + c(eVar) + 2 + (i17 * 2);
                    eVar.s(i17);
                    eVar.s(i12);
                    for (int i19 = i11; i19 < i10; i19++) {
                        byte e8 = ((h) list.get(i19)).e(i14);
                        if (i19 == i11 || e8 != ((h) list.get(i19 - 1)).e(i14)) {
                            eVar.s(e8 & 255);
                        }
                    }
                    e eVar2 = new e();
                    while (i11 < i10) {
                        byte e9 = ((h) list.get(i11)).e(i14);
                        int i20 = i11 + 1;
                        int i21 = i20;
                        while (true) {
                            if (i21 >= i10) {
                                i13 = i10;
                                break;
                            } else if (e9 != ((h) list.get(i21)).e(i14)) {
                                i13 = i21;
                                break;
                            } else {
                                i21++;
                            }
                        }
                        if (i20 == i13 && i14 + 1 == ((h) list.get(i11)).y()) {
                            eVar.s(list2.get(i11).intValue());
                            i11 = i13;
                            eVar2 = eVar2;
                        } else {
                            eVar.s(((int) (c8 + c(eVar2))) * (-1));
                            i11 = i13;
                            eVar2 = eVar2;
                            a(c8, eVar2, i14 + 1, list, i11, i13, list2);
                        }
                    }
                    eVar.a0(eVar2);
                    return;
                }
                int min = Math.min(hVar.y(), hVar2.y());
                int i22 = 0;
                for (int i23 = i14; i23 < min && hVar.e(i23) == hVar2.e(i23); i23++) {
                    i22++;
                }
                long c9 = j8 + c(eVar) + 2 + i22 + 1;
                eVar.s(-i22);
                eVar.s(i12);
                int i24 = i14 + i22;
                while (i14 < i24) {
                    eVar.s(hVar.e(i14) & 255);
                    i14++;
                }
                if (i11 + 1 == i10) {
                    if (i24 == ((h) list.get(i11)).y()) {
                        eVar.s(list2.get(i11).intValue());
                        return;
                    }
                    throw new IllegalStateException("Check failed.".toString());
                }
                e eVar3 = new e();
                eVar.s(((int) (c(eVar3) + c9)) * (-1));
                a(c9, eVar3, i24, list, i11, i10, list2);
                eVar.a0(eVar3);
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        static /* synthetic */ void b(a aVar, long j8, e eVar, int i8, List list, int i9, int i10, List list2, int i11, Object obj) {
            aVar.a((i11 & 1) != 0 ? 0L : j8, eVar, (i11 & 4) != 0 ? 0 : i8, list, (i11 & 16) != 0 ? 0 : i9, (i11 & 32) != 0 ? list.size() : i10, list2);
        }

        private final long c(e eVar) {
            return eVar.T() / 4;
        }

        /* WARN: Code restructure failed: missing block: B:54:0x00f1, code lost:
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final g4.r d(g4.h... r17) {
            /*
                Method dump skipped, instructions count: 328
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: g4.r.a.d(g4.h[]):g4.r");
        }
    }

    private r(h[] hVarArr, int[] iArr) {
        this.f6690c = hVarArr;
        this.f6691d = iArr;
    }

    public /* synthetic */ r(h[] hVarArr, int[] iArr, h hVar) {
        this(hVarArr, iArr);
    }

    @Override // v2.a
    public int a() {
        return this.f6690c.length;
    }

    public /* bridge */ boolean b(h hVar) {
        return super.contains(hVar);
    }

    /* renamed from: c */
    public h get(int i8) {
        return this.f6690c[i8];
    }

    @Override // v2.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return b((h) obj);
        }
        return false;
    }

    public final h[] d() {
        return this.f6690c;
    }

    public final int[] e() {
        return this.f6691d;
    }

    public /* bridge */ int f(h hVar) {
        return super.indexOf(hVar);
    }

    public /* bridge */ int g(h hVar) {
        return super.lastIndexOf(hVar);
    }

    @Override // v2.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h) {
            return f((h) obj);
        }
        return -1;
    }

    @Override // v2.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h) {
            return g((h) obj);
        }
        return -1;
    }
}
