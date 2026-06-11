package c;

import android.content.Context;
import android.content.Intent;
import c.a;

/* loaded from: classes.dex */
public final class c extends a<String, Boolean> {
    /* renamed from: d */
    public Intent a(Context context, String str) {
        return b.e(new String[]{str});
    }

    /* renamed from: e */
    public a.C0057a<Boolean> b(Context context, String str) {
        if (str == null) {
            return new a.C0057a<>(Boolean.FALSE);
        }
        if (androidx.core.content.a.a(context, str) == 0) {
            return new a.C0057a<>(Boolean.TRUE);
        }
        return null;
    }

    /* renamed from: f */
    public Boolean c(int i8, Intent intent) {
        if (intent == null || i8 != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || intArrayExtra.length == 0) {
            return Boolean.FALSE;
        }
        boolean z7 = false;
        if (intArrayExtra[0] == 0) {
            z7 = true;
        }
        return Boolean.valueOf(z7);
    }
}
