package b3;

import f3.j;

/* loaded from: classes.dex */
public class a extends a3.a {
    @Override // a3.a
    public void a(Throwable th, Throwable th2) {
        j.d(th, "cause");
        j.d(th2, "exception");
        th.addSuppressed(th2);
    }
}
