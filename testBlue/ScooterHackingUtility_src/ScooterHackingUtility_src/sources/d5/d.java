package d5;

import java.util.Enumeration;
import l4.a1;
import l4.e;
import l4.f;
import l4.j;
import l4.m;
import l4.n0;
import l4.s;
import l4.t;

/* loaded from: classes.dex */
public class d extends m {

    /* renamed from: a  reason: collision with root package name */
    private a f5782a;

    /* renamed from: c  reason: collision with root package name */
    private n0 f5783c;

    public d(a aVar, e eVar) {
        this.f5783c = new n0(eVar);
        this.f5782a = aVar;
    }

    public d(a aVar, byte[] bArr) {
        this.f5783c = new n0(bArr);
        this.f5782a = aVar;
    }

    public d(t tVar) {
        if (tVar.size() == 2) {
            Enumeration p8 = tVar.p();
            this.f5782a = a.g(p8.nextElement());
            this.f5783c = n0.s(p8.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + tVar.size());
    }

    public static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(t.m(obj));
        }
        return null;
    }

    @Override // l4.m, l4.e
    public s c() {
        f fVar = new f();
        fVar.a(this.f5782a);
        fVar.a(this.f5783c);
        return new a1(fVar);
    }

    public a f() {
        return this.f5782a;
    }

    public a g() {
        return this.f5782a;
    }

    public n0 i() {
        return this.f5783c;
    }

    public s j() {
        return new j(this.f5783c.p()).C();
    }
}
