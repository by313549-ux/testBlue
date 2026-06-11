package d7;

import f3.h;
import f3.j;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private boolean f5867a;

    /* renamed from: b  reason: collision with root package name */
    private l f5868b;

    public i() {
        this(false, null, 3, null);
    }

    public i(boolean z7, l lVar) {
        this.f5867a = z7;
    }

    public /* synthetic */ i(boolean z7, l lVar, int i8, h hVar) {
        this((i8 & 1) != 0 ? false : z7, (i8 & 2) != 0 ? null : lVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f5867a == iVar.f5867a && j.a(this.f5868b, iVar.f5868b);
    }

    public int hashCode() {
        boolean z7 = this.f5867a;
        if (z7) {
            z7 = true;
        }
        int i8 = z7 ? 1 : 0;
        int i9 = z7 ? 1 : 0;
        int i10 = z7 ? 1 : 0;
        return (i8 * 31) + 0;
    }

    public String toString() {
        return "FeatureExtra(isChanged=" + this.f5867a + ", scooterMessage=" + this.f5868b + ')';
    }
}
