package k3;

import e3.l;
import f3.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import l3.h;
import v2.n;

/* INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k extends j {

    /* loaded from: classes.dex */
    public static final class a implements Iterable<T>, g3.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f7356a;

        public a(e eVar) {
            this.f7356a = eVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f7356a.iterator();
        }
    }

    public static <T> Iterable<T> d(e<? extends T> eVar) {
        j.d(eVar, "$this$asIterable");
        return new a(eVar);
    }

    /* WARN: Multi-variable type inference failed */
    public static <T> e<T> e(e<? extends T> eVar, int i8) {
        j.d(eVar, "$this$drop");
        if (i8 >= 0) {
            return i8 == 0 ? eVar : eVar instanceof c ? ((c) eVar).a(i8) : new b(eVar, i8);
        }
        throw new IllegalArgumentException(("Requested element count " + i8 + " is less than zero.").toString());
    }

    public static final <T, A extends Appendable> A f(e<? extends T> eVar, A a8, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l<? super T, ? extends CharSequence> lVar) {
        j.d(eVar, "$this$joinTo");
        j.d(a8, "buffer");
        j.d(charSequence, "separator");
        j.d(charSequence2, "prefix");
        j.d(charSequence3, "postfix");
        j.d(charSequence4, "truncated");
        a8.append(charSequence2);
        int i9 = 0;
        for (Object obj : eVar) {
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

    public static final <T> String g(e<? extends T> eVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l<? super T, ? extends CharSequence> lVar) {
        j.d(eVar, "$this$joinToString");
        j.d(charSequence, "separator");
        j.d(charSequence2, "prefix");
        j.d(charSequence3, "postfix");
        j.d(charSequence4, "truncated");
        String sb = ((StringBuilder) f(eVar, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, lVar)).toString();
        j.c(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    public static /* synthetic */ String h(e eVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, l lVar, int i9, Object obj) {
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
        return g(eVar, charSequence, charSequence6, charSequence5, i10, charSequence4, lVar);
    }

    public static <T, R> e<R> i(e<? extends T> eVar, l<? super T, ? extends R> lVar) {
        j.d(eVar, "$this$map");
        j.d(lVar, "transform");
        return new l(eVar, lVar);
    }

    public static final <T, C extends Collection<? super T>> C j(e<? extends T> eVar, C c8) {
        j.d(eVar, "$this$toCollection");
        j.d(c8, "destination");
        Iterator<? extends T> it = eVar.iterator();
        while (it.hasNext()) {
            c8.add(it.next());
        }
        return c8;
    }

    public static <T> List<T> k(e<? extends T> eVar) {
        List<T> k8;
        j.d(eVar, "$this$toList");
        k8 = n.k(l(eVar));
        return k8;
    }

    public static final <T> List<T> l(e<? extends T> eVar) {
        j.d(eVar, "$this$toMutableList");
        return (List) j(eVar, new ArrayList());
    }
}
