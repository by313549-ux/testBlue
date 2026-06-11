package n6;

import d5.a;
import l4.u0;
import org.spongycastle.crypto.Digest;
import x4.b;

/* loaded from: classes.dex */
class g {
    /* INFO: Access modifiers changed from: package-private */
    public static a a(String str) {
        if (str.equals("SHA-1")) {
            return new a(b.f11110i, u0.f7666a);
        }
        if (str.equals("SHA-224")) {
            return new a(v4.b.f10796f, u0.f7666a);
        }
        if (str.equals("SHA-256")) {
            return new a(v4.b.f10790c, u0.f7666a);
        }
        if (str.equals("SHA-384")) {
            return new a(v4.b.f10792d, u0.f7666a);
        }
        if (str.equals("SHA-512")) {
            return new a(v4.b.f10794e, u0.f7666a);
        }
        throw new IllegalArgumentException("unrecognised digest algorithm: " + str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static Digest b(a aVar) {
        if (aVar.f().equals(b.f11110i)) {
            return k5.a.a();
        }
        if (aVar.f().equals(v4.b.f10796f)) {
            return k5.a.b();
        }
        if (aVar.f().equals(v4.b.f10790c)) {
            return k5.a.c();
        }
        if (aVar.f().equals(v4.b.f10792d)) {
            return k5.a.d();
        }
        if (aVar.f().equals(v4.b.f10794e)) {
            return k5.a.i();
        }
        throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + aVar.f());
    }
}
