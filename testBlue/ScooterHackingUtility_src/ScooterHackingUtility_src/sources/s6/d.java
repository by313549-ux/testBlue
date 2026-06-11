package s6;

import g6.e;
import g6.i;
import g6.m;
import java.io.IOException;
import java.security.PublicKey;
import l4.n;
import m6.u;
import m6.w;
import v6.a;

/* loaded from: classes.dex */
public class d implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private final w f9970a;

    /* renamed from: c  reason: collision with root package name */
    private final n f9971c;

    public d(d5.d dVar) {
        i g8 = i.g(dVar.f().h());
        n f8 = g8.h().f();
        this.f9971c = f8;
        m f9 = m.f(dVar.j());
        this.f9970a = new w.b(new u(g8.f(), e.a(f8))).f(f9.g()).g(f9.h()).e();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9971c.equals(dVar.f9971c) && a.a(this.f9970a.d(), dVar.f9970a.d());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new d5.d(new d5.a(e.f6782w, new i(this.f9970a.a().d(), new d5.a(this.f9971c))), new m(this.f9970a.b(), this.f9970a.c())).d();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f9971c.hashCode() + (a.w(this.f9970a.d()) * 37);
    }
}
