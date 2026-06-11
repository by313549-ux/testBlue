package v0;

import android.os.IBinder;

/* loaded from: classes.dex */
class k0 implements m0 {

    /* renamed from: a  reason: collision with root package name */
    private final IBinder f10684a;

    /* INFO: Access modifiers changed from: package-private */
    public k0(IBinder iBinder) {
        this.f10684a = iBinder;
    }

    public boolean equals(Object obj) {
        return (obj instanceof k0) && ((k0) obj).f10684a.equals(this.f10684a);
    }

    public int hashCode() {
        return this.f10684a.hashCode();
    }
}
