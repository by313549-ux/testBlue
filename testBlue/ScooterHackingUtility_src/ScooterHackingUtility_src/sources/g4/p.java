package g4;

import f3.j;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import l3.q;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class p {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f6688a = Logger.getLogger("okio.Okio");

    public static final boolean b(AssertionError assertionError) {
        j.d(assertionError, "$this$isAndroidGetsocknameError");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        return message != null ? q.C(message, "getsockname failed", false, 2, null) : false;
    }

    public static final y c(Socket socket) {
        j.d(socket, "$this$sink");
        z zVar = new z(socket);
        OutputStream outputStream = socket.getOutputStream();
        j.c(outputStream, "getOutputStream()");
        return zVar.v(new s(outputStream, zVar));
    }

    public static final a0 d(InputStream inputStream) {
        j.d(inputStream, "$this$source");
        return new n(inputStream, new b0());
    }

    public static final a0 e(Socket socket) {
        j.d(socket, "$this$source");
        z zVar = new z(socket);
        InputStream inputStream = socket.getInputStream();
        j.c(inputStream, "getInputStream()");
        return zVar.w(new n(inputStream, zVar));
    }
}
