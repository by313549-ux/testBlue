package h4;

import f3.j;
import g4.e;
import g4.h;
import u2.r;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f6869a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* INFO: Access modifiers changed from: private */
    public static final int c(byte[] bArr, int i8) {
        int length = bArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < length) {
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                i11++;
                if (i11 == i8) {
                    return i10;
                }
                if (!(b8 == 10 || b8 == 13)) {
                    if ((b8 >= 0 && 31 >= b8) || (Byte.MAX_VALUE <= b8 && 159 >= b8)) {
                        return -1;
                    }
                }
                if (b8 == 65533) {
                    return -1;
                }
                i10 += b8 < 65536 ? 1 : 2;
                i9++;
                while (i9 < length && bArr[i9] >= 0) {
                    i9++;
                    byte b9 = bArr[i9];
                    i11++;
                    if (i11 == i8) {
                        return i10;
                    }
                    if (!(b9 == 10 || b9 == 13)) {
                        if ((b9 >= 0 && 31 >= b9) || (Byte.MAX_VALUE <= b9 && 159 >= b9)) {
                            return -1;
                        }
                    }
                    if (b9 == 65533) {
                        return -1;
                    }
                    i10 += b9 < 65536 ? 1 : 2;
                }
            } else if ((b8 >> 5) == -2) {
                int i12 = i9 + 1;
                if (length > i12) {
                    byte b10 = bArr[i9];
                    byte b11 = bArr[i12];
                    if ((b11 & 192) == 128) {
                        int i13 = (b11 ^ 3968) ^ (b10 << 6);
                        if (i13 >= 128) {
                            i11++;
                            if (i11 == i8) {
                                return i10;
                            }
                            if (!(i13 == 10 || i13 == 13)) {
                                if ((i13 >= 0 && 31 >= i13) || (127 <= i13 && 159 >= i13)) {
                                    return -1;
                                }
                            }
                            if (i13 == 65533) {
                                return -1;
                            }
                            i10 += i13 < 65536 ? 1 : 2;
                            r rVar = r.f10475a;
                            i9 += 2;
                        } else if (i11 == i8) {
                            return i10;
                        } else {
                            return -1;
                        }
                    } else if (i11 == i8) {
                        return i10;
                    } else {
                        return -1;
                    }
                } else if (i11 == i8) {
                    return i10;
                } else {
                    return -1;
                }
            } else if ((b8 >> 4) == -2) {
                int i14 = i9 + 2;
                if (length > i14) {
                    byte b12 = bArr[i9];
                    byte b13 = bArr[i9 + 1];
                    if ((b13 & 192) == 128) {
                        byte b14 = bArr[i14];
                        if ((b14 & 192) == 128) {
                            int i15 = ((b14 ^ (-123008)) ^ (b13 << 6)) ^ (b12 << 12);
                            if (i15 < 2048) {
                                if (i11 == i8) {
                                    return i10;
                                }
                                return -1;
                            } else if (55296 > i15 || 57343 < i15) {
                                i11++;
                                if (i11 == i8) {
                                    return i10;
                                }
                                if (!(i15 == 10 || i15 == 13)) {
                                    if ((i15 >= 0 && 31 >= i15) || (127 <= i15 && 159 >= i15)) {
                                        return -1;
                                    }
                                }
                                if (i15 == 65533) {
                                    return -1;
                                }
                                i10 += i15 < 65536 ? 1 : 2;
                                r rVar2 = r.f10475a;
                                i9 += 3;
                            } else if (i11 == i8) {
                                return i10;
                            } else {
                                return -1;
                            }
                        } else if (i11 == i8) {
                            return i10;
                        } else {
                            return -1;
                        }
                    } else if (i11 == i8) {
                        return i10;
                    } else {
                        return -1;
                    }
                } else if (i11 == i8) {
                    return i10;
                } else {
                    return -1;
                }
            } else if ((b8 >> 3) == -2) {
                int i16 = i9 + 3;
                if (length > i16) {
                    byte b15 = bArr[i9];
                    byte b16 = bArr[i9 + 1];
                    if ((b16 & 192) == 128) {
                        byte b17 = bArr[i9 + 2];
                        if ((b17 & 192) == 128) {
                            byte b18 = bArr[i16];
                            if ((b18 & 192) == 128) {
                                int i17 = (((b18 ^ 3678080) ^ (b17 << 6)) ^ (b16 << 12)) ^ (b15 << 18);
                                if (i17 > 1114111) {
                                    if (i11 == i8) {
                                        return i10;
                                    }
                                    return -1;
                                } else if (55296 <= i17 && 57343 >= i17) {
                                    if (i11 == i8) {
                                        return i10;
                                    }
                                    return -1;
                                } else if (i17 >= 65536) {
                                    i11++;
                                    if (i11 == i8) {
                                        return i10;
                                    }
                                    if (!(i17 == 10 || i17 == 13)) {
                                        if ((i17 >= 0 && 31 >= i17) || (127 <= i17 && 159 >= i17)) {
                                            return -1;
                                        }
                                    }
                                    if (i17 == 65533) {
                                        return -1;
                                    }
                                    i10 += i17 < 65536 ? 1 : 2;
                                    r rVar3 = r.f10475a;
                                    i9 += 4;
                                } else if (i11 == i8) {
                                    return i10;
                                } else {
                                    return -1;
                                }
                            } else if (i11 == i8) {
                                return i10;
                            } else {
                                return -1;
                            }
                        } else if (i11 == i8) {
                            return i10;
                        } else {
                            return -1;
                        }
                    } else if (i11 == i8) {
                        return i10;
                    } else {
                        return -1;
                    }
                } else if (i11 == i8) {
                    return i10;
                } else {
                    return -1;
                }
            } else if (i11 == i8) {
                return i10;
            } else {
                return -1;
            }
        }
        return i10;
    }

    public static final void d(h hVar, e eVar, int i8, int i9) {
        j.d(hVar, "$this$commonWrite");
        j.d(eVar, "buffer");
        eVar.f(hVar.g(), i8, i9);
    }

    /* INFO: Access modifiers changed from: private */
    public static final int e(char c8) {
        if ('0' <= c8 && '9' >= c8) {
            return c8 - '0';
        }
        char c9 = 'a';
        if ('a' > c8 || 'f' < c8) {
            c9 = 'A';
            if ('A' > c8 || 'F' < c8) {
                throw new IllegalArgumentException("Unexpected hex digit: " + c8);
            }
        }
        return (c8 - c9) + 10;
    }

    public static final char[] f() {
        return f6869a;
    }
}
