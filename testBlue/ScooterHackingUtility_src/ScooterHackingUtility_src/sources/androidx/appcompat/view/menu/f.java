package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.b;
import androidx.appcompat.view.menu.j;
import d.g;

/* loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {

    /* renamed from: a  reason: collision with root package name */
    private e f629a;

    /* renamed from: c  reason: collision with root package name */
    private b f630c;

    /* renamed from: d  reason: collision with root package name */
    c f631d;

    /* renamed from: e  reason: collision with root package name */
    private j.a f632e;

    public f(e eVar) {
        this.f629a = eVar;
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void a(e eVar, boolean z7) {
        if (z7 || eVar == this.f629a) {
            c();
        }
        j.a aVar = this.f632e;
        if (aVar != null) {
            aVar.a(eVar, z7);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean b(e eVar) {
        j.a aVar = this.f632e;
        if (aVar != null) {
            return aVar.b(eVar);
        }
        return false;
    }

    public void c() {
        b bVar = this.f630c;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    public void d(IBinder iBinder) {
        e eVar = this.f629a;
        b.a aVar = new b.a(eVar.u());
        c cVar = new c(aVar.b(), g.j_res_0x7f0d0010);
        this.f631d = cVar;
        cVar.h(this);
        this.f629a.b(this.f631d);
        aVar.c(this.f631d.b(), this);
        View y7 = eVar.y();
        if (y7 != null) {
            aVar.e(y7);
        } else {
            aVar.f(eVar.w()).o(eVar.x());
        }
        aVar.k(this);
        b a8 = aVar.a();
        this.f630c = a8;
        a8.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f630c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f630c.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i8) {
        this.f629a.L((g) this.f631d.b().getItem(i8), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f631d.a(this.f629a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i8, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i8 == 82 || i8 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f630c.getWindow();
                if (!(window2 == null || (decorView2 = window2.getDecorView()) == null || (keyDispatcherState2 = decorView2.getKeyDispatcherState()) == null)) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f630c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f629a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f629a.performShortcut(i8, keyEvent, 0);
    }
}
