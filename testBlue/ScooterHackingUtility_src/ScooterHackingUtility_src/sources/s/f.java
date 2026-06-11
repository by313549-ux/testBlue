package s;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: d  reason: collision with root package name */
    p f9804d;

    /* renamed from: f  reason: collision with root package name */
    int f9806f;

    /* renamed from: g  reason: collision with root package name */
    public int f9807g;

    /* renamed from: a  reason: collision with root package name */
    public d f9801a = null;

    /* renamed from: b  reason: collision with root package name */
    public boolean f9802b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f9803c = false;

    /* renamed from: e  reason: collision with root package name */
    a f9805e = a.UNKNOWN;

    /* renamed from: h  reason: collision with root package name */
    int f9808h = 1;

    /* renamed from: i  reason: collision with root package name */
    g f9809i = null;

    /* renamed from: j  reason: collision with root package name */
    public boolean f9810j = false;

    /* renamed from: k  reason: collision with root package name */
    List<d> f9811k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    List<f> f9812l = new ArrayList();

    /* loaded from: classes.dex */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f9804d = pVar;
    }

    @Override // s.d
    public void a(d dVar) {
        for (f fVar : this.f9812l) {
            if (!fVar.f9810j) {
                return;
            }
        }
        this.f9803c = true;
        d dVar2 = this.f9801a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f9802b) {
            this.f9804d.a(this);
            return;
        }
        f fVar2 = null;
        int i8 = 0;
        for (f fVar3 : this.f9812l) {
            if (!(fVar3 instanceof g)) {
                i8++;
                fVar2 = fVar3;
            }
        }
        if (fVar2 != null && i8 == 1 && fVar2.f9810j) {
            g gVar = this.f9809i;
            if (gVar != null) {
                if (gVar.f9810j) {
                    this.f9806f = this.f9808h * gVar.f9807g;
                } else {
                    return;
                }
            }
            d(fVar2.f9807g + this.f9806f);
        }
        d dVar3 = this.f9801a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f9811k.add(dVar);
        if (this.f9810j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f9812l.clear();
        this.f9811k.clear();
        this.f9810j = false;
        this.f9807g = 0;
        this.f9803c = false;
        this.f9802b = false;
    }

    public void d(int i8) {
        if (!this.f9810j) {
            this.f9810j = true;
            this.f9807g = i8;
            for (d dVar : this.f9811k) {
                dVar.a(dVar);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9804d.f9855b.r());
        sb.append(":");
        sb.append(this.f9805e);
        sb.append("(");
        sb.append(this.f9810j ? Integer.valueOf(this.f9807g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f9812l.size());
        sb.append(":d=");
        sb.append(this.f9811k.size());
        sb.append(">");
        return sb.toString();
    }
}
