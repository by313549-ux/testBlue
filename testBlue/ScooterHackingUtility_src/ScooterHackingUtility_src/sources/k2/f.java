package k2;

import android.graphics.Canvas;
import com.jjoe64.graphview.GraphView;
import java.util.Iterator;
import k2.c;

/* loaded from: classes.dex */
public interface f<E extends c> {
    double a();

    double b();

    void c(GraphView graphView, Canvas canvas, boolean z7);

    void d(GraphView graphView);

    int e();

    Iterator<E> f(double d8, double d9);

    double g();

    String getTitle();

    void h(float f8, float f9);

    double i();

    boolean isEmpty();
}
