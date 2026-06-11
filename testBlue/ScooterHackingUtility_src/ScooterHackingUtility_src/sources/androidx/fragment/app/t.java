package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class t implements Parcelable {
    public static final Parcelable.Creator<t> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final String f2531a;

    /* renamed from: c  reason: collision with root package name */
    final String f2532c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f2533d;

    /* renamed from: e  reason: collision with root package name */
    final int f2534e;

    /* renamed from: g  reason: collision with root package name */
    final int f2535g;

    /* renamed from: h  reason: collision with root package name */
    final String f2536h;

    /* renamed from: j  reason: collision with root package name */
    final boolean f2537j;

    /* renamed from: l  reason: collision with root package name */
    final boolean f2538l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f2539m;

    /* renamed from: n  reason: collision with root package name */
    final Bundle f2540n;

    /* renamed from: p  reason: collision with root package name */
    final boolean f2541p;

    /* renamed from: q  reason: collision with root package name */
    final int f2542q;

    /* renamed from: x  reason: collision with root package name */
    Bundle f2543x;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<t> {
        a() {
        }

        /* renamed from: a */
        public t createFromParcel(Parcel parcel) {
            return new t(parcel);
        }

        /* renamed from: b */
        public t[] newArray(int i8) {
            return new t[i8];
        }
    }

    t(Parcel parcel) {
        this.f2531a = parcel.readString();
        this.f2532c = parcel.readString();
        boolean z7 = true;
        this.f2533d = parcel.readInt() != 0;
        this.f2534e = parcel.readInt();
        this.f2535g = parcel.readInt();
        this.f2536h = parcel.readString();
        this.f2537j = parcel.readInt() != 0;
        this.f2538l = parcel.readInt() != 0;
        this.f2539m = parcel.readInt() != 0;
        this.f2540n = parcel.readBundle();
        this.f2541p = parcel.readInt() == 0 ? false : z7;
        this.f2543x = parcel.readBundle();
        this.f2542q = parcel.readInt();
    }

    /* INFO: Access modifiers changed from: package-private */
    public t(Fragment fragment) {
        this.f2531a = fragment.getClass().getName();
        this.f2532c = fragment.f2258h;
        this.f2533d = fragment.f2278y;
        this.f2534e = fragment.P0;
        this.f2535g = fragment.Q0;
        this.f2536h = fragment.R0;
        this.f2537j = fragment.U0;
        this.f2538l = fragment.f2277x;
        this.f2539m = fragment.T0;
        this.f2540n = fragment.f2261j;
        this.f2541p = fragment.S0;
        this.f2542q = fragment.f2263k1.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f2531a);
        sb.append(" (");
        sb.append(this.f2532c);
        sb.append(")}:");
        if (this.f2533d) {
            sb.append(" fromLayout");
        }
        if (this.f2535g != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f2535g));
        }
        String str = this.f2536h;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f2536h);
        }
        if (this.f2537j) {
            sb.append(" retainInstance");
        }
        if (this.f2538l) {
            sb.append(" removing");
        }
        if (this.f2539m) {
            sb.append(" detached");
        }
        if (this.f2541p) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeString(this.f2531a);
        parcel.writeString(this.f2532c);
        parcel.writeInt(this.f2533d ? 1 : 0);
        parcel.writeInt(this.f2534e);
        parcel.writeInt(this.f2535g);
        parcel.writeString(this.f2536h);
        parcel.writeInt(this.f2537j ? 1 : 0);
        parcel.writeInt(this.f2538l ? 1 : 0);
        parcel.writeInt(this.f2539m ? 1 : 0);
        parcel.writeBundle(this.f2540n);
        parcel.writeInt(this.f2541p ? 1 : 0);
        parcel.writeBundle(this.f2543x);
        parcel.writeInt(this.f2542q);
    }
}
