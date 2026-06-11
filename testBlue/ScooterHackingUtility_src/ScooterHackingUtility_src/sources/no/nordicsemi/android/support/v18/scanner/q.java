package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class q implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    private final String f8796a;

    /* renamed from: c  reason: collision with root package name */
    private final String f8797c;

    /* renamed from: d  reason: collision with root package name */
    private final ParcelUuid f8798d;

    /* renamed from: e  reason: collision with root package name */
    private final ParcelUuid f8799e;

    /* renamed from: g  reason: collision with root package name */
    private final ParcelUuid f8800g;

    /* renamed from: h  reason: collision with root package name */
    private final byte[] f8801h;

    /* renamed from: j  reason: collision with root package name */
    private final byte[] f8802j;

    /* renamed from: l  reason: collision with root package name */
    private final int f8803l;

    /* renamed from: m  reason: collision with root package name */
    private final byte[] f8804m;

    /* renamed from: n  reason: collision with root package name */
    private final byte[] f8805n;

    /* renamed from: p  reason: collision with root package name */
    private static final q f8795p = new b().a();
    public static final Parcelable.Creator<q> CREATOR = new a();

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<q> {
        a() {
        }

        /* renamed from: a */
        public q createFromParcel(Parcel parcel) {
            b bVar = new b();
            if (parcel.readInt() == 1) {
                bVar.c(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                bVar.b(parcel.readString());
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                bVar.h(parcelUuid);
                if (parcel.readInt() == 1) {
                    bVar.i(parcelUuid, (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 1) {
                ParcelUuid parcelUuid2 = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader());
                if (parcel.readInt() == 1) {
                    byte[] bArr = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr);
                    if (parcel.readInt() == 0) {
                        bVar.f(parcelUuid2, bArr);
                    } else {
                        byte[] bArr2 = new byte[parcel.readInt()];
                        parcel.readByteArray(bArr2);
                        bVar.g(parcelUuid2, bArr, bArr2);
                    }
                }
            }
            int readInt = parcel.readInt();
            if (parcel.readInt() == 1) {
                byte[] bArr3 = new byte[parcel.readInt()];
                parcel.readByteArray(bArr3);
                if (parcel.readInt() == 0) {
                    bVar.d(readInt, bArr3);
                } else {
                    byte[] bArr4 = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr4);
                    bVar.e(readInt, bArr3, bArr4);
                }
            }
            return bVar.a();
        }

        /* renamed from: b */
        public q[] newArray(int i8) {
            return new q[i8];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f8806a;

        /* renamed from: b  reason: collision with root package name */
        private String f8807b;

        /* renamed from: c  reason: collision with root package name */
        private ParcelUuid f8808c;

        /* renamed from: d  reason: collision with root package name */
        private ParcelUuid f8809d;

        /* renamed from: e  reason: collision with root package name */
        private ParcelUuid f8810e;

        /* renamed from: f  reason: collision with root package name */
        private byte[] f8811f;

        /* renamed from: g  reason: collision with root package name */
        private byte[] f8812g;

        /* renamed from: h  reason: collision with root package name */
        private int f8813h = -1;

        /* renamed from: i  reason: collision with root package name */
        private byte[] f8814i;

        /* renamed from: j  reason: collision with root package name */
        private byte[] f8815j;

        public q a() {
            return new q(this.f8806a, this.f8807b, this.f8808c, this.f8809d, this.f8810e, this.f8811f, this.f8812g, this.f8813h, this.f8814i, this.f8815j, null);
        }

        public b b(String str) {
            if (str == null || BluetoothAdapter.checkBluetoothAddress(str)) {
                this.f8807b = str;
                return this;
            }
            throw new IllegalArgumentException("invalid device address " + str);
        }

        public b c(String str) {
            this.f8806a = str;
            return this;
        }

        public b d(int i8, byte[] bArr) {
            if (bArr == null || i8 >= 0) {
                this.f8813h = i8;
                this.f8814i = bArr;
                this.f8815j = null;
                return this;
            }
            throw new IllegalArgumentException("invalid manufacture id");
        }

        public b e(int i8, byte[] bArr, byte[] bArr2) {
            if (bArr == null || i8 >= 0) {
                if (bArr2 != null) {
                    if (bArr == null) {
                        throw new IllegalArgumentException("manufacturerData is null while manufacturerDataMask is not null");
                    } else if (bArr.length != bArr2.length) {
                        throw new IllegalArgumentException("size mismatch for manufacturerData and manufacturerDataMask");
                    }
                }
                this.f8813h = i8;
                this.f8814i = bArr;
                this.f8815j = bArr2;
                return this;
            }
            throw new IllegalArgumentException("invalid manufacture id");
        }

        public b f(ParcelUuid parcelUuid, byte[] bArr) {
            if (parcelUuid != null) {
                this.f8810e = parcelUuid;
                this.f8811f = bArr;
                this.f8812g = null;
                return this;
            }
            throw new IllegalArgumentException("serviceDataUuid is null!");
        }

        public b g(ParcelUuid parcelUuid, byte[] bArr, byte[] bArr2) {
            if (parcelUuid != null) {
                if (bArr2 != null) {
                    if (bArr == null) {
                        throw new IllegalArgumentException("serviceData is null while serviceDataMask is not null");
                    } else if (bArr.length != bArr2.length) {
                        throw new IllegalArgumentException("size mismatch for service data and service data mask");
                    }
                }
                this.f8810e = parcelUuid;
                this.f8811f = bArr;
                this.f8812g = bArr2;
                return this;
            }
            throw new IllegalArgumentException("serviceDataUuid is null");
        }

        public b h(ParcelUuid parcelUuid) {
            this.f8808c = parcelUuid;
            this.f8809d = null;
            return this;
        }

        public b i(ParcelUuid parcelUuid, ParcelUuid parcelUuid2) {
            if (parcelUuid2 == null || parcelUuid != null) {
                this.f8808c = parcelUuid;
                this.f8809d = parcelUuid2;
                return this;
            }
            throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
        }
    }

    private q(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, byte[] bArr, byte[] bArr2, int i8, byte[] bArr3, byte[] bArr4) {
        this.f8796a = str;
        this.f8798d = parcelUuid;
        this.f8799e = parcelUuid2;
        this.f8797c = str2;
        this.f8800g = parcelUuid3;
        this.f8801h = bArr;
        this.f8802j = bArr2;
        this.f8803l = i8;
        this.f8804m = bArr3;
        this.f8805n = bArr4;
    }

    /* synthetic */ q(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, byte[] bArr, byte[] bArr2, int i8, byte[] bArr3, byte[] bArr4, a aVar) {
        this(str, str2, parcelUuid, parcelUuid2, parcelUuid3, bArr, bArr2, i8, bArr3, bArr4);
    }

    private boolean C(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return bArr3 != null;
        }
        if (bArr3 == null || bArr3.length < bArr.length) {
            return false;
        }
        if (bArr2 == null) {
            for (int i8 = 0; i8 < bArr.length; i8++) {
                if (bArr3[i8] != bArr[i8]) {
                    return false;
                }
            }
            return true;
        }
        for (int i9 = 0; i9 < bArr.length; i9++) {
            if ((bArr2[i9] & bArr3[i9]) != (bArr2[i9] & bArr[i9])) {
                return false;
            }
        }
        return true;
    }

    private static boolean D(UUID uuid, UUID uuid2, UUID uuid3) {
        if (uuid2 == null) {
            return uuid.equals(uuid3);
        }
        if ((uuid.getLeastSignificantBits() & uuid2.getLeastSignificantBits()) != (uuid3.getLeastSignificantBits() & uuid2.getLeastSignificantBits())) {
            return false;
        }
        return (uuid.getMostSignificantBits() & uuid2.getMostSignificantBits()) == (uuid2.getMostSignificantBits() & uuid3.getMostSignificantBits());
    }

    private static boolean E(ParcelUuid parcelUuid, ParcelUuid parcelUuid2, List<ParcelUuid> list) {
        if (parcelUuid == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        for (ParcelUuid parcelUuid3 : list) {
            if (D(parcelUuid.getUuid(), parcelUuid2 == null ? null : parcelUuid2.getUuid(), parcelUuid3.getUuid())) {
                return true;
            }
        }
        return false;
    }

    public ParcelUuid A() {
        return this.f8799e;
    }

    public boolean B(s sVar) {
        if (sVar == null) {
            return false;
        }
        BluetoothDevice r8 = sVar.r();
        String str = this.f8797c;
        if (str != null && !str.equals(r8.getAddress())) {
            return false;
        }
        r t8 = sVar.t();
        if (t8 == null && (this.f8796a != null || this.f8798d != null || this.f8804m != null || this.f8801h != null)) {
            return false;
        }
        String str2 = this.f8796a;
        if (str2 != null && !str2.equals(t8.c())) {
            return false;
        }
        ParcelUuid parcelUuid = this.f8798d;
        if (parcelUuid != null && !E(parcelUuid, this.f8799e, t8.f())) {
            return false;
        }
        ParcelUuid parcelUuid2 = this.f8800g;
        if (parcelUuid2 != null && t8 != null && !C(this.f8801h, this.f8802j, t8.e(parcelUuid2))) {
            return false;
        }
        int i8 = this.f8803l;
        return i8 < 0 || t8 == null || C(this.f8804m, this.f8805n, t8.d(i8));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return n.b(this.f8796a, qVar.f8796a) && n.b(this.f8797c, qVar.f8797c) && this.f8803l == qVar.f8803l && n.a(this.f8804m, qVar.f8804m) && n.a(this.f8805n, qVar.f8805n) && n.b(this.f8800g, qVar.f8800g) && n.a(this.f8801h, qVar.f8801h) && n.a(this.f8802j, qVar.f8802j) && n.b(this.f8798d, qVar.f8798d) && n.b(this.f8799e, qVar.f8799e);
    }

    public int hashCode() {
        return n.c(this.f8796a, this.f8797c, Integer.valueOf(this.f8803l), Integer.valueOf(Arrays.hashCode(this.f8804m)), Integer.valueOf(Arrays.hashCode(this.f8805n)), this.f8800g, Integer.valueOf(Arrays.hashCode(this.f8801h)), Integer.valueOf(Arrays.hashCode(this.f8802j)), this.f8798d, this.f8799e);
    }

    public String r() {
        return this.f8797c;
    }

    public String s() {
        return this.f8796a;
    }

    public byte[] t() {
        return this.f8804m;
    }

    public String toString() {
        return "BluetoothLeScanFilter [deviceName=" + this.f8796a + ", deviceAddress=" + this.f8797c + ", mUuid=" + this.f8798d + ", uuidMask=" + this.f8799e + ", serviceDataUuid=" + n.d(this.f8800g) + ", serviceData=" + Arrays.toString(this.f8801h) + ", serviceDataMask=" + Arrays.toString(this.f8802j) + ", manufacturerId=" + this.f8803l + ", manufacturerData=" + Arrays.toString(this.f8804m) + ", manufacturerDataMask=" + Arrays.toString(this.f8805n) + "]";
    }

    public byte[] u() {
        return this.f8805n;
    }

    public int v() {
        return this.f8803l;
    }

    public byte[] w() {
        return this.f8801h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int i9 = 0;
        parcel.writeInt(this.f8796a == null ? 0 : 1);
        String str = this.f8796a;
        if (str != null) {
            parcel.writeString(str);
        }
        parcel.writeInt(this.f8797c == null ? 0 : 1);
        String str2 = this.f8797c;
        if (str2 != null) {
            parcel.writeString(str2);
        }
        parcel.writeInt(this.f8798d == null ? 0 : 1);
        ParcelUuid parcelUuid = this.f8798d;
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i8);
            parcel.writeInt(this.f8799e == null ? 0 : 1);
            ParcelUuid parcelUuid2 = this.f8799e;
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i8);
            }
        }
        parcel.writeInt(this.f8800g == null ? 0 : 1);
        ParcelUuid parcelUuid3 = this.f8800g;
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i8);
            parcel.writeInt(this.f8801h == null ? 0 : 1);
            byte[] bArr = this.f8801h;
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(this.f8801h);
                parcel.writeInt(this.f8802j == null ? 0 : 1);
                byte[] bArr2 = this.f8802j;
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(this.f8802j);
                }
            }
        }
        parcel.writeInt(this.f8803l);
        parcel.writeInt(this.f8804m == null ? 0 : 1);
        byte[] bArr3 = this.f8804m;
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(this.f8804m);
            if (this.f8805n != null) {
                i9 = 1;
            }
            parcel.writeInt(i9);
            byte[] bArr4 = this.f8805n;
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(this.f8805n);
            }
        }
    }

    public byte[] x() {
        return this.f8802j;
    }

    public ParcelUuid y() {
        return this.f8800g;
    }

    public ParcelUuid z() {
        return this.f8798d;
    }
}
