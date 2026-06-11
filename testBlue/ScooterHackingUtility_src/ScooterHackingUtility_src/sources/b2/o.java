package b2;

import d2.a;
import d2.g;
import java.math.BigInteger;

/* loaded from: classes.dex */
public final class o extends j {

    /* renamed from: a  reason: collision with root package name */
    private final Object f3631a;

    public o(Boolean bool) {
        this.f3631a = a.b(bool);
    }

    public o(Number number) {
        this.f3631a = a.b(number);
    }

    public o(String str) {
        this.f3631a = a.b(str);
    }

    private static boolean o(o oVar) {
        Object obj = oVar.f3631a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f3631a == null) {
            return oVar.f3631a == null;
        }
        if (o(this) && o(oVar)) {
            return l().longValue() == oVar.l().longValue();
        }
        Object obj2 = this.f3631a;
        if (!(obj2 instanceof Number) || !(oVar.f3631a instanceof Number)) {
            return obj2.equals(oVar.f3631a);
        }
        double doubleValue = l().doubleValue();
        double doubleValue2 = oVar.l().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public boolean h() {
        return n() ? ((Boolean) this.f3631a).booleanValue() : Boolean.parseBoolean(m());
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f3631a == null) {
            return 31;
        }
        if (o(this)) {
            doubleToLongBits = l().longValue();
        } else {
            Object obj = this.f3631a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(l().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public double i() {
        return p() ? l().doubleValue() : Double.parseDouble(m());
    }

    public int j() {
        return p() ? l().intValue() : Integer.parseInt(m());
    }

    public long k() {
        return p() ? l().longValue() : Long.parseLong(m());
    }

    public Number l() {
        Object obj = this.f3631a;
        return obj instanceof String ? new g((String) obj) : (Number) obj;
    }

    public String m() {
        return p() ? l().toString() : n() ? ((Boolean) this.f3631a).toString() : (String) this.f3631a;
    }

    public boolean n() {
        return this.f3631a instanceof Boolean;
    }

    public boolean p() {
        return this.f3631a instanceof Number;
    }

    public boolean q() {
        return this.f3631a instanceof String;
    }
}
