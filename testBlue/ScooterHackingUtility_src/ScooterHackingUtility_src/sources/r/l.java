package r;

import java.util.ArrayList;
import o.c;

/* loaded from: classes.dex */
public class l extends e {
    public ArrayList<e> K0 = new ArrayList<>();

    public void c(e eVar) {
        this.K0.add(eVar);
        if (eVar.I() != null) {
            ((l) eVar.I()).q1(eVar);
        }
        eVar.Z0(this);
    }

    public ArrayList<e> o1() {
        return this.K0;
    }

    public void p1() {
        ArrayList<e> arrayList = this.K0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                e eVar = this.K0.get(i8);
                if (eVar instanceof l) {
                    ((l) eVar).p1();
                }
            }
        }
    }

    public void q1(e eVar) {
        this.K0.remove(eVar);
        eVar.r0();
    }

    @Override // r.e
    public void r0() {
        this.K0.clear();
        super.r0();
    }

    public void r1() {
        this.K0.clear();
    }

    @Override // r.e
    public void t0(c cVar) {
        super.t0(cVar);
        int size = this.K0.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.K0.get(i8).t0(cVar);
        }
    }
}
