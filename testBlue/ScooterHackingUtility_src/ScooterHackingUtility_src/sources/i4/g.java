package i4;

import java.io.PrintStream;
import java.util.logging.Level;

/* loaded from: classes.dex */
public interface g {

    /* loaded from: classes.dex */
    public static class a {
        public static g a() {
            return j4.a.a() ? j4.a.b().f7191a : new b();
        }
    }

    /* loaded from: classes.dex */
    public static class b implements g {
        @Override // i4.g
        public void a(Level level, String str) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
        }

        @Override // i4.g
        public void b(Level level, String str, Throwable th) {
            PrintStream printStream = System.out;
            printStream.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }
    }

    void a(Level level, String str);

    void b(Level level, String str, Throwable th);
}
