package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class s implements Parcelable {
    public static final Parcelable.Creator<s> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final BluetoothDevice f8823a;

    /* renamed from: c  reason: collision with root package name */
    private r f8824c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8825d;

    /* renamed from: e  reason: collision with root package name */
    private final long f8826e;

    /* renamed from: g  reason: collision with root package name */
    private final int f8827g;

    /* renamed from: h  reason: collision with root package name */
    private final int f8828h;

    /* renamed from: j  reason: collision with root package name */
    private final int f8829j;

    /* renamed from: l  reason: collision with root package name */
    private final int f8830l;

    /* renamed from: m  reason: collision with root package name */
    private final int f8831m;

    /* renamed from: n  reason: collision with root package name */
    private final int f8832n;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<s> {
        a() {
        }

        /* renamed from: a */
        public s createFromParcel(Parcel parcel) {
            return new s(parcel, null);
        }

        /* renamed from: b */
        public s[] newArray(int i8) {
            return new s[i8];
        }
    }

    public s(BluetoothDevice bluetoothDevice, int i8, int i9, int i10, int i11, int i12, int i13, int i14, r rVar, long j8) {
        this.f8823a = bluetoothDevice;
        this.f8827g = i8;
        this.f8828h = i9;
        this.f8829j = i10;
        this.f8830l = i11;
        this.f8831m = i12;
        this.f8825d = i13;
        this.f8832n = i14;
        this.f8824c = rVar;
        this.f8826e = j8;
    }

    public s(BluetoothDevice bluetoothDevice, r rVar, int i8, long j8) {
        this.f8823a = bluetoothDevice;
        this.f8824c = rVar;
        this.f8825d = i8;
        this.f8826e = j8;
        this.f8827g = 17;
        this.f8828h = 1;
        this.f8829j = 0;
        this.f8830l = 255;
        this.f8831m = 127;
        this.f8832n = 0;
    }

    private s(Parcel parcel) {
        this.f8823a = (BluetoothDevice) BluetoothDevice.CREATOR.createFromParcel(parcel);
        if (parcel.readInt() == 1) {
            this.f8824c = r.g(parcel.createByteArray());
        }
        this.f8825d = parcel.readInt();
        this.f8826e = parcel.readLong();
        this.f8827g = parcel.readInt();
        this.f8828h = parcel.readInt();
        this.f8829j = parcel.readInt();
        this.f8830l = parcel.readInt();
        this.f8831m = parcel.readInt();
        this.f8832n = parcel.readInt();
    }

    /* synthetic */ s(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        return n.b(this.f8823a, sVar.f8823a) && this.f8825d == sVar.f8825d && n.b(this.f8824c, sVar.f8824c) && this.f8826e == sVar.f8826e && this.f8827g == sVar.f8827g && this.f8828h == sVar.f8828h && this.f8829j == sVar.f8829j && this.f8830l == sVar.f8830l && this.f8831m == sVar.f8831m && this.f8832n == sVar.f8832n;
    }

    public int hashCode() {
        return n.c(this.f8823a, Integer.valueOf(this.f8825d), this.f8824c, Long.valueOf(this.f8826e), Integer.valueOf(this.f8827g), Integer.valueOf(this.f8828h), Integer.valueOf(this.f8829j), Integer.valueOf(this.f8830l), Integer.valueOf(this.f8831m), Integer.valueOf(this.f8832n));
    }

    public BluetoothDevice r() {
        return this.f8823a;
    }

    public int s() {
        return this.f8825d;
    }

    public r t() {
        return this.f8824c;
    }

    public String toString() {
        return "ScanResult{device=" + this.f8823a + ", scanRecord=" + n.d(this.f8824c) + ", rssi=" + this.f8825d + ", timestampNanos=" + this.f8826e + ", eventType=" + this.f8827g + ", primaryPhy=" + this.f8828h + ", secondaryPhy=" + this.f8829j + ", advertisingSid=" + this.f8830l + ", txPower=" + this.f8831m + ", periodicAdvertisingInterval=" + this.f8832n + '}';
    }

    public long u() {
        return this.f8826e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        this.f8823a.writeToParcel(parcel, i8);
        if (this.f8824c != null) {
            parcel.writeInt(1);
            parcel.writeByteArray(this.f8824c.b());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f8825d);
        parcel.writeLong(this.f8826e);
        parcel.writeInt(this.f8827g);
        parcel.writeInt(this.f8828h);
        parcel.writeInt(this.f8829j);
        parcel.writeInt(this.f8830l);
        parcel.writeInt(this.f8831m);
        parcel.writeInt(this.f8832n);
    }
}
