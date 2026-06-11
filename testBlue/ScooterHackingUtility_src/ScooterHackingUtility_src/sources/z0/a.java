package z0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class a extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    private List<a1.a> f11401a;

    /* renamed from: c  reason: collision with root package name */
    private int f11402c;

    /* renamed from: d  reason: collision with root package name */
    private int f11403d;

    /* renamed from: e  reason: collision with root package name */
    private final b1.a f11404e;

    /* renamed from: g  reason: collision with root package name */
    private final b1.b f11405g;

    /* renamed from: z0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0162a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1.a f11406a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ViewGroup f11407c;

        View$OnClickListenerC0162a(a1.a aVar, ViewGroup viewGroup) {
            this.f11406a = aVar;
            this.f11407c = viewGroup;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.f11404e == null || !a.this.f11404e.a(this.f11406a)) {
                c1.a.a(this.f11407c.getContext(), this.f11406a.e());
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1.b f11409a;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f11410c;

        b(a1.b bVar, Context context) {
            this.f11409a = bVar;
            this.f11410c = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.f11405g == null || !a.this.f11405g.a(this.f11409a)) {
                c1.a.a(this.f11410c, this.f11409a.b());
            }
        }
    }

    /* loaded from: classes.dex */
    private static class c {

        /* renamed from: a  reason: collision with root package name */
        TextView f11412a;

        /* renamed from: b  reason: collision with root package name */
        TextView f11413b;

        /* renamed from: c  reason: collision with root package name */
        ViewGroup f11414c;

        private c() {
        }

        /* synthetic */ c(View$OnClickListenerC0162a aVar) {
            this();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(Collection<a1.a> collection, int i8, int i9, b1.a aVar, b1.b bVar) {
        ArrayList arrayList = new ArrayList(collection.size());
        this.f11401a = arrayList;
        arrayList.addAll(collection);
        this.f11402c = i8;
        this.f11403d = i9;
        this.f11404e = aVar;
        this.f11405g = bVar;
    }

    private void c(Context context, ViewGroup viewGroup, a1.b bVar) {
        View inflate = LayoutInflater.from(context).inflate(this.f11403d, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(c.b_res_0x7f0a018f);
        if (textView != null) {
            textView.setText(bVar.a());
            textView.setOnClickListener(new b(bVar, context));
            viewGroup.addView(inflate);
            return;
        }
        throw new IllegalStateException("LicenseInfo layout does not contain a required TextView with android:id=\"@+id/licenseInfo\"");
    }

    /* renamed from: d */
    public a1.a getItem(int i8) {
        return this.f11401a.get(i8);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f11401a.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        c cVar;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(this.f11402c, viewGroup, false);
            cVar = new c(null);
            cVar.f11412a = (TextView) view.findViewById(c.d_res_0x7f0a01ea);
            cVar.f11413b = (TextView) view.findViewById(c.a_res_0x7f0a00cf);
            ViewGroup viewGroup2 = (ViewGroup) view.findViewById(c.c_res_0x7f0a0190);
            cVar.f11414c = viewGroup2;
            if (cVar.f11412a == null || cVar.f11413b == null || viewGroup2 == null) {
                throw new IllegalStateException("Item layout must contain all of the following required views:\n  - TextView with android:id=\"@+id/name\"\n  - TextView with android:id=\"@+id/copyrightNotices\"\n  - ViewGroup descendant with android:id=\"@+id/licensesLayout\"");
            }
            view.setTag(cVar);
        } else {
            cVar = (c) view.getTag();
        }
        a1.a d8 = getItem(i8);
        cVar.f11412a.setText(d8.d());
        cVar.f11413b.setText(d8.b());
        cVar.f11414c.removeAllViews();
        for (a1.b bVar : d8.c()) {
            c(viewGroup.getContext(), cVar.f11414c, bVar);
        }
        view.setOnClickListener(new View$OnClickListenerC0162a(d8, viewGroup));
        return view;
    }
}
