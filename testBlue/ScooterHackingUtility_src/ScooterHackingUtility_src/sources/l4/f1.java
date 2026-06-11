package l4;

/* loaded from: classes.dex */
public class f1 extends x {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f7609g = new byte[0];

    public f1(boolean z7, int i8, e eVar) {
        super(z7, i8, eVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        int i8 = 160;
        if (!this.f7680c) {
            s k8 = this.f7682e.c().k();
            if (this.f7681d) {
                qVar.k(160, this.f7679a);
                qVar.i(k8.h());
                qVar.j(k8);
                return;
            }
            if (!k8.j()) {
                i8 = 128;
            }
            qVar.k(i8, this.f7679a);
            qVar.h(k8);
            return;
        }
        qVar.f(160, this.f7679a, f7609g);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int b8;
        if (this.f7680c) {
            return w1.b(this.f7679a) + 1;
        }
        int h8 = this.f7682e.c().k().h();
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
        return this.f7682e.c().k().j();
    }
}
