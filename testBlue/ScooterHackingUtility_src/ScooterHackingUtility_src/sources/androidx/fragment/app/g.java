package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* loaded from: classes.dex */
public abstract class g {
    @Deprecated
    public Fragment e(Context context, String str, Bundle bundle) {
        return Fragment.Y(context, str, bundle);
    }

    public abstract View f(int i8);

    public abstract boolean g();
}
