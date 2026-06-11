package v2;

import g3.a;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class j implements Iterator<Byte>, a {
    /* renamed from: a */
    public final Byte next() {
        return Byte.valueOf(b());
    }

    public abstract byte b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
