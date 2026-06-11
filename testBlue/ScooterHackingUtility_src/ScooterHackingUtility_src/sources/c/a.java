package c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public abstract class a<I, O> {

    /* renamed from: c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0057a<T> {
        @SuppressLint({"UnknownNullness"})

        /* renamed from: a  reason: collision with root package name */
        private final T f3972a;

        public C0057a(@SuppressLint({"UnknownNullness"}) T t8) {
            this.f3972a = t8;
        }

        @SuppressLint({"UnknownNullness"})
        public T a() {
            return this.f3972a;
        }
    }

    public abstract Intent a(Context context, @SuppressLint({"UnknownNullness"}) I i8);

    public C0057a<O> b(Context context, @SuppressLint({"UnknownNullness"}) I i8) {
        return null;
    }

    @SuppressLint({"UnknownNullness"})
    public abstract O c(int i8, Intent intent);
}
