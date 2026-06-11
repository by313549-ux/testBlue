package l4;

import v6.a;

/* loaded from: classes.dex */
public class i extends s {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f7617a;

    /* INFO: Access modifiers changed from: package-private */
    public i(byte[] bArr) {
        this.f7617a = bArr;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof i)) {
            return false;
        }
        return a.a(this.f7617a, ((i) sVar).f7617a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(24, this.f7617a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int length = this.f7617a.length;
        return w1.a(length) + 1 + length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7617a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }
}
