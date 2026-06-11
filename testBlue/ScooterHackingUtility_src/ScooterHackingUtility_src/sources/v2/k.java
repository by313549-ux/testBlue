package v2;

import g3.a;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class k implements Iterator<Character>, a {
    /* renamed from: a */
    public final Character next() {
        return Character.valueOf(b());
    }

    public abstract char b();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
