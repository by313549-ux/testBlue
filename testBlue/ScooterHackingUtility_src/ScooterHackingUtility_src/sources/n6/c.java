package n6;

import d5.a;
import g6.e;
import h6.f;
import java.io.IOException;
import java.security.PrivateKey;
import org.spongycastle.crypto.CipherParameters;
import u6.b;
import u6.h;
import u6.i;

/* loaded from: classes.dex */
public class c implements CipherParameters, PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private f f8660a;

    public c(f fVar) {
        this.f8660a = fVar;
    }

    public b a() {
        return this.f8660a.a();
    }

    public i c() {
        return this.f8660a.b();
    }

    public int d() {
        return this.f8660a.c();
    }

    public int e() {
        return this.f8660a.d();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return e() == cVar.e() && d() == cVar.d() && a().equals(cVar.a()) && c().equals(cVar.c()) && i().equals(cVar.i()) && g().equals(cVar.g()) && h().equals(cVar.h());
    }

    public h g() {
        return this.f8660a.e();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new y4.c(new a(e.f6772m), new g6.c(this.f8660a.d(), this.f8660a.c(), this.f8660a.a(), this.f8660a.b(), this.f8660a.e(), this.f8660a.f(), this.f8660a.g())).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public h h() {
        return this.f8660a.f();
    }

    public int hashCode() {
        return (((((((((((this.f8660a.c() * 37) + this.f8660a.d()) * 37) + this.f8660a.a().hashCode()) * 37) + this.f8660a.b().hashCode()) * 37) + this.f8660a.e().hashCode()) * 37) + this.f8660a.f().hashCode()) * 37) + this.f8660a.g().hashCode();
    }

    public u6.a i() {
        return this.f8660a.g();
    }
}
