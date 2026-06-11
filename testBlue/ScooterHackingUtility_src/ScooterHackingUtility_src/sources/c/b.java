package c;

import android.content.Context;
import android.content.Intent;
import c.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class b extends a<String[], Map<String, Boolean>> {
    /* INFO: Access modifiers changed from: package-private */
    public static Intent e(String[] strArr) {
        return new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
    }

    /* renamed from: d */
    public Intent a(Context context, String[] strArr) {
        return e(strArr);
    }

    /* renamed from: f */
    public a.C0057a<Map<String, Boolean>> b(Context context, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return new a.C0057a<>(Collections.emptyMap());
        }
        n.a aVar = new n.a();
        boolean z7 = true;
        for (String str : strArr) {
            boolean z8 = androidx.core.content.a.a(context, str) == 0;
            aVar.put(str, Boolean.valueOf(z8));
            if (!z8) {
                z7 = false;
            }
        }
        if (z7) {
            return new a.C0057a<>(aVar);
        }
        return null;
    }

    /* renamed from: g */
    public Map<String, Boolean> c(int i8, Intent intent) {
        if (i8 == -1 && intent != null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (intArrayExtra == null || stringArrayExtra == null) {
                return Collections.emptyMap();
            }
            HashMap hashMap = new HashMap();
            int length = stringArrayExtra.length;
            for (int i9 = 0; i9 < length; i9++) {
                hashMap.put(stringArrayExtra[i9], Boolean.valueOf(intArrayExtra[i9] == 0));
            }
            return hashMap;
        }
        return Collections.emptyMap();
    }
}
