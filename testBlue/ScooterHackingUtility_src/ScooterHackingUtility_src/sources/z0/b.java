package z0;

import android.app.Dialog;
import android.content.Context;
import androidx.appcompat.app.b;
import java.util.Arrays;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private Context f11415a;

    /* renamed from: b  reason: collision with root package name */
    private SortedSet<a1.a> f11416b;

    /* renamed from: c  reason: collision with root package name */
    private final int f11417c;

    /* renamed from: d  reason: collision with root package name */
    private final int f11418d;

    /* renamed from: e  reason: collision with root package name */
    private b1.a f11419e;

    /* renamed from: f  reason: collision with root package name */
    private b1.b f11420f;

    /* renamed from: g  reason: collision with root package name */
    private a f11421g;

    /* renamed from: z0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0163b {

        /* renamed from: a  reason: collision with root package name */
        private Context f11422a;

        /* renamed from: b  reason: collision with root package name */
        private SortedSet<a1.a> f11423b = new TreeSet();

        /* renamed from: c  reason: collision with root package name */
        private int f11424c;

        /* renamed from: d  reason: collision with root package name */
        private int f11425d;

        /* renamed from: e  reason: collision with root package name */
        private b1.a f11426e;

        /* renamed from: f  reason: collision with root package name */
        private b1.b f11427f;

        public C0163b(Context context) {
            this.f11422a = context;
        }

        public C0163b a(a1.a... aVarArr) {
            this.f11423b.addAll(Arrays.asList(aVarArr));
            return this;
        }

        public b b() {
            return new b(this.f11422a, this.f11423b, this.f11424c, this.f11425d, this.f11426e, this.f11427f);
        }
    }

    private b(Context context, SortedSet<a1.a> sortedSet, int i8, int i9, b1.a aVar, b1.b bVar) {
        this.f11415a = context;
        this.f11416b = sortedSet;
        this.f11417c = i8 == 0 ? d.a_res_0x7f0d0029 : i8;
        this.f11418d = i9 == 0 ? d.b_res_0x7f0d002a : i9;
        this.f11419e = aVar;
        this.f11420f = bVar;
    }

    public a a() {
        if (this.f11421g == null) {
            this.f11421g = new a(this.f11416b, this.f11417c, this.f11418d, this.f11419e, this.f11420f);
        }
        return this.f11421g;
    }

    public Dialog b(String str) {
        return new b.a(this.f11415a).o(str).c(a(), null).q();
    }
}
