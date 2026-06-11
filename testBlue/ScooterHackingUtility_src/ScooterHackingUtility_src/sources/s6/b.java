package s6;

import d5.d;
import g6.e;
import g6.j;
import g6.m;
import java.io.IOException;
import java.security.PublicKey;
import l4.n;
import m6.o;
import m6.q;
import v6.a;

/* loaded from: classes.dex */
public class b implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private final n f9966a;

    /* renamed from: c  reason: collision with root package name */
    private final q f9967c;

    public b(d dVar) {
        j g8 = j.g(dVar.f().h());
        n f8 = g8.i().f();
        this.f9966a = f8;
        m f9 = m.f(dVar.j());
        this.f9967c = new q.b(new o(g8.f(), g8.h(), e.a(f8))).f(f9.g()).g(f9.h()).e();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9966a.equals(bVar.f9966a) && a.a(this.f9967c.d(), bVar.f9967c.d());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d(new d5.a(e.B, new j(this.f9967c.a().c(), this.f9967c.a().d(), new d5.a(this.f9966a))), new m(this.f9967c.b(), this.f9967c.c())).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f9966a.hashCode() + (a.w(this.f9967c.d()) * 37);
    }
}
