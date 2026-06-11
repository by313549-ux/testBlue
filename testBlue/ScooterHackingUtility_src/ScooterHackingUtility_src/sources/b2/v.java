package b2;

import e2.g;
import j2.b;
import j2.c;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class v<T> {

    /* loaded from: classes.dex */
    class a extends v<T> {
        a() {
        }

        @Override // b2.v
        public T b(j2.a aVar) {
            if (aVar.Z() != b.NULL) {
                return (T) v.this.b(aVar);
            }
            aVar.V();
            return null;
        }

        @Override // b2.v
        public void d(c cVar, T t8) {
            if (t8 == null) {
                cVar.N();
            } else {
                v.this.d(cVar, t8);
            }
        }
    }

    public final v<T> a() {
        return new a();
    }

    public abstract T b(j2.a aVar);

    public final j c(T t8) {
        try {
            g gVar = new g();
            d(gVar, t8);
            return gVar.d0();
        } catch (IOException e8) {
            throw new k(e8);
        }
    }

    public abstract void d(c cVar, T t8);
}
