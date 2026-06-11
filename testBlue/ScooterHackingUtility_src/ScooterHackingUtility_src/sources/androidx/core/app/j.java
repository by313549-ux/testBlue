package androidx.core.app;

import android.app.Notification;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.app.h;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.Field;
import java.util.List;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j {

    /* renamed from: b  reason: collision with root package name */
    private static Field f1940b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f1941c;

    /* renamed from: a  reason: collision with root package name */
    private static final Object f1939a = new Object();

    /* renamed from: d  reason: collision with root package name */
    private static final Object f1942d = new Object();

    public static SparseArray<Bundle> a(List<Bundle> list) {
        int size = list.size();
        SparseArray<Bundle> sparseArray = null;
        for (int i8 = 0; i8 < size; i8++) {
            Bundle bundle = list.get(i8);
            if (bundle != null) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                sparseArray.put(i8, bundle);
            }
        }
        return sparseArray;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Bundle b(h.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat e8 = aVar.e();
        bundle.putInt("icon", e8 != null ? e8.c() : 0);
        bundle.putCharSequence("title", aVar.i());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.d() != null ? new Bundle(aVar.d()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", e(aVar.f()));
        bundle.putBoolean("showsUserInterface", aVar.h());
        bundle.putInt("semanticAction", aVar.g());
        return bundle;
    }

    public static Bundle c(Notification notification) {
        String str;
        String str2;
        synchronized (f1939a) {
            if (f1941c) {
                return null;
            }
            try {
                if (f1940b == null) {
                    Field declaredField = Notification.class.getDeclaredField("extras");
                    if (!Bundle.class.isAssignableFrom(declaredField.getType())) {
                        Log.e("NotificationCompat", "Notification.extras field is not of type Bundle");
                        f1941c = true;
                        return null;
                    }
                    declaredField.setAccessible(true);
                    f1940b = declaredField;
                }
                Bundle bundle = (Bundle) f1940b.get(notification);
                if (bundle == null) {
                    bundle = new Bundle();
                    f1940b.set(notification, bundle);
                }
                return bundle;
            } catch (IllegalAccessException e8) {
                e = e8;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f1941c = true;
                return null;
            } catch (NoSuchFieldException e9) {
                e = e9;
                str = "NotificationCompat";
                str2 = "Unable to access notification extras";
                Log.e(str, str2, e);
                f1941c = true;
                return null;
            }
        }
    }

    private static Bundle d(l lVar) {
        new Bundle();
        throw null;
    }

    private static Bundle[] e(l[] lVarArr) {
        if (lVarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[lVarArr.length];
        for (int i8 = 0; i8 < lVarArr.length; i8++) {
            bundleArr[i8] = d(lVarArr[i8]);
        }
        return bundleArr;
    }

    public static Bundle f(Notification.Builder builder, h.a aVar) {
        IconCompat e8 = aVar.e();
        builder.addAction(e8 != null ? e8.c() : 0, aVar.i(), aVar.a());
        Bundle bundle = new Bundle(aVar.d());
        if (aVar.f() != null) {
            bundle.putParcelableArray("android.support.remoteInputs", e(aVar.f()));
        }
        if (aVar.c() != null) {
            bundle.putParcelableArray("android.support.dataRemoteInputs", e(aVar.c()));
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        return bundle;
    }
}
