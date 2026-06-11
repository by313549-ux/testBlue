package r3;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class a implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f9706a;

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f9705c = "0123456789ABCDEF".toCharArray();
    public static final Parcelable.Creator<a> CREATOR = new C0135a();

    /* renamed from: r3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0135a implements Parcelable.Creator<a> {
        C0135a() {
        }

        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        /* renamed from: b */
        public a[] newArray(int i8) {
            return new a[i8];
        }
    }

    protected a(Parcel parcel) {
        this.f9706a = parcel.createByteArray();
    }

    public a(byte[] bArr) {
        this.f9706a = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int r() {
        byte[] bArr = this.f9706a;
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    public String toString() {
        if (r() == 0) {
            return "";
        }
        char[] cArr = new char[(this.f9706a.length * 3) - 1];
        int i8 = 0;
        while (true) {
            byte[] bArr = this.f9706a;
            if (i8 < bArr.length) {
                int i9 = bArr[i8] & 255;
                int i10 = i8 * 3;
                char[] cArr2 = f9705c;
                cArr[i10] = cArr2[i9 >>> 4];
                cArr[i10 + 1] = cArr2[i9 & 15];
                if (i8 != bArr.length - 1) {
                    cArr[i10 + 2] = '-';
                }
                i8++;
            } else {
                return "(0x) " + new String(cArr);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeByteArray(this.f9706a);
    }
}
