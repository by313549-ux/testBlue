package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final IntentSender f263a;

    /* renamed from: c  reason: collision with root package name */
    private final Intent f264c;

    /* renamed from: d  reason: collision with root package name */
    private final int f265d;

    /* renamed from: e  reason: collision with root package name */
    private final int f266e;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<e> {
        a() {
        }

        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        /* renamed from: b */
        public e[] newArray(int i8) {
            return new e[i8];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private IntentSender f267a;

        /* renamed from: b  reason: collision with root package name */
        private Intent f268b;

        /* renamed from: c  reason: collision with root package name */
        private int f269c;

        /* renamed from: d  reason: collision with root package name */
        private int f270d;

        public b(IntentSender intentSender) {
            this.f267a = intentSender;
        }

        public e a() {
            return new e(this.f267a, this.f268b, this.f269c, this.f270d);
        }

        public b b(Intent intent) {
            this.f268b = intent;
            return this;
        }

        public b c(int i8, int i9) {
            this.f270d = i8;
            this.f269c = i9;
            return this;
        }
    }

    e(IntentSender intentSender, Intent intent, int i8, int i9) {
        this.f263a = intentSender;
        this.f264c = intent;
        this.f265d = i8;
        this.f266e = i9;
    }

    e(Parcel parcel) {
        this.f263a = (IntentSender) parcel.readParcelable(IntentSender.class.getClassLoader());
        this.f264c = (Intent) parcel.readParcelable(Intent.class.getClassLoader());
        this.f265d = parcel.readInt();
        this.f266e = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Intent r() {
        return this.f264c;
    }

    public int s() {
        return this.f265d;
    }

    public int t() {
        return this.f266e;
    }

    public IntentSender u() {
        return this.f263a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f263a, i8);
        parcel.writeParcelable(this.f264c, i8);
        parcel.writeInt(this.f265d);
        parcel.writeInt(this.f266e);
    }
}
