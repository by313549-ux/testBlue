package c5;

import l4.a1;
import l4.e;
import l4.f;
import l4.m;
import l4.n;
import l4.o;
import l4.s;
import l4.t;
import l4.w0;
import v6.a;

/* loaded from: classes.dex */
public class d extends m {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f4068e = {-87, -42, -21, 69, -15, 60, 112, -126, Byte.MIN_VALUE, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};

    /* renamed from: a  reason: collision with root package name */
    private n f4069a;

    /* renamed from: c  reason: collision with root package name */
    private b f4070c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f4071d = f4068e;

    public d(b bVar) {
        this.f4070c = bVar;
    }

    public d(n nVar) {
        this.f4069a = nVar;
    }

    public static d g(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            t m8 = t.m(obj);
            d dVar = m8.o(0) instanceof n ? new d(n.r(m8.o(0))) : new d(b.j(m8.o(0)));
            if (m8.size() == 2) {
                byte[] o8 = o.m(m8.o(1)).o();
                dVar.f4071d = o8;
                if (o8.length != f4068e.length) {
                    throw new IllegalArgumentException("object parse error");
                }
            }
            return dVar;
        }
        throw new IllegalArgumentException("object parse error");
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        e eVar = this.f4069a;
        if (eVar == null) {
            eVar = this.f4070c;
        }
        fVar.a(eVar);
        if (!a.a(this.f4071d, f4068e)) {
            fVar.a(new w0(this.f4071d));
        }
        return new a1(fVar);
    }

    public b f() {
        return this.f4070c;
    }

    public n h() {
        return this.f4069a;
    }

    public boolean i() {
        return this.f4069a != null;
    }
}
