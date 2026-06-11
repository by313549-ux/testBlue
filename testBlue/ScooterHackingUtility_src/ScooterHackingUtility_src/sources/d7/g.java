package d7;

import android.content.SharedPreferences;
import b2.e;
import f3.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v2.m;
import v2.n;
import v2.v;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f5863a;

    /* renamed from: b  reason: collision with root package name */
    private final String f5864b;

    /* renamed from: c  reason: collision with root package name */
    private final String f5865c = "ellipticConfiguration";

    /* renamed from: d  reason: collision with root package name */
    private d f5866d = c();

    /* loaded from: classes.dex */
    public static final class a extends i2.a<ArrayList<d>> {
        a() {
        }
    }

    public g(SharedPreferences sharedPreferences, String str) {
        j.d(sharedPreferences, "preferencesHelper");
        j.d(str, "macAddress");
        this.f5863a = sharedPreferences;
        this.f5864b = str;
    }

    private final List<d> b() {
        List<d> f8;
        try {
            Object i8 = new e().i(this.f5863a.getString(this.f5865c, null), new a().e());
            j.c(i8, "{\n            val gson =…son(json, type)\n        }");
            return (List) i8;
        } catch (NullPointerException unused) {
            f8 = n.f();
            return f8;
        }
    }

    private final d c() {
        Object obj;
        try {
            Iterator<T> it = b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (j.a(((d) obj).d(), f())) {
                    break;
                }
            }
            d dVar = (d) obj;
            return dVar == null ? new d(null, null, null, this.f5864b, 7, null) : dVar;
        } catch (NullPointerException unused) {
            return new d(null, null, null, this.f5864b, 7, null);
        }
    }

    private final int e(List<d> list, String str) {
        int i8 = 0;
        for (d dVar : list) {
            if (j.a(dVar.d(), str)) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    private final void h(d dVar) {
        List<d> O;
        List<d> b8;
        O = v.O(b());
        if (!O.isEmpty()) {
            int e8 = e(O, dVar.d());
            if (e8 != -1) {
                O.set(e8, dVar);
            } else {
                O.add(dVar);
            }
            i(O);
            return;
        }
        b8 = m.b(dVar);
        i(b8);
    }

    private final void i(List<d> list) {
        this.f5863a.edit().putString(this.f5865c, new e().q(list)).apply();
    }

    public final void a() {
        List<d> O;
        List<d> M;
        try {
            O = v.O(b());
            int e8 = e(O, this.f5864b);
            if (e8 != -1) {
                O.remove(e8);
                M = v.M(O);
                i(M);
            }
        } catch (NullPointerException unused) {
        }
    }

    public final d d() {
        return this.f5866d;
    }

    public final String f() {
        return this.f5864b;
    }

    public final void g(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        d dVar = new d(bArr, bArr2, bArr3, this.f5864b);
        this.f5866d = dVar;
        h(dVar);
    }
}
