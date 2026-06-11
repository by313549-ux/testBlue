package l4;

import java.io.InputStream;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class u1 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    protected final InputStream f7668a;

    /* renamed from: c  reason: collision with root package name */
    private int f7669c;

    /* INFO: Access modifiers changed from: package-private */
    public u1(InputStream inputStream, int i8) {
        this.f7668a = inputStream;
        this.f7669c = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int a() {
        return this.f7669c;
    }

    /* INFO: Access modifiers changed from: protected */
    public void e(boolean z7) {
        InputStream inputStream = this.f7668a;
        if (inputStream instanceof r1) {
            ((r1) inputStream).h(z7);
        }
    }
}
