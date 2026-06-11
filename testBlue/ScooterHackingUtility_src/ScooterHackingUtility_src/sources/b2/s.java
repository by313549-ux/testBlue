package b2;

/* WARN: Failed to restore enum class, 'enum' modifier removed */
/* loaded from: classes.dex */
public abstract class s extends Enum<s> {

    /* renamed from: a  reason: collision with root package name */
    public static final s f3632a;

    /* renamed from: c  reason: collision with root package name */
    public static final s f3633c;

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ s[] f3634d;

    /* WARN: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes.dex */
    final class a extends s {
        a(String str, int i8) {
            super(str, i8, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f3632a = aVar;
        s bVar = new s("STRING", 1) { // from class: b2.s.b
        };
        f3633c = bVar;
        f3634d = new s[]{aVar, bVar};
    }

    private s(String str, int i8) {
    }

    /* synthetic */ s(String str, int i8, a aVar) {
        this(str, i8);
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f3634d.clone();
    }
}
