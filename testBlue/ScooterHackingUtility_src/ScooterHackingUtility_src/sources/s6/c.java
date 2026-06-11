package s6;

import g6.e;
import g6.i;
import g6.l;
import java.io.IOException;
import java.security.PrivateKey;
import l4.n;
import m6.a;
import m6.u;
import m6.v;
import m6.x;

/* loaded from: classes.dex */
public class c implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private final v f9968a;

    /* renamed from: c  reason: collision with root package name */
    private final n f9969c;

    public c(y4.c cVar) {
        i g8 = i.g(cVar.h().h());
        n f8 = g8.h().f();
        this.f9969c = f8;
        l h8 = l.h(cVar.i());
        try {
            v.b n8 = new v.b(new u(g8.f(), e.a(f8))).l(h8.g()).p(h8.l()).o(h8.k()).m(h8.i()).n(h8.j());
            if (h8.f() != null) {
                n8.k((a) x.f(h8.f()));
            }
            this.f9968a = n8.j();
        } catch (ClassNotFoundException e8) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e8.getMessage());
        }
    }

    private l a() {
        byte[] b8 = this.f9968a.b();
        int c8 = this.f9968a.a().c();
        int d8 = this.f9968a.a().d();
        int a8 = (int) x.a(b8, 0, 4);
        if (x.l(d8, a8)) {
            byte[] g8 = x.g(b8, 4, c8);
            int i8 = 4 + c8;
            byte[] g9 = x.g(b8, i8, c8);
            int i9 = i8 + c8;
            byte[] g10 = x.g(b8, i9, c8);
            int i10 = i9 + c8;
            byte[] g11 = x.g(b8, i10, c8);
            int i11 = i10 + c8;
            return new l(a8, g8, g9, g10, g11, x.g(b8, i11, b8.length - i11));
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9969c.equals(cVar.f9969c) && v6.a.a(this.f9968a.b(), cVar.f9968a.b());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new y4.c(new d5.a(e.f6782w, new i(this.f9968a.a().d(), new d5.a(this.f9969c))), a()).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f9969c.hashCode() + (v6.a.w(this.f9968a.b()) * 37);
    }
}
