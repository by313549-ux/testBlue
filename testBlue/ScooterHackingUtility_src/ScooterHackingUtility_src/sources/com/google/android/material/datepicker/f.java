package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.material.datepicker.a;
import java.util.Arrays;

/* loaded from: classes.dex */
public class f implements a.c {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final long f4616a;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<f> {
        a() {
        }

        /* renamed from: a */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel.readLong(), null);
        }

        /* renamed from: b */
        public f[] newArray(int i8) {
            return new f[i8];
        }
    }

    private f(long j8) {
        this.f4616a = j8;
    }

    /* synthetic */ f(long j8, a aVar) {
        this(j8);
    }

    public static f r(long j8) {
        return new f(j8);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f4616a == ((f) obj).f4616a;
    }

    @Override // com.google.android.material.datepicker.a.c
    public boolean h(long j8) {
        return j8 >= this.f4616a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f4616a)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeLong(this.f4616a);
    }
}
