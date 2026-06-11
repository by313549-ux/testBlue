package x1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import n.g;

/* loaded from: classes.dex */
public class a extends j0.a {
    public static final Parcelable.Creator<a> CREATOR = new C0159a();

    /* renamed from: d  reason: collision with root package name */
    public final g<String, Bundle> f11066d;

    /* renamed from: x1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0159a implements Parcelable.ClassLoaderCreator<a> {
        C0159a() {
        }

        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        /* renamed from: b */
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }

        /* renamed from: c */
        public a[] newArray(int i8) {
            return new a[i8];
        }
    }

    private a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int readInt = parcel.readInt();
        String[] strArr = new String[readInt];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[readInt];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f11066d = new g<>(readInt);
        for (int i8 = 0; i8 < readInt; i8++) {
            this.f11066d.put(strArr[i8], bundleArr[i8]);
        }
    }

    /* synthetic */ a(Parcel parcel, ClassLoader classLoader, C0159a aVar) {
        this(parcel, classLoader);
    }

    public a(Parcelable parcelable) {
        super(parcelable);
        this.f11066d = new g<>();
    }

    public String toString() {
        return "ExtendableSavedState{" + Integer.toHexString(System.identityHashCode(this)) + " states=" + this.f11066d + "}";
    }

    @Override // j0.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        super.writeToParcel(parcel, i8);
        int size = this.f11066d.size();
        parcel.writeInt(size);
        String[] strArr = new String[size];
        Bundle[] bundleArr = new Bundle[size];
        for (int i9 = 0; i9 < size; i9++) {
            strArr[i9] = this.f11066d.i(i9);
            bundleArr[i9] = this.f11066d.m(i9);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
