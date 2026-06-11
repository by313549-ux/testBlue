package o3;

import e3.l;
import u2.r;

/* loaded from: classes.dex */
public final class h {
    public static final <E> g<E> a(int i8, f fVar, l<? super E, r> lVar) {
        int i9 = 1;
        if (i8 == -2) {
            if (fVar == f.SUSPEND) {
                i9 = g.f9010a.a();
            }
            return new e(i9, fVar, lVar);
        } else if (i8 != -1) {
            return i8 != 0 ? i8 != Integer.MAX_VALUE ? (i8 == 1 && fVar == f.DROP_OLDEST) ? new l(lVar) : new e(i8, fVar, lVar) : new m(lVar) : fVar == f.SUSPEND ? new q(lVar) : new e(1, fVar, lVar);
        } else {
            if (fVar != f.SUSPEND) {
                i9 = 0;
            }
            if (i9 != 0) {
                return new l(lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
        }
    }

    public static /* synthetic */ g b(int i8, f fVar, l lVar, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        if ((i9 & 2) != 0) {
            fVar = f.SUSPEND;
        }
        if ((i9 & 4) != 0) {
            lVar = null;
        }
        return a(i8, fVar, lVar);
    }
}
