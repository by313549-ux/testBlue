package s6;

import g6.e;
import g6.j;
import g6.k;
import g6.l;
import java.io.IOException;
import java.security.PrivateKey;
import l4.n;
import m6.b;
import m6.o;
import m6.p;
import m6.x;
import y4.c;

/* loaded from: classes.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private final n f9964a;

    /* renamed from: c  reason: collision with root package name */
    private final p f9965c;

    public a(c cVar) {
        j g8 = j.g(cVar.h().h());
        n f8 = g8.i().f();
        this.f9964a = f8;
        l h8 = l.h(cVar.i());
        try {
            p.b n8 = new p.b(new o(g8.f(), g8.h(), e.a(f8))).l(h8.g()).p(h8.l()).o(h8.k()).m(h8.i()).n(h8.j());
            if (h8.f() != null) {
                n8.k((b) x.f(h8.f()));
            }
            this.f9965c = n8.j();
        } catch (ClassNotFoundException e8) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e8.getMessage());
        }
    }

    private k a() {
        byte[] b8 = this.f9965c.b();
        int b9 = this.f9965c.a().b();
        int c8 = this.f9965c.a().c();
        int i8 = (c8 + 7) / 8;
        int a8 = (int) x.a(b8, 0, i8);
        if (x.l(c8, a8)) {
            int i9 = i8 + 0;
            byte[] g8 = x.g(b8, i9, b9);
            int i10 = i9 + b9;
            byte[] g9 = x.g(b8, i10, b9);
            int i11 = i10 + b9;
            byte[] g10 = x.g(b8, i11, b9);
            int i12 = i11 + b9;
            byte[] g11 = x.g(b8, i12, b9);
            int i13 = i12 + b9;
            return new k(a8, g8, g9, g10, g11, x.g(b8, i13, b8.length - i13));
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9964a.equals(aVar.f9964a) && v6.a.a(this.f9965c.b(), aVar.f9965c.b());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new c(new d5.a(e.B, new j(this.f9965c.a().c(), this.f9965c.a().d(), new d5.a(this.f9964a))), a()).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f9964a.hashCode() + (v6.a.w(this.f9965c.b()) * 37);
    }
}
