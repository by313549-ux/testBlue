package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.b;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f128a;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence f129c;

    /* renamed from: d  reason: collision with root package name */
    private final CharSequence f130d;

    /* renamed from: e  reason: collision with root package name */
    private final CharSequence f131e;

    /* renamed from: g  reason: collision with root package name */
    private final Bitmap f132g;

    /* renamed from: h  reason: collision with root package name */
    private final Uri f133h;

    /* renamed from: j  reason: collision with root package name */
    private final Bundle f134j;

    /* renamed from: l  reason: collision with root package name */
    private final Uri f135l;

    /* renamed from: m  reason: collision with root package name */
    private Object f136m;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        a() {
        }

        /* renamed from: a */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return Build.VERSION.SDK_INT < 21 ? new MediaDescriptionCompat(parcel) : MediaDescriptionCompat.r(a.a(parcel));
        }

        /* renamed from: b */
        public MediaDescriptionCompat[] newArray(int i8) {
            return new MediaDescriptionCompat[i8];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private String f137a;

        /* renamed from: b  reason: collision with root package name */
        private CharSequence f138b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f139c;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f140d;

        /* renamed from: e  reason: collision with root package name */
        private Bitmap f141e;

        /* renamed from: f  reason: collision with root package name */
        private Uri f142f;

        /* renamed from: g  reason: collision with root package name */
        private Bundle f143g;

        /* renamed from: h  reason: collision with root package name */
        private Uri f144h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f137a, this.f138b, this.f139c, this.f140d, this.f141e, this.f142f, this.f143g, this.f144h);
        }

        public b b(CharSequence charSequence) {
            this.f140d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f143g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f141e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f142f = uri;
            return this;
        }

        public b f(String str) {
            this.f137a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f144h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f139c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f138b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.f128a = parcel.readString();
        this.f129c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f130d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f131e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.f132g = (Bitmap) parcel.readParcelable(classLoader);
        this.f133h = (Uri) parcel.readParcelable(classLoader);
        this.f134j = parcel.readBundle(classLoader);
        this.f135l = (Uri) parcel.readParcelable(classLoader);
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f128a = str;
        this.f129c = charSequence;
        this.f130d = charSequence2;
        this.f131e = charSequence3;
        this.f132g = bitmap;
        this.f133h = uri;
        this.f134j = bundle;
        this.f135l = uri2;
    }

    /* WARN: Removed duplicated region for block: B:19:0x0069  */
    /* WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.support.v4.media.MediaDescriptionCompat r(java.lang.Object r9) {
        /*
            r0 = 0
            if (r9 == 0) goto L_0x007e
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 21
            if (r1 < r2) goto L_0x007e
            android.support.v4.media.MediaDescriptionCompat$b r2 = new android.support.v4.media.MediaDescriptionCompat$b
            r2.<init>()
            java.lang.String r3 = android.support.v4.media.a.f(r9)
            r2.f(r3)
            java.lang.CharSequence r3 = android.support.v4.media.a.h(r9)
            r2.i(r3)
            java.lang.CharSequence r3 = android.support.v4.media.a.g(r9)
            r2.h(r3)
            java.lang.CharSequence r3 = android.support.v4.media.a.b(r9)
            r2.b(r3)
            android.graphics.Bitmap r3 = android.support.v4.media.a.d(r9)
            r2.d(r3)
            android.net.Uri r3 = android.support.v4.media.a.e(r9)
            r2.e(r3)
            android.os.Bundle r3 = android.support.v4.media.a.c(r9)
            java.lang.String r4 = "android.support.v4.media.description.MEDIA_URI"
            if (r3 == 0) goto L_0x004a
            android.support.v4.media.session.MediaSessionCompat.a(r3)
            android.os.Parcelable r5 = r3.getParcelable(r4)
            android.net.Uri r5 = (android.net.Uri) r5
            goto L_0x004b
        L_0x004a:
            r5 = r0
        L_0x004b:
            if (r5 == 0) goto L_0x0063
            java.lang.String r6 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r7 = r3.containsKey(r6)
            if (r7 == 0) goto L_0x005d
            int r7 = r3.size()
            r8 = 2
            if (r7 != r8) goto L_0x005d
            goto L_0x0064
        L_0x005d:
            r3.remove(r4)
            r3.remove(r6)
        L_0x0063:
            r0 = r3
        L_0x0064:
            r2.c(r0)
            if (r5 == 0) goto L_0x006d
            r2.g(r5)
            goto L_0x0078
        L_0x006d:
            r0 = 23
            if (r1 < r0) goto L_0x0078
            android.net.Uri r0 = android.support.v4.media.b.a(r9)
            r2.g(r0)
        L_0x0078:
            android.support.v4.media.MediaDescriptionCompat r0 = r2.a()
            r0.f136m = r9
        L_0x007e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.r(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Object s() {
        int i8;
        Object obj = this.f136m;
        if (obj != null || (i8 = Build.VERSION.SDK_INT) < 21) {
            return obj;
        }
        Object b8 = a.C0009a.b();
        a.C0009a.g(b8, this.f128a);
        a.C0009a.i(b8, this.f129c);
        a.C0009a.h(b8, this.f130d);
        a.C0009a.c(b8, this.f131e);
        a.C0009a.e(b8, this.f132g);
        a.C0009a.f(b8, this.f133h);
        Bundle bundle = this.f134j;
        if (i8 < 23 && this.f135l != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f135l);
        }
        a.C0009a.d(b8, bundle);
        if (i8 >= 23) {
            b.a.a(b8, this.f135l);
        }
        Object a8 = a.C0009a.a(b8);
        this.f136m = a8;
        return a8;
    }

    public String toString() {
        return ((Object) this.f129c) + ", " + ((Object) this.f130d) + ", " + ((Object) this.f131e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        if (Build.VERSION.SDK_INT < 21) {
            parcel.writeString(this.f128a);
            TextUtils.writeToParcel(this.f129c, parcel, i8);
            TextUtils.writeToParcel(this.f130d, parcel, i8);
            TextUtils.writeToParcel(this.f131e, parcel, i8);
            parcel.writeParcelable(this.f132g, i8);
            parcel.writeParcelable(this.f133h, i8);
            parcel.writeBundle(this.f134j);
            parcel.writeParcelable(this.f135l, i8);
            return;
        }
        a.i(s(), parcel, i8);
    }
}
