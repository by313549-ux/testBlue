package androidx.lifecycle;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import t0.a;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements a<m> {
    @Override // t0.a
    public List<Class<? extends a<?>>> a() {
        return Collections.emptyList();
    }

    /* renamed from: c */
    public m b(Context context) {
        j.a(context);
        u.l(context);
        return u.k();
    }
}
