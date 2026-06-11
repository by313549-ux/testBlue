package m2;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class c implements n2.a {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private EnumC0124c f8215a;

    /* renamed from: c  reason: collision with root package name */
    private String f8216c;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator {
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

    /* loaded from: classes.dex */
    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8217a;

        static {
            int[] iArr = new int[EnumC0124c.values().length];
            f8217a = iArr;
            try {
                iArr[EnumC0124c.MajorMinor.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8217a[EnumC0124c.MajorMinorPatch.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: m2.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0124c {
        MajorMinor,
        MajorMinorPatch
    }

    c(Parcel parcel) {
        this.f8215a = EnumC0124c.values()[parcel.readInt()];
        this.f8216c = parcel.readString();
    }

    public c(EnumC0124c cVar, String str) {
        this.f8215a = cVar;
        this.f8216c = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // n2.a
    public String i(int i8) {
        int floor;
        if (i8 >= 0) {
            int i9 = b.f8217a[this.f8215a.ordinal()];
            if (i9 == 1) {
                return "v" + ((int) Math.floor(i8 / 100.0f)) + "." + String.format("%02d", Integer.valueOf(i8 - (floor * 100))) + this.f8216c;
            } else if (i9 == 2) {
                float f8 = i8;
                int floor2 = (int) Math.floor(f8 / 10000.0f);
                int floor3 = (int) Math.floor((f8 - (floor2 * 10000.0f)) / 100.0f);
                return "v" + floor2 + "." + String.format("%02d", Integer.valueOf(floor3)) + "." + String.format("%02d", Integer.valueOf((i8 - (floor2 * 10000)) - (floor3 * 100))) + this.f8216c;
            }
        }
        return "v" + i8 + this.f8216c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f8215a.ordinal());
        parcel.writeString(this.f8216c);
    }
}
