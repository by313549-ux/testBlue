package l4;

import v6.a;
import v6.i;

/* loaded from: classes.dex */
public class r0 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7655a;

    /* INFO: Access modifiers changed from: package-private */
    public r0(byte[] bArr) {
        this.f7655a = bArr;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof r0)) {
            return false;
        }
        return a.a(this.f7655a, ((r0) sVar).f7655a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.g(27, this.f7655a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7655a.length) + 1 + this.f7655a.length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7655a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String m() {
        return i.b(this.f7655a);
    }

    public String toString() {
        return m();
    }
}
