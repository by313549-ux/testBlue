package y3;

import b4.n;
import f3.j;
import java.io.IOException;
import t3.a;
import t3.a0;
import t3.g0;
import t3.t;
import t3.w;
import u3.b;
import y3.k;
import z3.g;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private k.b f11200a;

    /* renamed from: b  reason: collision with root package name */
    private k f11201b;

    /* renamed from: c  reason: collision with root package name */
    private int f11202c;

    /* renamed from: d  reason: collision with root package name */
    private int f11203d;

    /* renamed from: e  reason: collision with root package name */
    private int f11204e;

    /* renamed from: f  reason: collision with root package name */
    private g0 f11205f;

    /* renamed from: g  reason: collision with root package name */
    private final h f11206g;

    /* renamed from: h  reason: collision with root package name */
    private final a f11207h;

    /* renamed from: i  reason: collision with root package name */
    private final e f11208i;

    /* renamed from: j  reason: collision with root package name */
    private final t f11209j;

    public d(h hVar, a aVar, e eVar, t tVar) {
        j.d(hVar, "connectionPool");
        j.d(aVar, "address");
        j.d(eVar, "call");
        j.d(tVar, "eventListener");
        this.f11206g = hVar;
        this.f11207h = aVar;
        this.f11208i = eVar;
        this.f11209j = tVar;
    }

    /* WARN: Finally extract failed */
    /* WARN: Removed duplicated region for block: B:55:0x0126  */
    /* WARN: Removed duplicated region for block: B:56:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final y3.f b(int r15, int r16, int r17, int r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.d.b(int, int, int, int, boolean):y3.f");
    }

    private final f c(int i8, int i9, int i10, int i11, boolean z7, boolean z8) {
        while (true) {
            f b8 = b(i8, i9, i10, i11, z7);
            if (b8.u(z8)) {
                return b8;
            }
            b8.y();
            if (this.f11205f == null) {
                k.b bVar = this.f11200a;
                boolean z9 = true;
                if (!(bVar != null ? bVar.b() : true)) {
                    k kVar = this.f11201b;
                    if (kVar != null) {
                        z9 = kVar.b();
                    }
                    if (!z9) {
                        throw new IOException("exhausted all routes");
                    }
                } else {
                    continue;
                }
            }
        }
    }

    private final g0 f() {
        f m8;
        if (this.f11202c > 1 || this.f11203d > 1 || this.f11204e > 0 || (m8 = this.f11208i.m()) == null) {
            return null;
        }
        synchronized (m8) {
            if (m8.q() != 0) {
                return null;
            }
            if (!b.g(m8.z().a().l(), this.f11207h.l())) {
                return null;
            }
            return m8.z();
        }
    }

    public final z3.d a(a0 a0Var, g gVar) {
        j.d(a0Var, "client");
        j.d(gVar, "chain");
        try {
            return c(gVar.f(), gVar.h(), gVar.j(), a0Var.v(), a0Var.B(), !j.a(gVar.i().g(), "GET")).w(a0Var, gVar);
        } catch (IOException e8) {
            h(e8);
            throw new j(e8);
        } catch (j e9) {
            h(e9.d());
            throw e9;
        }
    }

    public final a d() {
        return this.f11207h;
    }

    public final boolean e() {
        k kVar;
        if (this.f11202c == 0 && this.f11203d == 0 && this.f11204e == 0) {
            return false;
        }
        if (this.f11205f != null) {
            return true;
        }
        g0 f8 = f();
        if (f8 != null) {
            this.f11205f = f8;
            return true;
        }
        k.b bVar = this.f11200a;
        if ((bVar == null || !bVar.b()) && (kVar = this.f11201b) != null) {
            return kVar.b();
        }
        return true;
    }

    public final boolean g(w wVar) {
        j.d(wVar, "url");
        w l8 = this.f11207h.l();
        return wVar.l() == l8.l() && j.a(wVar.h(), l8.h());
    }

    public final void h(IOException iOException) {
        j.d(iOException, "e");
        this.f11205f = null;
        if ((iOException instanceof n) && ((n) iOException).f3854a == b4.b.REFUSED_STREAM) {
            this.f11202c++;
        } else if (iOException instanceof b4.a) {
            this.f11203d++;
        } else {
            this.f11204e++;
        }
    }
}
