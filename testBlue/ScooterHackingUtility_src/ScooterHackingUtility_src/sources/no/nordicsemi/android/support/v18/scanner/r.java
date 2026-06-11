package no.nordicsemi.android.support.v18.scanner;

import android.os.ParcelUuid;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final int f8816a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ParcelUuid> f8817b;

    /* renamed from: c  reason: collision with root package name */
    private final SparseArray<byte[]> f8818c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<ParcelUuid, byte[]> f8819d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8820e;

    /* renamed from: f  reason: collision with root package name */
    private final String f8821f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f8822g;

    private r(List<ParcelUuid> list, SparseArray<byte[]> sparseArray, Map<ParcelUuid, byte[]> map, int i8, int i9, String str, byte[] bArr) {
        this.f8817b = list;
        this.f8818c = sparseArray;
        this.f8819d = map;
        this.f8821f = str;
        this.f8816a = i8;
        this.f8820e = i9;
        this.f8822g = bArr;
    }

    private static byte[] a(byte[] bArr, int i8, int i9) {
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        return bArr2;
    }

    /* INFO: Access modifiers changed from: package-private */
    public static r g(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i8 = 0;
        ArrayList arrayList = null;
        SparseArray sparseArray = null;
        HashMap hashMap = null;
        String str = null;
        int i9 = -1;
        byte b8 = -2147483648;
        while (i8 < bArr.length) {
            try {
                int i10 = i8 + 1;
                int i11 = bArr[i8] & 255;
                if (i11 == 0) {
                    return new r(arrayList, sparseArray, hashMap, i9, b8, str, bArr);
                }
                int i12 = i11 - 1;
                int i13 = i10 + 1;
                int i14 = bArr[i10] & 255;
                int i15 = 16;
                if (i14 != 22) {
                    if (i14 == 255) {
                        int i16 = ((bArr[i13 + 1] & 255) << 8) + (255 & bArr[i13]);
                        byte[] a8 = a(bArr, i13 + 2, i12 - 2);
                        if (sparseArray == null) {
                            sparseArray = new SparseArray();
                        }
                        sparseArray.put(i16, a8);
                    } else if (!(i14 == 32 || i14 == 33)) {
                        switch (i14) {
                            case 1:
                                i9 = bArr[i13] & 255;
                                continue;
                            case 2:
                            case 3:
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                h(bArr, i13, i12, 2, arrayList);
                                continue;
                            case 4:
                            case 5:
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                h(bArr, i13, i12, 4, arrayList);
                                continue;
                            case 6:
                            case 7:
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                h(bArr, i13, i12, 16, arrayList);
                                continue;
                            case 8:
                            case 9:
                                str = new String(a(bArr, i13, i12));
                                continue;
                            case 10:
                                b8 = bArr[i13];
                                continue;
                            default:
                                continue;
                        }
                    }
                    i8 = i12 + i13;
                }
                if (i14 == 32) {
                    i15 = 4;
                } else if (i14 != 33) {
                    i15 = 2;
                }
                ParcelUuid a9 = m.a(a(bArr, i13, i15));
                byte[] a10 = a(bArr, i13 + i15, i12 - i15);
                if (hashMap == null) {
                    hashMap = new HashMap();
                }
                hashMap.put(a9, a10);
                i8 = i12 + i13;
            } catch (Exception unused) {
                Log.e("ScanRecord", "unable to parse scan record: " + Arrays.toString(bArr));
                return new r(null, null, null, -1, Integer.MIN_VALUE, null, bArr);
            }
        }
        return new r(arrayList, sparseArray, hashMap, i9, b8, str, bArr);
    }

    private static int h(byte[] bArr, int i8, int i9, int i10, List<ParcelUuid> list) {
        while (i9 > 0) {
            list.add(m.a(a(bArr, i8, i10)));
            i9 -= i10;
            i8 += i10;
        }
        return i8;
    }

    public byte[] b() {
        return this.f8822g;
    }

    public String c() {
        return this.f8821f;
    }

    public byte[] d(int i8) {
        SparseArray<byte[]> sparseArray = this.f8818c;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i8);
    }

    public byte[] e(ParcelUuid parcelUuid) {
        Map<ParcelUuid, byte[]> map;
        if (parcelUuid == null || (map = this.f8819d) == null) {
            return null;
        }
        return map.get(parcelUuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f8822g, ((r) obj).f8822g);
    }

    public List<ParcelUuid> f() {
        return this.f8817b;
    }

    public String toString() {
        return "ScanRecord [advertiseFlags=" + this.f8816a + ", serviceUuids=" + this.f8817b + ", manufacturerSpecificData=" + l.a(this.f8818c) + ", serviceData=" + l.b(this.f8819d) + ", txPowerLevel=" + this.f8820e + ", deviceName=" + this.f8821f + "]";
    }
}
