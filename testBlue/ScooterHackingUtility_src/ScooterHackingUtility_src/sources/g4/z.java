package g4;

import f3.j;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z extends d {

    /* renamed from: m  reason: collision with root package name */
    private final Socket f6715m;

    public z(Socket socket) {
        j.d(socket, "socket");
        this.f6715m = socket;
    }

    @Override // g4.d
    protected IOException t(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    /* WARN: Multi-variable type inference failed */
    @Override // g4.d
    protected void x() {
        StringBuilder sb;
        Level level;
        Logger logger;
        Exception exc;
        Logger logger2;
        Logger logger3;
        try {
            this.f6715m.close();
        } catch (AssertionError e8) {
            if (o.c(e8)) {
                logger3 = p.f6688a;
                level = Level.WARNING;
                sb = new StringBuilder();
                exc = e8;
                logger = logger3;
                sb.append("Failed to close timed out socket ");
                sb.append(this.f6715m);
                logger.log(level, sb.toString(), (Throwable) exc);
            }
            throw e8;
        } catch (Exception e9) {
            logger2 = p.f6688a;
            level = Level.WARNING;
            sb = new StringBuilder();
            exc = e9;
            logger = logger2;
            sb.append("Failed to close timed out socket ");
            sb.append(this.f6715m);
            logger.log(level, sb.toString(), (Throwable) exc);
        }
    }
}
