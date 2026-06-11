package i4;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    final Method f7071a;

    /* renamed from: b  reason: collision with root package name */
    final ThreadMode f7072b;

    /* renamed from: c  reason: collision with root package name */
    final Class<?> f7073c;

    /* renamed from: d  reason: collision with root package name */
    final int f7074d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f7075e;

    /* renamed from: f  reason: collision with root package name */
    String f7076f;

    public o(Method method, Class<?> cls, ThreadMode threadMode, int i8, boolean z7) {
        this.f7071a = method;
        this.f7072b = threadMode;
        this.f7073c = cls;
        this.f7074d = i8;
        this.f7075e = z7;
    }

    private synchronized void a() {
        if (this.f7076f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f7071a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f7071a.getName());
            sb.append('(');
            sb.append(this.f7073c.getName());
            this.f7076f = sb.toString();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        a();
        o oVar = (o) obj;
        oVar.a();
        return this.f7076f.equals(oVar.f7076f);
    }

    public int hashCode() {
        return this.f7071a.hashCode();
    }
}
