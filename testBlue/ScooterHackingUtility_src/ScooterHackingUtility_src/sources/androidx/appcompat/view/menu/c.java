package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import d.g;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c implements j, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    Context f586a;

    /* renamed from: c  reason: collision with root package name */
    LayoutInflater f587c;

    /* renamed from: d  reason: collision with root package name */
    e f588d;

    /* renamed from: e  reason: collision with root package name */
    ExpandedMenuView f589e;

    /* renamed from: g  reason: collision with root package name */
    int f590g;

    /* renamed from: h  reason: collision with root package name */
    int f591h;

    /* renamed from: j  reason: collision with root package name */
    int f592j;

    /* renamed from: l  reason: collision with root package name */
    private j.a f593l;

    /* renamed from: m  reason: collision with root package name */
    a f594m;

    /* INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        private int f595a = -1;

        public a() {
            a();
        }

        void a() {
            g v7 = c.this.f588d.v();
            if (v7 != null) {
                ArrayList<g> z7 = c.this.f588d.z();
                int size = z7.size();
                for (int i8 = 0; i8 < size; i8++) {
                    if (z7.get(i8) == v7) {
                        this.f595a = i8;
                        return;
                    }
                }
            }
            this.f595a = -1;
        }

        /* renamed from: b */
        public g getItem(int i8) {
            ArrayList<g> z7 = c.this.f588d.z();
            int i9 = i8 + c.this.f590g;
            int i10 = this.f595a;
            if (i10 >= 0 && i9 >= i10) {
                i9++;
            }
            return z7.get(i9);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = c.this.f588d.z().size() - c.this.f590g;
            return this.f595a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i8) {
            return i8;
        }

        @Override // android.widget.Adapter
        public View getView(int i8, View view, ViewGroup viewGroup) {
            if (view == null) {
                c cVar = c.this;
                view = cVar.f587c.inflate(cVar.f592j, viewGroup, false);
            }
            ((k.a) view).e(getItem(i8), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(int i8, int i9) {
        this.f592j = i8;
        this.f591h = i9;
    }

    public c(Context context, int i8) {
        this(i8, 0);
        this.f586a = context;
        this.f587c = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z7) {
        j.a aVar = this.f593l;
        if (aVar != null) {
            aVar.a(eVar, z7);
        }
    }

    public ListAdapter b() {
        if (this.f594m == null) {
            this.f594m = new a();
        }
        return this.f594m;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    /* WARN: Removed duplicated region for block: B:13:0x0029  */
    /* WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.content.Context r3, androidx.appcompat.view.menu.e r4) {
        /*
            r2 = this;
            int r0 = r2.f591h
            if (r0 == 0) goto L_0x0014
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            int r1 = r2.f591h
            r0.<init>(r3, r1)
            r2.f586a = r0
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
        L_0x0011:
            r2.f587c = r3
            goto L_0x0023
        L_0x0014:
            android.content.Context r0 = r2.f586a
            if (r0 == 0) goto L_0x0023
            r2.f586a = r3
            android.view.LayoutInflater r0 = r2.f587c
            if (r0 != 0) goto L_0x0023
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            goto L_0x0011
        L_0x0023:
            r2.f588d = r4
            androidx.appcompat.view.menu.c$a r3 = r2.f594m
            if (r3 == 0) goto L_0x002c
            r3.notifyDataSetChanged()
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.c.d(android.content.Context, androidx.appcompat.view.menu.e):void");
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean e(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean f(e eVar, g gVar) {
        return false;
    }

    public k g(ViewGroup viewGroup) {
        if (this.f589e == null) {
            this.f589e = (ExpandedMenuView) this.f587c.inflate(g.g_res_0x7f0d000d, viewGroup, false);
            if (this.f594m == null) {
                this.f594m = new a();
            }
            this.f589e.setAdapter((ListAdapter) this.f594m);
            this.f589e.setOnItemClickListener(this);
        }
        return this.f589e;
    }

    @Override // androidx.appcompat.view.menu.j
    public void h(j.a aVar) {
        this.f593l = aVar;
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) {
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        new f(mVar).d(null);
        j.a aVar = this.f593l;
        if (aVar == null) {
            return true;
        }
        aVar.b(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public void j(boolean z7) {
        a aVar = this.f594m;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
        this.f588d.M(this.f594m.getItem(i8), this, 0);
    }
}
