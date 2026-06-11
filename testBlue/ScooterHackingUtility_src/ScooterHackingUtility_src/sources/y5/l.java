package y5;

import java.security.spec.AlgorithmParameterSpec;
import l4.n;
import p4.a;
import p4.c;
import p4.d;
import p4.e;
import w5.h;

/* loaded from: classes.dex */
public class l implements AlgorithmParameterSpec, h {

    /* renamed from: a  reason: collision with root package name */
    private n f11377a;

    /* renamed from: b  reason: collision with root package name */
    private String f11378b;

    /* renamed from: c  reason: collision with root package name */
    private String f11379c;

    /* renamed from: d  reason: collision with root package name */
    private String f11380d;

    public l(String str, String str2) {
        this(str, str2, null);
    }

    public l(String str, String str2, String str3) {
        d dVar;
        try {
            dVar = c.a(new n(str));
        } catch (IllegalArgumentException unused) {
            n b8 = c.b(str);
            if (b8 != null) {
                str = b8.q();
                dVar = c.a(b8);
            } else {
                dVar = null;
            }
        }
        if (dVar != null) {
            this.f11377a = new n(dVar.g(), dVar.h(), dVar.f());
            this.f11378b = str;
            this.f11379c = str2;
            this.f11380d = str3;
            return;
        }
        throw new IllegalArgumentException("no key parameter set for passed in name/OID.");
    }

    public l(n nVar) {
        this.f11377a = nVar;
        this.f11379c = a.f9352p.q();
        this.f11380d = null;
    }

    public static l e(e eVar) {
        return eVar.g() != null ? new l(eVar.i().q(), eVar.f().q(), eVar.g().q()) : new l(eVar.i().q(), eVar.f().q());
    }

    @Override // w5.h
    public n a() {
        return this.f11377a;
    }

    @Override // w5.h
    public String b() {
        return this.f11378b;
    }

    @Override // w5.h
    public String c() {
        return this.f11379c;
    }

    @Override // w5.h
    public String d() {
        return this.f11380d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (!this.f11377a.equals(lVar.f11377a) || !this.f11379c.equals(lVar.f11379c)) {
            return false;
        }
        String str = this.f11380d;
        String str2 = lVar.f11380d;
        return str == str2 || (str != null && str.equals(str2));
    }

    public int hashCode() {
        int hashCode = this.f11377a.hashCode() ^ this.f11379c.hashCode();
        String str = this.f11380d;
        return hashCode ^ (str != null ? str.hashCode() : 0);
    }
}
