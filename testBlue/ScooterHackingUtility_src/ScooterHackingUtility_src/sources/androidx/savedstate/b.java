package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.i;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final c f3246a;

    /* renamed from: b  reason: collision with root package name */
    private final SavedStateRegistry f3247b = new SavedStateRegistry();

    private b(c cVar) {
        this.f3246a = cVar;
    }

    public static b a(c cVar) {
        return new b(cVar);
    }

    public SavedStateRegistry b() {
        return this.f3247b;
    }

    public void c(Bundle bundle) {
        i a8 = this.f3246a.a();
        if (a8.b() == i.c.INITIALIZED) {
            a8.a(new Recreator(this.f3246a));
            this.f3247b.b(a8, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public void d(Bundle bundle) {
        this.f3247b.c(bundle);
    }
}
