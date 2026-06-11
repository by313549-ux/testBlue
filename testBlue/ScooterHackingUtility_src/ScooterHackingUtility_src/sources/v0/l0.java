package v0;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
class l0 implements m0 {

    /* renamed from: a  reason: collision with root package name */
    private final WindowId f10687a;

    /* INFO: Access modifiers changed from: package-private */
    public l0(View view) {
        this.f10687a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof l0) && ((l0) obj).f10687a.equals(this.f10687a);
    }

    public int hashCode() {
        return this.f10687a.hashCode();
    }
}
