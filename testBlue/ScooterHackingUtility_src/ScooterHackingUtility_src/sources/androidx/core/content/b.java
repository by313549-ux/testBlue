package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.core.app.d;
import e0.c;

/* loaded from: classes.dex */
public final class b {
    public static int a(Context context, String str, int i8, int i9, String str2) {
        if (context.checkPermission(str, i8, i9) == -1) {
            return -1;
        }
        String c8 = d.c(str);
        if (c8 == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i9);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return (Process.myUid() == i9 && c.a(context.getPackageName(), str2) ? d.a(context, i9, c8, str2) : d.b(context, c8, str2)) == 0 ? 0 : -2;
    }

    public static int b(Context context, String str) {
        return a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
