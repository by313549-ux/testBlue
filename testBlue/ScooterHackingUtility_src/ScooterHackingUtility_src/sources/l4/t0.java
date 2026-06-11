package l4;

import v6.a;
import v6.i;

/* loaded from: classes.dex */
public class t0 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7664a;

    /* INFO: Access modifiers changed from: package-private */
    public t0(byte[] bArr) {
        this.f7664a = bArr;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof t0)) {
            return false;
        }
        return a.a(this.f7664a, ((t0) sVar).f7664a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(22, this.f7664a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7664a.length) + 1 + this.f7664a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7664a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String m() {
        return i.b(this.f7664a);
    }

    public String toString() {
        return m();
    }
}
