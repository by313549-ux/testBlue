package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class n implements Iterable<Intent> {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<Intent> f1949a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final Context f1950c;

    /* loaded from: classes.dex */
    public interface a {
        Intent n();
    }

    private n(Context context) {
        this.f1950c = context;
    }

    public static n d(Context context) {
        return new n(context);
    }

    public n a(Intent intent) {
        this.f1949a.add(intent);
        return this;
    }

    public n b(Activity activity) {
        Intent n8 = activity instanceof a ? ((a) activity).n() : null;
        if (n8 == null) {
            n8 = g.a(activity);
        }
        if (n8 != null) {
            ComponentName component = n8.getComponent();
            if (component == null) {
                component = n8.resolveActivity(this.f1950c.getPackageManager());
            }
            c(component);
            a(n8);
        }
        return this;
    }

    public n c(ComponentName componentName) {
        int size = this.f1949a.size();
        try {
            Context context = this.f1950c;
            while (true) {
                Intent b8 = g.b(context, componentName);
                if (b8 == null) {
                    return this;
                }
                this.f1949a.add(size, b8);
                context = this.f1950c;
                componentName = b8.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e8) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e8);
        }
    }

    public void e() {
        f(null);
    }

    public void f(Bundle bundle) {
        if (!this.f1949a.isEmpty()) {
            ArrayList<Intent> arrayList = this.f1949a;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!androidx.core.content.a.g(this.f1950c, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.f1950c.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f1949a.iterator();
    }
}
