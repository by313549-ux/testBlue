package no.nordicsemi.android.support.v18.scanner;

import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

/* loaded from: classes.dex */
final class m {

    /* renamed from: a  reason: collision with root package name */
    private static final ParcelUuid f8788a = ParcelUuid.fromString("00000000-0000-1000-8000-00805F9B34FB");

    /* INFO: Access modifiers changed from: package-private */
    public static ParcelUuid a(byte[] bArr) {
        long j8;
        if (bArr != null) {
            int length = bArr.length;
            if (length != 2 && length != 4 && length != 16) {
                throw new IllegalArgumentException("uuidBytes length invalid - " + length);
            } else if (length == 16) {
                ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                return new ParcelUuid(new UUID(order.getLong(8), order.getLong(0)));
            } else {
                if (length == 2) {
                    j8 = (bArr[0] & 255) + ((bArr[1] & 255) << 8);
                } else {
                    j8 = ((bArr[3] & 255) << 24) + (bArr[0] & 255) + ((bArr[1] & 255) << 8) + ((bArr[2] & 255) << 16);
                }
                ParcelUuid parcelUuid = f8788a;
                return new ParcelUuid(new UUID(parcelUuid.getUuid().getMostSignificantBits() + (j8 << 32), parcelUuid.getUuid().getLeastSignificantBits()));
            }
        } else {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
    }
}
