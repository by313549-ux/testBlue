package l4;

import v6.a;

/* loaded from: classes.dex */
public class m0 extends s {

    /* renamed from: a  reason: collision with root package name */
    private final char[] f7630a;

    /* INFO: Access modifiers changed from: package-private */
    public m0(char[] cArr) {
        this.f7630a = cArr;
    }

    @Override // l4.s
    protected boolean f(s sVar) {
        if (!(sVar instanceof m0)) {
            return false;
        }
        return a.b(this.f7630a, ((m0) sVar).f7630a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public void g(q qVar) {
        qVar.c(30);
        qVar.i(this.f7630a.length * 2);
        int i8 = 0;
        while (true) {
            char[] cArr = this.f7630a;
            if (i8 != cArr.length) {
                char c8 = cArr[i8];
                qVar.c((byte) (c8 >> '\b'));
                qVar.c((byte) c8);
                i8++;
            } else {
                return;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public int h() {
        return w1.a(this.f7630a.length * 2) + 1 + (this.f7630a.length * 2);
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.x(this.f7630a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return false;
    }

    public String m() {
        return new String(this.f7630a);
    }

    public String toString() {
        return m();
    }
}
