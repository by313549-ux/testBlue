package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;

/* loaded from: classes.dex */
public interface d<S> extends Parcelable {
    S a();

    String e(Context context);

    int f(Context context);

    Collection<e0.d<Long, Long>> g();

    boolean k();

    void l(long j8);

    View p(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, a aVar, o<S> oVar);

    Collection<Long> q();
}
