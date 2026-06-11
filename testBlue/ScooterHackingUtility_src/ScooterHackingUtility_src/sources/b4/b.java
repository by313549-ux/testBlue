package b4;

import f3.h;

/* loaded from: classes.dex */
public enum b {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);
    
    public static final a Q = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final int f3655a;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(h hVar) {
            this();
        }

        public final b a(int i8) {
            b[] values;
            for (b bVar : b.values()) {
                if (bVar.a() == i8) {
                    return bVar;
                }
            }
            return null;
        }
    }

    b(int i8) {
        this.f3655a = i8;
    }

    public final int a() {
        return this.f3655a;
    }
}
