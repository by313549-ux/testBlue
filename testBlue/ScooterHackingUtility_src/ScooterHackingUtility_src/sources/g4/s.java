package g4;

import f3.j;
import java.io.OutputStream;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s implements y {

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f6692a;

    /* renamed from: c  reason: collision with root package name */
    private final b0 f6693c;

    public s(OutputStream outputStream, b0 b0Var) {
        j.d(outputStream, "out");
        j.d(b0Var, "timeout");
        this.f6692a = outputStream;
        this.f6693c = b0Var;
    }

    @Override // g4.y
    public void D(e eVar, long j8) {
        j.d(eVar, "source");
        c.b(eVar.T(), 0L, j8);
        while (j8 > 0) {
            this.f6693c.f();
            v vVar = eVar.f6667a;
            j.b(vVar);
            int min = (int) Math.min(j8, vVar.f6703c - vVar.f6702b);
            this.f6692a.write(vVar.f6701a, vVar.f6702b, min);
            vVar.f6702b += min;
            long j9 = min;
            j8 -= j9;
            eVar.S(eVar.T() - j9);
            if (vVar.f6702b == vVar.f6703c) {
                eVar.f6667a = vVar.b();
                w.b(vVar);
            }
        }
    }

    @Override // g4.y
    public b0 c() {
        return this.f6693c;
    }

    @Override // g4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6692a.close();
    }

    @Override // g4.y, java.io.Flushable
    public void flush() {
        this.f6692a.flush();
    }

    public String toString() {
        return "sink(" + this.f6692a + ')';
    }
}
