package v0;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f10685a;

    /* renamed from: b  reason: collision with root package name */
    private Runnable f10686b;

    public static l b(ViewGroup viewGroup) {
        return (l) viewGroup.getTag(j.c_res_0x7f0a02fa);
    }

    /* INFO: Access modifiers changed from: package-private */
    public static void c(ViewGroup viewGroup, l lVar) {
        viewGroup.setTag(j.c_res_0x7f0a02fa, lVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f10685a) == this && (runnable = this.f10686b) != null) {
            runnable.run();
        }
    }
}
