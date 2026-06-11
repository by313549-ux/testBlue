package v2;

import g3.a;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a0 implements Iterator<Integer>, a {
    /* renamed from: a */
    public final Integer next() {
        return Integer.valueOf(b());
    }

    public abstract int b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
