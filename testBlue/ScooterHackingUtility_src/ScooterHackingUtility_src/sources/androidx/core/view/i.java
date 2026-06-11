package androidx.core.view;

import android.os.Build;
import android.view.Menu;
import z.a;

/* loaded from: classes.dex */
public final class i {
    public static void a(Menu menu, boolean z7) {
        if (menu instanceof a) {
            ((a) menu).setGroupDividerEnabled(z7);
        } else if (Build.VERSION.SDK_INT >= 28) {
            menu.setGroupDividerEnabled(z7);
        }
    }
}
