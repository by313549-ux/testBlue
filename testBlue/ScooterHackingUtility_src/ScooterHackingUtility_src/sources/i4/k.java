package i4;

/* loaded from: classes.dex */
final class k {

    /* renamed from: a  reason: collision with root package name */
    private j f7065a;

    /* renamed from: b  reason: collision with root package name */
    private j f7066b;

    /* INFO: Access modifiers changed from: package-private */
    public synchronized void a(j jVar) {
        try {
            if (jVar != null) {
                j jVar2 = this.f7066b;
                if (jVar2 != null) {
                    jVar2.f7064c = jVar;
                    this.f7066b = jVar;
                } else if (this.f7065a == null) {
                    this.f7066b = jVar;
                    this.f7065a = jVar;
                } else {
                    throw new IllegalStateException("Head present, but no tail");
                }
                notifyAll();
            } else {
                throw new NullPointerException("null cannot be enqueued");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized j b() {
        j jVar;
        jVar = this.f7065a;
        if (jVar != null) {
            j jVar2 = jVar.f7064c;
            this.f7065a = jVar2;
            if (jVar2 == null) {
                this.f7066b = null;
            }
        }
        return jVar;
    }

    /* INFO: Access modifiers changed from: package-private */
    public synchronized j c(int i8) {
        if (this.f7065a == null) {
            wait(i8);
        }
        return b();
    }
}
