package l3;

import f3.j;
import i3.f;
import i3.i;
import java.util.Collection;
import java.util.Iterator;
import v2.a0;

/* loaded from: classes.dex */
public class p extends o {
    public static final boolean j(String str, String str2, boolean z7) {
        j.d(str, "$this$endsWith");
        j.d(str2, "suffix");
        return !z7 ? str.endsWith(str2) : n(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean k(String str, String str2, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        return j(str, str2, z7);
    }

    public static boolean l(String str, String str2, boolean z7) {
        return str == null ? str2 == null : !z7 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final boolean m(CharSequence charSequence) {
        boolean z7;
        j.d(charSequence, "$this$isBlank");
        if (charSequence.length() != 0) {
            f G = q.G(charSequence);
            if (!(G instanceof Collection) || !((Collection) G).isEmpty()) {
                Iterator<Integer> it = G.iterator();
                while (it.hasNext()) {
                    if (!b.c(charSequence.charAt(((a0) it).b()))) {
                        z7 = false;
                        break;
                    }
                }
            }
            z7 = true;
            if (!z7) {
                return false;
            }
        }
        return true;
    }

    public static final boolean n(String str, int i8, String str2, int i9, int i10, boolean z7) {
        j.d(str, "$this$regionMatches");
        j.d(str2, "other");
        return !z7 ? str.regionMatches(i8, str2, i9, i10) : str.regionMatches(z7, i8, str2, i9, i10);
    }

    public static /* synthetic */ boolean o(String str, int i8, String str2, int i9, int i10, boolean z7, int i11, Object obj) {
        return n(str, i8, str2, i9, i10, (i11 & 16) != 0 ? false : z7);
    }

    public static String p(CharSequence charSequence, int i8) {
        j.d(charSequence, "$this$repeat");
        int i9 = 1;
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i8 + '.').toString());
        } else if (i8 == 0) {
            return "";
        } else {
            if (i8 == 1) {
                return charSequence.toString();
            }
            int length = charSequence.length();
            if (length == 0) {
                return "";
            }
            if (length != 1) {
                StringBuilder sb = new StringBuilder(charSequence.length() * i8);
                if (1 <= i8) {
                    while (true) {
                        sb.append(charSequence);
                        if (i9 == i8) {
                            break;
                        }
                        i9++;
                    }
                }
                String sb2 = sb.toString();
                j.c(sb2, "sb.toString()");
                return sb2;
            }
            char charAt = charSequence.charAt(0);
            char[] cArr = new char[i8];
            for (int i10 = 0; i10 < i8; i10++) {
                cArr[i10] = charAt;
            }
            return new String(cArr);
        }
    }

    public static final String q(String str, char c8, char c9, boolean z7) {
        String sb;
        String str2;
        j.d(str, "$this$replace");
        if (!z7) {
            sb = str.replace(c8, c9);
            str2 = "(this as java.lang.Strin…replace(oldChar, newChar)";
        } else {
            StringBuilder sb2 = new StringBuilder(str.length());
            for (int i8 = 0; i8 < str.length(); i8++) {
                char charAt = str.charAt(i8);
                if (c.d(charAt, c8, z7)) {
                    charAt = c9;
                }
                sb2.append(charAt);
            }
            sb = sb2.toString();
            str2 = "StringBuilder(capacity).…builderAction).toString()";
        }
        j.c(sb, str2);
        return sb;
    }

    public static final String r(String str, String str2, String str3, boolean z7) {
        int b8;
        j.d(str, "$this$replace");
        j.d(str2, "oldValue");
        j.d(str3, "newValue");
        int i8 = 0;
        int J = q.J(str, str2, 0, z7);
        if (J < 0) {
            return str;
        }
        int length = str2.length();
        b8 = i.b(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) str, i8, J);
                sb.append(str3);
                i8 = J + length;
                if (J >= str.length()) {
                    break;
                }
                J = q.J(str, str2, J + b8, z7);
            } while (J > 0);
            sb.append((CharSequence) str, i8, str.length());
            String sb2 = sb.toString();
            j.c(sb2, "stringBuilder.append(this, i, length).toString()");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    public static /* synthetic */ String s(String str, char c8, char c9, boolean z7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return q(str, c8, c9, z7);
    }

    public static /* synthetic */ String t(String str, String str2, String str3, boolean z7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return r(str, str2, str3, z7);
    }

    public static boolean u(String str, String str2, int i8, boolean z7) {
        j.d(str, "$this$startsWith");
        j.d(str2, "prefix");
        return !z7 ? str.startsWith(str2, i8) : n(str, i8, str2, 0, str2.length(), z7);
    }

    public static boolean v(String str, String str2, boolean z7) {
        j.d(str, "$this$startsWith");
        j.d(str2, "prefix");
        return !z7 ? str.startsWith(str2) : n(str, 0, str2, 0, str2.length(), z7);
    }

    public static /* synthetic */ boolean w(String str, String str2, int i8, boolean z7, int i9, Object obj) {
        boolean u8;
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        u8 = u(str, str2, i8, z7);
        return u8;
    }

    public static /* synthetic */ boolean x(String str, String str2, boolean z7, int i8, Object obj) {
        boolean v7;
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        v7 = v(str, str2, z7);
        return v7;
    }
}
