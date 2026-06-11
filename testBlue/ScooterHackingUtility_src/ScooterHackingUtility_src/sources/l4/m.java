package l4;

import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public abstract class m implements e {
    @Override // l4.e
    public abstract s c();

    public byte[] d() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new q(byteArrayOutputStream).j(this);
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] e(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        if (str.equals("DER")) {
            byteArrayOutputStream = new ByteArrayOutputStream();
            new y0(byteArrayOutputStream).j(this);
        } else if (!str.equals("DL")) {
            return d();
        } else {
            byteArrayOutputStream = new ByteArrayOutputStream();
            new l1(byteArrayOutputStream).j(this);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return c().equals(((e) obj).c());
    }

    public int hashCode() {
        return c().hashCode();
    }
}
