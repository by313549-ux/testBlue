package l4;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class l1 extends q {
    public l1(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // l4.q
    public void j(e eVar) {
        if (eVar != null) {
            eVar.c().l().g(this);
            return;
        }
        throw new IOException("null object detected");
    }
}
