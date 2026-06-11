package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.k;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    e f597a;

    /* renamed from: c  reason: collision with root package name */
    private int f598c = -1;

    /* renamed from: d  reason: collision with root package name */
    private boolean f599d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f600e;

    /* renamed from: g  reason: collision with root package name */
    private final LayoutInflater f601g;

    /* renamed from: h  reason: collision with root package name */
    private final int f602h;

    public d(e eVar, LayoutInflater layoutInflater, boolean z7, int i8) {
        this.f600e = z7;
        this.f601g = layoutInflater;
        this.f597a = eVar;
        this.f602h = i8;
        a();
    }

    void a() {
        g v7 = this.f597a.v();
        if (v7 != null) {
            ArrayList<g> z7 = this.f597a.z();
            int size = z7.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (z7.get(i8) == v7) {
                    this.f598c = i8;
                    return;
                }
            }
        }
        this.f598c = -1;
    }

    public e b() {
        return this.f597a;
    }

    /* renamed from: c */
    public g getItem(int i8) {
        ArrayList<g> z7 = this.f600e ? this.f597a.z() : this.f597a.E();
        int i9 = this.f598c;
        if (i9 >= 0 && i8 >= i9) {
            i8++;
        }
        return z7.get(i8);
    }

    public void d(boolean z7) {
        this.f599d = z7;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<g> z7 = this.f600e ? this.f597a.z() : this.f597a.E();
        int i8 = this.f598c;
        int size = z7.size();
        return i8 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f601g.inflate(this.f602h, viewGroup, false);
        }
        int groupId = getItem(i8).getGroupId();
        int i9 = i8 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f597a.F() && groupId != (i9 >= 0 ? getItem(i9).getGroupId() : groupId));
        k.a aVar = (k.a) view;
        if (this.f599d) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.e(getItem(i8), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
