package i3;

import f3.j;

/* loaded from: classes.dex */
class h {
    public static final void a(boolean z7, Number number) {
        j.d(number, "step");
        if (!z7) {
            throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
        }
    }
}
