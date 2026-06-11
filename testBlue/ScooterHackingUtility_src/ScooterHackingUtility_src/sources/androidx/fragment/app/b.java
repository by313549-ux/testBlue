package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.w;
import androidx.lifecycle.i;
import java.util.ArrayList;

/* INFO: Access modifiers changed from: package-private */
@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    final int[] f2324a;

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<String> f2325c;

    /* renamed from: d  reason: collision with root package name */
    final int[] f2326d;

    /* renamed from: e  reason: collision with root package name */
    final int[] f2327e;

    /* renamed from: g  reason: collision with root package name */
    final int f2328g;

    /* renamed from: h  reason: collision with root package name */
    final String f2329h;

    /* renamed from: j  reason: collision with root package name */
    final int f2330j;

    /* renamed from: l  reason: collision with root package name */
    final int f2331l;

    /* renamed from: m  reason: collision with root package name */
    final CharSequence f2332m;

    /* renamed from: n  reason: collision with root package name */
    final int f2333n;

    /* renamed from: p  reason: collision with root package name */
    final CharSequence f2334p;

    /* renamed from: q  reason: collision with root package name */
    final ArrayList<String> f2335q;

    /* renamed from: x  reason: collision with root package name */
    final ArrayList<String> f2336x;

    /* renamed from: y  reason: collision with root package name */
    final boolean f2337y;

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

    public b(Parcel parcel) {
        this.f2324a = parcel.createIntArray();
        this.f2325c = parcel.createStringArrayList();
        this.f2326d = parcel.createIntArray();
        this.f2327e = parcel.createIntArray();
        this.f2328g = parcel.readInt();
        this.f2329h = parcel.readString();
        this.f2330j = parcel.readInt();
        this.f2331l = parcel.readInt();
        this.f2332m = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2333n = parcel.readInt();
        this.f2334p = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2335q = parcel.createStringArrayList();
        this.f2336x = parcel.createStringArrayList();
        this.f2337y = parcel.readInt() != 0;
    }

    public b(a aVar) {
        int size = aVar.f2557c.size();
        this.f2324a = new int[size * 5];
        if (aVar.f2563i) {
            this.f2325c = new ArrayList<>(size);
            this.f2326d = new int[size];
            this.f2327e = new int[size];
            int i8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                w.a aVar2 = aVar.f2557c.get(i9);
                int i10 = i8 + 1;
                this.f2324a[i8] = aVar2.f2574a;
                ArrayList<String> arrayList = this.f2325c;
                Fragment fragment = aVar2.f2575b;
                arrayList.add(fragment != null ? fragment.f2258h : null);
                int[] iArr = this.f2324a;
                int i11 = i10 + 1;
                iArr[i10] = aVar2.f2576c;
                int i12 = i11 + 1;
                iArr[i11] = aVar2.f2577d;
                int i13 = i12 + 1;
                iArr[i12] = aVar2.f2578e;
                i8 = i13 + 1;
                iArr[i13] = aVar2.f2579f;
                this.f2326d[i9] = aVar2.f2580g.ordinal();
                this.f2327e[i9] = aVar2.f2581h.ordinal();
            }
            this.f2328g = aVar.f2562h;
            this.f2329h = aVar.f2565k;
            this.f2330j = aVar.f2318v;
            this.f2331l = aVar.f2566l;
            this.f2332m = aVar.f2567m;
            this.f2333n = aVar.f2568n;
            this.f2334p = aVar.f2569o;
            this.f2335q = aVar.f2570p;
            this.f2336x = aVar.f2571q;
            this.f2337y = aVar.f2572r;
            return;
        }
        throw new IllegalStateException("Not on back stack");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a r(n nVar) {
        a aVar = new a(nVar);
        int i8 = 0;
        int i9 = 0;
        while (i8 < this.f2324a.length) {
            w.a aVar2 = new w.a();
            int i10 = i8 + 1;
            aVar2.f2574a = this.f2324a[i8];
            if (n.G0(2)) {
                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i9 + " base fragment #" + this.f2324a[i10]);
            }
            String str = this.f2325c.get(i9);
            aVar2.f2575b = str != null ? nVar.g0(str) : null;
            aVar2.f2580g = i.c.values()[this.f2326d[i9]];
            aVar2.f2581h = i.c.values()[this.f2327e[i9]];
            int[] iArr = this.f2324a;
            int i11 = i10 + 1;
            int i12 = iArr[i10];
            aVar2.f2576c = i12;
            int i13 = i11 + 1;
            int i14 = iArr[i11];
            aVar2.f2577d = i14;
            int i15 = i13 + 1;
            int i16 = iArr[i13];
            aVar2.f2578e = i16;
            i8 = i15 + 1;
            int i17 = iArr[i15];
            aVar2.f2579f = i17;
            aVar.f2558d = i12;
            aVar.f2559e = i14;
            aVar.f2560f = i16;
            aVar.f2561g = i17;
            aVar.e(aVar2);
            i9++;
        }
        aVar.f2562h = this.f2328g;
        aVar.f2565k = this.f2329h;
        aVar.f2318v = this.f2330j;
        aVar.f2563i = true;
        aVar.f2566l = this.f2331l;
        aVar.f2567m = this.f2332m;
        aVar.f2568n = this.f2333n;
        aVar.f2569o = this.f2334p;
        aVar.f2570p = this.f2335q;
        aVar.f2571q = this.f2336x;
        aVar.f2572r = this.f2337y;
        aVar.r(1);
        return aVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeIntArray(this.f2324a);
        parcel.writeStringList(this.f2325c);
        parcel.writeIntArray(this.f2326d);
        parcel.writeIntArray(this.f2327e);
        parcel.writeInt(this.f2328g);
        parcel.writeString(this.f2329h);
        parcel.writeInt(this.f2330j);
        parcel.writeInt(this.f2331l);
        TextUtils.writeToParcel(this.f2332m, parcel, 0);
        parcel.writeInt(this.f2333n);
        TextUtils.writeToParcel(this.f2334p, parcel, 0);
        parcel.writeStringList(this.f2335q);
        parcel.writeStringList(this.f2336x);
        parcel.writeInt(this.f2337y ? 1 : 0);
    }
}
