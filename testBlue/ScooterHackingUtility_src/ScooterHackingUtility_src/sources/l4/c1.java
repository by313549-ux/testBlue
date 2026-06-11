package l4;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class c1 extends v {

    /* renamed from: d  reason: collision with root package name */
    private int f7603d = -1;

    public c1() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public c1(f fVar, boolean z7) {
        super(fVar, z7);
    }

    private int u() {
        if (this.f7603d < 0) {
            int i8 = 0;
            Enumeration q8 = q();
            while (q8.hasMoreElements()) {
                i8 += ((e) q8.nextElement()).c().k().h();
            }
            this.f7603d = i8;
        }
        return this.f7603d;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        q a8 = qVar.a();
        int u8 = u();
        qVar.c(49);
        qVar.i(u8);
        Enumeration q8 = q();
        while (q8.hasMoreElements()) {
            a8.j((e) q8.nextElement());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int u8 = u();
        return w1.a(u8) + 1 + u8;
    }
}
