package z3;

import f3.h;
import f3.j;
import java.net.ProtocolException;
import l3.p;
import t3.b0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: d  reason: collision with root package name */
    public static final a f11474d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final b0 f11475a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11476b;

    /* renamed from: c  reason: collision with root package name */
    public final String f11477c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final k a(String str) {
            boolean x7;
            b0 b0Var;
            String str2;
            boolean x8;
            j.d(str, "statusLine");
            x7 = p.x(str, "HTTP/1.", false, 2, null);
            int i8 = 9;
            if (!x7) {
                x8 = p.x(str, "ICY ", false, 2, null);
                if (x8) {
                    b0Var = b0.HTTP_1_0;
                    i8 = 4;
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
            } else if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            } else {
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    b0Var = b0.HTTP_1_0;
                } else if (charAt == 1) {
                    b0Var = b0.HTTP_1_1;
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
            }
            int i9 = i8 + 3;
            if (str.length() >= i9) {
                try {
                    String substring = str.substring(i8, i9);
                    j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    int parseInt = Integer.parseInt(substring);
                    if (str.length() <= i9) {
                        str2 = "";
                    } else if (str.charAt(i9) == ' ') {
                        str2 = str.substring(i8 + 4);
                        j.c(str2, "(this as java.lang.String).substring(startIndex)");
                    } else {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    return new k(b0Var, parseInt, str2);
                } catch (NumberFormatException unused) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }
    }

    public k(b0 b0Var, int i8, String str) {
        j.d(b0Var, "protocol");
        j.d(str, "message");
        this.f11475a = b0Var;
        this.f11476b = i8;
        this.f11477c = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11475a == b0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f11476b);
        sb.append(' ');
        sb.append(this.f11477c);
        String sb2 = sb.toString();
        j.c(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }
}
