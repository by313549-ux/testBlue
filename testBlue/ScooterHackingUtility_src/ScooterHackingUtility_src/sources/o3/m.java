package o3;

import e3.l;
import kotlinx.coroutines.internal.y;
import u2.r;

/* loaded from: classes.dex */
public class m<E> extends a<E> {
    public m(l<? super E, r> lVar) {
        super(lVar);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // o3.c
    public Object j(E e8) {
        p<?> l8;
        do {
            Object j8 = super.j(e8);
            y yVar = b.f8991b;
            if (j8 == yVar) {
                return yVar;
            }
            if (j8 == b.f8992c) {
                l8 = l(e8);
                if (l8 == null) {
                    return yVar;
                }
            } else if (j8 instanceof i) {
                return j8;
            } else {
                throw new IllegalStateException(("Invalid offerInternal result " + j8).toString());
            }
        } while (!(l8 instanceof i));
        return l8;
    }

    @Override // o3.a
    protected final boolean s() {
        return true;
    }

    @Override // o3.a
    protected final boolean t() {
        return true;
    }
}
