package r;

import java.util.HashSet;
import s.b;

/* loaded from: classes.dex */
public class k extends i {
    private int M0 = 0;
    private int N0 = 0;
    private int O0 = 0;
    private int P0 = 0;
    private int Q0 = 0;
    private int R0 = 0;
    private int S0 = 0;
    private int T0 = 0;
    private boolean U0 = false;
    private int V0 = 0;
    private int W0 = 0;
    protected b.a X0 = new b.a();
    b.AbstractC0137b Y0 = null;

    @Override // r.i, r.h
    public void a(f fVar) {
        q1();
    }

    public void q1() {
        for (int i8 = 0; i8 < this.L0; i8++) {
            e eVar = this.K0[i8];
            if (eVar != null) {
                eVar.R0(true);
            }
        }
    }

    public boolean r1(HashSet<e> hashSet) {
        for (int i8 = 0; i8 < this.L0; i8++) {
            if (hashSet.contains(this.K0[i8])) {
                return true;
            }
        }
        return false;
    }

    public boolean s1() {
        return this.U0;
    }
}
