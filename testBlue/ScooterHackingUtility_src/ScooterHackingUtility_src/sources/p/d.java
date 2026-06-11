package p;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    private a f9299a;

    /* renamed from: b  reason: collision with root package name */
    private String f9300b;

    /* renamed from: c  reason: collision with root package name */
    private int f9301c = 0;

    /* renamed from: d  reason: collision with root package name */
    private String f9302d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f9303e = 0;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<b> f9304f = new ArrayList<>();

    /* loaded from: classes.dex */
    static class a {
        public double a(float f8) {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        int f9305a;

        /* renamed from: b  reason: collision with root package name */
        float f9306b;
    }

    public float a(float f8) {
        return (float) this.f9299a.a(f8);
    }

    public String toString() {
        String str = this.f9300b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        Iterator<b> it = this.f9304f.iterator();
        while (it.hasNext()) {
            b next = it.next();
            str = str + "[" + next.f9305a + " , " + decimalFormat.format(next.f9306b) + "] ";
        }
        return str;
    }
}
