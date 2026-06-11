package androidx.coordinatorlayout.widget;

import e0.e;
import e0.f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import n.g;

/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final e<ArrayList<T>> f1853a = new f(10);

    /* renamed from: b  reason: collision with root package name */
    private final g<T, ArrayList<T>> f1854b = new g<>();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<T> f1855c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<T> f1856d = new HashSet<>();

    private void e(T t8, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t8)) {
            if (!hashSet.contains(t8)) {
                hashSet.add(t8);
                ArrayList<T> arrayList2 = this.f1854b.get(t8);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        e(arrayList2.get(i8), arrayList, hashSet);
                    }
                }
                hashSet.remove(t8);
                arrayList.add(t8);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    private ArrayList<T> f() {
        ArrayList<T> b8 = this.f1853a.b();
        return b8 == null ? new ArrayList<>() : b8;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f1853a.a(arrayList);
    }

    public void a(T t8, T t9) {
        if (!this.f1854b.containsKey(t8) || !this.f1854b.containsKey(t9)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f1854b.get(t8);
        if (arrayList == null) {
            arrayList = f();
            this.f1854b.put(t8, arrayList);
        }
        arrayList.add(t9);
    }

    public void b(T t8) {
        if (!this.f1854b.containsKey(t8)) {
            this.f1854b.put(t8, null);
        }
    }

    public void c() {
        int size = this.f1854b.size();
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList<T> m8 = this.f1854b.m(i8);
            if (m8 != null) {
                k(m8);
            }
        }
        this.f1854b.clear();
    }

    public boolean d(T t8) {
        return this.f1854b.containsKey(t8);
    }

    public List g(T t8) {
        return this.f1854b.get(t8);
    }

    public List<T> h(T t8) {
        int size = this.f1854b.size();
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList<T> m8 = this.f1854b.m(i8);
            if (m8 != null && m8.contains(t8)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f1854b.i(i8));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.f1855c.clear();
        this.f1856d.clear();
        int size = this.f1854b.size();
        for (int i8 = 0; i8 < size; i8++) {
            e(this.f1854b.i(i8), this.f1855c, this.f1856d);
        }
        return this.f1855c;
    }

    public boolean j(T t8) {
        int size = this.f1854b.size();
        for (int i8 = 0; i8 < size; i8++) {
            ArrayList<T> m8 = this.f1854b.m(i8);
            if (m8 != null && m8.contains(t8)) {
                return true;
            }
        }
        return false;
    }
}
