package p2;

import java.util.ArrayList;
import java.util.List;
import n2.g;
import o2.g;

/* loaded from: classes.dex */
public class b implements g {

    /* renamed from: a  reason: collision with root package name */
    private final String f9326a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9327b;

    /* renamed from: c  reason: collision with root package name */
    private final String f9328c;

    /* renamed from: d  reason: collision with root package name */
    private final String f9329d;

    /* renamed from: e  reason: collision with root package name */
    private final List<c> f9330e = new ArrayList();

    public b(String str, int i8, String str2, String str3) {
        this.f9326a = str;
        this.f9327b = i8;
        this.f9328c = str2;
        this.f9329d = str3;
    }

    @Override // n2.b
    public final int a() {
        return this.f9327b;
    }

    @Override // n2.h
    public final g.a b() {
        return g.a.Header;
    }

    public void d(c cVar) {
        this.f9330e.add(cVar);
    }

    public final String e() {
        return this.f9328c;
    }

    public final List<c> f() {
        return this.f9330e;
    }

    public final String g() {
        return this.f9326a;
    }
}
