package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l implements Comparable<l>, Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final Calendar f4657a;

    /* renamed from: c  reason: collision with root package name */
    final int f4658c;

    /* renamed from: d  reason: collision with root package name */
    final int f4659d;

    /* renamed from: e  reason: collision with root package name */
    final int f4660e;

    /* renamed from: g  reason: collision with root package name */
    final int f4661g;

    /* renamed from: h  reason: collision with root package name */
    final long f4662h;

    /* renamed from: j  reason: collision with root package name */
    private String f4663j;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<l> {
        a() {
        }

        /* renamed from: a */
        public l createFromParcel(Parcel parcel) {
            return l.s(parcel.readInt(), parcel.readInt());
        }

        /* renamed from: b */
        public l[] newArray(int i8) {
            return new l[i8];
        }
    }

    private l(Calendar calendar) {
        calendar.set(5, 1);
        Calendar d8 = s.d(calendar);
        this.f4657a = d8;
        this.f4658c = d8.get(2);
        this.f4659d = d8.get(1);
        this.f4660e = d8.getMaximum(7);
        this.f4661g = d8.getActualMaximum(5);
        this.f4662h = d8.getTimeInMillis();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static l s(int i8, int i9) {
        Calendar k8 = s.k();
        k8.set(1, i8);
        k8.set(2, i9);
        return new l(k8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static l t(long j8) {
        Calendar k8 = s.k();
        k8.setTimeInMillis(j8);
        return new l(k8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static l u() {
        return new l(s.i());
    }

    /* INFO: Access modifiers changed from: package-private */
    public l A(int i8) {
        Calendar d8 = s.d(this.f4657a);
        d8.add(2, i8);
        return new l(d8);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int B(l lVar) {
        if (this.f4657a instanceof GregorianCalendar) {
            return ((lVar.f4659d - this.f4659d) * 12) + (lVar.f4658c - this.f4658c);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f4658c == lVar.f4658c && this.f4659d == lVar.f4659d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4658c), Integer.valueOf(this.f4659d)});
    }

    /* renamed from: r */
    public int compareTo(l lVar) {
        return this.f4657a.compareTo(lVar.f4657a);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int v() {
        int firstDayOfWeek = this.f4657a.get(7) - this.f4657a.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f4660e : firstDayOfWeek;
    }

    /* INFO: Access modifiers changed from: package-private */
    public long w(int i8) {
        Calendar d8 = s.d(this.f4657a);
        d8.set(5, i8);
        return d8.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f4659d);
        parcel.writeInt(this.f4658c);
    }

    /* INFO: Access modifiers changed from: package-private */
    public int x(long j8) {
        Calendar d8 = s.d(this.f4657a);
        d8.setTimeInMillis(j8);
        return d8.get(5);
    }

    /* INFO: Access modifiers changed from: package-private */
    public String y(Context context) {
        if (this.f4663j == null) {
            this.f4663j = e.c(context, this.f4657a.getTimeInMillis());
        }
        return this.f4663j;
    }

    /* INFO: Access modifiers changed from: package-private */
    public long z() {
        return this.f4657a.getTimeInMillis();
    }
}
