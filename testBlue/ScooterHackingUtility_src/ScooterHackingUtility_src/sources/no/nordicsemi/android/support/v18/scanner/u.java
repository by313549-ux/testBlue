package no.nordicsemi.android.support.v18.scanner;

import java.lang.ref.WeakReference;
import java.util.List;
import s3.a;

/* loaded from: classes.dex */
class u extends a {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<a> f8861a;

    /* INFO: Access modifiers changed from: package-private */
    public u(a aVar) {
        this.f8861a = new WeakReference<>(aVar);
    }

    @Override // s3.a
    public void a(List<s> list) {
        a aVar = this.f8861a.get();
        if (aVar != null) {
            aVar.a(list);
        }
    }

    @Override // s3.a
    public void b(int i8) {
        a aVar = this.f8861a.get();
        if (aVar != null) {
            aVar.b(i8);
        }
    }

    @Override // s3.a
    public void c(int i8, s sVar) {
        a aVar = this.f8861a.get();
        if (aVar != null) {
            aVar.c(i8, sVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a d() {
        return this.f8861a.get();
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.f8861a.get() == null;
    }
}
