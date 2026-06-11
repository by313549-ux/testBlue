package h6;

import u6.a;

/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: c  reason: collision with root package name */
    private int f6882c;

    /* renamed from: d  reason: collision with root package name */
    private int f6883d;

    /* renamed from: e  reason: collision with root package name */
    private a f6884e;

    public c(int i8, int i9, a aVar, String str) {
        super(false, str);
        this.f6882c = i8;
        this.f6883d = i9;
        this.f6884e = new a(aVar);
    }

    public a b() {
        return this.f6884e;
    }

    public int c() {
        return this.f6882c;
    }

    public int d() {
        return this.f6883d;
    }
}
