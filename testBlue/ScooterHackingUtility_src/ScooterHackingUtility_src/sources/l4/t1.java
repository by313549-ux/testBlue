package l4;

import java.util.Enumeration;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class t1 extends t {

    /* renamed from: c  reason: collision with root package name */
    private byte[] f7665c;

    /* INFO: Access modifiers changed from: package-private */
    public t1(byte[] bArr) {
        this.f7665c = bArr;
    }

    private void r() {
        s1 s1Var = new s1(this.f7665c);
        while (s1Var.hasMoreElements()) {
            this.f7663a.addElement(s1Var.nextElement());
        }
        this.f7665c = null;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        byte[] bArr = this.f7665c;
        if (bArr != null) {
            qVar.g(48, bArr);
        } else {
            super.l().g(qVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        byte[] bArr = this.f7665c;
        return bArr != null ? w1.a(bArr.length) + 1 + this.f7665c.length : super.l().h();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.t, l4.s
    public s k() {
        if (this.f7665c != null) {
            r();
        }
        return super.k();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.t, l4.s
    public s l() {
        if (this.f7665c != null) {
            r();
        }
        return super.l();
    }

    @Override // l4.t
    public synchronized e o(int i8) {
        if (this.f7665c != null) {
            r();
        }
        return super.o(i8);
    }

    @Override // l4.t
    public synchronized Enumeration p() {
        byte[] bArr = this.f7665c;
        if (bArr == null) {
            return super.p();
        }
        return new s1(bArr);
    }

    @Override // l4.t
    public synchronized int size() {
        if (this.f7665c != null) {
            r();
        }
        return super.size();
    }
}
