package x5;

import java.security.Permission;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.spec.DHParameterSpec;
import s5.c;
import y5.e;

/* loaded from: classes.dex */
class b implements s5.b {

    /* renamed from: g  reason: collision with root package name */
    private static Permission f11126g = new c("SC", "threadLocalEcImplicitlyCa");

    /* renamed from: h  reason: collision with root package name */
    private static Permission f11127h = new c("SC", "ecImplicitlyCa");

    /* renamed from: i  reason: collision with root package name */
    private static Permission f11128i = new c("SC", "threadLocalDhDefaultParams");

    /* renamed from: j  reason: collision with root package name */
    private static Permission f11129j = new c("SC", "DhDefaultParams");

    /* renamed from: k  reason: collision with root package name */
    private static Permission f11130k = new c("SC", "acceptableEcCurves");

    /* renamed from: l  reason: collision with root package name */
    private static Permission f11131l = new c("SC", "additionalEcParameters");

    /* renamed from: c  reason: collision with root package name */
    private volatile e f11134c;

    /* renamed from: d  reason: collision with root package name */
    private volatile Object f11135d;

    /* renamed from: a  reason: collision with root package name */
    private ThreadLocal f11132a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    private ThreadLocal f11133b = new ThreadLocal();

    /* renamed from: e  reason: collision with root package name */
    private volatile Set f11136e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    private volatile Map f11137f = new HashMap();

    @Override // s5.b
    public Set a() {
        return Collections.unmodifiableSet(this.f11136e);
    }

    @Override // s5.b
    public e b() {
        e eVar = (e) this.f11132a.get();
        return eVar != null ? eVar : this.f11134c;
    }

    @Override // s5.b
    public Map c() {
        return Collections.unmodifiableMap(this.f11137f);
    }

    @Override // s5.b
    public DHParameterSpec d(int i8) {
        Object obj = this.f11133b.get();
        if (obj == null) {
            obj = this.f11135d;
        }
        if (obj instanceof DHParameterSpec) {
            DHParameterSpec dHParameterSpec = (DHParameterSpec) obj;
            if (dHParameterSpec.getP().bitLength() == i8) {
                return dHParameterSpec;
            }
            return null;
        } else if (!(obj instanceof DHParameterSpec[])) {
            return null;
        } else {
            DHParameterSpec[] dHParameterSpecArr = (DHParameterSpec[]) obj;
            for (int i9 = 0; i9 != dHParameterSpecArr.length; i9++) {
                if (dHParameterSpecArr[i9].getP().bitLength() == i8) {
                    return dHParameterSpecArr[i9];
                }
            }
            return null;
        }
    }
}
