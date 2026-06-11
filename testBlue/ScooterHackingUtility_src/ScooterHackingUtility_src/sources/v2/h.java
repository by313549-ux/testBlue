package v2;

import e3.l;
import f3.d;
import f3.j;
import i3.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import k3.e;
import k3.i;

/* loaded from: classes.dex */
public class h extends g {

    /* loaded from: classes.dex */
    public static final class a implements e<Byte> {

        /* renamed from: a */
        final /* synthetic */ byte[] f10775a;

        public a(byte[] bArr) {
            this.f10775a = bArr;
        }

        @Override // k3.e
        public Iterator<Byte> iterator() {
            return d.a(this.f10775a);
        }
    }

    public static <T> List<T> A(T[] tArr, Comparator<? super T> comparator) {
        List<T> b8;
        j.d(tArr, "$this$sortedWith");
        j.d(comparator, "comparator");
        b8 = g.b(z(tArr, comparator));
        return b8;
    }

    public static List<Byte> B(byte[] bArr, int i8) {
        List<Byte> b8;
        List<Byte> f8;
        j.d(bArr, "$this$take");
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
        } else if (i8 == 0) {
            f8 = n.f();
            return f8;
        } else if (i8 >= bArr.length) {
            return C(bArr);
        } else {
            if (i8 == 1) {
                b8 = m.b(Byte.valueOf(bArr[0]));
                return b8;
            }
            ArrayList arrayList = new ArrayList(i8);
            int i9 = 0;
            for (byte b9 : bArr) {
                arrayList.add(Byte.valueOf(b9));
                i9++;
                if (i9 == i8) {
                    break;
                }
            }
            return arrayList;
        }
    }

    public static final List<Byte> C(byte[] bArr) {
        List<Byte> f8;
        List<Byte> b8;
        j.d(bArr, "$this$toList");
        int length = bArr.length;
        if (length == 0) {
            f8 = n.f();
            return f8;
        } else if (length != 1) {
            return E(bArr);
        } else {
            b8 = m.b(Byte.valueOf(bArr[0]));
            return b8;
        }
    }

    public static <T> List<T> D(T[] tArr) {
        List<T> f8;
        List<T> b8;
        List<T> F;
        j.d(tArr, "$this$toList");
        int length = tArr.length;
        if (length == 0) {
            f8 = n.f();
            return f8;
        } else if (length != 1) {
            F = F(tArr);
            return F;
        } else {
            b8 = m.b(tArr[0]);
            return b8;
        }
    }

    public static final List<Byte> E(byte[] bArr) {
        j.d(bArr, "$this$toMutableList");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b8 : bArr) {
            arrayList.add(Byte.valueOf(b8));
        }
        return arrayList;
    }

    public static <T> List<T> F(T[] tArr) {
        j.d(tArr, "$this$toMutableList");
        return new ArrayList(n.c(tArr));
    }

    public static e<Byte> m(byte[] bArr) {
        e<Byte> c8;
        j.d(bArr, "$this$asSequence");
        if (!(bArr.length == 0)) {
            return new a(bArr);
        }
        c8 = i.c();
        return c8;
    }

    public static final <T> boolean n(T[] tArr, T t8) {
        j.d(tArr, "$this$contains");
        return s(tArr, t8) >= 0;
    }

    public static final <T> List<T> o(T[] tArr) {
        j.d(tArr, "$this$filterNotNull");
        return (List) p(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C p(T[] tArr, C c8) {
        j.d(tArr, "$this$filterNotNullTo");
        j.d(c8, "destination");
        for (T t8 : tArr) {
            if (t8 != null) {
                c8.add(t8);
            }
        }
        return c8;
    }

    public static <T> f q(T[] tArr) {
        int r8;
        j.d(tArr, "$this$indices");
        r8 = r(tArr);
        return new f(0, r8);
    }

    public static <T> int r(T[] tArr) {
        j.d(tArr, "$this$lastIndex");
        return tArr.length - 1;
    }

    public static final <T> int s(T[] tArr, T t8) {
        j.d(tArr, "$this$indexOf");
        int i8 = 0;
        if (t8 == null) {
            int length = tArr.length;
            while (i8 < length) {
                if (tArr[i8] == null) {
                    return i8;
                }
                i8++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i8 < length2) {
            if (j.a(t8, tArr[i8])) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    public static final <A extends Appendable> A t(byte[] bArr, A a8, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l<? super Byte, ? extends CharSequence> lVar) {
        j.d(bArr, "$this$joinTo");
        j.d(a8, "buffer");
        j.d(charSequence, "separator");
        j.d(charSequence2, "prefix");
        j.d(charSequence3, "postfix");
        j.d(charSequence4, "truncated");
        a8.append(charSequence2);
        int i9 = 0;
        for (byte b8 : bArr) {
            i9++;
            if (i9 > 1) {
                a8.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            }
            a8.append(lVar != null ? (CharSequence) lVar.t(Byte.valueOf(b8)) : String.valueOf((int) b8));
        }
        if (i8 >= 0 && i9 > i8) {
            a8.append(charSequence4);
        }
        a8.append(charSequence3);
        return a8;
    }

    public static final String u(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l<? super Byte, ? extends CharSequence> lVar) {
        j.d(bArr, "$this$joinToString");
        j.d(charSequence, "separator");
        j.d(charSequence2, "prefix");
        j.d(charSequence3, "postfix");
        j.d(charSequence4, "truncated");
        String sb = ((StringBuilder) t(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, lVar)).toString();
        j.c(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    public static /* synthetic */ String v(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l lVar, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i9 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i9 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i10 = (i9 & 8) != 0 ? -1 : i8;
        if ((i9 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i9 & 32) != 0) {
            lVar = null;
        }
        return u(bArr, charSequence, charSequence6, charSequence5, i10, charSequence4, lVar);
    }

    public static char w(char[] cArr) {
        j.d(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static <T> T x(T[] tArr) {
        j.d(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static byte[] y(byte[] bArr, f fVar) {
        byte[] g8;
        j.d(bArr, "$this$sliceArray");
        j.d(fVar, "indices");
        if (fVar.isEmpty()) {
            return new byte[0];
        }
        g8 = g.g(bArr, fVar.g().intValue(), fVar.f().intValue() + 1);
        return g8;
    }

    public static final <T> T[] z(T[] tArr, Comparator<? super T> comparator) {
        j.d(tArr, "$this$sortedArrayWith");
        j.d(comparator, "comparator");
        if (tArr.length == 0) {
            return tArr;
        }
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length);
        j.c(tArr2, "java.util.Arrays.copyOf(this, size)");
        g.l(tArr2, comparator);
        return tArr2;
    }
}
