package r;

import java.util.ArrayList;
import java.util.Arrays;
import s.o;

/* loaded from: classes.dex */
public class i extends e implements h {
    public e[] K0 = new e[4];
    public int L0 = 0;

    @Override // r.h
    public void a(f fVar) {
    }

    @Override // r.h
    public void b() {
        this.L0 = 0;
        Arrays.fill(this.K0, (Object) null);
    }

    @Override // r.h
    public void c(e eVar) {
        if (eVar != this && eVar != null) {
            int i8 = this.L0 + 1;
            e[] eVarArr = this.K0;
            if (i8 > eVarArr.length) {
                this.K0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
            }
            e[] eVarArr2 = this.K0;
            int i9 = this.L0;
            eVarArr2[i9] = eVar;
            this.L0 = i9 + 1;
        }
    }

    public void o1(ArrayList<o> arrayList, int i8, o oVar) {
        for (int i9 = 0; i9 < this.L0; i9++) {
            oVar.a(this.K0[i9]);
        }
        for (int i10 = 0; i10 < this.L0; i10++) {
            s.i.a(this.K0[i10], i8, arrayList, oVar);
        }
    }

    public int p1(int i8) {
        int i9;
        int i10;
        for (int i11 = 0; i11 < this.L0; i11++) {
            e eVar = this.K0[i11];
            if (i8 == 0 && (i10 = eVar.H0) != -1) {
                return i10;
            }
            if (i8 == 1 && (i9 = eVar.I0) != -1) {
                return i9;
            }
        }
        return -1;
    }
}
