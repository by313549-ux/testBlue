package androidx.recyclerview.widget;

/* loaded from: classes.dex */
public class e implements n {

    /* renamed from: a  reason: collision with root package name */
    final n f3056a;

    /* renamed from: b  reason: collision with root package name */
    int f3057b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f3058c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f3059d = -1;

    /* renamed from: e  reason: collision with root package name */
    Object f3060e = null;

    public e(n nVar) {
        this.f3056a = nVar;
    }

    @Override // androidx.recyclerview.widget.n
    public void a(int i8, int i9) {
        int i10;
        if (this.f3057b != 2 || (i10 = this.f3058c) < i8 || i10 > i8 + i9) {
            e();
            this.f3058c = i8;
            this.f3059d = i9;
            this.f3057b = 2;
            return;
        }
        this.f3059d += i9;
        this.f3058c = i8;
    }

    @Override // androidx.recyclerview.widget.n
    public void b(int i8, int i9) {
        int i10;
        if (this.f3057b == 1 && i8 >= (i10 = this.f3058c)) {
            int i11 = this.f3059d;
            if (i8 <= i10 + i11) {
                this.f3059d = i11 + i9;
                this.f3058c = Math.min(i8, i10);
                return;
            }
        }
        e();
        this.f3058c = i8;
        this.f3059d = i9;
        this.f3057b = 1;
    }

    @Override // androidx.recyclerview.widget.n
    public void c(int i8, int i9) {
        e();
        this.f3056a.c(i8, i9);
    }

    @Override // androidx.recyclerview.widget.n
    public void d(int i8, int i9, Object obj) {
        int i10;
        if (this.f3057b == 3) {
            int i11 = this.f3058c;
            int i12 = this.f3059d;
            if (i8 <= i11 + i12 && (i10 = i8 + i9) >= i11 && this.f3060e == obj) {
                this.f3058c = Math.min(i8, i11);
                this.f3059d = Math.max(i12 + i11, i10) - this.f3058c;
                return;
            }
        }
        e();
        this.f3058c = i8;
        this.f3059d = i9;
        this.f3060e = obj;
        this.f3057b = 3;
    }

    public void e() {
        int i8 = this.f3057b;
        if (i8 != 0) {
            if (i8 == 1) {
                this.f3056a.b(this.f3058c, this.f3059d);
            } else if (i8 == 2) {
                this.f3056a.a(this.f3058c, this.f3059d);
            } else if (i8 == 3) {
                this.f3056a.d(this.f3058c, this.f3059d, this.f3060e);
            }
            this.f3060e = null;
            this.f3057b = 0;
        }
    }
}
