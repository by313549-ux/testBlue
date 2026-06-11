package g4;

import f3.j;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class k extends b0 {

    /* renamed from: f  reason: collision with root package name */
    private b0 f6676f;

    public k(b0 b0Var) {
        j.d(b0Var, "delegate");
        this.f6676f = b0Var;
    }

    @Override // g4.b0
    public b0 a() {
        return this.f6676f.a();
    }

    @Override // g4.b0
    public b0 b() {
        return this.f6676f.b();
    }

    @Override // g4.b0
    public long c() {
        return this.f6676f.c();
    }

    @Override // g4.b0
    public b0 d(long j8) {
        return this.f6676f.d(j8);
    }

    @Override // g4.b0
    public boolean e() {
        return this.f6676f.e();
    }

    @Override // g4.b0
    public void f() {
        this.f6676f.f();
    }

    @Override // g4.b0
    public b0 g(long j8, TimeUnit timeUnit) {
        j.d(timeUnit, "unit");
        return this.f6676f.g(j8, timeUnit);
    }

    public final b0 i() {
        return this.f6676f;
    }

    public final k j(b0 b0Var) {
        j.d(b0Var, "delegate");
        this.f6676f = b0Var;
        return this;
    }
}
