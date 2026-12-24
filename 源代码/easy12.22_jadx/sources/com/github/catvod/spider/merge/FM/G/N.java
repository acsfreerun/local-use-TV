            package com.github.catvod.spider.merge.FM.G;

            import com.google.protobuf.DescriptorProtos;
            import java.io.IOException;
            import java.io.Serializable;
            import java.text.DateFormatSymbols;
            import java.util.ArrayList;
            import java.util.Calendar;
            import java.util.Date;
            import java.util.Locale;
            import java.util.TimeZone;
            import java.util.concurrent.ConcurrentHashMap;
            import java.util.concurrent.ConcurrentMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class N implements Serializable {
                private static final z[] f = new z[0];
                private static final ConcurrentMap<C, String> g = new ConcurrentHashMap(7);
                private final String a;
                private final TimeZone b;
                private final Locale c;
                private transient z[] d;
                private transient int e;

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
                /* JADX WARN: Code duplicated, block: B:101:0x01b7  */
                /* JADX WARN: Code duplicated, block: B:102:0x01b8 A[FALL_THROUGH, PHI: r12
  0x01b8: PHI (r12v8 int) = (r12v7 int), (r12v9 int) binds: [B:50:0x00e8, B:101:0x01b7] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:103:0x01bd  */
                /* JADX WARN: Code duplicated, block: B:105:0x01c4  */
                /* JADX WARN: Code duplicated, block: B:106:0x01c8  */
                /* JADX WARN: Code duplicated, block: B:108:0x01cf  */
                /* JADX WARN: Code duplicated, block: B:110:0x01d2  */
                /* JADX WARN: Code duplicated, block: B:111:0x01d5  */
                /* JADX WARN: Code duplicated, block: B:114:0x01e3  */
                /* JADX WARN: Code duplicated, block: B:115:0x01e9 A[PHI: r7
  0x01e9: PHI (r7v12 com.github.catvod.spider.merge.FM.G.z) = (r7v29 com.github.catvod.spider.merge.FM.G.z), (r7v30 com.github.catvod.spider.merge.FM.G.z) binds: [B:113:0x01e1, B:68:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:120:0x0206 A[LOOP:2: B:118:0x0202->B:120:0x0206, LOOP_END] */
                /* JADX WARN: Code duplicated, block: B:124:0x01f6 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:125:0x00ee A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:126:0x01a9 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:151:0x0210 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:43:0x00d2  */
                /* JADX WARN: Code duplicated, block: B:45:0x00da  */
                /* JADX WARN: Code duplicated, block: B:47:0x00de  */
                /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
                /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
                /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
                /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
                /* JADX WARN: Code duplicated, block: B:56:0x0108  */
                /* JADX WARN: Code duplicated, block: B:57:0x010c  */
                /* JADX WARN: Code duplicated, block: B:58:0x0110  */
                /* JADX WARN: Code duplicated, block: B:59:0x011b  */
                /* JADX WARN: Code duplicated, block: B:60:0x0126  */
                /* JADX WARN: Code duplicated, block: B:61:0x0128  */
                /* JADX WARN: Code duplicated, block: B:62:0x0131  */
                /* JADX WARN: Code duplicated, block: B:63:0x0134  */
                /* JADX WARN: Code duplicated, block: B:65:0x0137  */
                /* JADX WARN: Code duplicated, block: B:66:0x013f  */
                /* JADX WARN: Code duplicated, block: B:68:0x0142  */
                /* JADX WARN: Code duplicated, block: B:69:0x0149 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:70:0x014b  */
                /* JADX WARN: Code duplicated, block: B:71:0x014f  */
                /* JADX WARN: Code duplicated, block: B:72:0x0153  */
                /* JADX WARN: Code duplicated, block: B:74:0x015e  */
                /* JADX WARN: Code duplicated, block: B:75:0x016a  */
                /* JADX WARN: Code duplicated, block: B:76:0x0171  */
                /* JADX WARN: Code duplicated, block: B:77:0x0178  */
                /* JADX WARN: Code duplicated, block: B:78:0x017b  */
                /* JADX WARN: Code duplicated, block: B:80:0x0180  */
                /* JADX WARN: Code duplicated, block: B:81:0x0182  */
                /* JADX WARN: Code duplicated, block: B:83:0x0189  */
                /* JADX WARN: Code duplicated, block: B:84:0x018a A[PHI: r14
  0x018a: PHI (r14v6 int) = (r14v5 int), (r14v7 int), (r14v8 int), (r14v9 int), (r14v10 int), (r14v11 int), (r14v13 int), (r14v14 int) binds: [B:48:0x00e4, B:62:0x0131, B:60:0x0126, B:57:0x010c, B:56:0x0108, B:54:0x00fa, B:83:0x0189, B:77:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:85:0x018f  */
                /* JADX WARN: Code duplicated, block: B:87:0x0192  */
                /* JADX WARN: Code duplicated, block: B:88:0x0195  */
                /* JADX WARN: Code duplicated, block: B:90:0x0198  */
                /* JADX WARN: Code duplicated, block: B:91:0x019b  */
                /* JADX WARN: Code duplicated, block: B:92:0x019e  */
                /* JADX WARN: Code duplicated, block: B:94:0x01a2 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:95:0x01a4 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:96:0x01a6  */
                /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
                protected N(String str, TimeZone timeZone, Locale locale) {
                    int length;
                    int iC;
                    String[] strArr;
                    String string;
                    int i;
                    int length2;
                    char cCharAt;
                    x xVarI;
                    z m;
                    z b;
                    Locale locale2;
                    int i2;
                    int i3;
                    int i4;
                    String strSubstring;
                    String[] strArr2;
                    this.a = str;
                    this.b = timeZone;
                    Locale localeA = com.github.catvod.spider.merge.FM.C.c.a(locale);
                    this.c = localeA;
                    DateFormatSymbols dateFormatSymbols = new DateFormatSymbols(localeA);
                    ArrayList arrayList = new ArrayList();
                    String[] eras = dateFormatSymbols.getEras();
                    String[] months = dateFormatSymbols.getMonths();
                    String[] shortMonths = dateFormatSymbols.getShortMonths();
                    String[] weekdays = dateFormatSymbols.getWeekdays();
                    String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
                    String[] amPmStrings = dateFormatSymbols.getAmPmStrings();
                    int length3 = str.length();
                    int[] iArr = new int[1];
                    char c = 0;
                    int i5 = 0;
                    while (i5 < length3) {
                        iArr[c] = i5;
                        String str2 = this.a;
                        StringBuilder sb = new StringBuilder();
                        int i6 = iArr[c];
                        int length4 = str2.length();
                        char cCharAt2 = str2.charAt(i6);
                        int i7 = length3;
                        if ((cCharAt2 < 'A' || cCharAt2 > 'Z') && (cCharAt2 < 'a' || cCharAt2 > 'z')) {
                            char c2 = '\'';
                            sb.append('\'');
                            boolean z = false;
                            while (true) {
                                if (i6 < length4) {
                                    char cCharAt3 = str2.charAt(i6);
                                    if (cCharAt3 == c2) {
                                        int i8 = i6 + 1;
                                        strArr = weekdays;
                                        if (i8 >= length4 || str2.charAt(i8) != '\'') {
                                            z = !z;
                                        } else {
                                            sb.append(cCharAt3);
                                            i6 = i8;
                                        }
                                    } else {
                                        strArr = weekdays;
                                        if (z || ((cCharAt3 < 'A' || cCharAt3 > 'Z') && (cCharAt3 < 'a' || cCharAt3 > 'z'))) {
                                            sb.append(cCharAt3);
                                        } else {
                                            i6--;
                                        }
                                    }
                                    i6++;
                                    c2 = '\'';
                                    weekdays = strArr;
                                }
                                iArr[0] = i6;
                                string = sb.toString();
                                i = iArr[0];
                                length2 = string.length();
                                if (length2 == 0) {
                                    z[] zVarArr = (z[]) arrayList.toArray(f);
                                    this.d = zVarArr;
                                    length = zVarArr.length;
                                    iC = 0;
                                    while (true) {
                                        length--;
                                        if (length < 0) {
                                            this.e = iC;
                                            return;
                                        }
                                        iC += this.d[length].c();
                                    }
                                } else {
                                    cCharAt = string.charAt(0);
                                    if (cCharAt == 'y') {
                                        if (length2 == 2) {
                                            xVarI = J.a;
                                        } else {
                                            xVarI = i(1, Math.max(length2, 4));
                                        }
                                        b = xVarI;
                                        if (cCharAt == 'Y') {
                                            m = new M(xVarI);
                                        } else {
                                            m = b;
                                        }
                                    } else if (cCharAt != 'z') {
                                        i3 = 11;
                                        i4 = 10;
                                        switch (cCharAt) {
                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                strSubstring = string.substring(1);
                                                if (strSubstring.length() == 1) {
                                                    m = new A(strSubstring);
                                                } else {
                                                    m = new u(strSubstring.charAt(0));
                                                }
                                                break;
                                            case 'K':
                                                m = i(i4, length2);
                                                break;
                                            case 'M':
                                                if (length2 >= 4) {
                                                    m = new B(2, months);
                                                } else if (length2 == 3) {
                                                    b = new B(2, shortMonths);
                                                    m = b;
                                                } else if (length2 == 2) {
                                                    m = K.a;
                                                } else {
                                                    m = H.a;
                                                }
                                                break;
                                            case 'S':
                                                i4 = 14;
                                                m = i(i4, length2);
                                                break;
                                            case 'a':
                                                m = new B(9, amPmStrings);
                                                break;
                                            case 'd':
                                                i4 = 5;
                                                m = i(i4, length2);
                                                break;
                                            case 'h':
                                                m = new F(i(10, length2));
                                                break;
                                            case 'k':
                                                m = new G(i(11, length2));
                                                break;
                                            case 'm':
                                                i4 = 12;
                                                m = i(i4, length2);
                                                break;
                                            case 's':
                                                i4 = 13;
                                                m = i(i4, length2);
                                                break;
                                            case 'u':
                                                m = new v(i(7, length2));
                                                break;
                                            case 'w':
                                                i4 = 3;
                                                m = i(i4, length2);
                                                break;
                                            default:
                                                switch (cCharAt) {
                                                    case 'D':
                                                        i4 = 6;
                                                        m = i(i4, length2);
                                                        break;
                                                    case 'E':
                                                        if (length2 < 4) {
                                                            strArr2 = shortWeekdays;
                                                        } else {
                                                            strArr2 = strArr;
                                                        }
                                                        m = new B(7, strArr2);
                                                        break;
                                                    case 'F':
                                                        i4 = 8;
                                                        m = i(i4, length2);
                                                        break;
                                                    case 'G':
                                                        m = new B(0, eras);
                                                        break;
                                                    default:
                                                        switch (cCharAt) {
                                                            case 'W':
                                                                i3 = 4;
                                                                break;
                                                            case 'X':
                                                                if (length2 != 1) {
                                                                    m = w.b;
                                                                } else if (length2 != 2) {
                                                                    m = w.c;
                                                                } else {
                                                                    if (length2 == 3) {
                                                                        throw new IllegalArgumentException("invalid number of X");
                                                                    }
                                                                    m = w.d;
                                                                }
                                                                break;
                                                            case 'Y':
                                                                if (length2 == 2) {
                                                                    xVarI = J.a;
                                                                } else {
                                                                    xVarI = i(1, Math.max(length2, 4));
                                                                }
                                                                b = xVarI;
                                                                if (cCharAt == 'Y') {
                                                                    m = b;
                                                                } else {
                                                                    m = new M(xVarI);
                                                                }
                                                                break;
                                                            case 'Z':
                                                                if (length2 == 1) {
                                                                    m = E.c;
                                                                } else if (length2 == 2) {
                                                                    m = E.b;
                                                                } else {
                                                                    m = w.d;
                                                                }
                                                                break;
                                                            default:
                                                                throw new IllegalArgumentException(com.github.catvod.spider.merge.FM.p007g.j.b("Illegal pattern component: ", string));
                                                        }
                                                    case 'H':
                                                        m = i(i3, length2);
                                                        break;
                                                }
                                                break;
                                        }
                                    } else {
                                        TimeZone timeZone2 = this.b;
                                        if (length2 >= 4) {
                                            locale2 = this.c;
                                            i2 = 1;
                                        } else {
                                            locale2 = this.c;
                                            i2 = 0;
                                        }
                                        m = new D(timeZone2, locale2, i2);
                                    }
                                    arrayList.add(m);
                                    i5 = i + 1;
                                    c = 0;
                                    length3 = i7;
                                    weekdays = strArr;
                                }
                            }
                        } else {
                            sb.append(cCharAt2);
                            while (true) {
                                int i9 = i6 + 1;
                                if (i9 < length4 && str2.charAt(i9) == cCharAt2) {
                                    sb.append(cCharAt2);
                                    i6 = i9;
                                }
                            }
                        }
                        strArr = weekdays;
                        iArr[0] = i6;
                        string = sb.toString();
                        i = iArr[0];
                        length2 = string.length();
                        if (length2 == 0) {
                            z[] zVarArr2 = (z[]) arrayList.toArray(f);
                            this.d = zVarArr2;
                            length = zVarArr2.length;
                            iC = 0;
                            while (true) {
                                length--;
                                if (length < 0) {
                                    this.e = iC;
                                    return;
                                }
                                iC += this.d[length].c();
                            }
                        } else {
                            cCharAt = string.charAt(0);
                            if (cCharAt == 'y') {
                                if (length2 == 2) {
                                    xVarI = J.a;
                                } else {
                                    xVarI = i(1, Math.max(length2, 4));
                                }
                                b = xVarI;
                                if (cCharAt == 'Y') {
                                    m = new M(xVarI);
                                } else {
                                    m = b;
                                }
                            } else if (cCharAt != 'z') {
                                i3 = 11;
                                i4 = 10;
                                switch (cCharAt) {
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                        strSubstring = string.substring(1);
                                        if (strSubstring.length() == 1) {
                                            m = new A(strSubstring);
                                        } else {
                                            m = new u(strSubstring.charAt(0));
                                        }
                                        break;
                                    case 'K':
                                        m = i(i4, length2);
                                        break;
                                    case 'M':
                                        if (length2 >= 4) {
                                            m = new B(2, months);
                                        } else if (length2 == 3) {
                                            b = new B(2, shortMonths);
                                            m = b;
                                        } else if (length2 == 2) {
                                            m = K.a;
                                        } else {
                                            m = H.a;
                                        }
                                        break;
                                    case 'S':
                                        i4 = 14;
                                        m = i(i4, length2);
                                        break;
                                    case 'a':
                                        m = new B(9, amPmStrings);
                                        break;
                                    case 'd':
                                        i4 = 5;
                                        m = i(i4, length2);
                                        break;
                                    case 'h':
                                        m = new F(i(10, length2));
                                        break;
                                    case 'k':
                                        m = new G(i(11, length2));
                                        break;
                                    case 'm':
                                        i4 = 12;
                                        m = i(i4, length2);
                                        break;
                                    case 's':
                                        i4 = 13;
                                        m = i(i4, length2);
                                        break;
                                    case 'u':
                                        m = new v(i(7, length2));
                                        break;
                                    case 'w':
                                        i4 = 3;
                                        m = i(i4, length2);
                                        break;
                                    default:
                                        switch (cCharAt) {
                                            case 'D':
                                                i4 = 6;
                                                m = i(i4, length2);
                                                break;
                                            case 'E':
                                                if (length2 < 4) {
                                                    strArr2 = shortWeekdays;
                                                } else {
                                                    strArr2 = strArr;
                                                }
                                                m = new B(7, strArr2);
                                                break;
                                            case 'F':
                                                i4 = 8;
                                                m = i(i4, length2);
                                                break;
                                            case 'G':
                                                m = new B(0, eras);
                                                break;
                                            default:
                                                switch (cCharAt) {
                                                    case 'W':
                                                        i3 = 4;
                                                        break;
                                                    case 'X':
                                                        if (length2 != 1) {
                                                            m = w.b;
                                                        } else if (length2 != 2) {
                                                            m = w.c;
                                                        } else {
                                                            if (length2 == 3) {
                                                                throw new IllegalArgumentException("invalid number of X");
                                                            }
                                                            m = w.d;
                                                        }
                                                        break;
                                                    case 'Y':
                                                        if (length2 == 2) {
                                                            xVarI = J.a;
                                                        } else {
                                                            xVarI = i(1, Math.max(length2, 4));
                                                        }
                                                        b = xVarI;
                                                        if (cCharAt == 'Y') {
                                                            m = b;
                                                        } else {
                                                            m = new M(xVarI);
                                                        }
                                                        break;
                                                    case 'Z':
                                                        if (length2 == 1) {
                                                            m = E.c;
                                                        } else if (length2 == 2) {
                                                            m = E.b;
                                                        } else {
                                                            m = w.d;
                                                        }
                                                        break;
                                                    default:
                                                        throw new IllegalArgumentException(com.github.catvod.spider.merge.FM.p007g.j.b("Illegal pattern component: ", string));
                                                }
                                            case 'H':
                                                m = i(i3, length2);
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                TimeZone timeZone3 = this.b;
                                if (length2 >= 4) {
                                    locale2 = this.c;
                                    i2 = 1;
                                } else {
                                    locale2 = this.c;
                                    i2 = 0;
                                }
                                m = new D(timeZone3, locale2, i2);
                            }
                            arrayList.add(m);
                            i5 = i + 1;
                            c = 0;
                            length3 = i7;
                            weekdays = strArr;
                        }
                    }
                    z[] zVarArr3 = (z[]) arrayList.toArray(f);
                    this.d = zVarArr3;
                    length = zVarArr3.length;
                    iC = 0;
                    while (true) {
                        length--;
                        if (length < 0) {
                            this.e = iC;
                            return;
                        }
                        iC += this.d[length].c();
                    }
                }

                static void a(Appendable appendable, int i) {
                    StringBuilder sb = (StringBuilder) appendable;
                    sb.append((char) ((i / 10) + 48));
                    sb.append((char) ((i % 10) + 48));
                }

                static void b(Appendable appendable, int i, int i2) {
                    int i3;
                    if (i < 10000) {
                        if (i >= 1000) {
                            i3 = 4;
                        } else if (i < 100) {
                            i3 = i < 10 ? 1 : 2;
                        } else {
                            i3 = 3;
                        }
                        for (int i4 = i2 - i3; i4 > 0; i4--) {
                            ((StringBuilder) appendable).append('0');
                        }
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        return;
                                    }
                                    ((StringBuilder) appendable).append((char) ((i / DescriptorProtos.Edition.EDITION_2023_VALUE) + 48));
                                    i %= DescriptorProtos.Edition.EDITION_2023_VALUE;
                                }
                                if (i >= 100) {
                                    ((StringBuilder) appendable).append((char) ((i / 100) + 48));
                                    i %= 100;
                                } else {
                                    ((StringBuilder) appendable).append('0');
                                }
                            }
                            if (i >= 10) {
                                ((StringBuilder) appendable).append((char) ((i / 10) + 48));
                                i %= 10;
                            } else {
                                ((StringBuilder) appendable).append('0');
                            }
                        }
                        ((StringBuilder) appendable).append((char) (i + 48));
                        return;
                    }
                    char[] cArr = new char[10];
                    int i5 = 0;
                    while (i != 0) {
                        cArr[i5] = (char) ((i % 10) + 48);
                        i /= 10;
                        i5++;
                    }
                    while (i5 < i2) {
                        ((StringBuilder) appendable).append('0');
                        i2--;
                    }
                    while (true) {
                        i5--;
                        if (i5 < 0) {
                            return;
                        } else {
                            ((StringBuilder) appendable).append(cArr[i5]);
                        }
                    }
                }

                private String c(Calendar calendar) throws IOException {
                    StringBuilder sb = new StringBuilder(this.e);
                    try {
                        for (z zVar : this.d) {
                            zVar.b(sb, calendar);
                        }
                        return sb.toString();
                    } catch (IOException e) {
                        throw e;
                    }
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<com.github.catvod.spider.merge.FM.G.C, java.lang.String>] */
                static String h(TimeZone timeZone, boolean z, int i, Locale locale) {
                    C c = new C(timeZone, z, i, locale);
                    ?? r1 = g;
                    String str = (String) r1.get(c);
                    if (str != null) {
                        return str;
                    }
                    String displayName = timeZone.getDisplayName(z, i, locale);
                    String str2 = (String) r1.putIfAbsent(c, displayName);
                    return str2 != null ? str2 : displayName;
                }

                final String d(Object obj) throws IOException {
                    if (obj instanceof Date) {
                        Calendar calendar = Calendar.getInstance(this.b, this.c);
                        calendar.setTime((Date) obj);
                        return c(calendar);
                    }
                    if (!(obj instanceof Calendar)) {
                        if (!(obj instanceof Long)) {
                            StringBuilder sbB = com.github.catvod.spider.merge.FM.L.P.b("Unknown class: ");
                            sbB.append(obj == null ? "<null>" : obj.getClass().getName());
                            throw new IllegalArgumentException(sbB.toString());
                        }
                        long jLongValue = ((Long) obj).longValue();
                        Calendar calendar2 = Calendar.getInstance(this.b, this.c);
                        calendar2.setTimeInMillis(jLongValue);
                        return c(calendar2);
                    }
                    Calendar calendar3 = (Calendar) obj;
                    StringBuilder sb = new StringBuilder(this.e);
                    if (!calendar3.getTimeZone().equals(this.b)) {
                        calendar3 = (Calendar) calendar3.clone();
                        calendar3.setTimeZone(this.b);
                    }
                    try {
                        for (z zVar : this.d) {
                            zVar.b(sb, calendar3);
                        }
                        return sb.toString();
                    } catch (IOException e) {
                        throw e;
                    }
                }

                public final Locale e() {
                    return this.c;
                }

                public final boolean equals(Object obj) {
                    if (!(obj instanceof N)) {
                        return false;
                    }
                    N n = (N) obj;
                    return this.a.equals(n.a) && this.b.equals(n.b) && this.c.equals(n.c);
                }

                public final String f() {
                    return this.a;
                }

                public final TimeZone g() {
                    return this.b;
                }

                public final int hashCode() {
                    return (((this.c.hashCode() * 13) + this.b.hashCode()) * 13) + this.a.hashCode();
                }

                protected final x i(int i, int i2) {
                    if (i2 != 1) {
                        return i2 != 2 ? new y(i, i2) : new I(i);
                    }
                    return new L(i);
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.L.P.b("FastDatePrinter[");
                    sbB.append(this.a);
                    sbB.append(",");
                    sbB.append(this.c);
                    sbB.append(",");
                    sbB.append(this.b.getID());
                    sbB.append("]");
                    return sbB.toString();
                }
            }
