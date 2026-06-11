package u5;

import java.security.Provider;
import java.security.Security;

/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Provider f10514b;

    public a() {
        super(c());
    }

    private static Provider c() {
        if (Security.getProvider("SC") != null) {
            return Security.getProvider("SC");
        }
        if (f10514b != null) {
            return f10514b;
        }
        f10514b = new x5.a();
        return f10514b;
    }
}
