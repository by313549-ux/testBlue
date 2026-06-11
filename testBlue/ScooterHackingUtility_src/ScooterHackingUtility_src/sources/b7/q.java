package b7;

import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class q {

    /* renamed from: a  reason: collision with root package name */
    public static String f3945a = "unknown";

    /* renamed from: b  reason: collision with root package name */
    public static String f3946b = "OEM";

    /* renamed from: c  reason: collision with root package name */
    public static byte[] f3947c;

    /* renamed from: d  reason: collision with root package name */
    public static byte[] f3948d;

    /* renamed from: e  reason: collision with root package name */
    public static final String[] f3949e = {"US - G30P", "EU - G30", "DE - G30D", "US - G30LP", "EU - G30LE", "DE - G30LD", "DE - Seat Mó", "DE - Audi EKS (G30D)", "DE - Audi EKS (G30D II)", "AU - Maserati G30M", "EU - G30E II", "German Maneuver (30kmh → Old SN)", "European Maneuver (25kmh → Old SN)", "Speedboost", "Unbind", "Custom"};

    /* renamed from: f  reason: collision with root package name */
    public static final String[] f3950f = {"Global (16/20/25kmh)", "Global lite (pedestrian/15/25kmh)", "DE (6/15/20kmh)", "Pro 2 Mercedes Edition (25 kmh)", "German Maneuver (25kmh → Old SN)", "Custom"};

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f3951g = {"E22 (25kmh)", "E22E (20kmh)", "E22D (20kmh)", "E25 (25kmh)", "E25D (20kmh)", "E25E (25kmh)", "E25A (28kmh)", "E45 (30kmh)", "E45D (20kmh)", "E45E (25kmh)", "German Maneuver (30kmh → Old SN)", "European Maneuver (25kmh → Old SN)", "Unbind", "Custom"};

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f3952h = {"Global - T15", "EU - T15E", "DE - T15D", "Unbind", "Custom"};

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f3953i = {"Global - F20 (25 km/h)", "Asia/Oceania - F20A (25 km/h)", "DE - F20D (20 km/h)", "Global - F25 (25 km/h)", "Global - F30 (25 km/h)", "DE - F30D (20 km/h)", "Global - F40 (30 km/h)", "EU - F40E (25 km/h)", "DE - F40D (20 km/h)", "Asia/Oceania - F40A (25 km/h)", "Global - F60", "EU - F60E", "DE - F60D", "Asia - F60A", "German Maneuver (30kmh → Old SN)", "European Maneuver (25kmh → Old SN)", "Unbind", "Custom"};

    public static CharSequence[] a(String str) {
        str.hashCode();
        char c8 = 65535;
        switch (str.hashCode()) {
            case 101:
                if (str.equals("e")) {
                    c8 = 0;
                    break;
                }
                break;
            case 102:
                if (str.equals("f")) {
                    c8 = 1;
                    break;
                }
                break;
            case 1634:
                if (str.equals("1s")) {
                    c8 = 2;
                    break;
                }
                break;
            case 107876:
                if (str.equals("max")) {
                    c8 = 3;
                    break;
                }
                break;
            case 113048:
                if (str.equals("t15")) {
                    c8 = 4;
                    break;
                }
                break;
            case 3449637:
                if (str.equals("pro2")) {
                    c8 = 5;
                    break;
                }
                break;
        }
        switch (c8) {
            case 0:
                return f3951g;
            case 1:
                return f3953i;
            case 2:
            case 5:
                return f3950f;
            case 3:
                return f3949e;
            case 4:
                return f3952h;
            default:
                return new String[]{"Custom"};
        }
    }

    /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String b(String str, int i8, byte[] bArr) {
        char c8;
        char c9;
        char c10;
        char c11;
        char c12;
        char c13;
        str.hashCode();
        switch (str.hashCode()) {
            case 101:
                if (str.equals("e")) {
                    c8 = 0;
                    break;
                }
                c8 = 65535;
                break;
            case 102:
                if (str.equals("f")) {
                    c8 = 1;
                    break;
                }
                c8 = 65535;
                break;
            case 1634:
                if (str.equals("1s")) {
                    c8 = 2;
                    break;
                }
                c8 = 65535;
                break;
            case 107876:
                if (str.equals("max")) {
                    c8 = 3;
                    break;
                }
                c8 = 65535;
                break;
            case 113048:
                if (str.equals("t15")) {
                    c8 = 4;
                    break;
                }
                c8 = 65535;
                break;
            case 3449637:
                if (str.equals("pro2")) {
                    c8 = 5;
                    break;
                }
                c8 = 65535;
                break;
            default:
                c8 = 65535;
                break;
        }
        switch (c8) {
            case 0:
                bArr[0] = 78;
                bArr[1] = 50;
                bArr[2] = 71;
                byte[] bArr2 = new byte[14];
                byte[] bArr3 = new byte[14];
                String[] strArr = f3951g;
                String str2 = strArr[i8];
                str2.hashCode();
                switch (str2.hashCode()) {
                    case -1756878218:
                        if (str2.equals("Unbind")) {
                            c9 = 0;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -1254735131:
                        if (str2.equals("E25D (20kmh)")) {
                            c9 = 1;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -665194616:
                        if (str2.equals("E22D (20kmh)")) {
                            c9 = 2;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -580437512:
                        if (str2.equals("European Maneuver (25kmh → Old SN)")) {
                            c9 = 3;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -553670553:
                        if (str2.equals("E45D (20kmh)")) {
                            c9 = 4;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case -119950870:
                        if (str2.equals("E25A (28kmh)")) {
                            c9 = 5;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 213310222:
                        if (str2.equals("E45 (30kmh)")) {
                            c9 = 6;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 582325686:
                        if (str2.equals("E25 (25kmh)")) {
                            c9 = 7;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 1237395307:
                        if (str2.equals("E25E (25kmh)")) {
                            c9 = '\b';
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 1709721779:
                        if (str2.equals("E22 (25kmh)")) {
                            c9 = '\t';
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 1802164629:
                        if (str2.equals("German Maneuver (30kmh → Old SN)")) {
                            c9 = '\n';
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 1822318217:
                        if (str2.equals("E22E (20kmh)")) {
                            c9 = 11;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 1938459885:
                        if (str2.equals("E45E (25kmh)")) {
                            c9 = '\f';
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 2029746065:
                        if (str2.equals("Custom")) {
                            c9 = '\r';
                            break;
                        }
                        c9 = 65535;
                        break;
                    default:
                        c9 = 65535;
                        break;
                }
                switch (c9) {
                    case 0:
                    case '\r':
                        return strArr[i8];
                    case 1:
                        bArr[3] = 89;
                        break;
                    case 2:
                        bArr[3] = 73;
                        break;
                    case 3:
                        System.arraycopy(bArr, 0, bArr2, 0, 14);
                        System.arraycopy(bArr, 0, bArr3, 0, 14);
                        bArr2[3] = 86;
                        f3947c = bArr2;
                        f3948d = bArr3;
                        return "EM";
                    case 4:
                        bArr[3] = 82;
                        break;
                    case 5:
                        bArr[3] = 90;
                        break;
                    case 6:
                        bArr[3] = 81;
                        break;
                    case 7:
                        bArr[3] = 86;
                        break;
                    case '\b':
                        bArr[3] = 88;
                        break;
                    case '\t':
                        bArr[3] = 68;
                        break;
                    case '\n':
                        System.arraycopy(bArr, 0, bArr2, 0, 14);
                        System.arraycopy(bArr, 0, bArr3, 0, 14);
                        bArr2[3] = 81;
                        f3947c = bArr2;
                        f3948d = bArr3;
                        return "GM";
                    case 11:
                        bArr[3] = 71;
                        break;
                    case '\f':
                        bArr[3] = 77;
                        break;
                }
                return new String(bArr, StandardCharsets.UTF_8);
            case 1:
                bArr[0] = 78;
                bArr[1] = 53;
                bArr[2] = 71;
                byte[] bArr4 = new byte[14];
                byte[] bArr5 = new byte[14];
                String[] strArr2 = f3953i;
                String str3 = strArr2[i8];
                str3.hashCode();
                switch (str3.hashCode()) {
                    case -1898364360:
                        if (str3.equals("Asia/Oceania - F20A (25 km/h)")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1756878218:
                        if (str3.equals("Unbind")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1592472129:
                        if (str3.equals("EU - F40E (25 km/h)")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -958577979:
                        if (str3.equals("Global - F40 (30 km/h)")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -580437512:
                        if (str3.equals("European Maneuver (25kmh → Old SN)")) {
                            c10 = 4;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -320311544:
                        if (str3.equals("DE - F40D (20 km/h)")) {
                            c10 = 5;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -26908537:
                        if (str3.equals("DE - F30D (20 km/h)")) {
                            c10 = 6;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 266494470:
                        if (str3.equals("DE - F20D (20 km/h)")) {
                            c10 = 7;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1083142450:
                        if (str3.equals("Global - F25 (25 km/h)")) {
                            c10 = '\b';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1477964653:
                        if (str3.equals("Global - F20 (25 km/h)")) {
                            c10 = '\t';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1607047372:
                        if (str3.equals("Global - F30 (25 km/h)")) {
                            c10 = '\n';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1802164629:
                        if (str3.equals("German Maneuver (30kmh → Old SN)")) {
                            c10 = 11;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1809796922:
                        if (str3.equals("Asia/Oceania - F40A (25 km/h)")) {
                            c10 = '\f';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 2029746065:
                        if (str3.equals("Custom")) {
                            c10 = '\r';
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                switch (c10) {
                    case 0:
                        bArr[3] = 79;
                        break;
                    case 1:
                    case '\r':
                        return strArr2[i8];
                    case 2:
                        bArr[3] = 70;
                        break;
                    case 3:
                        bArr[3] = 86;
                        break;
                    case 4:
                        System.arraycopy(bArr, 0, bArr4, 0, 14);
                        System.arraycopy(bArr, 0, bArr5, 0, 14);
                        bArr4[3] = 67;
                        f3947c = bArr4;
                        f3948d = bArr5;
                        return "EM";
                    case 5:
                        bArr[3] = 71;
                        break;
                    case 6:
                        bArr[3] = 68;
                        break;
                    case 7:
                        bArr[3] = 66;
                        break;
                    case '\b':
                        bArr[3] = 78;
                        break;
                    case '\t':
                        bArr[3] = 65;
                        break;
                    case '\n':
                        bArr[3] = 67;
                        break;
                    case 11:
                        System.arraycopy(bArr, 0, bArr4, 0, 14);
                        System.arraycopy(bArr, 0, bArr5, 0, 14);
                        bArr4[3] = 86;
                        f3947c = bArr4;
                        f3948d = bArr5;
                        return "GM";
                    case '\f':
                        bArr[3] = 82;
                        break;
                }
                return new String(bArr, StandardCharsets.UTF_8);
            case 2:
            case 5:
                bArr[5] = 47;
                byte[] bArr6 = new byte[14];
                byte[] bArr7 = new byte[14];
                String[] strArr3 = f3950f;
                String str4 = strArr3[i8];
                str4.hashCode();
                switch (str4.hashCode()) {
                    case -1859545200:
                        if (str4.equals("Global lite (pedestrian/15/25kmh)")) {
                            c11 = 0;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case -166650710:
                        if (str4.equals("DE (6/15/20kmh)")) {
                            c11 = 1;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 941123192:
                        if (str4.equals("Global (16/20/25kmh)")) {
                            c11 = 2;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1089701603:
                        if (str4.equals("Pro 2 Mercedes Edition (25 kmh)")) {
                            c11 = 3;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 2029746065:
                        if (str4.equals("Custom")) {
                            c11 = 4;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 2061786991:
                        if (str4.equals("German Maneuver (25kmh → Old SN)")) {
                            c11 = 5;
                            break;
                        }
                        c11 = 65535;
                        break;
                    default:
                        c11 = 65535;
                        break;
                }
                switch (c11) {
                    case 0:
                        bArr[0] = 50;
                        bArr[1] = 53;
                        bArr[2] = 54;
                        break;
                    case 1:
                        bArr[0] = 50;
                        bArr[1] = 53;
                        bArr[2] = 55;
                        break;
                    case 2:
                        bArr[0] = 50;
                        bArr[1] = 55;
                        bArr[2] = 50;
                        break;
                    case 3:
                        bArr[0] = 51;
                        bArr[1] = 48;
                        bArr[2] = 51;
                        break;
                    case 4:
                        return strArr3[i8];
                    case 5:
                        System.arraycopy(bArr, 0, bArr6, 0, 14);
                        System.arraycopy(bArr, 0, bArr7, 0, 14);
                        bArr6[0] = 50;
                        bArr6[1] = 55;
                        bArr6[2] = 50;
                        f3947c = bArr6;
                        f3948d = bArr7;
                        return "GM";
                }
                return new String(bArr, StandardCharsets.UTF_8);
            case 3:
                byte[] bArr8 = new byte[14];
                byte[] bArr9 = new byte[14];
                String[] strArr4 = f3949e;
                String str5 = strArr4[i8];
                str5.hashCode();
                switch (str5.hashCode()) {
                    case -1782717382:
                        if (str5.equals("EU - G30LE")) {
                            c12 = 0;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -1756878218:
                        if (str5.equals("Unbind")) {
                            c12 = 1;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -1699073969:
                        if (str5.equals("DE - Seat Mó")) {
                            c12 = 2;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -1666575396:
                        if (str5.equals("Speedboost")) {
                            c12 = 3;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -1312024525:
                        if (str5.equals("US - G30LP")) {
                            c12 = 4;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -1110087927:
                        if (str5.equals("DE - Audi EKS (G30D)")) {
                            c12 = 5;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -918055167:
                        if (str5.equals("EU - G30")) {
                            c12 = 6;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -735060031:
                        if (str5.equals("US - G30P")) {
                            c12 = 7;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -580437512:
                        if (str5.equals("European Maneuver (25kmh → Old SN)")) {
                            c12 = '\b';
                            break;
                        }
                        c12 = 65535;
                        break;
                    case -426416448:
                        if (str5.equals("AU - Maserati G30M")) {
                            c12 = '\t';
                            break;
                        }
                        c12 = 65535;
                        break;
                    case 500305244:
                        if (str5.equals("EU - G30E II")) {
                            c12 = '\n';
                            break;
                        }
                        c12 = 65535;
                        break;
                    case 618550281:
                        if (str5.equals("DE - Audi EKS (G30D II)")) {
                            c12 = 11;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case 1297353842:
                        if (str5.equals("DE - G30D")) {
                            c12 = '\f';
                            break;
                        }
                        c12 = 65535;
                        break;
                    case 1563263754:
                        if (str5.equals("DE - G30LD")) {
                            c12 = '\r';
                            break;
                        }
                        c12 = 65535;
                        break;
                    case 1802164629:
                        if (str5.equals("German Maneuver (30kmh → Old SN)")) {
                            c12 = 14;
                            break;
                        }
                        c12 = 65535;
                        break;
                    case 2029746065:
                        if (str5.equals("Custom")) {
                            c12 = 15;
                            break;
                        }
                        c12 = 65535;
                        break;
                    default:
                        c12 = 65535;
                        break;
                }
                switch (c12) {
                    case 0:
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 65;
                        break;
                    case 1:
                    case 15:
                        return strArr4[i8];
                    case 2:
                        bArr[2] = 89;
                        bArr[3] = 67;
                        break;
                    case 3:
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 83;
                        bArr[8] = 49;
                        bArr[7] = 49;
                        bArr[6] = 49;
                        bArr[5] = 49;
                        break;
                    case 4:
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 78;
                        break;
                    case 5:
                        bArr[1] = 84;
                        bArr[2] = 71;
                        bArr[3] = 49;
                        break;
                    case 6:
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 67;
                        break;
                    case 7:
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 83;
                        break;
                    case '\b':
                        System.arraycopy(bArr, 0, bArr8, 0, 14);
                        System.arraycopy(bArr, 0, bArr9, 0, 14);
                        bArr8[0] = 78;
                        bArr8[1] = 52;
                        bArr8[2] = 71;
                        bArr8[3] = 67;
                        f3947c = bArr8;
                        f3948d = bArr9;
                        return "EM";
                    case '\t':
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 84;
                        break;
                    case '\n':
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 80;
                        break;
                    case 11:
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 85;
                        break;
                    case '\f':
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 69;
                        break;
                    case '\r':
                        bArr[0] = 78;
                        bArr[1] = 52;
                        bArr[2] = 71;
                        bArr[3] = 77;
                        break;
                    case 14:
                        System.arraycopy(bArr, 0, bArr8, 0, 14);
                        System.arraycopy(bArr, 0, bArr9, 0, 14);
                        bArr8[0] = 78;
                        bArr8[1] = 52;
                        bArr8[2] = 71;
                        bArr8[3] = 83;
                        bArr8[8] = 49;
                        bArr8[7] = 49;
                        bArr8[6] = 49;
                        bArr8[5] = 49;
                        f3947c = bArr8;
                        f3948d = bArr9;
                        return "GM";
                }
                return new String(bArr, StandardCharsets.UTF_8);
            case 4:
                bArr[0] = 78;
                bArr[1] = 51;
                bArr[2] = 71;
                String[] strArr5 = f3952h;
                String str6 = strArr5[i8];
                str6.hashCode();
                switch (str6.hashCode()) {
                    case -2023566232:
                        if (str6.equals("Global - T15")) {
                            c13 = 0;
                            break;
                        }
                        c13 = 65535;
                        break;
                    case -1756878218:
                        if (str6.equals("Unbind")) {
                            c13 = 1;
                            break;
                        }
                        c13 = 65535;
                        break;
                    case 1297739358:
                        if (str6.equals("DE - T15D")) {
                            c13 = 2;
                            break;
                        }
                        c13 = 65535;
                        break;
                    case 1605446480:
                        if (str6.equals("EU - T15E")) {
                            c13 = 3;
                            break;
                        }
                        c13 = 65535;
                        break;
                    case 2029746065:
                        if (str6.equals("Custom")) {
                            c13 = 4;
                            break;
                        }
                        c13 = 65535;
                        break;
                    default:
                        c13 = 65535;
                        break;
                }
                switch (c13) {
                    case 0:
                        bArr[3] = 67;
                        break;
                    case 1:
                    case 4:
                        return strArr5[i8];
                    case 2:
                        bArr[3] = 70;
                        break;
                    case 3:
                        bArr[3] = 69;
                        break;
                }
                return new String(bArr, StandardCharsets.UTF_8);
            default:
                return "Custom";
        }
    }

    /* WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* WARN: Removed duplicated region for block: B:153:0x0256  */
    /* WARN: Removed duplicated region for block: B:160:0x0267  */
    /* WARN: Removed duplicated region for block: B:169:0x0284  */
    /* WARN: Removed duplicated region for block: B:178:0x02a3  */
    /* WARN: Removed duplicated region for block: B:185:0x02ba  */
    /* WARN: Removed duplicated region for block: B:192:0x02d1  */
    /* WARN: Removed duplicated region for block: B:199:0x02e8  */
    /* WARN: Removed duplicated region for block: B:206:0x02ff  */
    /* WARN: Removed duplicated region for block: B:211:0x030f  */
    /* WARN: Removed duplicated region for block: B:218:0x0328  */
    /* WARN: Removed duplicated region for block: B:361:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(java.lang.String r18, byte[] r19) {
        /*
            Method dump skipped, instructions count: 1656
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.q.c(java.lang.String, byte[]):void");
    }
}
