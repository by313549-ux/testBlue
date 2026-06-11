package g4;

import f3.j;

/* loaded from: classes.dex */
public final class c0 {
    public static final long a(String str, int i8, int i9) {
        int i10;
        j.d(str, "$this$utf8Size");
        boolean z7 = true;
        if (i8 >= 0) {
            if (i9 >= i8) {
                if (i9 > str.length()) {
                    z7 = false;
                }
                if (z7) {
                    long j8 = 0;
                    while (i8 < i9) {
                        char charAt = str.charAt(i8);
                        if (charAt < 128) {
                            j8++;
                        } else {
                            if (charAt < 2048) {
                                i10 = 2;
                            } else if (charAt < 55296 || charAt > 57343) {
                                i10 = 3;
                            } else {
                                int i11 = i8 + 1;
                                char charAt2 = i11 < i9 ? str.charAt(i11) : (char) 0;
                                if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                                    j8++;
                                    i8 = i11;
                                } else {
                                    j8 += 4;
                                    i8 += 2;
                                }
                            }
                            j8 += i10;
                        }
                        i8++;
                    }
                    return j8;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i9 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i9 + " < " + i8).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i8).toString());
    }

    public static /* synthetic */ long b(String str, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = str.length();
        }
        return a(str, i8, i9);
    }
}
