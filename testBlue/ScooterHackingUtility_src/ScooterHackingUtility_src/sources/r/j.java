package r;

import o.d;
import r.e;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    static boolean[] f9644a = new boolean[3];

    /* INFO: Access modifiers changed from: package-private */
    public static void a(f fVar, d dVar, e eVar) {
        eVar.f9607t = -1;
        eVar.f9609u = -1;
        e.b bVar = fVar.Z[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar.Z[0] == e.b.MATCH_PARENT) {
            int i8 = eVar.O.f9555g;
            int U = fVar.U() - eVar.Q.f9555g;
            d dVar2 = eVar.O;
            dVar2.f9557i = dVar.q(dVar2);
            d dVar3 = eVar.Q;
            dVar3.f9557i = dVar.q(dVar3);
            dVar.f(eVar.O.f9557i, i8);
            dVar.f(eVar.Q.f9557i, U);
            eVar.f9607t = 2;
            eVar.L0(i8, U);
        }
        if (fVar.Z[1] != bVar2 && eVar.Z[1] == e.b.MATCH_PARENT) {
            int i9 = eVar.P.f9555g;
            int v7 = fVar.v() - eVar.R.f9555g;
            d dVar4 = eVar.P;
            dVar4.f9557i = dVar.q(dVar4);
            d dVar5 = eVar.R;
            dVar5.f9557i = dVar.q(dVar5);
            dVar.f(eVar.P.f9557i, i9);
            dVar.f(eVar.R.f9557i, v7);
            if (eVar.f9592l0 > 0 || eVar.T() == 8) {
                d dVar6 = eVar.S;
                dVar6.f9557i = dVar.q(dVar6);
                dVar.f(eVar.S.f9557i, eVar.f9592l0 + i9);
            }
            eVar.f9609u = 2;
            eVar.c1(i9, v7);
        }
    }

    public static final boolean b(int i8, int i9) {
        return (i8 & i9) == i9;
    }
}
