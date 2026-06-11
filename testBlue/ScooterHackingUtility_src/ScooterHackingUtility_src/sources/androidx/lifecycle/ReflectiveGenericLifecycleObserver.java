package androidx.lifecycle;

import androidx.lifecycle.b;
import androidx.lifecycle.i;

/* INFO: Access modifiers changed from: package-private */
@Deprecated
/* loaded from: classes.dex */
public class ReflectiveGenericLifecycleObserver implements k {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2677a;

    /* renamed from: b  reason: collision with root package name */
    private final b.a f2678b;

    /* INFO: Access modifiers changed from: package-private */
    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f2677a = obj;
        this.f2678b = b.f2687c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.k
    public void d(m mVar, i.b bVar) {
        this.f2678b.a(mVar, bVar, this.f2677a);
    }
}
