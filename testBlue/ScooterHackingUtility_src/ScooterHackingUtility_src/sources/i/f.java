package i;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import i.b;
import j.c;
import j.d;
import java.util.ArrayList;
import n.g;

/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    final Context f6916a;

    /* renamed from: b  reason: collision with root package name */
    final b f6917b;

    /* loaded from: classes.dex */
    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final ActionMode.Callback f6918a;

        /* renamed from: b  reason: collision with root package name */
        final Context f6919b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<f> f6920c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        final g<Menu, Menu> f6921d = new g<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f6919b = context;
            this.f6918a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = this.f6921d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            d dVar = new d(this.f6919b, (z.a) menu);
            this.f6921d.put(menu, dVar);
            return dVar;
        }

        @Override // i.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.f6918a.onActionItemClicked(e(bVar), new c(this.f6919b, (z.b) menuItem));
        }

        @Override // i.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f6918a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // i.b.a
        public void c(b bVar) {
            this.f6918a.onDestroyActionMode(e(bVar));
        }

        @Override // i.b.a
        public boolean d(b bVar, Menu menu) {
            return this.f6918a.onCreateActionMode(e(bVar), f(menu));
        }

        public ActionMode e(b bVar) {
            int size = this.f6920c.size();
            for (int i8 = 0; i8 < size; i8++) {
                f fVar = this.f6920c.get(i8);
                if (fVar != null && fVar.f6917b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f6919b, bVar);
            this.f6920c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f6916a = context;
        this.f6917b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f6917b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f6917b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new d(this.f6916a, (z.a) this.f6917b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f6917b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f6917b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f6917b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f6917b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f6917b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f6917b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f6917b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f6917b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i8) {
        this.f6917b.n(i8);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f6917b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f6917b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i8) {
        this.f6917b.q(i8);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f6917b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z7) {
        this.f6917b.s(z7);
    }
}
