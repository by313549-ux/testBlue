package l4;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class n1 extends v {

    /* renamed from: d  reason: collision with root package name */
    private int f7637d = -1;

    public n1() {
    }

    public n1(e eVar) {
        super(eVar);
    }

    public n1(f fVar) {
        super(fVar, false);
    }

    public n1(e[] eVarArr) {
        super(eVarArr, false);
    }

    private int u() {
        if (this.f7637d < 0) {
            int i8 = 0;
            Enumeration q8 = q();
            while (q8.hasMoreElements()) {
                i8 += ((e) q8.nextElement()).c().l().h();
            }
            this.f7637d = i8;
        }
        return this.f7637d;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        q b8 = qVar.b();
        int u8 = u();
        qVar.c(49);
        qVar.i(u8);
        Enumeration q8 = q();
        while (q8.hasMoreElements()) {
            b8.j((e) q8.nextElement());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int u8 = u();
        return w1.a(u8) + 1 + u8;
    }
}
