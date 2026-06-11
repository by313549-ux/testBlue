package kotlinx.coroutines.internal;

import java.util.List;
import m3.v1;

/* loaded from: classes.dex */
public interface MainDispatcherFactory {
    v1 createDispatcher(List<? extends MainDispatcherFactory> list);

    int getLoadPriority();

    String hintOnError();
}
