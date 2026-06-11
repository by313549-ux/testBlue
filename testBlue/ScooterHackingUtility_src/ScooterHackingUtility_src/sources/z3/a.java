package z3;

import f3.j;
import g4.l;
import java.util.List;
import t3.c0;
import t3.d0;
import t3.e0;
import t3.f0;
import t3.o;
import t3.p;
import t3.x;
import t3.y;
import u3.b;
import v2.n;

/* loaded from: classes.dex */
public final class a implements x {

    /* renamed from: a  reason: collision with root package name */
    private final p f11451a;

    public a(p pVar) {
        j.d(pVar, "cookieJar");
        this.f11451a = pVar;
    }

    private final String b(List<o> list) {
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        for (Object obj : list) {
            i8++;
            if (i8 < 0) {
                n.m();
            }
            o oVar = (o) obj;
            if (i8 > 0) {
                sb.append("; ");
            }
            sb.append(oVar.e());
            sb.append('=');
            sb.append(oVar.g());
        }
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @Override // t3.x
    public e0 a(x.a aVar) {
        boolean l8;
        f0 a8;
        j.d(aVar, "chain");
        c0 a9 = aVar.a();
        c0.a h8 = a9.h();
        d0 a10 = a9.a();
        if (a10 != null) {
            y b8 = a10.b();
            if (b8 != null) {
                h8.b("Content-Type", b8.toString());
            }
            long a11 = a10.a();
            if (a11 != -1) {
                h8.b("Content-Length", String.valueOf(a11));
                h8.f("Transfer-Encoding");
            } else {
                h8.b("Transfer-Encoding", "chunked");
                h8.f("Content-Length");
            }
        }
        boolean z7 = false;
        if (a9.d("Host") == null) {
            h8.b("Host", b.M(a9.i(), false, 1, null));
        }
        if (a9.d("Connection") == null) {
            h8.b("Connection", "Keep-Alive");
        }
        if (a9.d("Accept-Encoding") == null && a9.d("Range") == null) {
            h8.b("Accept-Encoding", "gzip");
            z7 = true;
        }
        List<o> b9 = this.f11451a.b(a9.i());
        if (!b9.isEmpty()) {
            h8.b("Cookie", b(b9));
        }
        if (a9.d("User-Agent") == null) {
            h8.b("User-Agent", "okhttp/4.9.3");
        }
        e0 b10 = aVar.b(h8.a());
        e.f(this.f11451a, a9.i(), b10.C());
        e0.a r8 = b10.J().r(a9);
        if (z7) {
            l8 = l3.p.l("gzip", e0.w(b10, "Content-Encoding", null, 2, null), true);
            if (l8 && e.b(b10) && (a8 = b10.a()) != null) {
                l lVar = new l(a8.j());
                r8.k(b10.C().c().g("Content-Encoding").g("Content-Length").e());
                r8.b(new h(e0.w(b10, "Content-Type", null, 2, null), -1L, g4.o.b(lVar)));
            }
        }
        return r8.c();
    }
}
