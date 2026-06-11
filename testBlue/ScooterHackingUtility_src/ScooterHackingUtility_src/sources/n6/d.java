package n6;

import g6.e;
import h6.g;
import java.io.IOException;
import java.security.PublicKey;
import u6.a;

/* loaded from: classes.dex */
public class d implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private g f8661a;

    public d(g gVar) {
        this.f8661a = gVar;
    }

    public a a() {
        return this.f8661a.a();
    }

    public int c() {
        return this.f8661a.b();
    }

    public int d() {
        return this.f8661a.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f8661a.b() == dVar.c() && this.f8661a.c() == dVar.d() && this.f8661a.a().equals(dVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d5.d(new d5.a(e.f6772m), new g6.d(this.f8661a.b(), this.f8661a.c(), this.f8661a.a())).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.f8661a.b() + (this.f8661a.c() * 37)) * 37) + this.f8661a.a().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.f8661a.b() + "\n") + " error correction capability: " + this.f8661a.c() + "\n") + " generator matrix           : " + this.f8661a.a();
    }
}
