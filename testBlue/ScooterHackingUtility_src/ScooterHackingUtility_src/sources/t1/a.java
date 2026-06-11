package t1;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class a extends f {

    /* renamed from: a  reason: collision with root package name */
    private final Typeface f10055a;

    /* renamed from: b  reason: collision with root package name */
    private final AbstractC0140a f10056b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f10057c;

    /* renamed from: t1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0140a {
        void a(Typeface typeface);
    }

    public a(AbstractC0140a aVar, Typeface typeface) {
        this.f10055a = typeface;
        this.f10056b = aVar;
    }

    private void d(Typeface typeface) {
        if (!this.f10057c) {
            this.f10056b.a(typeface);
        }
    }

    @Override // t1.f
    public void a(int i8) {
        d(this.f10055a);
    }

    @Override // t1.f
    public void b(Typeface typeface, boolean z7) {
        d(typeface);
    }

    public void c() {
        this.f10057c = true;
    }
}
