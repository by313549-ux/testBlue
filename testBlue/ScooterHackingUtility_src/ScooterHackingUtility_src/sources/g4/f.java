package g4;

import java.nio.channels.WritableByteChannel;

/* loaded from: classes.dex */
public interface f extends y, WritableByteChannel {
    f A(String str);

    f B(long j8);

    f G(int i8);

    e b();

    f d(byte[] bArr);

    f f(byte[] bArr, int i8, int i9);

    @Override // g4.y, java.io.Flushable
    void flush();

    f i(long j8);

    f p(int i8);

    f s(int i8);

    f v(h hVar);
}
