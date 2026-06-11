package q6;

import g6.e;
import g6.h;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import l4.n;
import l4.o;
import l4.w0;
import y4.c;

/* loaded from: classes.dex */
public class a implements PrivateKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private final n f9523a;

    /* renamed from: c  reason: collision with root package name */
    private final l6.a f9524c;

    public a(c cVar) {
        this.f9523a = h.f(cVar.h().h()).g().f();
        this.f9524c = new l6.a(o.m(cVar.i()).o());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9523a.equals(aVar.f9523a) && v6.a.a(this.f9524c.a(), aVar.f9524c.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new c(new d5.a(e.f6777r, new h(new d5.a(this.f9523a))), new w0(this.f9524c.a())).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f9523a.hashCode() + (v6.a.w(this.f9524c.a()) * 37);
    }
}
