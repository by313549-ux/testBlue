package m3;

/* loaded from: classes.dex */
public class o1 extends s1 implements s {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f8292c = v0();

    public o1(l1 l1Var) {
        super(true);
        U(l1Var);
    }

    private final boolean v0() {
        s1 C;
        o Q = Q();
        if (!(Q instanceof p)) {
            Q = null;
        }
        p pVar = (p) Q;
        if (!(pVar == null || (C = pVar.C()) == null)) {
            while (!C.M()) {
                o Q2 = C.Q();
                if (!(Q2 instanceof p)) {
                    Q2 = null;
                }
                p pVar2 = (p) Q2;
                if (pVar2 != null) {
                    C = pVar2.C();
                    if (C == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // m3.s1
    public boolean M() {
        return this.f8292c;
    }

    @Override // m3.s1
    public boolean N() {
        return true;
    }
}
