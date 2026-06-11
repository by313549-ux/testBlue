package v2;

import e3.l;
import f3.j;
import f3.k;
import h3.c;
import i3.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import k3.e;
import l3.h;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class v extends u {

    /* loaded from: classes.dex */
    public static final class a implements e<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Iterable f10776a;

        public a(Iterable iterable) {
            this.f10776a = iterable;
        }

        @Override // k3.e
        public Iterator<T> iterator() {
            return this.f10776a.iterator();
        }
    }

    /* INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class b extends k implements l<Integer, T> {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f10777c;

        /* WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i8) {
            super(1);
            this.f10777c = i8;
        }

        public final T a(int i8) {
            throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f10777c + '.');
        }

        @Override // e3.l
        public /* bridge */ /* synthetic */ Object t(Integer num) {
            return a(num.intValue());
        }
    }

    public static final <T> String A(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l<? super T, ? extends CharSequence> lVar) {
        j.d(iterable, "$this$joinToString");
        j.d(charSequence, "separator");
        j.d(charSequence2, "prefix");
        j.d(charSequence3, "postfix");
        j.d(charSequence4, "truncated");
        String sb = ((StringBuilder) y(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, lVar)).toString();
        j.c(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    public static /* synthetic */ String B(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l lVar, int i9, Object obj) {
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
        return A(iterable, charSequence, charSequence6, charSequence5, i10, charSequence4, lVar);
    }

    public static <T> T C(List<? extends T> list) {
        int g8;
        j.d(list, "$this$last");
        if (!list.isEmpty()) {
            g8 = n.g(list);
            return (T) list.get(g8);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> List<T> D(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        List<T> E;
        j.d(iterable, "$this$plus");
        j.d(iterable2, "elements");
        if (iterable instanceof Collection) {
            E = E((Collection) iterable, iterable2);
            return E;
        }
        ArrayList arrayList = new ArrayList();
        s.p(arrayList, iterable);
        s.p(arrayList, iterable2);
        return arrayList;
    }

    public static <T> List<T> E(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        j.d(collection, "$this$plus");
        j.d(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        s.p(arrayList2, iterable);
        return arrayList2;
    }

    public static <T> List<T> F(Collection<? extends T> collection, T t8) {
        j.d(collection, "$this$plus");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t8);
        return arrayList;
    }

    public static <T> T G(Collection<? extends T> collection, c cVar) {
        j.d(collection, "$this$random");
        j.d(cVar, "random");
        if (!collection.isEmpty()) {
            return (T) u(collection, cVar.g(collection.size()));
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T H(Iterable<? extends T> iterable) {
        j.d(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) I((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T t8 = (T) it.next();
            if (!it.hasNext()) {
                return t8;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> T I(List<? extends T> list) {
        j.d(list, "$this$single");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        } else if (size == 1) {
            return (T) list.get(0);
        } else {
            throw new IllegalArgumentException("List has more than one element.");
        }
    }

    public static final <T> List<T> J(Iterable<? extends T> iterable, int i8) {
        List<T> k8;
        List<T> b8;
        List<T> M;
        List<T> f8;
        j.d(iterable, "$this$take");
        int i9 = 0;
        if (!(i8 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
        } else if (i8 == 0) {
            f8 = n.f();
            return f8;
        } else {
            if (iterable instanceof Collection) {
                if (i8 >= ((Collection) iterable).size()) {
                    M = M(iterable);
                    return M;
                } else if (i8 == 1) {
                    b8 = m.b(w(iterable));
                    return b8;
                }
            }
            ArrayList arrayList = new ArrayList(i8);
            Iterator<? extends T> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
                i9++;
                if (i9 == i8) {
                    break;
                }
            }
            k8 = n.k(arrayList);
            return k8;
        }
    }

    public static byte[] K(Collection<Byte> collection) {
        j.d(collection, "$this$toByteArray");
        byte[] bArr = new byte[collection.size()];
        int i8 = 0;
        for (Byte b8 : collection) {
            i8++;
            bArr[i8] = b8.byteValue();
        }
        return bArr;
    }

    public static final <T, C extends Collection<? super T>> C L(Iterable<? extends T> iterable, C c8) {
        j.d(iterable, "$this$toCollection");
        j.d(c8, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c8.add(it.next());
        }
        return c8;
    }

    public static <T> List<T> M(Iterable<? extends T> iterable) {
        List<T> k8;
        List<T> f8;
        List<T> b8;
        List<T> O;
        j.d(iterable, "$this$toList");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                f8 = n.f();
                return f8;
            } else if (size != 1) {
                O = O(collection);
                return O;
            } else {
                b8 = m.b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
                return b8;
            }
        } else {
            k8 = n.k(N(iterable));
            return k8;
        }
    }

    public static final <T> List<T> N(Iterable<? extends T> iterable) {
        List<T> O;
        j.d(iterable, "$this$toMutableList");
        if (!(iterable instanceof Collection)) {
            return (List) L(iterable, new ArrayList());
        }
        O = O((Collection) iterable);
        return O;
    }

    public static <T> List<T> O(Collection<? extends T> collection) {
        j.d(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }

    public static <T> Set<T> P(Iterable<? extends T> iterable) {
        int a8;
        j.d(iterable, "$this$toSet");
        if (!(iterable instanceof Collection)) {
            return h0.c((Set) L(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return h0.b();
        }
        if (size != 1) {
            a8 = d0.a(collection.size());
            return (Set) L(iterable, new LinkedHashSet(a8));
        }
        return g0.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static <T> e<T> s(Iterable<? extends T> iterable) {
        j.d(iterable, "$this$asSequence");
        return new a(iterable);
    }

    public static <T> List<T> t(List<? extends T> list, int i8) {
        int b8;
        j.d(list, "$this$dropLast");
        if (i8 >= 0) {
            b8 = i.b(list.size() - i8, 0);
            return J(list, b8);
        }
        throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
    }

    public static final <T> T u(Iterable<? extends T> iterable, int i8) {
        j.d(iterable, "$this$elementAt");
        return iterable instanceof List ? (T) ((List) iterable).get(i8) : (T) v(iterable, i8, new b(i8));
    }

    public static final <T> T v(Iterable<? extends T> iterable, int i8, l<? super Integer, ? extends T> lVar) {
        int g8;
        j.d(iterable, "$this$elementAtOrElse");
        j.d(lVar, "defaultValue");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (i8 >= 0) {
                g8 = n.g(list);
                if (i8 <= g8) {
                    return (T) list.get(i8);
                }
            }
            return (T) lVar.t(Integer.valueOf(i8));
        }
        if (i8 >= 0) {
            int i9 = 0;
            for (T t8 : iterable) {
                i9++;
                if (i8 == i9) {
                    return t8;
                }
            }
        }
        return (T) lVar.t(Integer.valueOf(i8));
    }

    public static final <T> T w(Iterable<? extends T> iterable) {
        Object x7;
        j.d(iterable, "$this$first");
        if (iterable instanceof List) {
            x7 = x((List) iterable);
            return (T) x7;
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T x(List<? extends T> list) {
        j.d(list, "$this$first");
        if (!list.isEmpty()) {
            return (T) list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final <T, A extends Appendable> A y(Iterable<? extends T> iterable, A a8, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l<? super T, ? extends CharSequence> lVar) {
        j.d(iterable, "$this$joinTo");
        j.d(a8, "buffer");
        j.d(charSequence, "separator");
        j.d(charSequence2, "prefix");
        j.d(charSequence3, "postfix");
        j.d(charSequence4, "truncated");
        a8.append(charSequence2);
        int i9 = 0;
        for (Object obj : iterable) {
            i9++;
            if (i9 > 1) {
                a8.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            }
            h.a(a8, obj, lVar);
        }
        if (i8 >= 0 && i9 > i8) {
            a8.append(charSequence4);
        }
        a8.append(charSequence3);
        return a8;
    }

    public static /* synthetic */ Appendable z(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l lVar, int i9, Object obj) {
        String str = (i9 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i9 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i9 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        return y(iterable, appendable, str, charSequence6, charSequence5, (i9 & 16) != 0 ? -1 : i8, (i9 & 32) != 0 ? "..." : charSequence4, (i9 & 64) != 0 ? null : lVar);
    }
}
