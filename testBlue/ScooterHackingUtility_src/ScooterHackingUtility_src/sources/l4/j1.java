package l4;

import v6.a;
import v6.i;

/* loaded from: classes.dex */
public class j1 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7625a;

    /* INFO: Access modifiers changed from: package-private */
    public j1(byte[] bArr) {
        this.f7625a = bArr;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof j1)) {
            return false;
        }
        return a.a(this.f7625a, ((j1) sVar).f7625a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(26, this.f7625a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7625a.length) + 1 + this.f7625a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7625a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String m() {
        return i.b(this.f7625a);
    }

    public String toString() {
        return m();
    }
}
