package v0;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import v0.m;

/* loaded from: classes.dex */
public class q extends m {

    /* renamed from: f1  reason: collision with root package name */
    int f10723f1;

    /* renamed from: d1  reason: collision with root package name */
    private ArrayList<m> f10721d1 = new ArrayList<>();

    /* renamed from: e1  reason: collision with root package name */
    private boolean f10722e1 = true;

    /* renamed from: g1  reason: collision with root package name */
    boolean f10724g1 = false;

    /* renamed from: h1  reason: collision with root package name */
    private int f10725h1 = 0;

    /* loaded from: classes.dex */
    class a extends n {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f10726a;

        a(m mVar) {
            this.f10726a = mVar;
        }

        @Override // v0.m.f
        public void c(m mVar) {
            this.f10726a.U();
            mVar.Q(this);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends n {

        /* renamed from: a  reason: collision with root package name */
        q f10728a;

        b(q qVar) {
            this.f10728a = qVar;
        }

        @Override // v0.m.f
        public void c(m mVar) {
            q qVar = this.f10728a;
            int i8 = qVar.f10723f1 - 1;
            qVar.f10723f1 = i8;
            if (i8 == 0) {
                qVar.f10724g1 = false;
                qVar.q();
            }
            mVar.Q(this);
        }

        @Override // v0.n, v0.m.f
        public void e(m mVar) {
            q qVar = this.f10728a;
            if (!qVar.f10724g1) {
                qVar.b0();
                this.f10728a.f10724g1 = true;
            }
        }
    }

    private void g0(m mVar) {
        this.f10721d1.add(mVar);
        mVar.K0 = this;
    }

    private void p0() {
        b bVar = new b(this);
        Iterator<m> it = this.f10721d1.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.f10723f1 = this.f10721d1.size();
    }

    @Override // v0.m
    public void O(View view) {
        super.O(view);
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f10721d1.get(i8).O(view);
        }
    }

    @Override // v0.m
    public void S(View view) {
        super.S(view);
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f10721d1.get(i8).S(view);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // v0.m
    public void U() {
        if (this.f10721d1.isEmpty()) {
            b0();
            q();
            return;
        }
        p0();
        if (!this.f10722e1) {
            for (int i8 = 1; i8 < this.f10721d1.size(); i8++) {
                this.f10721d1.get(i8 - 1).a(new a(this.f10721d1.get(i8)));
            }
            m mVar = this.f10721d1.get(0);
            if (mVar != null) {
                mVar.U();
                return;
            }
            return;
        }
        Iterator<m> it = this.f10721d1.iterator();
        while (it.hasNext()) {
            it.next().U();
        }
    }

    @Override // v0.m
    public void W(m.e eVar) {
        super.W(eVar);
        this.f10725h1 |= 8;
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f10721d1.get(i8).W(eVar);
        }
    }

    @Override // v0.m
    public void Y(g gVar) {
        super.Y(gVar);
        this.f10725h1 |= 4;
        if (this.f10721d1 != null) {
            for (int i8 = 0; i8 < this.f10721d1.size(); i8++) {
                this.f10721d1.get(i8).Y(gVar);
            }
        }
    }

    @Override // v0.m
    public void Z(p pVar) {
        super.Z(pVar);
        this.f10725h1 |= 2;
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f10721d1.get(i8).Z(pVar);
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // v0.m
    public String c0(String str) {
        String c02 = super.c0(str);
        for (int i8 = 0; i8 < this.f10721d1.size(); i8++) {
            StringBuilder sb = new StringBuilder();
            sb.append(c02);
            sb.append("\n");
            sb.append(this.f10721d1.get(i8).c0(str + "  "));
            c02 = sb.toString();
        }
        return c02;
    }

    /* renamed from: d0 */
    public q a(m.f fVar) {
        return (q) super.a(fVar);
    }

    /* renamed from: e0 */
    public q b(View view) {
        for (int i8 = 0; i8 < this.f10721d1.size(); i8++) {
            this.f10721d1.get(i8).b(view);
        }
        return (q) super.b(view);
    }

    public q f0(m mVar) {
        g0(mVar);
        long j8 = this.f10693d;
        if (j8 >= 0) {
            mVar.V(j8);
        }
        if ((this.f10725h1 & 1) != 0) {
            mVar.X(t());
        }
        if ((this.f10725h1 & 2) != 0) {
            mVar.Z(x());
        }
        if ((this.f10725h1 & 4) != 0) {
            mVar.Y(w());
        }
        if ((this.f10725h1 & 8) != 0) {
            mVar.W(s());
        }
        return this;
    }

    @Override // v0.m
    public void h(s sVar) {
        if (H(sVar.f10733b)) {
            Iterator<m> it = this.f10721d1.iterator();
            while (it.hasNext()) {
                m next = it.next();
                if (next.H(sVar.f10733b)) {
                    next.h(sVar);
                    sVar.f10734c.add(next);
                }
            }
        }
    }

    public m h0(int i8) {
        if (i8 < 0 || i8 >= this.f10721d1.size()) {
            return null;
        }
        return this.f10721d1.get(i8);
    }

    public int i0() {
        return this.f10721d1.size();
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // v0.m
    public void j(s sVar) {
        super.j(sVar);
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f10721d1.get(i8).j(sVar);
        }
    }

    /* renamed from: j0 */
    public q Q(m.f fVar) {
        return (q) super.Q(fVar);
    }

    @Override // v0.m
    public void k(s sVar) {
        if (H(sVar.f10733b)) {
            Iterator<m> it = this.f10721d1.iterator();
            while (it.hasNext()) {
                m next = it.next();
                if (next.H(sVar.f10733b)) {
                    next.k(sVar);
                    sVar.f10734c.add(next);
                }
            }
        }
    }

    /* renamed from: k0 */
    public q R(View view) {
        for (int i8 = 0; i8 < this.f10721d1.size(); i8++) {
            this.f10721d1.get(i8).R(view);
        }
        return (q) super.R(view);
    }

    /* renamed from: l0 */
    public q V(long j8) {
        ArrayList<m> arrayList;
        super.V(j8);
        if (this.f10693d >= 0 && (arrayList = this.f10721d1) != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f10721d1.get(i8).V(j8);
            }
        }
        return this;
    }

    /* renamed from: m0 */
    public q X(TimeInterpolator timeInterpolator) {
        this.f10725h1 |= 1;
        ArrayList<m> arrayList = this.f10721d1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                this.f10721d1.get(i8).X(timeInterpolator);
            }
        }
        return (q) super.X(timeInterpolator);
    }

    @Override // v0.m
    /* renamed from: n */
    public m clone() {
        q qVar = (q) super.clone();
        qVar.f10721d1 = new ArrayList<>();
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            qVar.g0(this.f10721d1.get(i8).clone());
        }
        return qVar;
    }

    public q n0(int i8) {
        if (i8 == 0) {
            this.f10722e1 = true;
        } else if (i8 == 1) {
            this.f10722e1 = false;
        } else {
            throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i8);
        }
        return this;
    }

    /* renamed from: o0 */
    public q a0(long j8) {
        return (q) super.a0(j8);
    }

    /* INFO: Access modifiers changed from: protected */
    @Override // v0.m
    public void p(ViewGroup viewGroup, t tVar, t tVar2, ArrayList<s> arrayList, ArrayList<s> arrayList2) {
        long z7 = z();
        int size = this.f10721d1.size();
        for (int i8 = 0; i8 < size; i8++) {
            m mVar = this.f10721d1.get(i8);
            if (z7 > 0 && (this.f10722e1 || i8 == 0)) {
                long z8 = mVar.z();
                if (z8 > 0) {
                    mVar.a0(z8 + z7);
                } else {
                    mVar.a0(z7);
                }
            }
            mVar.p(viewGroup, tVar, tVar2, arrayList, arrayList2);
        }
    }
}
