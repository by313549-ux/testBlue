package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;

/* loaded from: classes.dex */
public class a extends y {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c  reason: collision with root package name */
    private Application f2685c;

    public a(Application application) {
        this.f2685c = application;
    }

    public <T extends Application> T f() {
        return (T) this.f2685c;
    }
}
