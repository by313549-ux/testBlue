package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.n;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class p implements Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    ArrayList<t> f2515a;

    /* renamed from: c  reason: collision with root package name */
    ArrayList<String> f2516c;

    /* renamed from: d  reason: collision with root package name */
    b[] f2517d;

    /* renamed from: e  reason: collision with root package name */
    int f2518e;

    /* renamed from: g  reason: collision with root package name */
    String f2519g;

    /* renamed from: h  reason: collision with root package name */
    ArrayList<String> f2520h;

    /* renamed from: j  reason: collision with root package name */
    ArrayList<Bundle> f2521j;

    /* renamed from: l  reason: collision with root package name */
    ArrayList<n.m> f2522l;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<p> {
        a() {
        }

        /* renamed from: a */
        public p createFromParcel(Parcel parcel) {
            return new p(parcel);
        }

        /* renamed from: b */
        public p[] newArray(int i8) {
            return new p[i8];
        }
    }

    public p() {
        this.f2519g = null;
        this.f2520h = new ArrayList<>();
        this.f2521j = new ArrayList<>();
    }

    public p(Parcel parcel) {
        this.f2519g = null;
        this.f2520h = new ArrayList<>();
        this.f2521j = new ArrayList<>();
        this.f2515a = parcel.createTypedArrayList(t.CREATOR);
        this.f2516c = parcel.createStringArrayList();
        this.f2517d = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f2518e = parcel.readInt();
        this.f2519g = parcel.readString();
        this.f2520h = parcel.createStringArrayList();
        this.f2521j = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f2522l = parcel.createTypedArrayList(n.m.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeTypedList(this.f2515a);
        parcel.writeStringList(this.f2516c);
        parcel.writeTypedArray(this.f2517d, i8);
        parcel.writeInt(this.f2518e);
        parcel.writeString(this.f2519g);
        parcel.writeStringList(this.f2520h);
        parcel.writeTypedList(this.f2521j);
        parcel.writeTypedList(this.f2522l);
    }
}
