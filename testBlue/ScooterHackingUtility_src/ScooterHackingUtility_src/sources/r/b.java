package r;

import java.util.ArrayList;
import o.d;

/* loaded from: classes.dex */
public class b {
    /* WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r8 == 2) goto L_0x0044;
     */
    /* WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
        if (r8 == 2) goto L_0x0044;
     */
    /* WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
        r5 = true;
     */
    /* WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
        r5 = false;
     */
    /* WARN: Multi-variable type inference failed */
    /* WARN: Removed duplicated region for block: B:106:0x019c  */
    /* WARN: Removed duplicated region for block: B:109:0x01bb  */
    /* WARN: Removed duplicated region for block: B:119:0x01d8  */
    /* WARN: Removed duplicated region for block: B:137:0x0268 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:159:0x02c1 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:192:0x0330  */
    /* WARN: Removed duplicated region for block: B:194:0x0339  */
    /* WARN: Removed duplicated region for block: B:199:0x034e  */
    /* WARN: Removed duplicated region for block: B:202:0x035e A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:218:0x03a5  */
    /* WARN: Removed duplicated region for block: B:222:0x03b0 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:231:0x03c3  */
    /* WARN: Removed duplicated region for block: B:278:0x049d  */
    /* WARN: Removed duplicated region for block: B:283:0x04d2  */
    /* WARN: Removed duplicated region for block: B:288:0x04e5 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:293:0x04f1  */
    /* WARN: Removed duplicated region for block: B:296:0x04fc  */
    /* WARN: Removed duplicated region for block: B:297:0x04ff  */
    /* WARN: Removed duplicated region for block: B:300:0x0505  */
    /* WARN: Removed duplicated region for block: B:301:0x0508  */
    /* WARN: Removed duplicated region for block: B:303:0x050c  */
    /* WARN: Removed duplicated region for block: B:308:0x051c  */
    /* WARN: Removed duplicated region for block: B:310:0x0522 A[ADDED_TO_REGION] */
    /* WARN: Removed duplicated region for block: B:321:0x03a7 A[SYNTHETIC] */
    /* WARN: Removed duplicated region for block: B:332:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* WARN: Type inference failed for: r1v42, types: [r.e] */
    /* WARN: Type inference failed for: r7v29 */
    /* WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void a(r.f r38, o.d r39, int r40, int r41, r.c r42) {
        /*
            Method dump skipped, instructions count: 1347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r.b.a(r.f, o.d, int, int, r.c):void");
    }

    public static void b(f fVar, d dVar, ArrayList<e> arrayList, int i8) {
        c[] cVarArr;
        int i9;
        int i10;
        if (i8 == 0) {
            i10 = fVar.V0;
            cVarArr = fVar.Y0;
            i9 = 0;
        } else {
            i10 = fVar.W0;
            cVarArr = fVar.X0;
            i9 = 2;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            c cVar = cVarArr[i11];
            cVar.a();
            if (arrayList == null || arrayList.contains(cVar.f9527a)) {
                a(fVar, dVar, i8, i9, cVar);
            }
        }
    }
}
