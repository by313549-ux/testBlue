package j;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import z.b;

/* loaded from: classes.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final int f7105a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7106b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7107c;

    /* renamed from: d  reason: collision with root package name */
    private CharSequence f7108d;

    /* renamed from: e  reason: collision with root package name */
    private CharSequence f7109e;

    /* renamed from: f  reason: collision with root package name */
    private Intent f7110f;

    /* renamed from: g  reason: collision with root package name */
    private char f7111g;

    /* renamed from: i  reason: collision with root package name */
    private char f7113i;

    /* renamed from: k  reason: collision with root package name */
    private Drawable f7115k;

    /* renamed from: l  reason: collision with root package name */
    private Context f7116l;

    /* renamed from: m  reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f7117m;

    /* renamed from: n  reason: collision with root package name */
    private CharSequence f7118n;

    /* renamed from: o  reason: collision with root package name */
    private CharSequence f7119o;

    /* renamed from: h  reason: collision with root package name */
    private int f7112h = 4096;

    /* renamed from: j  reason: collision with root package name */
    private int f7114j = 4096;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f7120p = null;

    /* renamed from: q  reason: collision with root package name */
    private PorterDuff.Mode f7121q = null;

    /* renamed from: r  reason: collision with root package name */
    private boolean f7122r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f7123s = false;

    /* renamed from: t  reason: collision with root package name */
    private int f7124t = 16;

    public a(Context context, int i8, int i9, int i10, int i11, CharSequence charSequence) {
        this.f7116l = context;
        this.f7105a = i9;
        this.f7106b = i8;
        this.f7107c = i11;
        this.f7108d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f7115k;
        if (drawable == null) {
            return;
        }
        if (this.f7122r || this.f7123s) {
            Drawable r8 = y.a.r(drawable);
            this.f7115k = r8;
            Drawable mutate = r8.mutate();
            this.f7115k = mutate;
            if (this.f7122r) {
                y.a.o(mutate, this.f7120p);
            }
            if (this.f7123s) {
                y.a.p(this.f7115k, this.f7121q);
            }
        }
    }

    @Override // z.b
    public b a(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // z.b
    public androidx.core.view.b b() {
        return null;
    }

    @Override // z.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    /* renamed from: d */
    public b setActionView(int i8) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: e */
    public b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // z.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    /* renamed from: f */
    public b setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // z.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // z.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f7114j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f7113i;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f7118n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f7106b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f7115k;
    }

    @Override // z.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f7120p;
    }

    @Override // z.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f7121q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f7110f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f7105a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // z.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f7112h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f7111g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f7107c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f7108d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f7109e;
        return charSequence != null ? charSequence : this.f7108d;
    }

    @Override // z.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f7119o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // z.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f7124t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f7124t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f7124t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f7124t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8) {
        this.f7113i = Character.toLowerCase(c8);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c8, int i8) {
        this.f7113i = Character.toLowerCase(c8);
        this.f7114j = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z7) {
        this.f7124t = (z7 ? 1 : 0) | (this.f7124t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z7) {
        this.f7124t = (z7 ? 2 : 0) | (this.f7124t & (-3));
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public b setContentDescription(CharSequence charSequence) {
        this.f7118n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z7) {
        this.f7124t = (z7 ? 16 : 0) | (this.f7124t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i8) {
        this.f7115k = androidx.core.content.a.d(this.f7116l, i8);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f7115k = drawable;
        c();
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f7120p = colorStateList;
        this.f7122r = true;
        c();
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f7121q = mode;
        this.f7123s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f7110f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c8) {
        this.f7111g = c8;
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c8, int i8) {
        this.f7111g = c8;
        this.f7112h = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f7117m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9) {
        this.f7111g = c8;
        this.f7113i = Character.toLowerCase(c9);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public MenuItem setShortcut(char c8, char c9, int i8, int i9) {
        this.f7111g = c8;
        this.f7112h = KeyEvent.normalizeMetaState(i8);
        this.f7113i = Character.toLowerCase(c9);
        this.f7114j = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public void setShowAsAction(int i8) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i8) {
        this.f7108d = this.f7116l.getResources().getString(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f7108d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f7109e = charSequence;
        return this;
    }

    @Override // z.b, android.view.MenuItem
    public b setTooltipText(CharSequence charSequence) {
        this.f7119o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z7) {
        int i8 = 8;
        int i9 = this.f7124t & 8;
        if (z7) {
            i8 = 0;
        }
        this.f7124t = i9 | i8;
        return this;
    }
}
