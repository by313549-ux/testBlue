package d3;

import f3.e;
import f3.j;
import f3.o;

/* loaded from: classes.dex */
public final class a {
    public static final <T> Class<T> a(j3.a<T> aVar) {
        j.d(aVar, "$this$javaObjectType");
        Class<T> cls = (Class<T>) ((e) aVar).b();
        if (!cls.isPrimitive()) {
            return cls;
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return name.equals("double") ? Double.class : cls;
            case 104431:
                return name.equals("int") ? Integer.class : cls;
            case 3039496:
                return name.equals("byte") ? Byte.class : cls;
            case 3052374:
                return name.equals("char") ? Character.class : cls;
            case 3327612:
                return name.equals("long") ? Long.class : cls;
            case 3625364:
                return name.equals("void") ? Void.class : cls;
            case 64711720:
                return name.equals("boolean") ? Boolean.class : cls;
            case 97526364:
                return name.equals("float") ? Float.class : cls;
            case 109413500:
                return name.equals("short") ? Short.class : cls;
            default:
                return cls;
        }
    }

    public static final <T> j3.a<T> b(Class<T> cls) {
        j.d(cls, "$this$kotlin");
        return o.a(cls);
    }
}
