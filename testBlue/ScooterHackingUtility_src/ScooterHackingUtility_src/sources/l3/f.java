package l3;

import f3.h;
import f3.j;
import java.io.Serializable;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public static final a f7574c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final Pattern f7575a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }
    }

    /* WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            f3.j.d(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "Pattern.compile(pattern)"
            f3.j.c(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.f.<init>(java.lang.String):void");
    }

    public f(Pattern pattern) {
        j.d(pattern, "nativePattern");
        this.f7575a = pattern;
    }

    public final boolean a(CharSequence charSequence) {
        j.d(charSequence, "input");
        return this.f7575a.matcher(charSequence).matches();
    }

    public final String c(CharSequence charSequence, String str) {
        j.d(charSequence, "input");
        j.d(str, "replacement");
        String replaceAll = this.f7575a.matcher(charSequence).replaceAll(str);
        j.c(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll;
    }

    public String toString() {
        String pattern = this.f7575a.toString();
        j.c(pattern, "nativePattern.toString()");
        return pattern;
    }
}
