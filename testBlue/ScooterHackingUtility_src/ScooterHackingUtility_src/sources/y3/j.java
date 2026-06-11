package y3;

import java.io.IOException;
import u2.b;

/* loaded from: classes.dex */
public final class j extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private IOException f11261a;

    /* renamed from: c  reason: collision with root package name */
    private final IOException f11262c;

    /* WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(IOException iOException) {
        super(iOException);
        f3.j.d(iOException, "firstConnectException");
        this.f11262c = iOException;
        this.f11261a = iOException;
    }

    public final void a(IOException iOException) {
        f3.j.d(iOException, "e");
        b.a(this.f11262c, iOException);
        this.f11261a = iOException;
    }

    public final IOException c() {
        return this.f11262c;
    }

    public final IOException d() {
        return this.f11261a;
    }
}
