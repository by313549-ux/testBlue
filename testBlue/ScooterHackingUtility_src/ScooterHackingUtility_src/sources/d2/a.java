package d2;

import java.util.Objects;

/* loaded from: classes.dex */
public final class a {
    public static void a(boolean z7) {
        if (!z7) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T b(T t8) {
        Objects.requireNonNull(t8);
        return t8;
    }
}
