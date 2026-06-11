package l4;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import v6.a;
import v6.i;
import w6.d;

/* loaded from: classes.dex */
public abstract class o extends s implements p {

    /* renamed from: a  reason: collision with root package name */
    byte[] f7638a;

    public o(byte[] bArr) {
        Objects.requireNonNull(bArr, "string cannot be null");
        this.f7638a = bArr;
    }

    public static o m(Object obj) {
        if (obj == null || (obj instanceof o)) {
            return (o) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return m(s.i((byte[]) obj));
            } catch (IOException e8) {
                throw new IllegalArgumentException("failed to construct OCTET STRING from byte[]: " + e8.getMessage());
            }
        } else {
            if (obj instanceof e) {
                s c8 = ((e) obj).c();
                if (c8 instanceof o) {
                    return (o) c8;
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
    }

    public static o n(x xVar, boolean z7) {
        s n8 = xVar.n();
        return (z7 || (n8 instanceof o)) ? m(n8) : c0.q(t.m(n8));
    }

    @Override // l4.q1
    public s a() {
        return c();
    }

    @Override // l4.p
    public InputStream b() {
        return new ByteArrayInputStream(this.f7638a);
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof o)) {
            return false;
        }
        return a.a(this.f7638a, ((o) sVar).f7638a);
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        return a.w(o());
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s k() {
        return new w0(this.f7638a);
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s l() {
        return new w0(this.f7638a);
    }

    public byte[] o() {
        return this.f7638a;
    }

    public String toString() {
        return "#" + i.b(d.b(this.f7638a));
    }
}
