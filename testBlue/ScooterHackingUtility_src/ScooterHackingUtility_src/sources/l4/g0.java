package l4;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class g0 extends v {
    public g0() {
    }

    public g0(e eVar) {
        super(eVar);
    }

    public g0(f fVar) {
        super(fVar, false);
    }

    public g0(e[] eVarArr) {
        super(eVarArr, false);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.c(49);
        qVar.c(128);
        Enumeration q8 = q();
        while (q8.hasMoreElements()) {
            qVar.j((e) q8.nextElement());
        }
        qVar.c(0);
        qVar.c(0);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        Enumeration q8 = q();
        int i8 = 0;
        while (q8.hasMoreElements()) {
            i8 += ((e) q8.nextElement()).c().h();
        }
        return i8 + 2 + 2;
    }
}
