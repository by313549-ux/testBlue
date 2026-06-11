package no.nordicsemi.android.support.v18.scanner;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class t implements Parcelable {
    public static final Parcelable.Creator<t> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final long f8833a;

    /* renamed from: c  reason: collision with root package name */
    private final long f8834c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8835d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8836e;

    /* renamed from: g  reason: collision with root package name */
    private final long f8837g;

    /* renamed from: h  reason: collision with root package name */
    private final int f8838h;

    /* renamed from: j  reason: collision with root package name */
    private final int f8839j;

    /* renamed from: l  reason: collision with root package name */
    private final boolean f8840l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f8841m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f8842n;

    /* renamed from: p  reason: collision with root package name */
    private final long f8843p;

    /* renamed from: q  reason: collision with root package name */
    private final long f8844q;

    /* renamed from: x  reason: collision with root package name */
    private final boolean f8845x;

    /* renamed from: y  reason: collision with root package name */
    private final int f8846y;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator<t> {
        a() {
        }

        /* renamed from: a */
        public t createFromParcel(Parcel parcel) {
            return new t(parcel, null);
        }

        /* renamed from: b */
        public t[] newArray(int i8) {
            return new t[i8];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private int f8847a = 0;

        /* renamed from: b  reason: collision with root package name */
        private int f8848b = 1;

        /* renamed from: c  reason: collision with root package name */
        private long f8849c = 0;

        /* renamed from: d  reason: collision with root package name */
        private int f8850d = 1;

        /* renamed from: e  reason: collision with root package name */
        private int f8851e = 3;

        /* renamed from: f  reason: collision with root package name */
        private boolean f8852f = true;

        /* renamed from: g  reason: collision with root package name */
        private int f8853g = 255;

        /* renamed from: h  reason: collision with root package name */
        private boolean f8854h = true;

        /* renamed from: i  reason: collision with root package name */
        private boolean f8855i = true;

        /* renamed from: j  reason: collision with root package name */
        private boolean f8856j = true;

        /* renamed from: k  reason: collision with root package name */
        private long f8857k = 10000;

        /* renamed from: l  reason: collision with root package name */
        private long f8858l = 10000;

        /* renamed from: m  reason: collision with root package name */
        private long f8859m = 0;

        /* renamed from: n  reason: collision with root package name */
        private long f8860n = 0;

        private boolean b(int i8) {
            return i8 == 1 || i8 == 2 || i8 == 4 || i8 == 6;
        }

        private void n() {
            long j8;
            int i8 = this.f8847a;
            if (i8 == 1) {
                this.f8860n = 2000L;
                j8 = 3000;
            } else if (i8 != 2) {
                this.f8860n = 500L;
                j8 = 4500;
            } else {
                j8 = 0;
                this.f8860n = 0L;
            }
            this.f8859m = j8;
        }

        public t a() {
            if (this.f8859m == 0 && this.f8860n == 0) {
                n();
            }
            return new t(this.f8847a, this.f8848b, this.f8849c, this.f8850d, this.f8851e, this.f8852f, this.f8853g, this.f8854h, this.f8855i, this.f8856j, this.f8857k, this.f8858l, this.f8860n, this.f8859m, null);
        }

        public b c(int i8) {
            if (b(i8)) {
                this.f8848b = i8;
                return this;
            }
            throw new IllegalArgumentException("invalid callback type - " + i8);
        }

        public b d(boolean z7) {
            this.f8852f = z7;
            return this;
        }

        public b e(int i8) {
            if (i8 < 1 || i8 > 2) {
                throw new IllegalArgumentException("invalid matchMode " + i8);
            }
            this.f8850d = i8;
            return this;
        }

        public b f(long j8, long j9) {
            if (j8 <= 0 || j9 <= 0) {
                throw new IllegalArgumentException("maxDeviceAgeMillis and taskIntervalMillis must be > 0");
            }
            this.f8857k = j8;
            this.f8858l = j9;
            return this;
        }

        public b g(int i8) {
            if (i8 < 1 || i8 > 3) {
                throw new IllegalArgumentException("invalid numOfMatches " + i8);
            }
            this.f8851e = i8;
            return this;
        }

        public b h(int i8) {
            this.f8853g = i8;
            return this;
        }

        public b i(long j8) {
            if (j8 >= 0) {
                this.f8849c = j8;
                return this;
            }
            throw new IllegalArgumentException("reportDelay must be > 0");
        }

        public b j(int i8) {
            if (i8 < -1 || i8 > 2) {
                throw new IllegalArgumentException("invalid scan mode " + i8);
            }
            this.f8847a = i8;
            return this;
        }

        public b k(boolean z7) {
            this.f8855i = z7;
            return this;
        }

        public b l(boolean z7) {
            this.f8856j = z7;
            return this;
        }

        public b m(boolean z7) {
            this.f8854h = z7;
            return this;
        }
    }

    private t(int i8, int i9, long j8, int i10, int i11, boolean z7, int i12, boolean z8, boolean z9, boolean z10, long j9, long j10, long j11, long j12) {
        this.f8835d = i8;
        this.f8836e = i9;
        this.f8837g = j8;
        this.f8839j = i11;
        this.f8838h = i10;
        this.f8845x = z7;
        this.f8846y = i12;
        this.f8840l = z8;
        this.f8841m = z9;
        this.f8842n = z10;
        this.f8843p = 1000000 * j9;
        this.f8844q = j10;
        this.f8833a = j11;
        this.f8834c = j12;
    }

    /* synthetic */ t(int i8, int i9, long j8, int i10, int i11, boolean z7, int i12, boolean z8, boolean z9, boolean z10, long j9, long j10, long j11, long j12, a aVar) {
        this(i8, i9, j8, i10, i11, z7, i12, z8, z9, z10, j9, j10, j11, j12);
    }

    private t(Parcel parcel) {
        this.f8835d = parcel.readInt();
        this.f8836e = parcel.readInt();
        this.f8837g = parcel.readLong();
        this.f8838h = parcel.readInt();
        this.f8839j = parcel.readInt();
        boolean z7 = false;
        this.f8845x = parcel.readInt() != 0;
        this.f8846y = parcel.readInt();
        this.f8840l = parcel.readInt() == 1;
        this.f8841m = parcel.readInt() == 1 ? true : z7;
        this.f8843p = parcel.readLong();
        this.f8844q = parcel.readLong();
        this.f8833a = parcel.readLong();
        this.f8834c = parcel.readLong();
    }

    /* synthetic */ t(Parcel parcel, a aVar) {
        this(parcel);
    }

    public long A() {
        return this.f8833a;
    }

    public long B() {
        return this.f8837g;
    }

    public int C() {
        return this.f8835d;
    }

    public boolean D() {
        return this.f8841m;
    }

    public boolean E() {
        return this.f8842n;
    }

    public boolean F() {
        return this.f8840l;
    }

    public boolean G() {
        return this.f8834c > 0 && this.f8833a > 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f8842n = false;
    }

    public int s() {
        return this.f8836e;
    }

    public boolean t() {
        return this.f8845x;
    }

    public long u() {
        return this.f8843p;
    }

    public long v() {
        return this.f8844q;
    }

    public int w() {
        return this.f8838h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f8835d);
        parcel.writeInt(this.f8836e);
        parcel.writeLong(this.f8837g);
        parcel.writeInt(this.f8838h);
        parcel.writeInt(this.f8839j);
        parcel.writeInt(this.f8845x ? 1 : 0);
        parcel.writeInt(this.f8846y);
        parcel.writeInt(this.f8840l ? 1 : 0);
        parcel.writeInt(this.f8841m ? 1 : 0);
        parcel.writeLong(this.f8843p);
        parcel.writeLong(this.f8844q);
        parcel.writeLong(this.f8833a);
        parcel.writeLong(this.f8834c);
    }

    public int x() {
        return this.f8839j;
    }

    public int y() {
        return this.f8846y;
    }

    public long z() {
        return this.f8834c;
    }
}
