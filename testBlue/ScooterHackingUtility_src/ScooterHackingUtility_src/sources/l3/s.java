package l3;

import f3.j;
import i3.i;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class s extends r {
    public static String x0(String str, int i8) {
        int d8;
        j.d(str, "$this$take");
        if (i8 >= 0) {
            d8 = i.d(i8, str.length());
            String substring = str.substring(0, d8);
            j.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i8 + " is less than zero.").toString());
    }
}
