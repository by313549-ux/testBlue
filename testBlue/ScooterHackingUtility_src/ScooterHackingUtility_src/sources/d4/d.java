package d4;

import f3.j;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* loaded from: classes.dex */
public final class d extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public static final d f5753a = new d();

    private d() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int b8;
        j.d(logRecord, "record");
        c cVar = c.f5752c;
        String loggerName = logRecord.getLoggerName();
        j.c(loggerName, "record.loggerName");
        b8 = e.b(logRecord);
        String message = logRecord.getMessage();
        j.c(message, "record.message");
        cVar.a(loggerName, b8, message, logRecord.getThrown());
    }
}
