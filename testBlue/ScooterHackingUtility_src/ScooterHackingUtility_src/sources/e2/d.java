package e2;

import java.util.Date;

/* loaded from: classes.dex */
public abstract class d<T extends Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final d<Date> f6302b = new a(Date.class);

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f6303a;

    /* loaded from: classes.dex */
    class a extends d<Date> {
        a(Class cls) {
            super(cls);
        }
    }

    /* INFO: Access modifiers changed from: protected */
    public d(Class<T> cls) {
        this.f6303a = cls;
    }
}
