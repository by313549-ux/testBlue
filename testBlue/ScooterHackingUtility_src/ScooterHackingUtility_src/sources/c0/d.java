package c0;

import android.util.Base64;
import e0.h;
import java.util.List;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final String f3982a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3983b;

    /* renamed from: c  reason: collision with root package name */
    private final String f3984c;

    /* renamed from: d  reason: collision with root package name */
    private final List<List<byte[]>> f3985d;

    /* renamed from: e  reason: collision with root package name */
    private final int f3986e = 0;

    /* renamed from: f  reason: collision with root package name */
    private final String f3987f;

    public d(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f3982a = (String) h.g(str);
        this.f3983b = (String) h.g(str2);
        this.f3984c = (String) h.g(str3);
        this.f3985d = (List) h.g(list);
        this.f3987f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List<List<byte[]>> b() {
        return this.f3985d;
    }

    public int c() {
        return this.f3986e;
    }

    /* INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.f3987f;
    }

    public String e() {
        return this.f3982a;
    }

    public String f() {
        return this.f3983b;
    }

    public String g() {
        return this.f3984c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f3982a + ", mProviderPackage: " + this.f3983b + ", mQuery: " + this.f3984c + ", mCertificates:");
        for (int i8 = 0; i8 < this.f3985d.size(); i8++) {
            sb.append(" [");
            List<byte[]> list = this.f3985d.get(i8);
            for (int i9 = 0; i9 < list.size(); i9++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list.get(i9), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f3986e);
        return sb.toString();
    }
}
