package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.j;
import androidx.core.view.a0;
import androidx.core.view.e;
import d.d;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final Context f661a;

    /* renamed from: b  reason: collision with root package name */
    private final e f662b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f663c;

    /* renamed from: d  reason: collision with root package name */
    private final int f664d;

    /* renamed from: e  reason: collision with root package name */
    private final int f665e;

    /* renamed from: f  reason: collision with root package name */
    private View f666f;

    /* renamed from: g  reason: collision with root package name */
    private int f667g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f668h;

    /* renamed from: i  reason: collision with root package name */
    private j.a f669i;

    /* renamed from: j  reason: collision with root package name */
    private h f670j;

    /* renamed from: k  reason: collision with root package name */
    private PopupWindow.OnDismissListener f671k;

    /* renamed from: l  reason: collision with root package name */
    private final PopupWindow.OnDismissListener f672l;

    /* loaded from: classes.dex */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            i.this.e();
        }
    }

    public i(Context context, e eVar, View view, boolean z7, int i8) {
        this(context, eVar, view, z7, i8, 0);
    }

    public i(Context context, e eVar, View view, boolean z7, int i8, int i9) {
        this.f667g = 8388611;
        this.f672l = new a();
        this.f661a = context;
        this.f662b = eVar;
        this.f666f = view;
        this.f663c = z7;
        this.f664d = i8;
        this.f665e = i9;
    }

    private h a() {
        Display defaultDisplay = ((WindowManager) this.f661a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else {
            defaultDisplay.getSize(point);
        }
        h bVar = Math.min(point.x, point.y) >= this.f661a.getResources().getDimensionPixelSize(d.c_res_0x7f070016) ? new b(this.f661a, this.f666f, this.f664d, this.f665e, this.f663c) : new l(this.f661a, this.f662b, this.f666f, this.f664d, this.f665e, this.f663c);
        bVar.k(this.f662b);
        bVar.u(this.f672l);
        bVar.p(this.f666f);
        bVar.h(this.f669i);
        bVar.r(this.f668h);
        bVar.s(this.f667g);
        return bVar;
    }

    private void l(int i8, int i9, boolean z7, boolean z8) {
        h c8 = c();
        c8.v(z8);
        if (z7) {
            if ((e.b(this.f667g, a0.F(this.f666f)) & 7) == 5) {
                i8 -= this.f666f.getWidth();
            }
            c8.t(i8);
            c8.w(i9);
            int i10 = (int) ((this.f661a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            c8.q(new Rect(i8 - i10, i9 - i10, i8 + i10, i9 + i10));
        }
        c8.g();
    }

    public void b() {
        if (d()) {
            this.f670j.dismiss();
        }
    }

    public h c() {
        if (this.f670j == null) {
            this.f670j = a();
        }
        return this.f670j;
    }

    public boolean d() {
        h hVar = this.f670j;
        return hVar != null && hVar.b();
    }

    /* INFO: Access modifiers changed from: protected */
    public void e() {
        this.f670j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f671k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f666f = view;
    }

    public void g(boolean z7) {
        this.f668h = z7;
        h hVar = this.f670j;
        if (hVar != null) {
            hVar.r(z7);
        }
    }

    public void h(int i8) {
        this.f667g = i8;
    }

    public void i(PopupWindow.OnDismissListener onDismissListener) {
        this.f671k = onDismissListener;
    }

    public void j(j.a aVar) {
        this.f669i = aVar;
        h hVar = this.f670j;
        if (hVar != null) {
            hVar.h(aVar);
        }
    }

    public void k() {
        if (!m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f666f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i8, int i9) {
        if (d()) {
            return true;
        }
        if (this.f666f == null) {
            return false;
        }
        l(i8, i9, true, true);
        return true;
    }
}
