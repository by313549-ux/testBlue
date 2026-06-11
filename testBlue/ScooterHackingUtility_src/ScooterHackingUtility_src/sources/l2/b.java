package l2;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import m2.c;
import n2.c;
import n2.e;
import n2.f;
import o2.g;
import o2.h;

/* loaded from: classes.dex */
public class b implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f7538a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7539c;

    /* renamed from: d  reason: collision with root package name */
    private c f7540d;

    /* renamed from: e  reason: collision with root package name */
    private f f7541e;

    /* renamed from: g  reason: collision with root package name */
    private e f7542g;

    /* renamed from: h  reason: collision with root package name */
    private n2.a f7543h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f7544j;

    /* renamed from: l  reason: collision with root package name */
    private boolean f7545l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f7546m;

    /* renamed from: n  reason: collision with root package name */
    private String f7547n;

    /* renamed from: p  reason: collision with root package name */
    private String f7548p;

    /* renamed from: q  reason: collision with root package name */
    private String f7549q;

    /* renamed from: x  reason: collision with root package name */
    private int f7550x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f7551y;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator {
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

    public b() {
        z();
    }

    b(Parcel parcel) {
        this.f7538a = parcel.readInt();
        this.f7539c = h.a(parcel);
        this.f7540d = (c) h.c(parcel);
        this.f7541e = (f) h.c(parcel);
        this.f7542g = (e) h.b(parcel);
        this.f7543h = (n2.a) h.b(parcel);
        this.f7550x = parcel.readInt();
        this.f7551y = h.a(parcel);
        this.f7544j = h.a(parcel);
        this.f7545l = h.a(parcel);
        this.f7546m = h.a(parcel);
        this.f7547n = parcel.readString();
        this.f7548p = parcel.readString();
        this.f7549q = parcel.readString();
    }

    private final boolean t(Context context) {
        if (!this.f7551y) {
            return true;
        }
        Integer b8 = o2.f.b(context);
        if (b8 != null && b8.intValue() > this.f7538a) {
            E(b8.intValue());
        }
        return b8 != null;
    }

    private void z() {
        this.f7538a = -1;
        this.f7539c = false;
        this.f7540d = null;
        this.f7541e = null;
        this.f7542g = new m2.b();
        this.f7543h = new m2.c(c.EnumC0124c.MajorMinor, "");
        this.f7550x = h.f7554a;
        this.f7551y = false;
        this.f7544j = false;
        this.f7545l = false;
        this.f7546m = false;
        this.f7547n = null;
        this.f7548p = null;
        this.f7549q = null;
    }

    public final boolean A() {
        return this.f7539c;
    }

    public final boolean B() {
        return this.f7544j;
    }

    public g C(RecyclerView recyclerView) {
        g gVar = new g(recyclerView.getContext(), this, new ArrayList());
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(gVar);
        return gVar;
    }

    public b D(boolean z7) {
        this.f7551y = z7;
        return this;
    }

    public b E(int i8) {
        this.f7538a = i8;
        return this;
    }

    public b F(boolean z7) {
        this.f7544j = z7;
        return this;
    }

    public b G(String str) {
        this.f7547n = str;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public a r(Context context) {
        try {
            return c.b(context, this.f7550x, this.f7543h, this.f7541e);
        } catch (Exception e8) {
            throw new RuntimeException(e8);
        }
    }

    public o2.c s(androidx.appcompat.app.c cVar, boolean z7) {
        o2.c cVar2;
        if (t(cVar)) {
            cVar2 = o2.c.e2(this, z7);
            cVar2.b2(cVar.F(), o2.c.class.getName());
        } else {
            Log.i("Changelog Library", "Showing changelog dialog skipped");
            cVar2 = null;
        }
        o2.f.c(cVar);
        return cVar2;
    }

    public final String u() {
        return this.f7548p;
    }

    public final String v() {
        return this.f7549q;
    }

    public final String w() {
        return this.f7547n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f7538a);
        h.d(parcel, this.f7539c);
        h.f(parcel, this.f7540d);
        h.f(parcel, this.f7541e);
        h.e(parcel, this.f7542g);
        h.e(parcel, this.f7543h);
        parcel.writeInt(this.f7550x);
        h.d(parcel, this.f7551y);
        h.d(parcel, this.f7544j);
        h.d(parcel, this.f7545l);
        h.d(parcel, this.f7546m);
        parcel.writeString(this.f7547n);
        parcel.writeString(this.f7548p);
        parcel.writeString(this.f7549q);
    }

    public List<n2.h> x(Context context) {
        return e.c(this.f7538a, this.f7540d, r(context).b(), this.f7545l, this.f7546m);
    }

    public final e y() {
        return this.f7542g;
    }
}
