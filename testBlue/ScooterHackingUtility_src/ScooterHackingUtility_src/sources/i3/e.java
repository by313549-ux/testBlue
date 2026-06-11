package i3;

import java.util.NoSuchElementException;
import v2.a0;

/* loaded from: classes.dex */
public final class e extends a0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f7002a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7003c;

    /* renamed from: d  reason: collision with root package name */
    private int f7004d;

    /* renamed from: e  reason: collision with root package name */
    private final int f7005e;

    public e(int i8, int i9, int i10) {
        this.f7005e = i10;
        this.f7002a = i9;
        boolean z7 = true;
        if (i10 <= 0 ? i8 < i9 : i8 > i9) {
            z7 = false;
        }
        this.f7003c = z7;
        this.f7004d = !z7 ? i9 : i8;
    }

    @Override // v2.a0
    public int b() {
        int i8 = this.f7004d;
        if (i8 != this.f7002a) {
            this.f7004d = this.f7005e + i8;
        } else if (this.f7003c) {
            this.f7003c = false;
        } else {
            throw new NoSuchElementException();
        }
        return i8;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f7003c;
    }
}
