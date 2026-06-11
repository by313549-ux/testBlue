package l4;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class z extends a {
    public z(int i8, f fVar) {
        super(true, i8, n(fVar));
    }

    private static byte[] n(f fVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i8 = 0; i8 != fVar.c(); i8++) {
            try {
                byteArrayOutputStream.write(((m) fVar.b(i8)).e("BER"));
            } catch (IOException e8) {
                throw new r("malformed object: " + e8, e8);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.a, l4.s
    public void g(q qVar) {
        qVar.k(this.f7583a ? 96 : 64, this.f7584c);
        qVar.c(128);
        qVar.d(this.f7585d);
        qVar.c(0);
        qVar.c(0);
    }
}
