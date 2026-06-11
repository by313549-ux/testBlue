package l4;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class e0 extends t {
    public e0() {
    }

    public e0(f fVar) {
        super(fVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.c(48);
        qVar.c(128);
        Enumeration p8 = p();
        while (p8.hasMoreElements()) {
            qVar.j((e) p8.nextElement());
        }
        qVar.c(0);
        qVar.c(0);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        Enumeration p8 = p();
        int i8 = 0;
        while (p8.hasMoreElements()) {
            i8 += ((e) p8.nextElement()).c().h();
        }
        return i8 + 2 + 2;
    }
}
