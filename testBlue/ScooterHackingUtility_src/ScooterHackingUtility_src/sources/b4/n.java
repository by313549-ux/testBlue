package b4;

import f3.j;
import java.io.IOException;

/* loaded from: classes.dex */
public final class n extends IOException {

    /* renamed from: a  reason: collision with root package name */
    public final b f3854a;

    /* WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(b bVar) {
        super("stream was reset: " + bVar);
        j.d(bVar, "errorCode");
        this.f3854a = bVar;
    }
}
