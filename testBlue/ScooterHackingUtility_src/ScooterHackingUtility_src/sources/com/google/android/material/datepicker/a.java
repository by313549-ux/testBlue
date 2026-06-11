package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0067a();

    /* renamed from: a  reason: collision with root package name */
    private final l f4590a;

    /* renamed from: c  reason: collision with root package name */
    private final l f4591c;

    /* renamed from: d  reason: collision with root package name */
    private final c f4592d;

    /* renamed from: e  reason: collision with root package name */
    private l f4593e;

    /* renamed from: g  reason: collision with root package name */
    private final int f4594g;

    /* renamed from: h  reason: collision with root package name */
    private final int f4595h;

    /* renamed from: com.google.android.material.datepicker.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0067a implements Parcelable.Creator<a> {
        C0067a() {
        }

        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a((l) parcel.readParcelable(l.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (l) parcel.readParcelable(l.class.getClassLoader()), null);
        }

        /* renamed from: b */
        public a[] newArray(int i8) {
            return new a[i8];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: e  reason: collision with root package name */
        static final long f4596e = s.a(l.s(1900, 0).f4662h);

        /* renamed from: f  reason: collision with root package name */
        static final long f4597f = s.a(l.s(2100, 11).f4662h);

        /* renamed from: a  reason: collision with root package name */
        private long f4598a;

        /* renamed from: b  reason: collision with root package name */
        private long f4599b;

        /* renamed from: c  reason: collision with root package name */
        private Long f4600c;

        /* renamed from: d  reason: collision with root package name */
        private c f4601d;

        /* INFO: Access modifiers changed from: package-private */
        public b(a aVar) {
            this.f4598a = f4596e;
            this.f4599b = f4597f;
            this.f4601d = f.r(Long.MIN_VALUE);
            this.f4598a = aVar.f4590a.f4662h;
            this.f4599b = aVar.f4591c.f4662h;
            this.f4600c = Long.valueOf(aVar.f4593e.f4662h);
            this.f4601d = aVar.f4592d;
        }

        public a a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f4601d);
            l t8 = l.t(this.f4598a);
            l t9 = l.t(this.f4599b);
            c cVar = (c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l8 = this.f4600c;
            return new a(t8, t9, cVar, l8 == null ? null : l.t(l8.longValue()), null);
        }

        public b b(long j8) {
            this.f4600c = Long.valueOf(j8);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public interface c extends Parcelable {
        boolean h(long j8);
    }

    private a(l lVar, l lVar2, c cVar, l lVar3) {
        this.f4590a = lVar;
        this.f4591c = lVar2;
        this.f4593e = lVar3;
        this.f4592d = cVar;
        if (lVar3 != null && lVar.compareTo(lVar3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        } else if (lVar3 == null || lVar3.compareTo(lVar2) <= 0) {
            this.f4595h = lVar.B(lVar2) + 1;
            this.f4594g = (lVar2.f4659d - lVar.f4659d) + 1;
        } else {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
    }

    /* synthetic */ a(l lVar, l lVar2, c cVar, l lVar3, C0067a aVar) {
        this(lVar, lVar2, cVar, lVar3);
    }

    /* INFO: Access modifiers changed from: package-private */
    public l A() {
        return this.f4590a;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int B() {
        return this.f4594g;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4590a.equals(aVar.f4590a) && this.f4591c.equals(aVar.f4591c) && e0.c.a(this.f4593e, aVar.f4593e) && this.f4592d.equals(aVar.f4592d);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4590a, this.f4591c, this.f4593e, this.f4592d});
    }

    /* INFO: Access modifiers changed from: package-private */
    public l v(l lVar) {
        return lVar.compareTo(this.f4590a) < 0 ? this.f4590a : lVar.compareTo(this.f4591c) > 0 ? this.f4591c : lVar;
    }

    public c w() {
        return this.f4592d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        parcel.writeParcelable(this.f4590a, 0);
        parcel.writeParcelable(this.f4591c, 0);
        parcel.writeParcelable(this.f4593e, 0);
        parcel.writeParcelable(this.f4592d, 0);
    }

    /* INFO: Access modifiers changed from: package-private */
    public l x() {
        return this.f4591c;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int y() {
        return this.f4595h;
    }

    /* INFO: Access modifiers changed from: package-private */
    public l z() {
        return this.f4593e;
    }
}
