package y3;

import f3.j;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import t3.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private int f11179a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11180b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11181c;

    /* renamed from: d  reason: collision with root package name */
    private final List<l> f11182d;

    public b(List<l> list) {
        j.d(list, "connectionSpecs");
        this.f11182d = list;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f11182d.size();
        for (int i8 = this.f11179a; i8 < size; i8++) {
            if (this.f11182d.get(i8).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final l a(SSLSocket sSLSocket) {
        l lVar;
        j.d(sSLSocket, "sslSocket");
        int i8 = this.f11179a;
        int size = this.f11182d.size();
        while (true) {
            if (i8 >= size) {
                lVar = null;
                break;
            }
            lVar = this.f11182d.get(i8);
            i8++;
            if (lVar.e(sSLSocket)) {
                this.f11179a = i8;
                break;
            }
        }
        if (lVar != null) {
            this.f11180b = c(sSLSocket);
            lVar.c(sSLSocket, this.f11181c);
            return lVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f11181c);
        sb.append(',');
        sb.append(" modes=");
        sb.append(this.f11182d);
        sb.append(',');
        sb.append(" supported protocols=");
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        j.b(enabledProtocols);
        String arrays = Arrays.toString(enabledProtocols);
        j.c(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new UnknownServiceException(sb.toString());
    }

    public final boolean b(IOException iOException) {
        j.d(iOException, "e");
        this.f11181c = true;
        return this.f11180b && !(iOException instanceof ProtocolException) && !(iOException instanceof InterruptedIOException) && (!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException) && (iOException instanceof SSLException);
    }
}
