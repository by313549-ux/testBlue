package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0013a();

    /* renamed from: a  reason: collision with root package name */
    private final int f261a;

    /* renamed from: c  reason: collision with root package name */
    private final Intent f262c;

    /* renamed from: androidx.activity.result.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0013a implements Parcelable.Creator<a> {
        C0013a() {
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

    public a(int i8, Intent intent) {
        this.f261a = i8;
        this.f262c = intent;
    }

    a(Parcel parcel) {
        this.f261a = parcel.readInt();
        this.f262c = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    public static String t(int i8) {
        return i8 != -1 ? i8 != 0 ? String.valueOf(i8) : "RESULT_CANCELED" : "RESULT_OK";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Intent r() {
        return this.f262c;
    }

    public int s() {
        return this.f261a;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + t(this.f261a) + ", data=" + this.f262c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f261a);
        parcel.writeInt(this.f262c == null ? 0 : 1);
        Intent intent = this.f262c;
        if (intent != null) {
            intent.writeToParcel(parcel, i8);
        }
    }
}
