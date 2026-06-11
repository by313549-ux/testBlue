package n6;

import g6.e;
import h6.b;
import java.io.IOException;
import java.security.PrivateKey;
import u6.h;
import u6.i;
import y4.c;

/* loaded from: classes.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private b f8658a;

    public a(b bVar) {
        this.f8658a = bVar;
    }

    public u6.b a() {
        return this.f8658a.b();
    }

    public i c() {
        return this.f8658a.c();
    }

    public u6.a d() {
        return this.f8658a.d();
    }

    public int e() {
        return this.f8658a.e();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return g() == aVar.g() && e() == aVar.e() && a().equals(aVar.a()) && c().equals(aVar.c()) && h().equals(aVar.h()) && d().equals(aVar.d());
    }

    public int g() {
        return this.f8658a.f();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new c(new d5.a(e.f6773n), new g6.a(g(), e(), a(), c(), h(), g.a(this.f8658a.a()))).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public h h() {
        return this.f8658a.g();
    }

    public int hashCode() {
        return (((((((((this.f8658a.e() * 37) + this.f8658a.f()) * 37) + this.f8658a.b().hashCode()) * 37) + this.f8658a.c().hashCode()) * 37) + this.f8658a.g().hashCode()) * 37) + this.f8658a.d().hashCode();
    }
}
