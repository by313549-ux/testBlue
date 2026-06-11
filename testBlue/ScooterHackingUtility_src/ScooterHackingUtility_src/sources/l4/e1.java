package l4;

import v6.a;
import v6.i;

/* loaded from: classes.dex */
public class e1 extends s {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f7606a;

    public e1(byte[] bArr) {
        this.f7606a = a.e(bArr);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof e1)) {
            return false;
        }
        return a.a(this.f7606a, ((e1) sVar).f7606a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(20, this.f7606a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7606a.length) + 1 + this.f7606a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7606a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String m() {
        return i.b(this.f7606a);
    }

    public String toString() {
        return m();
    }
}
