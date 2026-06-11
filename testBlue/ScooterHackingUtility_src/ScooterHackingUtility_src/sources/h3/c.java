package h3;

import a3.b;
import f3.h;
import f3.j;
import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: c  reason: collision with root package name */
    public static final a f6867c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private static final c f6866a = b.f21a.b();

    /* loaded from: classes.dex */
    public static final class a extends c implements Serializable {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        @Override // h3.c
        public byte[] c(int i8) {
            return c.f6866a.c(i8);
        }

        @Override // h3.c
        public byte[] d(byte[] bArr) {
            j.d(bArr, "array");
            return c.f6866a.d(bArr);
        }

        @Override // h3.c
        public int e() {
            return c.f6866a.e();
        }

        @Override // h3.c
        public int g(int i8) {
            return c.f6866a.g(i8);
        }
    }

    public byte[] c(int i8) {
        return d(new byte[i8]);
    }

    public abstract byte[] d(byte[] bArr);

    public abstract int e();

    public abstract int g(int i8);
}
