package a1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f8a;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f9c;

    /* renamed from: d  reason: collision with root package name */
    private List<b> f10d;

    /* renamed from: e  reason: collision with root package name */
    private String f11e;

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private String f12a;

        /* renamed from: b  reason: collision with root package name */
        private List<String> f13b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private List<b> f14c = new ArrayList();

        /* renamed from: d  reason: collision with root package name */
        private String f15d = "";

        public b(String str) {
            this.f12a = str;
        }

        public b a(String str) {
            this.f13b.add(str);
            return this;
        }

        public a b() {
            return new a(this.f12a, this.f13b, this.f14c, this.f15d);
        }

        public b c(String str) {
            this.f15d = str;
            return this;
        }
    }

    private a(String str, List<String> list, List<b> list2, String str2) {
        this.f8a = str;
        this.f9c = list;
        this.f10d = list2;
        this.f11e = str2;
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        return this.f8a.compareToIgnoreCase(aVar.f8a);
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f9c) {
            sb.append("\n");
            sb.append(str);
        }
        return sb.toString().replaceFirst("\n", "");
    }

    public List<b> c() {
        return this.f10d;
    }

    public String d() {
        return this.f8a;
    }

    public String e() {
        return this.f11e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f8a.equals(aVar.f8a)) {
            return false;
        }
        for (String str : this.f9c) {
            if (!aVar.f9c.contains(str)) {
                return false;
            }
        }
        for (b bVar : this.f10d) {
            if (!aVar.f10d.contains(bVar)) {
                return false;
            }
        }
        return this.f11e.equals(aVar.f11e);
    }

    public int hashCode() {
        return (((((this.f8a.hashCode() * 31) + this.f9c.hashCode()) * 31) + this.f10d.hashCode()) * 31) + this.f11e.hashCode();
    }
}
