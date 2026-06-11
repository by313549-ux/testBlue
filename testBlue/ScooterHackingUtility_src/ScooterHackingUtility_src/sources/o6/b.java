package o6;

import d5.d;
import g6.e;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import v6.a;

/* loaded from: classes.dex */
public class b implements Key, PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private final i6.b f9041a;

    public b(d dVar) {
        this.f9041a = new i6.b(dVar.i().o());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return a.a(this.f9041a.a(), ((b) obj).f9041a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d(new d5.a(e.f6781v), this.f9041a.a()).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return a.w(this.f9041a.a());
    }
}
