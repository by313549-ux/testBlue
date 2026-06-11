package m3;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class f2 extends CancellationException implements z<f2> {

    /* renamed from: a  reason: collision with root package name */
    public final l1 f8250a;

    public f2(String str, l1 l1Var) {
        super(str);
        this.f8250a = l1Var;
    }

    /* renamed from: c */
    public f2 a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        f2 f2Var = new f2(message, this.f8250a);
        f2Var.initCause(this);
        return f2Var;
    }
}
