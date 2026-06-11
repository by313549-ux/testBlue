package l4;

/* loaded from: classes.dex */
public class o1 extends x {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f7644g = new byte[0];

    public o1(boolean z7, int i8, e eVar) {
        super(z7, i8, eVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        int i8 = 160;
        if (!this.f7680c) {
            s l8 = this.f7682e.c().l();
            if (this.f7681d) {
                qVar.k(160, this.f7679a);
                qVar.i(l8.h());
                qVar.j(l8);
                return;
            }
            if (!l8.j()) {
                i8 = 128;
            }
            qVar.k(i8, this.f7679a);
            qVar.h(l8);
            return;
        }
        qVar.f(160, this.f7679a, f7644g);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int b8;
        if (this.f7680c) {
            return w1.b(this.f7679a) + 1;
        }
        int h8 = this.f7682e.c().l().h();
        if (this.f7681d) {
            b8 = w1.b(this.f7679a) + w1.a(h8);
        } else {
            h8--;
            b8 = w1.b(this.f7679a);
        }
        return b8 + h8;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        if (this.f7680c || this.f7681d) {
            return true;
        }
        return this.f7682e.c().l().j();
    }
}
