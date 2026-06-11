package l4;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class y0 extends q {
    public y0(OutputStream outputStream) {
        super(outputStream);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.q
    public q a() {
        return this;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.q
    public q b() {
        return this;
    }

    @Override // l4.q
    public void j(e eVar) {
        if (eVar != null) {
            eVar.c().k().g(this);
            return;
        }
        throw new IOException("null object detected");
    }
}
