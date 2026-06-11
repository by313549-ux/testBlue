package q6;

import d5.d;
import g6.e;
import g6.h;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import l4.n;
import v6.a;

/* loaded from: classes.dex */
public class b implements PublicKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private final n f9525a;

    /* renamed from: c  reason: collision with root package name */
    private final l6.b f9526c;

    public b(d dVar) {
        this.f9525a = h.f(dVar.f().h()).g().f();
        this.f9526c = new l6.b(dVar.i().o());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9525a.equals(bVar.f9525a) && a.a(this.f9526c.a(), bVar.f9526c.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d(new d5.a(e.f6777r, new h(new d5.a(this.f9525a))), this.f9526c.a()).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f9525a.hashCode() + (a.w(this.f9526c.a()) * 37);
    }
}
