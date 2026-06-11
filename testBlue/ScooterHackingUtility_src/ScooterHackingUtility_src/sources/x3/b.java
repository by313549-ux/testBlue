package x3;

import f3.j;
import f3.q;
import java.util.Arrays;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class b {
    public static final /* synthetic */ void a(a aVar, d dVar, String str) {
        c(aVar, dVar, str);
    }

    public static final String b(long j8) {
        StringBuilder sb;
        long j9;
        long j10;
        long j11;
        if (j8 <= -999500000) {
            sb = new StringBuilder();
            j9 = j8 - 500000000;
        } else {
            if (j8 <= -999500) {
                sb = new StringBuilder();
                j10 = j8 - 500000;
            } else {
                if (j8 <= 0) {
                    sb = new StringBuilder();
                    j11 = j8 - 500;
                } else if (j8 < 999500) {
                    sb = new StringBuilder();
                    j11 = j8 + 500;
                } else if (j8 < 999500000) {
                    sb = new StringBuilder();
                    j10 = j8 + 500000;
                } else {
                    sb = new StringBuilder();
                    j9 = j8 + 500000000;
                }
                sb.append(j11 / 1000);
                sb.append(" µs");
                String sb2 = sb.toString();
                q qVar = q.f6531a;
                String format = String.format("%6s", Arrays.copyOf(new Object[]{sb2}, 1));
                j.c(format, "java.lang.String.format(format, *args)");
                return format;
            }
            sb.append(j10 / 1000000);
            sb.append(" ms");
            String sb22 = sb.toString();
            q qVar2 = q.f6531a;
            String format2 = String.format("%6s", Arrays.copyOf(new Object[]{sb22}, 1));
            j.c(format2, "java.lang.String.format(format, *args)");
            return format2;
        }
        sb.append(j9 / 1000000000);
        sb.append(" s ");
        String sb222 = sb.toString();
        q qVar22 = q.f6531a;
        String format22 = String.format("%6s", Arrays.copyOf(new Object[]{sb222}, 1));
        j.c(format22, "java.lang.String.format(format, *args)");
        return format22;
    }

    /* INFO: Access modifiers changed from: private */
    public static final void c(a aVar, d dVar, String str) {
        Logger a8 = e.f11090j.a();
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f());
        sb.append(' ');
        q qVar = q.f6531a;
        String format = String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1));
        j.c(format, "java.lang.String.format(format, *args)");
        sb.append(format);
        sb.append(": ");
        sb.append(aVar.b());
        a8.fine(sb.toString());
    }
}
