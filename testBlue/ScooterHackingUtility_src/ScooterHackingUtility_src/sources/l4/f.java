package l4;

import java.util.Vector;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final Vector f7607a = new Vector();

    public void a(e eVar) {
        this.f7607a.addElement(eVar);
    }

    public e b(int i8) {
        return (e) this.f7607a.elementAt(i8);
    }

    public int c() {
        return this.f7607a.size();
    }
}
