package l4;

import java.io.IOException;
import java.io.InputStream;
import x6.a;

/* loaded from: classes.dex */
public class d0 implements p {

    /* renamed from: a  reason: collision with root package name */
    private w f7604a;

    /* INFO: Access modifiers changed from: package-private */
    public d0(w wVar) {
        this.f7604a = wVar;
    }

    @Override // l4.q1
    public s a() {
        return new c0(a.b(b()));
    }

    @Override // l4.p
    public InputStream b() {
        return new k0(this.f7604a);
    }

    @Override // l4.e
    public s c() {
        try {
            return a();
        } catch (IOException e8) {
            throw new r("IOException converting stream to byte array: " + e8.getMessage(), e8);
        }
    }
}
