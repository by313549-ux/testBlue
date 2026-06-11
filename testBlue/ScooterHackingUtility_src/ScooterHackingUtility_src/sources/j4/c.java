package j4;

import android.util.Log;
import i4.g;
import java.util.logging.Level;

/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: a  reason: collision with root package name */
    private final String f7193a;

    public c(String str) {
        this.f7193a = str;
    }

    private int c(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            return intValue < 500 ? 2 : 3;
        }
        if (intValue < 900) {
            return 4;
        }
        return intValue < 1000 ? 5 : 6;
    }

    @Override // i4.g
    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(c(level), this.f7193a, str);
        }
    }

    @Override // i4.g
    public void b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int c8 = c(level);
            String str2 = this.f7193a;
            Log.println(c8, str2, str + "\n" + Log.getStackTraceString(th));
        }
    }
}
