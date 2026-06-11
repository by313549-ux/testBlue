package l4;

import v6.a;
import v6.i;

/* loaded from: classes.dex */
public class y extends s {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f7684a;

    /* INFO: Access modifiers changed from: package-private */
    public y(byte[] bArr) {
        this.f7684a = bArr;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof y)) {
            return false;
        }
        return a.a(this.f7684a, ((y) sVar).f7684a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.c(23);
        int length = this.f7684a.length;
        qVar.i(length);
        for (int i8 = 0; i8 != length; i8++) {
            qVar.c(this.f7684a[i8]);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        int length = this.f7684a.length;
        return w1.a(length) + 1 + length;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(this.f7684a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String toString() {
        return i.b(this.f7684a);
    }
}
