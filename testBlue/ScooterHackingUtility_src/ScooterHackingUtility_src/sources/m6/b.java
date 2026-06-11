package m6;

import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import m6.i;
import v6.d;

/* loaded from: classes.dex */
public class b implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, a> f8366a = new TreeMap();

    /* INFO: Access modifiers changed from: package-private */
    public b() {
    }

    /* INFO: Access modifiers changed from: package-private */
    public b(o oVar, long j8, byte[] bArr, byte[] bArr2) {
        for (long j9 = 0; j9 < j8; j9++) {
            g(oVar, j9, bArr, bArr2);
        }
    }

    private void g(o oVar, long j8, byte[] bArr, byte[] bArr2) {
        u g8 = oVar.g();
        int d8 = g8.d();
        long j9 = x.j(j8, d8);
        int i8 = x.i(j8, d8);
        i iVar = (i) new i.b().h(j9).p(i8).l();
        int i9 = (1 << d8) - 1;
        if (i8 < i9) {
            if (a(0) == null || i8 == 0) {
                c(0, new a(g8, bArr, bArr2, iVar));
            }
            e(0, bArr, bArr2, iVar);
        }
        for (int i10 = 1; i10 < oVar.d(); i10++) {
            int i11 = x.i(j9, d8);
            j9 = x.j(j9, d8);
            i iVar2 = (i) new i.b().g(i10).h(j9).p(i11).l();
            if (i11 < i9 && x.m(j8, d8, i10)) {
                if (a(i10) == null) {
                    c(i10, new a(oVar.g(), bArr, bArr2, iVar2));
                }
                e(i10, bArr, bArr2, iVar2);
            }
        }
    }

    public a a(int i8) {
        return this.f8366a.get(d.b(i8));
    }

    public void c(int i8, a aVar) {
        this.f8366a.put(d.b(i8), aVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void d(u uVar) {
        for (Integer num : this.f8366a.keySet()) {
            a aVar = this.f8366a.get(num);
            aVar.h(uVar);
            aVar.i();
        }
    }

    public a e(int i8, byte[] bArr, byte[] bArr2, i iVar) {
        return this.f8366a.put(d.b(i8), this.f8366a.get(d.b(i8)).d(bArr, bArr2, iVar));
    }
}
