package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
abstract class p<S> extends Fragment {

    /* renamed from: u1  reason: collision with root package name */
    protected final LinkedHashSet<o<S>> f4679u1 = new LinkedHashSet<>();

    /* INFO: Access modifiers changed from: package-private */
    public boolean N1(o<S> oVar) {
        return this.f4679u1.add(oVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public void O1() {
        this.f4679u1.clear();
    }
}
