package androidx.core.app;

import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    CharSequence f1943a;

    /* renamed from: b  reason: collision with root package name */
    IconCompat f1944b;

    /* renamed from: c  reason: collision with root package name */
    String f1945c;

    /* renamed from: d  reason: collision with root package name */
    String f1946d;

    /* renamed from: e  reason: collision with root package name */
    boolean f1947e;

    /* renamed from: f  reason: collision with root package name */
    boolean f1948f;

    public IconCompat a() {
        return this.f1944b;
    }

    public String b() {
        return this.f1946d;
    }

    public CharSequence c() {
        return this.f1943a;
    }

    public String d() {
        return this.f1945c;
    }

    public boolean e() {
        return this.f1947e;
    }

    public boolean f() {
        return this.f1948f;
    }

    public String g() {
        String str = this.f1945c;
        if (str != null) {
            return str;
        }
        if (this.f1943a == null) {
            return "";
        }
        return "name:" + ((Object) this.f1943a);
    }

    public Person h() {
        return new Person.Builder().setName(c()).setIcon(a() != null ? a().n() : null).setUri(d()).setKey(b()).setBot(e()).setImportant(f()).build();
    }
}
