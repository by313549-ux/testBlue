package androidx.media;

import java.util.Arrays;

/* loaded from: classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a  reason: collision with root package name */
    int f2766a = 0;

    /* renamed from: b  reason: collision with root package name */
    int f2767b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f2768c = 0;

    /* renamed from: d  reason: collision with root package name */
    int f2769d = -1;

    public int a() {
        return this.f2767b;
    }

    public int b() {
        int i8 = this.f2768c;
        int c8 = c();
        if (c8 == 6) {
            i8 |= 4;
        } else if (c8 == 7) {
            i8 |= 1;
        }
        return i8 & 273;
    }

    public int c() {
        int i8 = this.f2769d;
        return i8 != -1 ? i8 : AudioAttributesCompat.a(false, this.f2768c, this.f2766a);
    }

    public int d() {
        return this.f2766a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f2767b == audioAttributesImplBase.a() && this.f2768c == audioAttributesImplBase.b() && this.f2766a == audioAttributesImplBase.d() && this.f2769d == audioAttributesImplBase.f2769d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2767b), Integer.valueOf(this.f2768c), Integer.valueOf(this.f2766a), Integer.valueOf(this.f2769d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f2769d != -1) {
            sb.append(" stream=");
            sb.append(this.f2769d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f2766a));
        sb.append(" content=");
        sb.append(this.f2767b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f2768c).toUpperCase());
        return sb.toString();
    }
}
