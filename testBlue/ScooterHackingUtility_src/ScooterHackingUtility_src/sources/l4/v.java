package l4;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;
import v6.a;

/* loaded from: classes.dex */
public abstract class v extends s implements Iterable {

    /* renamed from: a  reason: collision with root package name */
    private Vector f7670a;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7671c;

    /* INFO: Access modifiers changed from: protected */
    public v() {
        this.f7670a = new Vector();
        this.f7671c = false;
    }

    /* INFO: Access modifiers changed from: protected */
    public v(e eVar) {
        Vector vector = new Vector();
        this.f7670a = vector;
        this.f7671c = false;
        vector.addElement(eVar);
    }

    /* INFO: Access modifiers changed from: protected */
    public v(f fVar, boolean z7) {
        this.f7670a = new Vector();
        this.f7671c = false;
        for (int i8 = 0; i8 != fVar.c(); i8++) {
            this.f7670a.addElement(fVar.b(i8));
        }
        if (z7) {
            s();
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public v(e[] eVarArr, boolean z7) {
        this.f7670a = new Vector();
        this.f7671c = false;
        for (int i8 = 0; i8 != eVarArr.length; i8++) {
            this.f7670a.addElement(eVarArr[i8]);
        }
        if (z7) {
            s();
        }
    }

    private byte[] m(e eVar) {
        try {
            return eVar.c().e("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static v n(x xVar, boolean z7) {
        if (z7) {
            if (xVar.p()) {
                return (v) xVar.n();
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        } else if (xVar.p()) {
            return xVar instanceof i0 ? new g0(xVar.n()) : new n1(xVar.n());
        } else {
            if (xVar.n() instanceof v) {
                return (v) xVar.n();
            }
            if (xVar.n() instanceof t) {
                t tVar = (t) xVar.n();
                return xVar instanceof i0 ? new g0(tVar.q()) : new n1(tVar.q());
            }
            throw new IllegalArgumentException("unknown object in getInstance: " + xVar.getClass().getName());
        }
    }

    private e o(Enumeration enumeration) {
        e eVar = (e) enumeration.nextElement();
        return eVar == null ? u0.f7666a : eVar;
    }

    private boolean r(byte[] bArr, byte[] bArr2) {
        int min = Math.min(bArr.length, bArr2.length);
        for (int i8 = 0; i8 != min; i8++) {
            if (bArr[i8] != bArr2[i8]) {
                return (bArr[i8] & 255) < (bArr2[i8] & 255);
            }
        }
        return min == bArr.length;
    }

    @Override // l4.s
    boolean f(s sVar) {
        if (!(sVar instanceof v)) {
            return false;
        }
        v vVar = (v) sVar;
        if (size() != vVar.size()) {
            return false;
        }
        Enumeration q8 = q();
        Enumeration q9 = vVar.q();
        while (q8.hasMoreElements()) {
            e o8 = o(q8);
            e o9 = o(q9);
            s c8 = o8.c();
            s c9 = o9.c();
            if (c8 != c9 && !c8.equals(c9)) {
                return false;
            }
        }
        return true;
    }

    @Override // l4.s, l4.m
    public int hashCode() {
        Enumeration q8 = q();
        int size = size();
        while (q8.hasMoreElements()) {
            size = (size * 17) ^ o(q8).hashCode();
        }
        return size;
    }

    @Override // java.lang.Iterable
    public Iterator<e> iterator() {
        return new a.C0156a(t());
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public boolean j() {
        return true;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s k() {
        if (this.f7671c) {
            c1 c1Var = new c1();
            c1Var.f7670a = this.f7670a;
            return c1Var;
        }
        Vector vector = new Vector();
        for (int i8 = 0; i8 != this.f7670a.size(); i8++) {
            vector.addElement(this.f7670a.elementAt(i8));
        }
        c1 c1Var2 = new c1();
        c1Var2.f7670a = vector;
        c1Var2.s();
        return c1Var2;
    }

    /* INFO: Access modifiers changed from: package-private */
    @Override // l4.s
    public s l() {
        n1 n1Var = new n1();
        n1Var.f7670a = this.f7670a;
        return n1Var;
    }

    public e p(int i8) {
        return (e) this.f7670a.elementAt(i8);
    }

    public Enumeration q() {
        return this.f7670a.elements();
    }

    protected void s() {
        if (!this.f7671c) {
            this.f7671c = true;
            if (this.f7670a.size() > 1) {
                int size = this.f7670a.size() - 1;
                boolean z7 = true;
                while (z7) {
                    int i8 = 0;
                    byte[] m8 = m((e) this.f7670a.elementAt(0));
                    z7 = false;
                    int i9 = 0;
                    while (i9 != size) {
                        int i10 = i9 + 1;
                        byte[] m9 = m((e) this.f7670a.elementAt(i10));
                        if (r(m8, m9)) {
                            m8 = m9;
                        } else {
                            Object elementAt = this.f7670a.elementAt(i9);
                            Vector vector = this.f7670a;
                            vector.setElementAt(vector.elementAt(i10), i9);
                            this.f7670a.setElementAt(elementAt, i10);
                            i8 = i9;
                            z7 = true;
                        }
                        i9 = i10;
                    }
                    size = i8;
                }
            }
        }
    }

    public int size() {
        return this.f7670a.size();
    }

    public e[] t() {
        e[] eVarArr = new e[size()];
        for (int i8 = 0; i8 != size(); i8++) {
            eVarArr[i8] = p(i8);
        }
        return eVarArr;
    }

    public String toString() {
        return this.f7670a.toString();
    }
}
