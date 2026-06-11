package com.google.android.material.datepicker;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import e1.h;
import e1.j;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
class g extends BaseAdapter {

    /* renamed from: e  reason: collision with root package name */
    private static final int f4617e;

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f4618a;

    /* renamed from: c  reason: collision with root package name */
    private final int f4619c;

    /* renamed from: d  reason: collision with root package name */
    private final int f4620d;

    static {
        f4617e = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public g() {
        Calendar k8 = s.k();
        this.f4618a = k8;
        this.f4619c = k8.getMaximum(7);
        this.f4620d = k8.getFirstDayOfWeek();
    }

    private int b(int i8) {
        int i9 = i8 + this.f4620d;
        int i10 = this.f4619c;
        return i9 > i10 ? i9 - i10 : i9;
    }

    /* renamed from: a */
    public Integer getItem(int i8) {
        if (i8 >= this.f4619c) {
            return null;
        }
        return Integer.valueOf(b(i8));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f4619c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @SuppressLint({"WrongConstant"})
    public View getView(int i8, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(h.m_res_0x7f0d0078, viewGroup, false);
        }
        this.f4618a.set(7, b(i8));
        textView.setText(this.f4618a.getDisplayName(7, f4617e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(j.f6035p), this.f4618a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
