package s;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import o.d;
import r.b;
import r.e;
import r.f;

/* loaded from: classes.dex */
public class o {

    /* renamed from: g  reason: collision with root package name */
    static int f9839g;

    /* renamed from: b  reason: collision with root package name */
    int f9841b;

    /* renamed from: d  reason: collision with root package name */
    int f9843d;

    /* renamed from: a  reason: collision with root package name */
    ArrayList<e> f9840a = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    boolean f9842c = false;

    /* renamed from: e  reason: collision with root package name */
    ArrayList<a> f9844e = null;

    /* renamed from: f  reason: collision with root package name */
    private int f9845f = -1;

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        WeakReference<e> f9846a;

        /* renamed from: b  reason: collision with root package name */
        int f9847b;

        /* renamed from: c  reason: collision with root package name */
        int f9848c;

        /* renamed from: d  reason: collision with root package name */
        int f9849d;

        /* renamed from: e  reason: collision with root package name */
        int f9850e;

        /* renamed from: f  reason: collision with root package name */
        int f9851f;

        /* renamed from: g  reason: collision with root package name */
        int f9852g;

        public a(e eVar, d dVar, int i8) {
            this.f9846a = new WeakReference<>(eVar);
            this.f9847b = dVar.x(eVar.O);
            this.f9848c = dVar.x(eVar.P);
            this.f9849d = dVar.x(eVar.Q);
            this.f9850e = dVar.x(eVar.R);
            this.f9851f = dVar.x(eVar.S);
            this.f9852g = i8;
        }
    }

    public o(int i8) {
        this.f9841b = -1;
        this.f9843d = 0;
        int i9 = f9839g;
        f9839g = i9 + 1;
        this.f9841b = i9;
        this.f9843d = i8;
    }

    private String e() {
        int i8 = this.f9843d;
        return i8 == 0 ? "Horizontal" : i8 == 1 ? "Vertical" : i8 == 2 ? "Both" : "Unknown";
    }

    private int j(d dVar, ArrayList<e> arrayList, int i8) {
        int x7;
        r.d dVar2;
        f fVar = (f) arrayList.get(0).I();
        dVar.D();
        fVar.g(dVar, false);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            arrayList.get(i9).g(dVar, false);
        }
        if (i8 == 0 && fVar.V0 > 0) {
            b.b(fVar, dVar, arrayList, 0);
        }
        if (i8 == 1 && fVar.W0 > 0) {
            b.b(fVar, dVar, arrayList, 1);
        }
        try {
            dVar.z();
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        this.f9844e = new ArrayList<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            this.f9844e.add(new a(arrayList.get(i10), dVar, i8));
        }
        if (i8 == 0) {
            x7 = dVar.x(fVar.O);
            dVar2 = fVar.Q;
        } else {
            x7 = dVar.x(fVar.P);
            dVar2 = fVar.R;
        }
        int x8 = dVar.x(dVar2);
        dVar.D();
        return x8 - x7;
    }

    public boolean a(e eVar) {
        if (this.f9840a.contains(eVar)) {
            return false;
        }
        this.f9840a.add(eVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f9840a.size();
        if (this.f9845f != -1 && size > 0) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                o oVar = arrayList.get(i8);
                if (this.f9845f == oVar.f9841b) {
                    g(this.f9843d, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.f9841b;
    }

    public int d() {
        return this.f9843d;
    }

    public int f(d dVar, int i8) {
        if (this.f9840a.size() == 0) {
            return 0;
        }
        return j(dVar, this.f9840a, i8);
    }

    public void g(int i8, o oVar) {
        Iterator<e> it = this.f9840a.iterator();
        while (it.hasNext()) {
            e next = it.next();
            oVar.a(next);
            int c8 = oVar.c();
            if (i8 == 0) {
                next.H0 = c8;
            } else {
                next.I0 = c8;
            }
        }
        this.f9845f = oVar.f9841b;
    }

    public void h(boolean z7) {
        this.f9842c = z7;
    }

    public void i(int i8) {
        this.f9843d = i8;
    }

    public String toString() {
        Iterator<e> it;
        String str = e() + " [" + this.f9841b + "] <";
        while (this.f9840a.iterator().hasNext()) {
            str = str + " " + it.next().r();
        }
        return str + " >";
    }
}
