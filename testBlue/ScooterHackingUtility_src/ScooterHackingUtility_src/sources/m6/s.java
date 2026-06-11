package m6;

import java.util.Objects;
import m6.f;
import m6.h;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class s {
    /* INFO: Access modifiers changed from: package-private */
    public static r a(j jVar, m mVar, h hVar) {
        double d8;
        Objects.requireNonNull(mVar, "publicKey == null");
        Objects.requireNonNull(hVar, "address == null");
        int c8 = jVar.d().c();
        byte[][] a8 = mVar.a();
        r[] rVarArr = new r[a8.length];
        for (int i8 = 0; i8 < a8.length; i8++) {
            rVarArr[i8] = new r(0, a8[i8]);
        }
        h.b f8 = new h.b().g(hVar.b()).h(hVar.c()).n(hVar.e()).o(0).p(hVar.g()).f(hVar.a());
        while (true) {
            h hVar2 = (h) f8.l();
            if (c8 <= 1) {
                return rVarArr[0];
            }
            int i9 = 0;
            while (true) {
                d8 = c8 / 2;
                if (i9 >= ((int) Math.floor(d8))) {
                    break;
                }
                hVar2 = (h) new h.b().g(hVar2.b()).h(hVar2.c()).n(hVar2.e()).o(hVar2.f()).p(i9).f(hVar2.a()).l();
                int i10 = i9 * 2;
                rVarArr[i9] = b(jVar, rVarArr[i10], rVarArr[i10 + 1], hVar2);
                i9++;
            }
            if (c8 % 2 == 1) {
                rVarArr[(int) Math.floor(d8)] = rVarArr[c8 - 1];
            }
            c8 = (int) Math.ceil(c8 / 2.0d);
            f8 = new h.b().g(hVar2.b()).h(hVar2.c()).n(hVar2.e()).o(hVar2.f() + 1).p(hVar2.g()).f(hVar2.a());
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static r b(j jVar, r rVar, r rVar2, n nVar) {
        Objects.requireNonNull(rVar, "left == null");
        Objects.requireNonNull(rVar2, "right == null");
        if (rVar.c() == rVar2.c()) {
            Objects.requireNonNull(nVar, "address == null");
            byte[] f8 = jVar.f();
            if (nVar instanceof h) {
                h hVar = (h) nVar;
                nVar = (h) new h.b().g(hVar.b()).h(hVar.c()).n(hVar.e()).o(hVar.f()).p(hVar.g()).f(0).l();
            } else if (nVar instanceof f) {
                f fVar = (f) nVar;
                nVar = (f) new f.b().g(fVar.b()).h(fVar.c()).m(fVar.e()).n(fVar.f()).f(0).k();
            }
            byte[] c8 = jVar.c().c(f8, nVar.d());
            if (nVar instanceof h) {
                h hVar2 = (h) nVar;
                nVar = (h) new h.b().g(hVar2.b()).h(hVar2.c()).n(hVar2.e()).o(hVar2.f()).p(hVar2.g()).f(1).l();
            } else if (nVar instanceof f) {
                f fVar2 = (f) nVar;
                nVar = (f) new f.b().g(fVar2.b()).h(fVar2.c()).m(fVar2.e()).n(fVar2.f()).f(1).k();
            }
            byte[] c9 = jVar.c().c(f8, nVar.d());
            if (nVar instanceof h) {
                h hVar3 = (h) nVar;
                nVar = (h) new h.b().g(hVar3.b()).h(hVar3.c()).n(hVar3.e()).o(hVar3.f()).p(hVar3.g()).f(2).l();
            } else if (nVar instanceof f) {
                f fVar3 = (f) nVar;
                nVar = (f) new f.b().g(fVar3.b()).h(fVar3.c()).m(fVar3.e()).n(fVar3.f()).f(2).k();
            }
            byte[] c10 = jVar.c().c(f8, nVar.d());
            int b8 = jVar.d().b();
            byte[] bArr = new byte[b8 * 2];
            for (int i8 = 0; i8 < b8; i8++) {
                bArr[i8] = (byte) (rVar.d()[i8] ^ c9[i8]);
            }
            for (int i9 = 0; i9 < b8; i9++) {
                bArr[i9 + b8] = (byte) (rVar2.d()[i9] ^ c10[i9]);
            }
            return new r(rVar.c(), jVar.c().b(c8, bArr));
        }
        throw new IllegalStateException("height of both nodes must be equal");
    }
}
