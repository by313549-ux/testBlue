package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;

/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f1859a = (IconCompat) aVar.v(remoteActionCompat.f1859a, 1);
        remoteActionCompat.f1860b = aVar.l(remoteActionCompat.f1860b, 2);
        remoteActionCompat.f1861c = aVar.l(remoteActionCompat.f1861c, 3);
        remoteActionCompat.f1862d = (PendingIntent) aVar.r(remoteActionCompat.f1862d, 4);
        remoteActionCompat.f1863e = aVar.h(remoteActionCompat.f1863e, 5);
        remoteActionCompat.f1864f = aVar.h(remoteActionCompat.f1864f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f1859a, 1);
        aVar.D(remoteActionCompat.f1860b, 2);
        aVar.D(remoteActionCompat.f1861c, 3);
        aVar.H(remoteActionCompat.f1862d, 4);
        aVar.z(remoteActionCompat.f1863e, 5);
        aVar.z(remoteActionCompat.f1864f, 6);
    }
}
