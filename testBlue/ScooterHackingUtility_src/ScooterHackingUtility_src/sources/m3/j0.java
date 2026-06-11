package m3;

import e3.p;
import p3.a;
import p3.b;
import u2.i;
import x2.d;
import x2.f;

/* loaded from: classes.dex */
public enum j0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public final <R, T> void a(p<? super R, ? super d<? super T>, ? extends Object> pVar, R r8, d<? super T> dVar) {
        int i8 = i0.f8259b[ordinal()];
        if (i8 == 1) {
            a.c(pVar, r8, dVar, null, 4, null);
        } else if (i8 == 2) {
            f.a(pVar, r8, dVar);
        } else if (i8 == 3) {
            b.a(pVar, r8, dVar);
        } else if (i8 != 4) {
            throw new i();
        }
    }

    public final boolean c() {
        return this == LAZY;
    }
}
