package l4;

import v6.a;

/* loaded from: classes.dex */
public class s0 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7660a;

    public s0(byte[] bArr) {
        this.f7660a = a.e(bArr);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof s0)) {
            return false;
        }
        return a.a(this.f7660a, ((s0) sVar).f7660a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(25, this.f7660a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7660a.length) + 1 + this.f7660a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7660a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }
}
