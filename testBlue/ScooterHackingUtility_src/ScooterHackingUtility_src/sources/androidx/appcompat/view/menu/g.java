package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.k;
import androidx.core.view.b;
import d.h;
import z.b;

/* loaded from: classes.dex */
public final class g implements b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a  reason: collision with root package name */
    private final int f633a;

    /* renamed from: b  reason: collision with root package name */
    private final int f634b;

    /* renamed from: c  reason: collision with root package name */
    private final int f635c;

    /* renamed from: d  reason: collision with root package name */
    private final int f636d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f637e;

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f638f;

    /* renamed from: g  reason: collision with root package name */
    private Intent f639g;

    /* renamed from: h  reason: collision with root package name */
    private char f640h;

    /* renamed from: j  reason: collision with root package name */
    private char f642j;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f644l;

    /* renamed from: n  reason: collision with root package name */
    e f646n;

    /* renamed from: o  reason: collision with root package name */
    private m f647o;

    /* renamed from: p  reason: collision with root package name */
    private Runnable f648p;

    /* renamed from: q  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f649q;

    /* renamed from: r  reason: collision with root package name */
    private CharSequence f650r;

    /* renamed from: s  reason: collision with root package name */
    private CharSequence f651s;

    /* renamed from: z  reason: collision with root package name */
    private int f658z;

    /* renamed from: i  reason: collision with root package name */
    private int f641i = 4096;

    /* renamed from: k  reason: collision with root package name */
    private int f643k = 4096;

    /* renamed from: m  reason: collision with root package name */
    private int f645m = 0;

    /* renamed from: t  reason: collision with root package name */
    private ColorStateList f652t = null;

    /* renamed from: u  reason: collision with root package name */
    private PorterDuff.Mode f653u = null;

    /* renamed from: v  reason: collision with root package name */
    private boolean f654v = false;

    /* renamed from: w  reason: collision with root package name */
    private boolean f655w = false;

    /* renamed from: x  reason: collision with root package name */
    private boolean f656x = false;

    /* renamed from: y  reason: collision with root package name */
    private int f657y = 16;
    private boolean D = false;

    /* loaded from: classes.dex */
    class a implements b.AbstractC0028b {
        a() {
        }

        @Override // androidx.core.view.b.AbstractC0028b
        public void onActionProviderVisibilityChanged(boolean z7) {
            g gVar = g.this;
            gVar.f646n.J(gVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public g(e eVar, int i8, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        this.f658z = 0;
        this.f646n = eVar;
        this.f633a = i9;
        this.f634b = i8;
        this.f635c = i10;
        this.f636d = i11;
        this.f637e = charSequence;
        this.f658z = i12;
    }

    private static void d(StringBuilder sb, int i8, int i9, String str) {
        if ((i8 & i9) == i9) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f656x && (this.f654v || this.f655w)) {
            drawable = y.a.r(drawable).mutate();
            if (this.f654v) {
                y.a.o(drawable, this.f652t);
            }
            if (this.f655w) {
                y.a.p(drawable, this.f653u);
            }
            this.f656x = false;
        }
        return drawable;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f646n.H() && g() != 0;
    }

    public boolean B() {
        return (this.f658z & 4) == 4;
    }

    @Override // z.b
    public z.b a(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f646n.K(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    @Override // z.b
    public androidx.core.view.b b() {
        return this.B;
    }

    public void c() {
        this.f646n.I(this);
    }

    @Override // z.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f658z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f646n.f(this);
        }
        return false;
    }

    @Override // z.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f646n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f636d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public char g() {
        return this.f646n.G() ? this.f642j : this.f640h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // z.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View d8 = bVar.d(this);
        this.A = d8;
        return d8;
    }

    @Override // z.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f643k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f642j;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f650r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f634b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f644l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f645m == 0) {
            return null;
        }
        Drawable b8 = f.a.b(this.f646n.u(), this.f645m);
        this.f645m = 0;
        this.f644l = b8;
        return e(b8);
    }

    @Override // z.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f652t;
    }

    @Override // z.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f653u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f639g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f633a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // z.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f641i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f640h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f635c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f647o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f637e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f638f;
        if (charSequence == null) {
            charSequence = this.f637e;
        }
        return (Build.VERSION.SDK_INT >= 18 || charSequence == null || (charSequence instanceof String)) ? charSequence : charSequence.toString();
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f651s;
    }

    /* INFO: Access modifiers changed from: package-private */
    public String h() {
        int i8;
        char g8 = g();
        if (g8 == 0) {
            return "";
        }
        Resources resources = this.f646n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f646n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(h.k_res_0x7f120011));
        }
        int i9 = this.f646n.G() ? this.f643k : this.f641i;
        d(sb, i9, 65536, resources.getString(h.g_res_0x7f12000d));
        d(sb, i9, 4096, resources.getString(h.c_res_0x7f120009));
        d(sb, i9, 2, resources.getString(h.b_res_0x7f120008));
        d(sb, i9, 1, resources.getString(h.h_res_0x7f12000e));
        d(sb, i9, 4, resources.getString(h.j_res_0x7f120010));
        d(sb, i9, 8, resources.getString(h.f_res_0x7f12000c));
        if (g8 == '\b') {
            i8 = h.d_res_0x7f12000a;
        } else if (g8 == '\n') {
            i8 = h.e_res_0x7f12000b;
        } else if (g8 != ' ') {
            sb.append(g8);
            return sb.toString();
        } else {
            i8 = h.i_res_0x7f12000f;
        }
        sb.append(resources.getString(i8));
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f647o != null;
    }

    /* INFO: Access modifiers changed from: package-private */
    public CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // z.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f657y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f657y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f657y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        return (bVar == null || !bVar.g()) ? (this.f657y & 8) == 0 : (this.f657y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f658z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.d(this);
        }
        return this.A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f649q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f646n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f648p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f639g != null) {
            try {
                this.f646n.u().startActivity(this.f639g);
                return true;
            } catch (ActivityNotFoundException e8) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e8);
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f657y & 32) == 32;
    }

    public boolean m() {
        return (this.f657y & 4) != 0;
    }

    public boolean n() {
        return (this.f658z & 1) == 1;
    }

    public boolean o() {
        return (this.f658z & 2) == 2;
    }

    /* renamed from: p */
    public z.b setActionView(int i8) {
        Context u8 = this.f646n.u();
        setActionView(LayoutInflater.from(u8).inflate(i8, (ViewGroup) new LinearLayout(u8), false));
        return this;
    }

    /* renamed from: q */
    public z.b setActionView(View view) {
        int i8;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i8 = this.f633a) > 0) {
            view.setId(i8);
        }
        this.f646n.I(this);
        return this;
    }

    public void r(boolean z7) {
        this.D = z7;
        this.f646n.K(false);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void s(boolean z7) {
        int i8 = this.f657y;
        int i9 = (z7 ? 2 : 0) | (i8 & (-3));
        this.f657y = i9;
        if (i8 != i9) {
            this.f646n.K(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8) {
        if (this.f642j == c8) {
            return this;
        }
        this.f642j = Character.toLowerCase(c8);
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8, int i8) {
        if (this.f642j == c8 && this.f643k == i8) {
            return this;
        }
        this.f642j = Character.toLowerCase(c8);
        this.f643k = KeyEvent.normalizeMetaState(i8);
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z7) {
        int i8 = this.f657y;
        int i9 = (z7 ? 1 : 0) | (i8 & (-2));
        this.f657y = i9;
        if (i8 != i9) {
            this.f646n.K(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z7) {
        if ((this.f657y & 4) != 0) {
            this.f646n.T(this);
        } else {
            s(z7);
        }
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public z.b setContentDescription(CharSequence charSequence) {
        this.f650r = charSequence;
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z7) {
        this.f657y = z7 ? this.f657y | 16 : this.f657y & (-17);
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i8) {
        this.f644l = null;
        this.f645m = i8;
        this.f656x = true;
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f645m = 0;
        this.f644l = drawable;
        this.f656x = true;
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f652t = colorStateList;
        this.f654v = true;
        this.f656x = true;
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f653u = mode;
        this.f655w = true;
        this.f656x = true;
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f639g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c8) {
        if (this.f640h == c8) {
            return this;
        }
        this.f640h = c8;
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c8, int i8) {
        if (this.f640h == c8 && this.f641i == i8) {
            return this;
        }
        this.f640h = c8;
        this.f641i = KeyEvent.normalizeMetaState(i8);
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f649q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9) {
        this.f640h = c8;
        this.f642j = Character.toLowerCase(c9);
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9, int i8, int i9) {
        this.f640h = c8;
        this.f641i = KeyEvent.normalizeMetaState(i8);
        this.f642j = Character.toLowerCase(c9);
        this.f643k = KeyEvent.normalizeMetaState(i9);
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public void setShowAsAction(int i8) {
        int i9 = i8 & 3;
        if (i9 == 0 || i9 == 1 || i9 == 2) {
            this.f658z = i8;
            this.f646n.I(this);
            return;
        }
        throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i8) {
        return setTitle(this.f646n.u().getString(i8));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f637e = charSequence;
        this.f646n.K(false);
        m mVar = this.f647o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f638f = charSequence;
        this.f646n.K(false);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public z.b setTooltipText(CharSequence charSequence) {
        this.f651s = charSequence;
        this.f646n.K(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z7) {
        if (y(z7)) {
            this.f646n.J(this);
        }
        return this;
    }

    public void t(boolean z7) {
        this.f657y = (z7 ? 4 : 0) | (this.f657y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f637e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z7) {
        this.f657y = z7 ? this.f657y | 32 : this.f657y & (-33);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    /* renamed from: w */
    public z.b setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    public void x(m mVar) {
        this.f647o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean y(boolean z7) {
        int i8 = this.f657y;
        int i9 = (z7 ? 0 : 8) | (i8 & (-9));
        this.f657y = i9;
        return i8 != i9;
    }

    public boolean z() {
        return this.f646n.A();
    }
}
