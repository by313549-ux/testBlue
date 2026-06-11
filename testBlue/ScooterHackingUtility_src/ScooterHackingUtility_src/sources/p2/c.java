package p2;

import android.content.Context;
import n2.i;
import o2.g;
import q2.d;

/* loaded from: classes.dex */
public class c implements i {

    /* renamed from: a  reason: collision with root package name */
    private final b f9331a;

    /* renamed from: b  reason: collision with root package name */
    private final d f9332b;

    /* renamed from: c  reason: collision with root package name */
    private String f9333c;

    /* renamed from: d  reason: collision with root package name */
    private String f9334d;

    /* renamed from: e  reason: collision with root package name */
    private String f9335e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f9336f;

    public c(b bVar, d dVar, String str, String str2, String str3, boolean z7) {
        this.f9331a = bVar;
        this.f9332b = dVar;
        this.f9333c = str;
        this.f9334d = str2 != null ? str2.replaceAll("\\[", "<").replaceAll("\\]", ">") : str2;
        this.f9335e = str3;
        this.f9336f = z7;
    }

    @Override // n2.b
    public final int a() {
        return this.f9331a.a();
    }

    @Override // n2.h
    public final g.a b() {
        return g.a.Row;
    }

    @Override // n2.i
    public boolean c() {
        return this.f9336f;
    }

    public final String d(Context context) {
        return context == null ? this.f9334d : this.f9332b.a(context, this.f9334d);
    }
}
