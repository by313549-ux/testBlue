package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class k<S> extends p<S> {

    /* renamed from: v1  reason: collision with root package name */
    private int f4653v1;

    /* renamed from: w1  reason: collision with root package name */
    private d<S> f4654w1;

    /* renamed from: x1  reason: collision with root package name */
    private a f4655x1;

    /* loaded from: classes.dex */
    class a extends o<S> {
        a() {
        }

        @Override // com.google.android.material.datepicker.o
        public void a(S s8) {
            Iterator<o<S>> it = k.this.f4679u1.iterator();
            while (it.hasNext()) {
                it.next().a(s8);
            }
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public static <T> k<T> P1(d<T> dVar, int i8, a aVar) {
        k<T> kVar = new k<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i8);
        bundle.putParcelable("DATE_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        kVar.y1(bundle);
        return kVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f4653v1);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f4654w1);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4655x1);
    }

    @Override // androidx.fragment.app.Fragment
    public void q0(Bundle bundle) {
        super.q0(bundle);
        if (bundle == null) {
            bundle = n();
        }
        this.f4653v1 = bundle.getInt("THEME_RES_ID_KEY");
        this.f4654w1 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f4655x1 = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f4654w1.p(layoutInflater.cloneInContext(new ContextThemeWrapper(p(), this.f4653v1)), viewGroup, bundle, this.f4655x1, new a());
    }
}
