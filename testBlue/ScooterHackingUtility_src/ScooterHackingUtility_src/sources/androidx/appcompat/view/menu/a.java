package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class a implements j {

    /* renamed from: a  reason: collision with root package name */
    protected Context f552a;

    /* renamed from: c  reason: collision with root package name */
    protected Context f553c;

    /* renamed from: d  reason: collision with root package name */
    protected e f554d;

    /* renamed from: e  reason: collision with root package name */
    protected LayoutInflater f555e;

    /* renamed from: g  reason: collision with root package name */
    protected LayoutInflater f556g;

    /* renamed from: h  reason: collision with root package name */
    private j.a f557h;

    /* renamed from: j  reason: collision with root package name */
    private int f558j;

    /* renamed from: l  reason: collision with root package name */
    private int f559l;

    /* renamed from: m  reason: collision with root package name */
    protected k f560m;

    /* renamed from: n  reason: collision with root package name */
    private int f561n;

    public a(Context context, int i8, int i9) {
        this.f552a = context;
        this.f555e = LayoutInflater.from(context);
        this.f558j = i8;
        this.f559l = i9;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z7) {
        j.a aVar = this.f557h;
        if (aVar != null) {
            aVar.a(eVar, z7);
        }
    }

    protected void b(View view, int i8) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f560m).addView(view, i8);
    }

    @Override // androidx.appcompat.view.menu.j
    public void d(Context context, e eVar) {
        this.f553c = context;
        this.f556g = LayoutInflater.from(context);
        this.f554d = eVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    public abstract void g(g gVar, k.a aVar);

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f557h = aVar;
    }

    /* WARN: Multi-variable type inference failed */
    /* WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.e] */
    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        j.a aVar = this.f557h;
        m mVar2 = mVar;
        if (aVar == null) {
            return false;
        }
        if (mVar == null) {
            mVar2 = this.f554d;
        }
        return aVar.b(mVar2);
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z7) {
        ViewGroup viewGroup = (ViewGroup) this.f560m;
        if (viewGroup != null) {
            e eVar = this.f554d;
            int i8 = 0;
            if (eVar != null) {
                eVar.r();
                ArrayList<g> E = this.f554d.E();
                int size = E.size();
                int i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    g gVar = E.get(i10);
                    if (q(i9, gVar)) {
                        View childAt = viewGroup.getChildAt(i9);
                        g itemData = childAt instanceof k.a ? ((k.a) childAt).getItemData() : null;
                        View n8 = n(gVar, childAt, viewGroup);
                        if (gVar != itemData) {
                            n8.setPressed(false);
                            n8.jumpDrawablesToCurrentState();
                        }
                        if (n8 != childAt) {
                            b(n8, i9);
                        }
                        i9++;
                    }
                }
                i8 = i9;
            }
            while (i8 < viewGroup.getChildCount()) {
                if (!l(viewGroup, i8)) {
                    i8++;
                }
            }
        }
    }

    public k.a k(ViewGroup viewGroup) {
        return (k.a) this.f555e.inflate(this.f559l, viewGroup, false);
    }

    /* INFO: Access modifiers changed from: protected */
    public boolean l(ViewGroup viewGroup, int i8) {
        viewGroup.removeViewAt(i8);
        return true;
    }

    public j.a m() {
        return this.f557h;
    }

    public View n(g gVar, View view, ViewGroup viewGroup) {
        k.a k8 = view instanceof k.a ? (k.a) view : k(viewGroup);
        g(gVar, k8);
        return (View) k8;
    }

    public k o(ViewGroup viewGroup) {
        if (this.f560m == null) {
            k kVar = (k) this.f555e.inflate(this.f558j, viewGroup, false);
            this.f560m = kVar;
            kVar.b(this.f554d);
            j(true);
        }
        return this.f560m;
    }

    public void p(int i8) {
        this.f561n = i8;
    }

    public abstract boolean q(int i8, g gVar);
}
