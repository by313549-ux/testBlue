package n6;

import d5.d;
import g6.e;
import h6.c;
import java.io.IOException;
import java.security.PublicKey;
import org.spongycastle.crypto.CipherParameters;
import u6.a;

/* loaded from: classes.dex */
public class b implements CipherParameters, PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private c f8659a;

    public b(c cVar) {
        this.f8659a = cVar;
    }

    public a a() {
        return this.f8659a.b();
    }

    public int c() {
        return this.f8659a.c();
    }

    public int d() {
        return this.f8659a.d();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8659a.c() == bVar.c() && this.f8659a.d() == bVar.d() && this.f8659a.b().equals(bVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d(new d5.a(e.f6773n), new g6.b(this.f8659a.c(), this.f8659a.d(), this.f8659a.b(), g.a(this.f8659a.a()))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.f8659a.c() + (this.f8659a.d() * 37)) * 37) + this.f8659a.b().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.f8659a.c() + "\n") + " error correction capability: " + this.f8659a.d() + "\n") + " generator matrix           : " + this.f8659a.b().toString();
    }
}
