package l4;

/* loaded from: classes.dex */
public class v1 {

    /* renamed from: a  reason: collision with root package name */
    private String f7673a;

    /* renamed from: b  reason: collision with root package name */
    private int f7674b = 0;

    public v1(String str) {
        this.f7673a = str;
    }

    public boolean a() {
        return this.f7674b != -1;
    }

    public String b() {
        int i8 = this.f7674b;
        if (i8 == -1) {
            return null;
        }
        int indexOf = this.f7673a.indexOf(46, i8);
        if (indexOf == -1) {
            String substring = this.f7673a.substring(this.f7674b);
            this.f7674b = -1;
            return substring;
        }
        String substring2 = this.f7673a.substring(this.f7674b, indexOf);
        this.f7674b = indexOf + 1;
        return substring2;
    }
}
