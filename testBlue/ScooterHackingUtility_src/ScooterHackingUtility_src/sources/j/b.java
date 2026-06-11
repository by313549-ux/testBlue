package j;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import n.g;
import z.c;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    final Context f7125a;

    /* renamed from: b  reason: collision with root package name */
    private g<z.b, MenuItem> f7126b;

    /* renamed from: c  reason: collision with root package name */
    private g<c, SubMenu> f7127c;

    /* INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        this.f7125a = context;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof z.b)) {
            return menuItem;
        }
        z.b bVar = (z.b) menuItem;
        if (this.f7126b == null) {
            this.f7126b = new g<>();
        }
        MenuItem menuItem2 = this.f7126b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f7125a, bVar);
        this.f7126b.put(bVar, cVar);
        return cVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof c)) {
            return subMenu;
        }
        c cVar = (c) subMenu;
        if (this.f7127c == null) {
            this.f7127c = new g<>();
        }
        SubMenu subMenu2 = this.f7127c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        f fVar = new f(this.f7125a, cVar);
        this.f7127c.put(cVar, fVar);
        return fVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void e() {
        g<z.b, MenuItem> gVar = this.f7126b;
        if (gVar != null) {
            gVar.clear();
        }
        g<c, SubMenu> gVar2 = this.f7127c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void f(int i8) {
        if (this.f7126b != null) {
            int i9 = 0;
            while (i9 < this.f7126b.size()) {
                if (this.f7126b.i(i9).getGroupId() == i8) {
                    this.f7126b.k(i9);
                    i9--;
                }
                i9++;
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public final void g(int i8) {
        if (this.f7126b != null) {
            for (int i9 = 0; i9 < this.f7126b.size(); i9++) {
                if (this.f7126b.i(i9).getItemId() == i8) {
                    this.f7126b.k(i9);
                    return;
                }
            }
        }
    }
}
