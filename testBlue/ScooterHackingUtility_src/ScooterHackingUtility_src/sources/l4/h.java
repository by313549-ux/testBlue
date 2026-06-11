package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class h extends IOException {

    /* renamed from: a  reason: collision with root package name */
    private Throwable f7613a;

    /* INFO: Access modifiers changed from: package-private */
    public h(String str) {
        super(str);
    }

    /* INFO: Access modifiers changed from: package-private */
    public h(String str, Throwable th) {
        super(str);
        this.f7613a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f7613a;
    }
}
