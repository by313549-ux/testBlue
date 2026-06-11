package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.view.a0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.h;
import e1.f;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class n extends RecyclerView.h<b> {

    /* renamed from: d  reason: collision with root package name */
    private final Context f4670d;

    /* renamed from: e  reason: collision with root package name */
    private final a f4671e;

    /* renamed from: f  reason: collision with root package name */
    private final d<?> f4672f;

    /* renamed from: g  reason: collision with root package name */
    private final h.l f4673g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4674h;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f4675a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f4675a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i8, long j8) {
            if (this.f4675a.getAdapter2().n(i8)) {
                n.this.f4673g.a(this.f4675a.getAdapter2().getItem(i8).longValue());
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.e0 {

        /* renamed from: u  reason: collision with root package name */
        final TextView f4677u;

        /* renamed from: v  reason: collision with root package name */
        final MaterialCalendarGridView f4678v;

        b(LinearLayout linearLayout, boolean z7) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(f.s_res_0x7f0a01d0);
            this.f4677u = textView;
            a0.u0(textView, true);
            this.f4678v = (MaterialCalendarGridView) linearLayout.findViewById(f.o_res_0x7f0a01cb);
            if (!z7) {
                textView.setVisibility(8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public n(Context context, d<?> dVar, a aVar, h.l lVar) {
        l A = aVar.A();
        l x7 = aVar.x();
        l z7 = aVar.z();
        if (A.compareTo(z7) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        } else if (z7.compareTo(x7) <= 0) {
            int c22 = m.f4664h * h.c2(context);
            int c23 = i.r2(context) ? h.c2(context) : 0;
            this.f4670d = context;
            this.f4674h = c22 + c23;
            this.f4671e = aVar;
            this.f4672f = dVar;
            this.f4673g = lVar;
            C(true);
        } else {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public l F(int i8) {
        return this.f4671e.A().A(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public CharSequence G(int i8) {
        return F(i8).y(this.f4670d);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int H(l lVar) {
        return this.f4671e.A().B(lVar);
    }

    /* renamed from: I */
    public void t(b bVar, int i8) {
        l A = this.f4671e.A().A(i8);
        bVar.f4677u.setText(A.y(bVar.f2895a.getContext()));
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f4678v.findViewById(f.o_res_0x7f0a01cb);
        if (materialCalendarGridView.getAdapter2() == null || !A.equals(materialCalendarGridView.getAdapter2().f4665a)) {
            m mVar = new m(A, this.f4672f, this.f4671e);
            materialCalendarGridView.setNumColumns(A.f4660e);
            materialCalendarGridView.setAdapter((ListAdapter) mVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter2().m(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    /* renamed from: J */
    public b v(ViewGroup viewGroup, int i8) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(e1.h.o_res_0x7f0d007c, viewGroup, false);
        if (!i.r2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.q(-1, this.f4674h));
        return new b(linearLayout, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g() {
        return this.f4671e.y();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long h(int i8) {
        return this.f4671e.A().A(i8).z();
    }
}
