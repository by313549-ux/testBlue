package z2;

import x2.d;
import x2.g;

/* loaded from: classes.dex */
public final class c implements d<Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final c f11441a = new c();

    private c() {
    }

    @Override // x2.d
    public g d() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // x2.d
    public void l(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
