package s5;

import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;
import v6.i;

/* loaded from: classes.dex */
public class c extends BasicPermission {

    /* renamed from: a  reason: collision with root package name */
    private final String f9962a;

    /* renamed from: c  reason: collision with root package name */
    private final int f9963c;

    public c(String str, String str2) {
        super(str, str2);
        this.f9962a = str2;
        this.f9963c = a(str2);
    }

    private int a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(i.f(str), " ,");
        int i8 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals("threadlocalecimplicitlyca")) {
                i8 |= 1;
            } else if (nextToken.equals("ecimplicitlyca")) {
                i8 |= 2;
            } else if (nextToken.equals("threadlocaldhdefaultparams")) {
                i8 |= 4;
            } else if (nextToken.equals("dhdefaultparams")) {
                i8 |= 8;
            } else if (nextToken.equals("acceptableeccurves")) {
                i8 |= 16;
            } else if (nextToken.equals("additionalecparameters")) {
                i8 |= 32;
            } else if (nextToken.equals("all")) {
                i8 |= 63;
            }
        }
        if (i8 != 0) {
            return i8;
        }
        throw new IllegalArgumentException("unknown permissions passed to mask");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f9963c == cVar.f9963c && getName().equals(cVar.getName());
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        return this.f9962a;
    }

    public int hashCode() {
        return getName().hashCode() + this.f9963c;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof c) || !getName().equals(permission.getName())) {
            return false;
        }
        int i8 = this.f9963c;
        int i9 = ((c) permission).f9963c;
        return (i8 & i9) == i9;
    }
}
