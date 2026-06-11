package g4;

import f3.j;
import java.io.IOException;
import java.io.InputStream;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class n implements a0 {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f6686a;

    /* renamed from: c  reason: collision with root package name */
    private final b0 f6687c;

    public n(InputStream inputStream, b0 b0Var) {
        j.d(inputStream, "input");
        j.d(b0Var, "timeout");
        this.f6686a = inputStream;
        this.f6687c = b0Var;
    }

    @Override // g4.a0
    public b0 c() {
        return this.f6687c;
    }

    @Override // g4.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f6686a.close();
    }

    @Override // g4.a0
    public long q(e eVar, long j8) {
        j.d(eVar, "sink");
        int i8 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
        if (i8 == 0) {
            return 0L;
        }
        if (i8 >= 0) {
            try {
                this.f6687c.f();
                v W = eVar.W(1);
                int read = this.f6686a.read(W.f6701a, W.f6703c, (int) Math.min(j8, 8192 - W.f6703c));
                if (read != -1) {
                    W.f6703c += read;
                    long j9 = read;
                    eVar.S(eVar.T() + j9);
                    return j9;
                } else if (W.f6702b != W.f6703c) {
                    return -1L;
                } else {
                    eVar.f6667a = W.b();
                    w.b(W);
                    return -1L;
                }
            } catch (AssertionError e8) {
                if (o.c(e8)) {
                    throw new IOException(e8);
                }
                throw e8;
            }
        } else {
            throw new IllegalArgumentException(("byteCount < 0: " + j8).toString());
        }
    }

    public String toString() {
        return "source(" + this.f6686a + ')';
    }
}
