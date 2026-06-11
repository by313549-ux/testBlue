package m3;

import kotlinx.coroutines.internal.f;
import x2.d;

/* loaded from: classes.dex */
public final class l {
    public static final void a(i<?> iVar, v0 v0Var) {
        iVar.r(new w0(v0Var));
    }

    public static final <T> j<T> b(d<? super T> dVar) {
        if (!(dVar instanceof f)) {
            return new j<>(dVar, 2);
        }
        j<T> j8 = ((f) dVar).j();
        if (j8 != null) {
            if (!j8.L()) {
                j8 = null;
            }
            if (j8 != null) {
                return j8;
            }
        }
        return new j<>(dVar, 2);
    }
}
