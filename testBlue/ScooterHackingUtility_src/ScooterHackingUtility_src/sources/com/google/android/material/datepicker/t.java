package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.h;
import e1.j;
import java.util.Calendar;
import java.util.Locale;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class t extends RecyclerView.h<b> {

    /* renamed from: d  reason: collision with root package name */
    private final h<?> f4685d;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4686a;

        a(int i8) {
            this.f4686a = i8;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t.this.f4685d.h2(t.this.f4685d.Y1().v(l.s(this.f4686a, t.this.f4685d.a2().f4658c)));
            t.this.f4685d.i2(h.k.DAY);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.e0 {

        /* renamed from: u  reason: collision with root package name */
        final TextView f4688u;

        b(TextView textView) {
            super(textView);
            this.f4688u = textView;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public t(h<?> hVar) {
        this.f4685d = hVar;
    }

    private View.OnClickListener F(int i8) {
        return new a(i8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int G(int i8) {
        return i8 - this.f4685d.Y1().A().f4659d;
    }

    int H(int i8) {
        return this.f4685d.Y1().A().f4659d + i8;
    }

    /* renamed from: I */
    public void t(b bVar, int i8) {
        int H = H(i8);
        String string = bVar.f4688u.getContext().getString(j.f6036q);
        bVar.f4688u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(H)));
        bVar.f4688u.setContentDescription(String.format(string, Integer.valueOf(H)));
        c Z1 = this.f4685d.Z1();
        Calendar i9 = s.i();
        b bVar2 = i9.get(1) == H ? Z1.f4613f : Z1.f4611d;
        for (Long l8 : this.f4685d.b2().q()) {
            i9.setTimeInMillis(l8.longValue());
            if (i9.get(1) == H) {
                bVar2 = Z1.f4612e;
            }
        }
        bVar2.d(bVar.f4688u);
        bVar.f4688u.setOnClickListener(F(H));
    }

    /* renamed from: J */
    public b v(ViewGroup viewGroup, int i8) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(e1.h.q_res_0x7f0d0080, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g() {
        return this.f4685d.Y1().B();
    }
}
