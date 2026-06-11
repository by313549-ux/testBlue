package m3;

import f3.j;

/* loaded from: classes.dex */
public abstract class r1 extends w implements v0, g1 {

    /* renamed from: e  reason: collision with root package name */
    public s1 f8300e;

    public final s1 C() {
        s1 s1Var = this.f8300e;
        if (s1Var == null) {
            j.m("job");
        }
        return s1Var;
    }

    public final void D(s1 s1Var) {
        this.f8300e = s1Var;
    }

    @Override // m3.g1
    public boolean a() {
        return true;
    }

    @Override // m3.v0
    public void d() {
        s1 s1Var = this.f8300e;
        if (s1Var == null) {
            j.m("job");
        }
        s1Var.j0(this);
    }

    @Override // m3.g1
    public w1 h() {
        return null;
    }

    @Override // kotlinx.coroutines.internal.n
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m0.a(this));
        sb.append('@');
        sb.append(m0.b(this));
        sb.append("[job@");
        s1 s1Var = this.f8300e;
        if (s1Var == null) {
            j.m("job");
        }
        sb.append(m0.b(s1Var));
        sb.append(']');
        return sb.toString();
    }
}
