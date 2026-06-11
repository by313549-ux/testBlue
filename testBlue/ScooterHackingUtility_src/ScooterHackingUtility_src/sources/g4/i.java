package g4;

import f3.j;

/* loaded from: classes.dex */
public abstract class i implements y {

    /* renamed from: a  reason: collision with root package name */
    private final y f6674a;

    public i(y yVar) {
        j.d(yVar, "delegate");
        this.f6674a = yVar;
    }

    @Override // g4.y
    public void D(e eVar, long j8) {
        j.d(eVar, "source");
        this.f6674a.D(eVar, j8);
    }

    @Override // g4.y
    public b0 c() {
        return this.f6674a.c();
    }

    @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6674a.close();
    }

    @Override // g4.y, java.io.Flushable
    public void flush() {
        this.f6674a.flush();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f6674a + ')';
    }
}
