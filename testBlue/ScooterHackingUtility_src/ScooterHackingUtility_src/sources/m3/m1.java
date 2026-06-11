package m3;

import f3.j;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class m1 extends CancellationException implements z<m1> {

    /* renamed from: a  reason: collision with root package name */
    public final l1 f8287a;

    public m1(String str, Throwable th, l1 l1Var) {
        super(str);
        this.f8287a = l1Var;
        if (th != null) {
            initCause(th);
        }
    }

    /* renamed from: c */
    public m1 a() {
        if (!l0.c()) {
            return null;
        }
        String message = getMessage();
        j.b(message);
        return new m1(message, this, this.f8287a);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m1) {
                m1 m1Var = (m1) obj;
                if (!j.a(m1Var.getMessage(), getMessage()) || !j.a(m1Var.f8287a, this.f8287a) || !j.a(m1Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        if (l0.c()) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        j.b(message);
        int hashCode = ((message.hashCode() * 31) + this.f8287a.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.f8287a;
    }
}
