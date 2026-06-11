package l4;

import java.io.IOException;

/* loaded from: classes.dex */
public class b1 implements u {

    /* renamed from: a  reason: collision with root package name */
    private w f7594a;

    /* INFO: Access modifiers changed from: package-private */
    public b1(w wVar) {
        this.f7594a = wVar;
    }

    @Override // l4.q1
    public s a() {
        return new a1(this.f7594a.d());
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
