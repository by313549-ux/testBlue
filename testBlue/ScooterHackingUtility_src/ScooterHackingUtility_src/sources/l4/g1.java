package l4;

import v6.a;
import v6.i;

/* loaded from: classes.dex */
public class g1 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7612a;

    /* INFO: Access modifiers changed from: package-private */
    public g1(byte[] bArr) {
        this.f7612a = bArr;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof g1)) {
            return false;
        }
        return a.a(this.f7612a, ((g1) sVar).f7612a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(12, this.f7612a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7612a.length) + 1 + this.f7612a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7612a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String m() {
        return i.c(this.f7612a);
    }

    public String toString() {
        return m();
    }
}
