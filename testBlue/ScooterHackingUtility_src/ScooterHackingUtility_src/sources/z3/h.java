package z3;

import f3.j;
import g4.g;
import t3.f0;
import t3.y;

/* loaded from: classes.dex */
public final class h extends f0 {

    /* renamed from: c  reason: collision with root package name */
    private final String f11468c;

    /* renamed from: d  reason: collision with root package name */
    private final long f11469d;

    /* renamed from: e  reason: collision with root package name */
    private final g f11470e;

    public h(String str, long j8, g gVar) {
        j.d(gVar, "source");
        this.f11468c = str;
        this.f11469d = j8;
        this.f11470e = gVar;
    }

    @Override // t3.f0
    public long g() {
        return this.f11469d;
    }

    @Override // t3.f0
    public y h() {
        String str = this.f11468c;
        if (str != null) {
            return y.f10388g.b(str);
        }
        return null;
    }

    @Override // t3.f0
    public g j() {
        return this.f11470e;
    }
}
