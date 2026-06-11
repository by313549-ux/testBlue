package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final a f5225a;

    /* renamed from: c  reason: collision with root package name */
    private final a f5226c;

    /* renamed from: d  reason: collision with root package name */
    final int f5227d;

    /* renamed from: e  reason: collision with root package name */
    int f5228e;

    /* renamed from: g  reason: collision with root package name */
    int f5229g;

    /* renamed from: h  reason: collision with root package name */
    int f5230h;

    /* renamed from: j  reason: collision with root package name */
    int f5231j;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<c> {
        a() {
        }

        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* renamed from: b */
        public c[] newArray(int i8) {
            return new c[i8];
        }
    }

    public c() {
        this(0);
    }

    public c(int i8) {
        this(0, 0, 10, i8);
    }

    public c(int i8, int i9, int i10, int i11) {
        this.f5228e = i8;
        this.f5229g = i9;
        this.f5230h = i10;
        this.f5227d = i11;
        this.f5231j = t(i8);
        this.f5225a = new a(59);
        this.f5226c = new a(i11 == 1 ? 24 : 12);
    }

    protected c(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    public static String r(Resources resources, CharSequence charSequence) {
        return s(resources, charSequence, "%02d");
    }

    public static String s(Resources resources, CharSequence charSequence, String str) {
        return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
    }

    private static int t(int i8) {
        return i8 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f5228e == cVar.f5228e && this.f5229g == cVar.f5229g && this.f5227d == cVar.f5227d && this.f5230h == cVar.f5230h;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5227d), Integer.valueOf(this.f5228e), Integer.valueOf(this.f5229g), Integer.valueOf(this.f5230h)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f5228e);
        parcel.writeInt(this.f5229g);
        parcel.writeInt(this.f5230h);
        parcel.writeInt(this.f5227d);
    }
}
