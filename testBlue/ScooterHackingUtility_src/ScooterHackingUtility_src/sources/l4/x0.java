package l4;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class x0 implements p {

    /* renamed from: a  reason: collision with root package name */
    private p1 f7683a;

    /* INFO: Access modifiers changed from: package-private */
    public x0(p1 p1Var) {
        this.f7683a = p1Var;
    }

    @Override // l4.q1
    public s a() {
        return new w0(this.f7683a.g());
    }

    @Override // l4.p
    public InputStream b() {
        return this.f7683a;
    }

    @Override // l4.e
    public s c() {
        try {
            return a();
        } catch (IOException e8) {
            throw new r("IOException converting stream to byte array: " + e8.getMessage(), e8);
        }
    }
}
