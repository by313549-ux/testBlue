package l0;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected int f7531a;

    /* renamed from: b  reason: collision with root package name */
    protected ByteBuffer f7532b;

    /* renamed from: c  reason: collision with root package name */
    private int f7533c;

    /* renamed from: d  reason: collision with root package name */
    private int f7534d;

    /* renamed from: e  reason: collision with root package name */
    d f7535e = d.a();

    /* INFO: Access modifiers changed from: protected */
    public int a(int i8) {
        return i8 + this.f7532b.getInt(i8);
    }

    /* INFO: Access modifiers changed from: protected */
    public int b(int i8) {
        if (i8 < this.f7534d) {
            return this.f7532b.getShort(this.f7533c + i8);
        }
        return 0;
    }

    /* INFO: Access modifiers changed from: protected */
    public void c(int i8, ByteBuffer byteBuffer) {
        short s8;
        this.f7532b = byteBuffer;
        if (byteBuffer != null) {
            this.f7531a = i8;
            int i9 = i8 - byteBuffer.getInt(i8);
            this.f7533c = i9;
            s8 = this.f7532b.getShort(i9);
        } else {
            s8 = 0;
            this.f7531a = 0;
            this.f7533c = 0;
        }
        this.f7534d = s8;
    }

    /* INFO: Access modifiers changed from: protected */
    public int d(int i8) {
        int i9 = i8 + this.f7531a;
        return i9 + this.f7532b.getInt(i9) + 4;
    }

    /* INFO: Access modifiers changed from: protected */
    public int e(int i8) {
        int i9 = i8 + this.f7531a;
        return this.f7532b.getInt(i9 + this.f7532b.getInt(i9));
    }
}
