package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class f0 implements u {

    /* renamed from: a  reason: collision with root package name */
    private w f7608a;

    /* INFO: Access modifiers changed from: package-private */
    public f0(w wVar) {
        this.f7608a = wVar;
    }

    @Override // l4.q1
    public s a() {
        return new e0(this.f7608a.d());
    }

    @Override // l4.e
    public s c() {
        try {
            return a();
        } catch (IOException e8) {
            throw new IllegalStateException(e8.getMessage());
        }
    }
}
