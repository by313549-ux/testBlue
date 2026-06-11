package m6;

import java.io.Serializable;
import java.util.Objects;
import java.util.Stack;
import m6.f;
import m6.h;
import m6.i;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private r f8367a;

    /* renamed from: c  reason: collision with root package name */
    private final int f8368c;

    /* renamed from: d  reason: collision with root package name */
    private int f8369d;

    /* renamed from: e  reason: collision with root package name */
    private int f8370e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8371g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f8372h = false;

    /* INFO: Access modifiers changed from: package-private */
    public c(int i8) {
        this.f8368c = i8;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int a() {
        if (!this.f8371g || this.f8372h) {
            return Integer.MAX_VALUE;
        }
        return this.f8369d;
    }

    /* INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f8370e;
    }

    public r d() {
        return this.f8367a.clone();
    }

    /* INFO: Access modifiers changed from: package-private */
    public void e(int i8) {
        this.f8367a = null;
        this.f8369d = this.f8368c;
        this.f8370e = i8;
        this.f8371g = true;
        this.f8372h = false;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean g() {
        return this.f8372h;
    }

    /* INFO: Access modifiers changed from: package-private */
    public boolean h() {
        return this.f8371g;
    }

    /* INFO: Access modifiers changed from: package-private */
    public void i(r rVar) {
        this.f8367a = rVar;
        int c8 = rVar.c();
        this.f8369d = c8;
        if (c8 == this.f8368c) {
            this.f8372h = true;
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    public void k(Stack<r> stack, j jVar, byte[] bArr, byte[] bArr2, i iVar) {
        Objects.requireNonNull(iVar, "otsHashAddress == null");
        if (this.f8372h || !this.f8371g) {
            throw new IllegalStateException("finished or not initialized");
        }
        i iVar2 = (i) new i.b().g(iVar.b()).h(iVar.c()).p(this.f8370e).n(iVar.e()).o(iVar.f()).f(iVar.a()).l();
        f fVar = (f) new f.b().g(iVar2.b()).h(iVar2.c()).n(this.f8370e).k();
        jVar.h(jVar.g(bArr2, iVar2), bArr);
        r a8 = s.a(jVar, jVar.e(iVar2), (h) new h.b().g(iVar2.b()).h(iVar2.c()).n(this.f8370e).l());
        while (!stack.isEmpty() && stack.peek().c() == a8.c() && stack.peek().c() != this.f8368c) {
            f fVar2 = (f) new f.b().g(fVar.b()).h(fVar.c()).m(fVar.e()).n((fVar.f() - 1) / 2).f(fVar.a()).k();
            r b8 = s.b(jVar, stack.pop(), a8, fVar2);
            a8 = new r(b8.c() + 1, b8.d());
            fVar = (f) new f.b().g(fVar2.b()).h(fVar2.c()).m(fVar2.e() + 1).n(fVar2.f()).f(fVar2.a()).k();
        }
        r rVar = this.f8367a;
        if (rVar == null) {
            this.f8367a = a8;
        } else if (rVar.c() == a8.c()) {
            f fVar3 = (f) new f.b().g(fVar.b()).h(fVar.c()).m(fVar.e()).n((fVar.f() - 1) / 2).f(fVar.a()).k();
            a8 = new r(this.f8367a.c() + 1, s.b(jVar, this.f8367a, a8, fVar3).d());
            this.f8367a = a8;
            f fVar4 = (f) new f.b().g(fVar3.b()).h(fVar3.c()).m(fVar3.e() + 1).n(fVar3.f()).f(fVar3.a()).k();
        } else {
            stack.push(a8);
        }
        if (this.f8367a.c() == this.f8368c) {
            this.f8372h = true;
            return;
        }
        this.f8369d = a8.c();
        this.f8370e++;
    }
}
