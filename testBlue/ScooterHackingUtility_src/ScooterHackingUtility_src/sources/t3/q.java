package t3;

import f3.j;
import g4.h;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static final q f10343a = new q();

    private q() {
    }

    public static final String a(String str, String str2, Charset charset) {
        j.d(str, "username");
        j.d(str2, "password");
        j.d(charset, "charset");
        String a8 = h.f6670g.b(str + ':' + str2, charset).a();
        return "Basic " + a8;
    }
}
