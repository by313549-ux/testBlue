package s;

import s.f;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: m  reason: collision with root package name */
    public int f9822m;

    public g(p pVar) {
        super(pVar);
        this.f9805e = pVar instanceof l ? f.a.HORIZONTAL_DIMENSION : f.a.VERTICAL_DIMENSION;
    }

    @Override // s.f
    public void d(int i8) {
        if (!this.f9810j) {
            this.f9810j = true;
            this.f9807g = i8;
            for (d dVar : this.f9811k) {
                dVar.a(dVar);
            }
        }
    }
}
