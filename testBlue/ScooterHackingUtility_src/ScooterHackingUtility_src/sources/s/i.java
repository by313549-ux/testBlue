package s;

import java.util.ArrayList;
import r.d;
import r.e;
import r.g;

/* loaded from: classes.dex */
public class i {
    public static o a(e eVar, int i8, ArrayList<o> arrayList, o oVar) {
        d dVar;
        int p12;
        int i9 = i8 == 0 ? eVar.H0 : eVar.I0;
        int i10 = 0;
        if (i9 != -1 && (oVar == null || i9 != oVar.f9841b)) {
            int i11 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i11);
                if (oVar2.c() == i9) {
                    if (oVar != null) {
                        oVar.g(i8, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i11++;
                }
            }
        } else if (i9 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof r.i) && (p12 = ((r.i) eVar).p1(i8)) != -1) {
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList.size()) {
                        break;
                    }
                    o oVar3 = arrayList.get(i12);
                    if (oVar3.c() == p12) {
                        oVar = oVar3;
                        break;
                    }
                    i12++;
                }
            }
            if (oVar == null) {
                oVar = new o(i8);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof g) {
                g gVar = (g) eVar;
                d o12 = gVar.o1();
                if (gVar.p1() == 0) {
                    i10 = 1;
                }
                o12.b(i10, arrayList, oVar);
            }
            int c8 = oVar.c();
            if (i8 == 0) {
                eVar.H0 = c8;
                eVar.O.b(i8, arrayList, oVar);
                dVar = eVar.Q;
            } else {
                eVar.I0 = c8;
                eVar.P.b(i8, arrayList, oVar);
                eVar.S.b(i8, arrayList, oVar);
                dVar = eVar.R;
            }
            dVar.b(i8, arrayList, oVar);
            eVar.V.b(i8, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList<o> arrayList, int i8) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            o oVar = arrayList.get(i9);
            if (i8 == oVar.f9841b) {
                return oVar;
            }
        }
        return null;
    }

    /* WARN: Removed duplicated region for block: B:173:0x034c  */
    /* WARN: Removed duplicated region for block: B:184:0x0388  */
    /* WARN: Removed duplicated region for block: B:187:0x038d A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(r.f r16, s.b.AbstractC0137b r17) {
        /*
            Method dump skipped, instructions count: 916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.i.c(r.f, s.b$b):boolean");
    }

    public static boolean d(e.b bVar, e.b bVar2, e.b bVar3, e.b bVar4) {
        e.b bVar5;
        e.b bVar6;
        e.b bVar7 = e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = e.b.WRAP_CONTENT) || (bVar3 == e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = e.b.WRAP_CONTENT) || (bVar4 == e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
