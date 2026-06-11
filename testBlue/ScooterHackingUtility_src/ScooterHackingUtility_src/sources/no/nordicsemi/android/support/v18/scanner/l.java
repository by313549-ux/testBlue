package no.nordicsemi.android.support.v18.scanner;

import android.util.SparseArray;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
class l {
    /* INFO: Access modifiers changed from: package-private */
    public static String a(SparseArray<byte[]> sparseArray) {
        if (sparseArray == null) {
            return "null";
        }
        if (sparseArray.size() == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        for (int i8 = 0; i8 < sparseArray.size(); i8++) {
            sb.append(sparseArray.keyAt(i8));
            sb.append("=");
            sb.append(Arrays.toString(sparseArray.valueAt(i8)));
        }
        sb.append('}');
        return sb.toString();
    }

    /* INFO: Access modifiers changed from: package-private */
    public static <T> String b(Map<T, byte[]> map) {
        if (map == null) {
            return "null";
        }
        if (map.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        Iterator<Map.Entry<T, byte[]>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            T key = it.next().getKey();
            sb.append(key);
            sb.append("=");
            sb.append(Arrays.toString(map.get(key)));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
