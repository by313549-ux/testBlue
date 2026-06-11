package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m extends BaseAdapter {

    /* renamed from: h  reason: collision with root package name */
    static final int f4664h = s.k().getMaximum(4);

    /* renamed from: a  reason: collision with root package name */
    final l f4665a;

    /* renamed from: c  reason: collision with root package name */
    final d<?> f4666c;

    /* renamed from: d  reason: collision with root package name */
    private Collection<Long> f4667d;

    /* renamed from: e  reason: collision with root package name */
    c f4668e;

    /* renamed from: g  reason: collision with root package name */
    final a f4669g;

    /* INFO: Access modifiers changed from: package-private */
    public m(l lVar, d<?> dVar, a aVar) {
        this.f4665a = lVar;
        this.f4666c = dVar;
        this.f4669g = aVar;
        this.f4667d = dVar.q();
    }

    private void e(Context context) {
        if (this.f4668e == null) {
            this.f4668e = new c(context);
        }
    }

    private boolean h(long j8) {
        for (Long l8 : this.f4666c.q()) {
            if (s.a(j8) == s.a(l8.longValue())) {
                return true;
            }
        }
        return false;
    }

    private void k(TextView textView, long j8) {
        b bVar;
        if (textView != null) {
            if (this.f4669g.w().h(j8)) {
                textView.setEnabled(true);
                if (h(j8)) {
                    bVar = this.f4668e.f4609b;
                } else {
                    int i8 = (s.i().getTimeInMillis() > j8 ? 1 : (s.i().getTimeInMillis() == j8 ? 0 : -1));
                    c cVar = this.f4668e;
                    bVar = i8 == 0 ? cVar.f4610c : cVar.f4608a;
                }
            } else {
                textView.setEnabled(false);
                bVar = this.f4668e.f4614g;
            }
            bVar.d(textView);
        }
    }

    private void l(MaterialCalendarGridView materialCalendarGridView, long j8) {
        if (l.t(j8).equals(this.f4665a)) {
            k((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter2().a(this.f4665a.x(j8)) - materialCalendarGridView.getFirstVisiblePosition()), j8);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public int a(int i8) {
        return b() + (i8 - 1);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f4665a.v();
    }

    /* renamed from: c */
    public Long getItem(int i8) {
        if (i8 < this.f4665a.v() || i8 > i()) {
            return null;
        }
        return Long.valueOf(this.f4665a.w(j(i8)));
    }

    /* WARN: Removed duplicated region for block: B:17:0x0080 A[RETURN] */
    /* WARN: Removed duplicated region for block: B:18:0x0081  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.e(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L_0x001e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = e1.h.l_res_0x7f0d0077
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L_0x001e:
            int r7 = r5.b()
            int r7 = r6 - r7
            if (r7 < 0) goto L_0x0072
            com.google.android.material.datepicker.l r8 = r5.f4665a
            int r2 = r8.f4661g
            if (r7 < r2) goto L_0x002d
            goto L_0x0072
        L_0x002d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)
            r3[r1] = r4
            java.lang.String r4 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r4, r3)
            r0.setText(r8)
            com.google.android.material.datepicker.l r8 = r5.f4665a
            long r7 = r8.w(r7)
            com.google.android.material.datepicker.l r3 = r5.f4665a
            int r3 = r3.f4659d
            com.google.android.material.datepicker.l r4 = com.google.android.material.datepicker.l.u()
            int r4 = r4.f4659d
            if (r3 != r4) goto L_0x0064
            java.lang.String r7 = com.google.android.material.datepicker.e.a(r7)
            goto L_0x0068
        L_0x0064:
            java.lang.String r7 = com.google.android.material.datepicker.e.d(r7)
        L_0x0068:
            r0.setContentDescription(r7)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L_0x007a
        L_0x0072:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
        L_0x007a:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L_0x0081
            return r0
        L_0x0081:
            long r6 = r6.longValue()
            r5.k(r0, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.m.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean f(int i8) {
        return i8 % this.f4665a.f4660e == 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean g(int i8) {
        return (i8 + 1) % this.f4665a.f4660e == 0;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f4665a.f4661g + b();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8 / this.f4665a.f4660e;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int i() {
        return (this.f4665a.v() + this.f4665a.f4661g) - 1;
    }

    int j(int i8) {
        return (i8 - this.f4665a.v()) + 1;
    }

    public void m(MaterialCalendarGridView materialCalendarGridView) {
        for (Long l8 : this.f4667d) {
            l(materialCalendarGridView, l8.longValue());
        }
        d<?> dVar = this.f4666c;
        if (dVar != null) {
            for (Long l9 : dVar.q()) {
                l(materialCalendarGridView, l9.longValue());
            }
            this.f4667d = this.f4666c.q();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean n(int i8) {
        return i8 >= b() && i8 <= i();
    }
}
