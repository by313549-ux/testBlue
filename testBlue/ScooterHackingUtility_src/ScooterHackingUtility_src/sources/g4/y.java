package g4;

import java.io.Closeable;
import java.io.Flushable;

/* loaded from: classes.dex */
public interface y extends Closeable, Flushable {
    void D(e eVar, long j8);

    b0 c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();
}
