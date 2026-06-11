package z2;

import f3.i;
import f3.j;
import f3.o;
import x2.d;

/* loaded from: classes.dex */
public abstract class k extends d implements i<Object> {

    /* renamed from: e  reason: collision with root package name */
    private final int f11450e;

    public k(int i8, d<Object> dVar) {
        super(dVar);
        this.f11450e = i8;
    }

    @Override // f3.i
    public int e() {
        return this.f11450e;
    }

    @Override // z2.a
    public String toString() {
        if (g() != null) {
            return super.toString();
        }
        String b8 = o.b(this);
        j.c(b8, "Reflection.renderLambdaToString(this)");
        return b8;
    }
}
