package a7;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import b7.m;
import no.nordicsemi.android.support.v18.scanner.s;

/* loaded from: classes.dex */
public class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final BluetoothDevice f119a;

    /* renamed from: c  reason: collision with root package name */
    private m f120c;

    /* renamed from: d  reason: collision with root package name */
    private s f121d;

    /* renamed from: e  reason: collision with root package name */
    private String f122e;

    /* renamed from: g  reason: collision with root package name */
    private int f123g;

    /* renamed from: h  reason: collision with root package name */
    private int f124h;

    /* renamed from: j  reason: collision with root package name */
    private int f125j;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<f> {
        a() {
        }

        /* renamed from: a */
        public f createFromParcel(Parcel parcel) {
            return new f(parcel, (a) null);
        }

        /* renamed from: b */
        public f[] newArray(int i8) {
            return new f[i8];
        }
    }

    private f(Parcel parcel) {
        this.f125j = -128;
        this.f119a = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
        this.f121d = (s) parcel.readParcelable(s.class.getClassLoader());
        this.f122e = parcel.readString();
        this.f123g = parcel.readInt();
        this.f124h = parcel.readInt();
        this.f125j = parcel.readInt();
    }

    /* synthetic */ f(Parcel parcel, a aVar) {
        this(parcel);
    }

    public f(s sVar, m mVar) {
        this.f125j = -128;
        this.f119a = sVar.r();
        this.f120c = mVar;
        z(sVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj instanceof f ? this.f119a.getAddress().equals(((f) obj).f119a.getAddress()) : super.equals(obj);
    }

    public int hashCode() {
        return this.f119a.hashCode();
    }

    public String r() {
        return this.f119a.getAddress();
    }

    public m s() {
        return this.f120c;
    }

    public int t() {
        return this.f125j;
    }

    public String u() {
        return this.f122e;
    }

    public int v() {
        return this.f123g;
    }

    public s w() {
        return this.f121d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f119a, i8);
        parcel.writeParcelable(this.f121d, i8);
        parcel.writeString(this.f122e);
        parcel.writeInt(this.f123g);
        parcel.writeInt(this.f124h);
        parcel.writeInt(this.f125j);
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean x() {
        int i8 = this.f123g;
        char c8 = 3;
        char c9 = i8 <= 10 ? (char) 0 : i8 <= 28 ? (char) 1 : i8 <= 45 ? (char) 2 : i8 <= 65 ? (char) 3 : (char) 4;
        int i9 = this.f124h;
        if (i9 <= 10) {
            c8 = 0;
        } else if (i9 <= 28) {
            c8 = 1;
        } else if (i9 <= 45) {
            c8 = 2;
        } else if (i9 > 65) {
            c8 = 4;
        }
        return c9 != c8;
    }

    public boolean y(s sVar) {
        return this.f119a.getAddress().equals(sVar.r().getAddress());
    }

    public void z(s sVar) {
        this.f121d = sVar;
        this.f122e = sVar.t() != null ? sVar.t().c() : null;
        this.f124h = this.f123g;
        int s8 = sVar.s();
        this.f123g = s8;
        if (this.f125j < s8) {
            this.f125j = s8;
        }
    }
}
