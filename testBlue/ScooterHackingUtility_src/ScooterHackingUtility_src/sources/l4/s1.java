package l4;

import java.io.IOException;
import java.util.Enumeration;

/* loaded from: classes.dex */
class s1 implements Enumeration {

    /* renamed from: a  reason: collision with root package name */
    private j f7661a;

    /* renamed from: b  reason: collision with root package name */
    private Object f7662b = a();

    public s1(byte[] bArr) {
        this.f7661a = new j(bArr, true);
    }

    private Object a() {
        try {
            return this.f7661a.C();
        } catch (IOException e8) {
            throw new r("malformed DER construction: " + e8, e8);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f7662b != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.f7662b;
        this.f7662b = a();
        return obj;
    }
}
