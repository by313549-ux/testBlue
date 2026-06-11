package m6;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Stack;
import java.util.TreeMap;
import m6.f;
import m6.h;
import m6.i;

/* loaded from: classes.dex */
public final class a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    private transient j f8355a;

    /* renamed from: c  reason: collision with root package name */
    private final int f8356c;

    /* renamed from: d  reason: collision with root package name */
    private final List<c> f8357d;

    /* renamed from: e  reason: collision with root package name */
    private int f8358e;

    /* renamed from: g  reason: collision with root package name */
    private r f8359g;

    /* renamed from: h  reason: collision with root package name */
    private List<r> f8360h;

    /* renamed from: j  reason: collision with root package name */
    private Map<Integer, LinkedList<r>> f8361j;

    /* renamed from: l  reason: collision with root package name */
    private Stack<r> f8362l;

    /* renamed from: m  reason: collision with root package name */
    private Map<Integer, r> f8363m;

    /* renamed from: n  reason: collision with root package name */
    private int f8364n;

    /* renamed from: p  reason: collision with root package name */
    private boolean f8365p;

    private a(a aVar, byte[] bArr, byte[] bArr2, i iVar) {
        this.f8355a = aVar.f8355a;
        this.f8356c = aVar.f8356c;
        this.f8358e = aVar.f8358e;
        this.f8359g = aVar.f8359g;
        this.f8360h = new ArrayList(aVar.f8360h);
        this.f8361j = aVar.f8361j;
        this.f8362l = (Stack) aVar.f8362l.clone();
        this.f8357d = aVar.f8357d;
        this.f8363m = new TreeMap(aVar.f8363m);
        this.f8364n = aVar.f8364n;
        g(bArr, bArr2, iVar);
        aVar.f8365p = true;
    }

    private a(j jVar, int i8, int i9) {
        this.f8355a = jVar;
        this.f8356c = i8;
        this.f8358e = i9;
        if (i9 <= i8 && i9 >= 2) {
            int i10 = i8 - i9;
            if (i10 % 2 == 0) {
                this.f8360h = new ArrayList();
                this.f8361j = new TreeMap();
                this.f8362l = new Stack<>();
                this.f8357d = new ArrayList();
                for (int i11 = 0; i11 < i10; i11++) {
                    this.f8357d.add(new c(i11));
                }
                this.f8363m = new TreeMap();
                this.f8364n = 0;
                this.f8365p = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(u uVar, int i8) {
        this(uVar.f(), uVar.d(), uVar.e());
        this.f8364n = i8;
        this.f8365p = true;
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(u uVar, byte[] bArr, byte[] bArr2, i iVar) {
        this(uVar.f(), uVar.d(), uVar.e());
        e(bArr, bArr2, iVar);
    }

    /* INFO: Access modifiers changed from: package-private */
    public a(u uVar, byte[] bArr, byte[] bArr2, i iVar, int i8) {
        this(uVar.f(), uVar.d(), uVar.e());
        e(bArr, bArr2, iVar);
        while (this.f8364n < i8) {
            g(bArr, bArr2, iVar);
            this.f8365p = false;
        }
    }

    private c a() {
        c cVar = null;
        for (c cVar2 : this.f8357d) {
            if (!cVar2.g() && cVar2.h() && (cVar == null || cVar2.a() < cVar.a() || (cVar2.a() == cVar.a() && cVar2.c() < cVar.c()))) {
                cVar = cVar2;
            }
        }
        return cVar;
    }

    private void e(byte[] bArr, byte[] bArr2, i iVar) {
        Objects.requireNonNull(iVar, "otsHashAddress == null");
        h hVar = (h) new h.b().g(iVar.b()).h(iVar.c()).l();
        f fVar = (f) new f.b().g(iVar.b()).h(iVar.c()).k();
        for (int i8 = 0; i8 < (1 << this.f8356c); i8++) {
            iVar = (i) new i.b().g(iVar.b()).h(iVar.c()).p(i8).n(iVar.e()).o(iVar.f()).f(iVar.a()).l();
            j jVar = this.f8355a;
            jVar.h(jVar.g(bArr2, iVar), bArr);
            m e8 = this.f8355a.e(iVar);
            hVar = (h) new h.b().g(hVar.b()).h(hVar.c()).n(i8).o(hVar.f()).p(hVar.g()).f(hVar.a()).l();
            r a8 = s.a(this.f8355a, e8, hVar);
            fVar = (f) new f.b().g(fVar.b()).h(fVar.c()).n(i8).f(fVar.a()).k();
            while (!this.f8362l.isEmpty() && this.f8362l.peek().c() == a8.c()) {
                int floor = (int) Math.floor(i8 / (1 << a8.c()));
                if (floor == 1) {
                    this.f8360h.add(a8.clone());
                }
                if (floor == 3 && a8.c() < this.f8356c - this.f8358e) {
                    this.f8357d.get(a8.c()).i(a8.clone());
                }
                if (floor >= 3 && (floor & 1) == 1 && a8.c() >= this.f8356c - this.f8358e && a8.c() <= this.f8356c - 2) {
                    if (this.f8361j.get(Integer.valueOf(a8.c())) == null) {
                        LinkedList<r> linkedList = new LinkedList<>();
                        linkedList.add(a8.clone());
                        this.f8361j.put(Integer.valueOf(a8.c()), linkedList);
                    } else {
                        this.f8361j.get(Integer.valueOf(a8.c())).add(a8.clone());
                    }
                }
                f fVar2 = (f) new f.b().g(fVar.b()).h(fVar.c()).m(fVar.e()).n((fVar.f() - 1) / 2).f(fVar.a()).k();
                r b8 = s.b(this.f8355a, this.f8362l.pop(), a8, fVar2);
                a8 = new r(b8.c() + 1, b8.d());
                fVar = (f) new f.b().g(fVar2.b()).h(fVar2.c()).m(fVar2.e() + 1).n(fVar2.f()).f(fVar2.a()).k();
            }
            this.f8362l.push(a8);
        }
        this.f8359g = this.f8362l.pop();
    }

    private void g(byte[] bArr, byte[] bArr2, i iVar) {
        r rVar;
        List<r> list;
        Objects.requireNonNull(iVar, "otsHashAddress == null");
        if (this.f8365p) {
            throw new IllegalStateException("index already used");
        } else if (this.f8364n <= (1 << this.f8356c) - 2) {
            h hVar = (h) new h.b().g(iVar.b()).h(iVar.c()).l();
            f fVar = (f) new f.b().g(iVar.b()).h(iVar.c()).k();
            int b8 = x.b(this.f8364n, this.f8356c);
            if (((this.f8364n >> (b8 + 1)) & 1) == 0 && b8 < this.f8356c - 1) {
                this.f8363m.put(Integer.valueOf(b8), this.f8360h.get(b8).clone());
            }
            if (b8 == 0) {
                iVar = (i) new i.b().g(iVar.b()).h(iVar.c()).p(this.f8364n).n(iVar.e()).o(iVar.f()).f(iVar.a()).l();
                j jVar = this.f8355a;
                jVar.h(jVar.g(bArr2, iVar), bArr);
                this.f8360h.set(0, s.a(this.f8355a, this.f8355a.e(iVar), (h) new h.b().g(hVar.b()).h(hVar.c()).n(this.f8364n).o(hVar.f()).p(hVar.g()).f(hVar.a()).l()));
            } else {
                int i8 = b8 - 1;
                r b9 = s.b(this.f8355a, this.f8360h.get(i8), this.f8363m.get(Integer.valueOf(i8)), (f) new f.b().g(fVar.b()).h(fVar.c()).m(i8).n(this.f8364n >> b8).f(fVar.a()).k());
                this.f8360h.set(b8, new r(b9.c() + 1, b9.d()));
                this.f8363m.remove(Integer.valueOf(i8));
                for (int i9 = 0; i9 < b8; i9++) {
                    if (i9 < this.f8356c - this.f8358e) {
                        list = this.f8360h;
                        rVar = this.f8357d.get(i9).d();
                    } else {
                        list = this.f8360h;
                        rVar = this.f8361j.get(Integer.valueOf(i9)).removeFirst();
                    }
                    list.set(i9, rVar);
                }
                int min = Math.min(b8, this.f8356c - this.f8358e);
                for (int i10 = 0; i10 < min; i10++) {
                    int i11 = this.f8364n + 1 + ((1 << i10) * 3);
                    if (i11 < (1 << this.f8356c)) {
                        this.f8357d.get(i10).e(i11);
                    }
                }
            }
            for (int i12 = 0; i12 < ((this.f8356c - this.f8358e) >> 1); i12++) {
                c a8 = a();
                if (a8 != null) {
                    a8.k(this.f8362l, this.f8355a, bArr, bArr2, iVar);
                }
            }
            this.f8364n++;
        } else {
            throw new IllegalStateException("index out of bounds");
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public int c() {
        return this.f8364n;
    }

    public a d(byte[] bArr, byte[] bArr2, i iVar) {
        return new a(this, bArr, bArr2, iVar);
    }

    /* INFO: Access modifiers changed from: protected */
    public void h(u uVar) {
        if (this.f8356c == uVar.d()) {
            this.f8355a = uVar.f();
            return;
        }
        throw new IllegalStateException("wrong height");
    }

    /* INFO: Access modifiers changed from: protected */
    public void i() {
        if (this.f8360h == null) {
            throw new IllegalStateException("authenticationPath == null");
        } else if (this.f8361j == null) {
            throw new IllegalStateException("retain == null");
        } else if (this.f8362l == null) {
            throw new IllegalStateException("stack == null");
        } else if (this.f8357d == null) {
            throw new IllegalStateException("treeHashInstances == null");
        } else if (this.f8363m == null) {
            throw new IllegalStateException("keep == null");
        } else if (!x.l(this.f8356c, this.f8364n)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }
}
