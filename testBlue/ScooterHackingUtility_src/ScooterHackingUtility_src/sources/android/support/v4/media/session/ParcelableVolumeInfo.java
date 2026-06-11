package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public int f165a;

    /* renamed from: c  reason: collision with root package name */
    public int f166c;

    /* renamed from: d  reason: collision with root package name */
    public int f167d;

    /* renamed from: e  reason: collision with root package name */
    public int f168e;

    /* renamed from: g  reason: collision with root package name */
    public int f169g;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<ParcelableVolumeInfo> {
        a() {
        }

        /* renamed from: a */
        public ParcelableVolumeInfo createFromParcel(Parcel parcel) {
            return new ParcelableVolumeInfo(parcel);
        }

        /* renamed from: b */
        public ParcelableVolumeInfo[] newArray(int i8) {
            return new ParcelableVolumeInfo[i8];
        }
    }

    public ParcelableVolumeInfo(Parcel parcel) {
        this.f165a = parcel.readInt();
        this.f167d = parcel.readInt();
        this.f168e = parcel.readInt();
        this.f169g = parcel.readInt();
        this.f166c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f165a);
        parcel.writeInt(this.f167d);
        parcel.writeInt(this.f168e);
        parcel.writeInt(this.f169g);
        parcel.writeInt(this.f166c);
    }
}
