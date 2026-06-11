package l4;

import v6.a;

/* loaded from: classes.dex */
public class i1 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7618a;

    public i1(byte[] bArr) {
        this.f7618a = a.e(bArr);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof i1)) {
            return false;
        }
        return a.a(this.f7618a, ((i1) sVar).f7618a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(21, this.f7618a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7618a.length) + 1 + this.f7618a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7618a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }
}
