package j1;

import android.os.Build;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f7144a;

    static {
        int i8 = Build.VERSION.SDK_INT;
        f7144a = i8 >= 21 ? 2 : i8 >= 18 ? 1 : 0;
    }
}
