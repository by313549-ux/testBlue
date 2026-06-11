package a;

import a.a;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final boolean f1a = false;

    /* renamed from: c  reason: collision with root package name */
    final Handler f2c = null;

    /* renamed from: d  reason: collision with root package name */
    a f3d;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<b> {
        a() {
        }

        /* renamed from: a */
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        /* renamed from: b */
        public b[] newArray(int i8) {
            return new b[i8];
        }
    }

    /* renamed from: a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class BinderC0002b extends a.AbstractBinderC0000a {
        BinderC0002b() {
        }

        @Override // a.a
        public void n(int i8, Bundle bundle) {
            b bVar = b.this;
            Handler handler = bVar.f2c;
            if (handler != null) {
                handler.post(new c(i8, bundle));
            } else {
                bVar.r(i8, bundle);
            }
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final int f5a;

        /* renamed from: c  reason: collision with root package name */
        final Bundle f6c;

        c(int i8, Bundle bundle) {
            this.f5a = i8;
            this.f6c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.r(this.f5a, this.f6c);
        }
    }

    b(Parcel parcel) {
        this.f3d = a.AbstractBinderC0000a.p(parcel.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void r(int i8, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        synchronized (this) {
            if (this.f3d == null) {
                this.f3d = new BinderC0002b();
            }
            parcel.writeStrongBinder(this.f3d.asBinder());
        }
    }
}
