package l4;

import java.util.Enumeration;

/* loaded from: classes.dex */
public class a1 extends t {

    /* renamed from: c  reason: collision with root package name */
    private int f7588c = -1;

    public a1() {
    }

    public a1(f fVar) {
        super(fVar);
    }

    private int r() {
        if (this.f7588c < 0) {
            int i8 = 0;
            Enumeration p8 = p();
            while (p8.hasMoreElements()) {
                i8 += ((e) p8.nextElement()).c().k().h();
            }
            this.f7588c = i8;
        }
        return this.f7588c;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        q a8 = qVar.a();
        int r8 = r();
        qVar.c(48);
        qVar.i(r8);
        Enumeration p8 = p();
        while (p8.hasMoreElements()) {
            a8.j((e) p8.nextElement());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int r8 = r();
        return w1.a(r8) + 1 + r8;
    }
}
