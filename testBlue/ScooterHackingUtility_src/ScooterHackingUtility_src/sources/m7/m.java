package m7;

import java.io.InputStream;

/* loaded from: classes.dex */
public class m {

    /* renamed from: b  reason: collision with root package name */
    private static m f8501b;

    /* renamed from: a  reason: collision with root package name */
    private InputStream f8502a;

    private m() {
    }

    public static m b() {
        if (f8501b == null) {
            f8501b = new m();
        }
        return f8501b;
    }

    public InputStream a() {
        return this.f8502a;
    }

    public void c(InputStream inputStream) {
        this.f8502a = inputStream;
    }
}
