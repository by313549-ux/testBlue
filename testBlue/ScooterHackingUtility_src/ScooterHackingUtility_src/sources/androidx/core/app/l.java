package androidx.core.app;

import android.app.RemoteInput;

/* loaded from: classes.dex */
public final class l {
    static RemoteInput a(l lVar) {
        throw null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static RemoteInput[] b(l[] lVarArr) {
        if (lVarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[lVarArr.length];
        for (int i8 = 0; i8 < lVarArr.length; i8++) {
            remoteInputArr[i8] = a(lVarArr[i8]);
        }
        return remoteInputArr;
    }
}
