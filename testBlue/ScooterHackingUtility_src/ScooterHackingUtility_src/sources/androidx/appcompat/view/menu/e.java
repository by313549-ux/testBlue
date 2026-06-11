package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.c0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class e implements z.a {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a  reason: collision with root package name */
    private final Context f603a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f604b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f605c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f606d;

    /* renamed from: e  reason: collision with root package name */
    private a f607e;

    /* renamed from: m  reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f615m;

    /* renamed from: n  reason: collision with root package name */
    CharSequence f616n;

    /* renamed from: o  reason: collision with root package name */
    Drawable f617o;

    /* renamed from: p  reason: collision with root package name */
    View f618p;

    /* renamed from: x  reason: collision with root package name */
    private g f626x;

    /* renamed from: z  reason: collision with root package name */
    private boolean f628z;

    /* renamed from: l  reason: collision with root package name */
    private int f614l = 0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f619q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f620r = false;

    /* renamed from: s  reason: collision with root package name */
    private boolean f621s = false;

    /* renamed from: t  reason: collision with root package name */
    private boolean f622t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f623u = false;

    /* renamed from: v  reason: collision with root package name */
    private ArrayList<g> f624v = new ArrayList<>();

    /* renamed from: w  reason: collision with root package name */
    private CopyOnWriteArrayList<WeakReference<j>> f625w = new CopyOnWriteArrayList<>();

    /* renamed from: y  reason: collision with root package name */
    private boolean f627y = false;

    /* renamed from: f  reason: collision with root package name */
    private ArrayList<g> f608f = new ArrayList<>();

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<g> f609g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f610h = true;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<g> f611i = new ArrayList<>();

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<g> f612j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private boolean f613k = true;

    /* loaded from: classes.dex */
    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean a(g gVar);
    }

    public e(Context context) {
        this.f603a = context;
        this.f604b = context.getResources();
        b0(true);
    }

    private static int B(int i8) {
        int i9 = ((-65536) & i8) >> 16;
        if (i9 >= 0) {
            int[] iArr = A;
            if (i9 < iArr.length) {
                return (i8 & 65535) | (iArr[i9] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void N(int i8, boolean z7) {
        if (i8 >= 0 && i8 < this.f608f.size()) {
            this.f608f.remove(i8);
            if (z7) {
                K(true);
            }
        }
    }

    private void W(int i8, CharSequence charSequence, int i9, Drawable drawable, View view) {
        Resources C = C();
        if (view != null) {
            this.f618p = view;
            this.f616n = null;
            this.f617o = null;
        } else {
            if (i8 > 0) {
                this.f616n = C.getText(i8);
            } else if (charSequence != null) {
                this.f616n = charSequence;
            }
            if (i9 > 0) {
                this.f617o = androidx.core.content.a.d(u(), i9);
            } else if (drawable != null) {
                this.f617o = drawable;
            }
            this.f618p = null;
        }
        K(false);
    }

    private void b0(boolean z7) {
        boolean z8 = true;
        if (!z7 || this.f604b.getConfiguration().keyboard == 1 || !c0.e(ViewConfiguration.get(this.f603a), this.f603a)) {
            z8 = false;
        }
        this.f606d = z8;
    }

    private g g(int i8, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        return new g(this, i8, i9, i10, i11, charSequence, i12);
    }

    private void i(boolean z7) {
        if (!this.f625w.isEmpty()) {
            d0();
            Iterator<WeakReference<j>> it = this.f625w.iterator();
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    this.f625w.remove(next);
                } else {
                    jVar.j(z7);
                }
            }
            c0();
        }
    }

    private boolean j(m mVar, j jVar) {
        boolean z7 = false;
        if (this.f625w.isEmpty()) {
            return false;
        }
        if (jVar != null) {
            z7 = jVar.i(mVar);
        }
        Iterator<WeakReference<j>> it = this.f625w.iterator();
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar2 = next.get();
            if (jVar2 == null) {
                this.f625w.remove(next);
            } else if (!z7) {
                z7 = jVar2.i(mVar);
            }
        }
        return z7;
    }

    private static int n(ArrayList<g> arrayList, int i8) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).f() <= i8) {
                return size + 1;
            }
        }
        return 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return this.f622t;
    }

    Resources C() {
        return this.f604b;
    }

    public e D() {
        return this;
    }

    public ArrayList<g> E() {
        if (!this.f610h) {
            return this.f609g;
        }
        this.f609g.clear();
        int size = this.f608f.size();
        for (int i8 = 0; i8 < size; i8++) {
            g gVar = this.f608f.get(i8);
            if (gVar.isVisible()) {
                this.f609g.add(gVar);
            }
        }
        this.f610h = false;
        this.f613k = true;
        return this.f609g;
    }

    public boolean F() {
        return this.f627y;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean G() {
        return this.f605c;
    }

    public boolean H() {
        return this.f606d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void I(g gVar) {
        this.f613k = true;
        K(true);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void J(g gVar) {
        this.f610h = true;
        K(true);
    }

    public void K(boolean z7) {
        if (!this.f619q) {
            if (z7) {
                this.f610h = true;
                this.f613k = true;
            }
            i(z7);
            return;
        }
        this.f620r = true;
        if (z7) {
            this.f621s = true;
        }
    }

    public boolean L(MenuItem menuItem, int i8) {
        return M(menuItem, null, i8);
    }

    /* WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        if (r1 != false) goto L_0x002d;
     */
    /* WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        e(true);
     */
    /* WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
        if ((r9 & 1) == 0) goto L_0x002d;
     */
    /* WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
        if (r1 == false) goto L_0x002d;
     */
    /* WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean M(android.view.MenuItem r7, androidx.appcompat.view.menu.j r8, int r9) {
        /*
            r6 = this;
            androidx.appcompat.view.menu.g r7 = (androidx.appcompat.view.menu.g) r7
            r0 = 0
            if (r7 == 0) goto L_0x006c
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto L_0x000c
            goto L_0x006c
        L_0x000c:
            boolean r1 = r7.k()
            androidx.core.view.b r2 = r7.b()
            r3 = 1
            if (r2 == 0) goto L_0x001f
            boolean r4 = r2.a()
            if (r4 == 0) goto L_0x001f
            r4 = 1
            goto L_0x0020
        L_0x001f:
            r4 = 0
        L_0x0020:
            boolean r5 = r7.j()
            if (r5 == 0) goto L_0x0031
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L_0x006b
        L_0x002d:
            r6.e(r3)
            goto L_0x006b
        L_0x0031:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L_0x003f
            if (r4 == 0) goto L_0x003a
            goto L_0x003f
        L_0x003a:
            r7 = r9 & 1
            if (r7 != 0) goto L_0x006b
            goto L_0x002d
        L_0x003f:
            r9 = r9 & 4
            if (r9 != 0) goto L_0x0046
            r6.e(r0)
        L_0x0046:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L_0x0058
            androidx.appcompat.view.menu.m r9 = new androidx.appcompat.view.menu.m
            android.content.Context r0 = r6.u()
            r9.<init>(r0, r6, r7)
            r7.x(r9)
        L_0x0058:
            android.view.SubMenu r7 = r7.getSubMenu()
            androidx.appcompat.view.menu.m r7 = (androidx.appcompat.view.menu.m) r7
            if (r4 == 0) goto L_0x0063
            r2.f(r7)
        L_0x0063:
            boolean r7 = r6.j(r7, r8)
            r1 = r1 | r7
            if (r1 != 0) goto L_0x006b
            goto L_0x002d
        L_0x006b:
            return r1
        L_0x006c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.M(android.view.MenuItem, androidx.appcompat.view.menu.j, int):boolean");
    }

    public void O(j jVar) {
        Iterator<WeakReference<j>> it = this.f625w.iterator();
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar2 = next.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f625w.remove(next);
            }
        }
    }

    public void P(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
            int size = size();
            for (int i8 = 0; i8 < size; i8++) {
                MenuItem item = getItem(i8);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((m) item.getSubMenu()).P(bundle);
                }
            }
            int i9 = bundle.getInt("android:menu:expandedactionview");
            if (i9 > 0 && (findItem = findItem(i9)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public void Q(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = getItem(i8);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).Q(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void R(a aVar) {
        this.f607e = aVar;
    }

    public e S(int i8) {
        this.f614l = i8;
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void T(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f608f.size();
        d0();
        for (int i8 = 0; i8 < size; i8++) {
            g gVar = this.f608f.get(i8);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        c0();
    }

    /* INFO: Access modifiers changed from: protected */
    public e U(int i8) {
        W(0, null, i8, null, null);
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    public e V(Drawable drawable) {
        W(0, null, 0, drawable, null);
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    public e X(int i8) {
        W(i8, null, 0, null, null);
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    public e Y(CharSequence charSequence) {
        W(0, charSequence, 0, null, null);
        return this;
    }

    /* INFO: Access modifiers changed from: protected */
    public e Z(View view) {
        W(0, null, 0, null, view);
        return this;
    }

    protected MenuItem a(int i8, int i9, int i10, CharSequence charSequence) {
        int B = B(i10);
        g g8 = g(i8, i9, i10, B, charSequence, this.f614l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f615m;
        if (contextMenuInfo != null) {
            g8.v(contextMenuInfo);
        }
        ArrayList<g> arrayList = this.f608f;
        arrayList.add(n(arrayList, B), g8);
        K(true);
        return g8;
    }

    public void a0(boolean z7) {
        this.f628z = z7;
    }

    @Override // android.view.Menu
    public MenuItem add(int i8) {
        return a(0, 0, 0, this.f604b.getString(i8));
    }

    @Override // android.view.Menu
    public MenuItem add(int i8, int i9, int i10, int i11) {
        return a(i8, i9, i10, this.f604b.getString(i11));
    }

    @Override // android.view.Menu
    public MenuItem add(int i8, int i9, int i10, CharSequence charSequence) {
        return a(i8, i9, i10, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i8, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        int i12;
        PackageManager packageManager = this.f603a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i11 & 1) == 0) {
            removeGroup(i8);
        }
        for (int i13 = 0; i13 < size; i13++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i13);
            int i14 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i14 < 0 ? intent : intentArr[i14]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i8, i9, i10, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i12 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i12] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i8) {
        return addSubMenu(0, 0, 0, this.f604b.getString(i8));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i8, int i9, int i10, int i11) {
        return addSubMenu(i8, i9, i10, this.f604b.getString(i11));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i8, int i9, int i10, CharSequence charSequence) {
        g gVar = (g) a(i8, i9, i10, charSequence);
        m mVar = new m(this.f603a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.f603a);
    }

    public void c(j jVar, Context context) {
        this.f625w.add(new WeakReference<>(jVar));
        jVar.d(context, this);
        this.f613k = true;
    }

    public void c0() {
        this.f619q = false;
        if (this.f620r) {
            this.f620r = false;
            K(this.f621s);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f626x;
        if (gVar != null) {
            f(gVar);
        }
        this.f608f.clear();
        K(true);
    }

    public void clearHeader() {
        this.f617o = null;
        this.f616n = null;
        this.f618p = null;
        K(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f607e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        if (!this.f619q) {
            this.f619q = true;
            this.f620r = false;
            this.f621s = false;
        }
    }

    public final void e(boolean z7) {
        if (!this.f623u) {
            this.f623u = true;
            Iterator<WeakReference<j>> it = this.f625w.iterator();
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    this.f625w.remove(next);
                } else {
                    jVar.a(this, z7);
                }
            }
            this.f623u = false;
        }
    }

    public boolean f(g gVar) {
        boolean z7 = false;
        if (!this.f625w.isEmpty() && this.f626x == gVar) {
            d0();
            Iterator<WeakReference<j>> it = this.f625w.iterator();
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    this.f625w.remove(next);
                } else {
                    z7 = jVar.e(this, gVar);
                    if (z7) {
                        break;
                    }
                }
            }
            c0();
            if (z7) {
                this.f626x = null;
            }
        }
        return z7;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i8) {
        MenuItem findItem;
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            g gVar = this.f608f.get(i9);
            if (gVar.getItemId() == i8) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (findItem = gVar.getSubMenu().findItem(i8)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i8) {
        return this.f608f.get(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.f607e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f628z) {
            return true;
        }
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            if (this.f608f.get(i8).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i8, KeyEvent keyEvent) {
        return p(i8, keyEvent) != null;
    }

    public boolean k(g gVar) {
        boolean z7 = false;
        if (this.f625w.isEmpty()) {
            return false;
        }
        d0();
        Iterator<WeakReference<j>> it = this.f625w.iterator();
        while (it.hasNext()) {
            WeakReference<j> next = it.next();
            j jVar = next.get();
            if (jVar == null) {
                this.f625w.remove(next);
            } else {
                z7 = jVar.f(this, gVar);
                if (z7) {
                    break;
                }
            }
        }
        c0();
        if (z7) {
            this.f626x = gVar;
        }
        return z7;
    }

    public int l(int i8) {
        return m(i8, 0);
    }

    public int m(int i8, int i9) {
        int size = size();
        if (i9 < 0) {
            i9 = 0;
        }
        while (i9 < size) {
            if (this.f608f.get(i9).getGroupId() == i8) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    public int o(int i8) {
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f608f.get(i9).getItemId() == i8) {
                return i9;
            }
        }
        return -1;
    }

    g p(int i8, KeyEvent keyEvent) {
        ArrayList<g> arrayList = this.f624v;
        arrayList.clear();
        q(arrayList, i8, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean G = G();
        for (int i9 = 0; i9 < size; i9++) {
            g gVar = arrayList.get(i9);
            char alphabeticShortcut = G ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (G && alphabeticShortcut == '\b' && i8 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i8, int i9) {
        return L(findItem(i8), i9);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i8, KeyEvent keyEvent, int i9) {
        g p8 = p(i8, keyEvent);
        boolean L = p8 != null ? L(p8, i9) : false;
        if ((i9 & 2) != 0) {
            e(true);
        }
        return L;
    }

    void q(List<g> list, int i8, KeyEvent keyEvent) {
        boolean G = G();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i8 == 67) {
            int size = this.f608f.size();
            for (int i9 = 0; i9 < size; i9++) {
                g gVar = this.f608f.get(i9);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).q(list, i8, keyEvent);
                }
                char alphabeticShortcut = G ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if (((modifiers & 69647) == ((G ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (G && alphabeticShortcut == '\b' && i8 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList<g> E = E();
        if (this.f613k) {
            Iterator<WeakReference<j>> it = this.f625w.iterator();
            boolean z7 = false;
            while (it.hasNext()) {
                WeakReference<j> next = it.next();
                j jVar = next.get();
                if (jVar == null) {
                    this.f625w.remove(next);
                } else {
                    z7 |= jVar.c();
                }
            }
            if (z7) {
                this.f611i.clear();
                this.f612j.clear();
                int size = E.size();
                for (int i8 = 0; i8 < size; i8++) {
                    g gVar = E.get(i8);
                    (gVar.l() ? this.f611i : this.f612j).add(gVar);
                }
            } else {
                this.f611i.clear();
                this.f612j.clear();
                this.f612j.addAll(E());
            }
            this.f613k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i8) {
        int l8 = l(i8);
        if (l8 >= 0) {
            int size = this.f608f.size() - l8;
            int i9 = 0;
            while (true) {
                i9++;
                if (i9 >= size || this.f608f.get(l8).getGroupId() != i8) {
                    break;
                }
                N(l8, false);
            }
            K(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i8) {
        N(o(i8), true);
    }

    public ArrayList<g> s() {
        r();
        return this.f611i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i8, boolean z7, boolean z8) {
        int size = this.f608f.size();
        for (int i9 = 0; i9 < size; i9++) {
            g gVar = this.f608f.get(i9);
            if (gVar.getGroupId() == i8) {
                gVar.t(z8);
                gVar.setCheckable(z7);
            }
        }
    }

    @Override // z.a, android.view.Menu
    public void setGroupDividerEnabled(boolean z7) {
        this.f627y = z7;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i8, boolean z7) {
        int size = this.f608f.size();
        for (int i9 = 0; i9 < size; i9++) {
            g gVar = this.f608f.get(i9);
            if (gVar.getGroupId() == i8) {
                gVar.setEnabled(z7);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i8, boolean z7) {
        int size = this.f608f.size();
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            g gVar = this.f608f.get(i9);
            if (gVar.getGroupId() == i8 && gVar.y(z7)) {
                z8 = true;
            }
        }
        if (z8) {
            K(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z7) {
        this.f605c = z7;
        K(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f608f.size();
    }

    /* INFO: Access modifiers changed from: protected */
    public String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f603a;
    }

    public g v() {
        return this.f626x;
    }

    public Drawable w() {
        return this.f617o;
    }

    public CharSequence x() {
        return this.f616n;
    }

    public View y() {
        return this.f618p;
    }

    public ArrayList<g> z() {
        r();
        return this.f612j;
    }
}
