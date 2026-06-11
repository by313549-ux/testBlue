package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f2041a;

    /* renamed from: b  reason: collision with root package name */
    private final CopyOnWriteArrayList<l> f2042b = new CopyOnWriteArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final Map<l, Object> f2043c = new HashMap();

    public j(Runnable runnable) {
        this.f2041a = runnable;
    }

    public void a(Menu menu, MenuInflater menuInflater) {
        Iterator<l> it = this.f2042b.iterator();
        while (it.hasNext()) {
            it.next().a(menu, menuInflater);
        }
    }

    public boolean b(MenuItem menuItem) {
        Iterator<l> it = this.f2042b.iterator();
        while (it.hasNext()) {
            if (it.next().b(menuItem)) {
                return true;
            }
        }
        return false;
    }
}
