package i3;

import f3.j;
import java.util.NoSuchElementException;
import v2.k;

/* loaded from: classes.dex */
public final class b extends k {

    /* renamed from: a  reason: collision with root package name */
    private final int f6992a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6993c;

    /* renamed from: d  reason: collision with root package name */
    private int f6994d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6995e;

    public b(char c8, char c9, int i8) {
        this.f6995e = i8;
        this.f6992a = c9;
        boolean z7 = true;
        if (i8 <= 0 ? j.e(c8, c9) < 0 : j.e(c8, c9) > 0) {
            z7 = false;
        }
        this.f6993c = z7;
        this.f6994d = !z7 ? c9 : c8;
    }

    @Override // v2.k
    public char b() {
        int i8 = this.f6994d;
        if (i8 != this.f6992a) {
            this.f6994d = this.f6995e + i8;
        } else if (this.f6993c) {
            this.f6993c = false;
        } else {
            throw new NoSuchElementException();
        }
        return (char) i8;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6993c;
    }
}
