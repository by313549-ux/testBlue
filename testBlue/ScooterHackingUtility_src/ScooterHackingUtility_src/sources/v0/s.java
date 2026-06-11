package v0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class s {

    /* renamed from: b  reason: collision with root package name */
    public View f10733b;

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f10732a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<m> f10734c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public s(View view) {
        this.f10733b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f10733b == sVar.f10733b && this.f10732a.equals(sVar.f10732a);
    }

    public int hashCode() {
        return (this.f10733b.hashCode() * 31) + this.f10732a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f10733b + "\n") + "    values:";
        for (String str2 : this.f10732a.keySet()) {
            str = str + "    " + str2 + ": " + this.f10732a.get(str2) + "\n";
        }
        return str;
    }
}
