package android.support.v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.g;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final int f170a;

    /* renamed from: c  reason: collision with root package name */
    final long f171c;

    /* renamed from: d  reason: collision with root package name */
    final long f172d;

    /* renamed from: e  reason: collision with root package name */
    final float f173e;

    /* renamed from: g  reason: collision with root package name */
    final long f174g;

    /* renamed from: h  reason: collision with root package name */
    final int f175h;

    /* renamed from: j  reason: collision with root package name */
    final CharSequence f176j;

    /* renamed from: l  reason: collision with root package name */
    final long f177l;

    /* renamed from: m  reason: collision with root package name */
    List<CustomAction> f178m;

    /* renamed from: n  reason: collision with root package name */
    final long f179n;

    /* renamed from: p  reason: collision with root package name */
    final Bundle f180p;

    /* renamed from: q  reason: collision with root package name */
    private Object f181q;

    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        private final String f182a;

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f183c;

        /* renamed from: d  reason: collision with root package name */
        private final int f184d;

        /* renamed from: e  reason: collision with root package name */
        private final Bundle f185e;

        /* renamed from: g  reason: collision with root package name */
        private Object f186g;

        /* loaded from: classes.dex */
        static class a implements Parcelable.Creator<CustomAction> {
            a() {
            }

            /* renamed from: a */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            /* renamed from: b */
            public CustomAction[] newArray(int i8) {
                return new CustomAction[i8];
            }
        }

        CustomAction(Parcel parcel) {
            this.f182a = parcel.readString();
            this.f183c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f184d = parcel.readInt();
            this.f185e = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        CustomAction(String str, CharSequence charSequence, int i8, Bundle bundle) {
            this.f182a = str;
            this.f183c = charSequence;
            this.f184d = i8;
            this.f185e = bundle;
        }

        public static CustomAction r(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            CustomAction customAction = new CustomAction(g.a.a(obj), g.a.d(obj), g.a.c(obj), g.a.b(obj));
            customAction.f186g = obj;
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f183c) + ", mIcon=" + this.f184d + ", mExtras=" + this.f185e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            parcel.writeString(this.f182a);
            TextUtils.writeToParcel(this.f183c, parcel, i8);
            parcel.writeInt(this.f184d);
            parcel.writeBundle(this.f185e);
        }
    }

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<PlaybackStateCompat> {
        a() {
        }

        /* renamed from: a */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        /* renamed from: b */
        public PlaybackStateCompat[] newArray(int i8) {
            return new PlaybackStateCompat[i8];
        }
    }

    PlaybackStateCompat(int i8, long j8, long j9, float f8, long j10, int i9, CharSequence charSequence, long j11, List<CustomAction> list, long j12, Bundle bundle) {
        this.f170a = i8;
        this.f171c = j8;
        this.f172d = j9;
        this.f173e = f8;
        this.f174g = j10;
        this.f175h = i9;
        this.f176j = charSequence;
        this.f177l = j11;
        this.f178m = new ArrayList(list);
        this.f179n = j12;
        this.f180p = bundle;
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f170a = parcel.readInt();
        this.f171c = parcel.readLong();
        this.f173e = parcel.readFloat();
        this.f177l = parcel.readLong();
        this.f172d = parcel.readLong();
        this.f174g = parcel.readLong();
        this.f176j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f178m = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f179n = parcel.readLong();
        this.f180p = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f175h = parcel.readInt();
    }

    public static PlaybackStateCompat r(Object obj) {
        ArrayList arrayList;
        Bundle bundle = null;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        List<Object> d8 = g.d(obj);
        if (d8 != null) {
            ArrayList arrayList2 = new ArrayList(d8.size());
            for (Object obj2 : d8) {
                arrayList2.add(CustomAction.r(obj2));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            bundle = h.a(obj);
        }
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(g.i(obj), g.h(obj), g.c(obj), g.g(obj), g.a(obj), 0, g.e(obj), g.f(obj), arrayList, g.b(obj), bundle);
        playbackStateCompat.f181q = obj;
        return playbackStateCompat;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f170a + ", position=" + this.f171c + ", buffered position=" + this.f172d + ", speed=" + this.f173e + ", updated=" + this.f177l + ", actions=" + this.f174g + ", error code=" + this.f175h + ", error message=" + this.f176j + ", custom actions=" + this.f178m + ", active item id=" + this.f179n + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f170a);
        parcel.writeLong(this.f171c);
        parcel.writeFloat(this.f173e);
        parcel.writeLong(this.f177l);
        parcel.writeLong(this.f172d);
        parcel.writeLong(this.f174g);
        TextUtils.writeToParcel(this.f176j, parcel, i8);
        parcel.writeTypedList(this.f178m);
        parcel.writeLong(this.f179n);
        parcel.writeBundle(this.f180p);
        parcel.writeInt(this.f175h);
    }
}
