package androidx.lifecycle;

import androidx.lifecycle.i;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CompositeGeneratedAdaptersObserver implements k {

    /* renamed from: a  reason: collision with root package name */
    private final g[] f2653a;

    /* INFO: Access modifiers changed from: package-private */
    public CompositeGeneratedAdaptersObserver(g[] gVarArr) {
        this.f2653a = gVarArr;
    }

    @Override // androidx.lifecycle.k
    public void d(m mVar, i.b bVar) {
        q qVar = new q();
        for (g gVar : this.f2653a) {
            gVar.a(mVar, bVar, false, qVar);
        }
        for (g gVar2 : this.f2653a) {
            gVar2.a(mVar, bVar, true, qVar);
        }
    }
}
