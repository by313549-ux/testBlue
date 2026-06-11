package h6;

import u6.a;
import u6.c;
import u6.h;
import u6.i;
import u6.k;

/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private int f6875c;

    /* renamed from: d  reason: collision with root package name */
    private int f6876d;

    /* renamed from: e  reason: collision with root package name */
    private u6.b f6877e;

    /* renamed from: g  reason: collision with root package name */
    private i f6878g;

    /* renamed from: h  reason: collision with root package name */
    private h f6879h;

    /* renamed from: j  reason: collision with root package name */
    private a f6880j;

    /* renamed from: l  reason: collision with root package name */
    private i[] f6881l;

    public b(int i8, int i9, u6.b bVar, i iVar, a aVar, h hVar, String str) {
        super(true, str);
        this.f6875c = i8;
        this.f6876d = i9;
        this.f6877e = bVar;
        this.f6878g = iVar;
        this.f6880j = aVar;
        this.f6879h = hVar;
        this.f6881l = new k(bVar, iVar).c();
    }

    public b(int i8, int i9, u6.b bVar, i iVar, h hVar, String str) {
        this(i8, i9, bVar, iVar, c.a(bVar, iVar), hVar, str);
    }

    public u6.b b() {
        return this.f6877e;
    }

    public i c() {
        return this.f6878g;
    }

    public a d() {
        return this.f6880j;
    }

    public int e() {
        return this.f6876d;
    }

    public int f() {
        return this.f6875c;
    }

    public h g() {
        return this.f6879h;
    }
}
