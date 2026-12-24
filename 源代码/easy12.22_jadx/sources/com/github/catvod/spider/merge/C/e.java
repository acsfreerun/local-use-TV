            package com.github.catvod.spider.merge.C;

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
            public final class e implements Serializable {
                private static final f[] f = new f[0];
                private static final ConcurrentMap<i, String> g = new ConcurrentHashMap(7);
                private final String a;
                private final TimeZone b;
                private final Locale c;
                private transient f[] d;
                private transient int e;

                private static class a implements f {
                    private final char a;

                    a(char c) {
                        this.a = c;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        ((StringBuilder) appendable).append(this.a);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 1;
                    }
                }

                private static class b implements d {
                    private final d a;

                    b(d dVar) {
                        this.a = dVar;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        this.a.a(appendable, i);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        int i = calendar.get(7);
                        this.a.a(appendable, i != 1 ? i - 1 : 7);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.a.c();
                    }
                }

                private static class c implements f {
                    static final c b = new c(3);
                    static final c c = new c(5);
                    static final c d = new c(6);
                    final int a;

                    c(int i) {
                        this.a = i;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        int i = calendar.get(16) + calendar.get(15);
                        if (i == 0) {
                            ((StringBuilder) appendable).append((CharSequence) "Z");
                            return;
                        }
                        if (i < 0) {
                            ((StringBuilder) appendable).append('-');
                            i = -i;
                        } else {
                            ((StringBuilder) appendable).append('+');
                        }
                        int i2 = i / 3600000;
                        e.a(appendable, i2);
                        int i3 = this.a;
                        if (i3 < 5) {
                            return;
                        }
                        if (i3 == 6) {
                            ((StringBuilder) appendable).append(':');
                        }
                        e.a(appendable, (i / 60000) - (i2 * 60));
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.a;
                    }
                }

                private interface d extends f {
                    void a(Appendable appendable, int i);
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.C.e$e, reason: collision with other inner class name */
                private static class C0001e implements d {
                    private final int a;
                    private final int b;

                    C0001e(int i, int i2) {
                        if (i2 < 3) {
                            throw new IllegalArgumentException();
                        }
                        this.a = i;
                        this.b = i2;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        e.b(appendable, i, this.b);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        a(appendable, calendar.get(this.a));
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.b;
                    }
                }

                private interface f {
                    void b(Appendable appendable, Calendar calendar);

                    int c();
                }

                private static class g implements f {
                    private final String a;

                    g(String str) {
                        this.a = str;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        ((StringBuilder) appendable).append((CharSequence) this.a);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.a.length();
                    }
                }

                private static class h implements f {
                    private final int a;
                    private final String[] b;

                    h(int i, String[] strArr) {
                        this.a = i;
                        this.b = strArr;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        ((StringBuilder) appendable).append((CharSequence) this.b[calendar.get(this.a)]);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        int length = this.b.length;
                        int i = 0;
                        while (true) {
                            length--;
                            if (length < 0) {
                                return i;
                            }
                            int length2 = this.b[length].length();
                            if (length2 > i) {
                                i = length2;
                            }
                        }
                    }
                }

                private static class i {
                    private final TimeZone a;
                    private final int b;
                    private final Locale c;

                    i(TimeZone timeZone, boolean z, int i, Locale locale) {
                        this.a = timeZone;
                        if (z) {
                            this.b = Integer.MIN_VALUE | i;
                        } else {
                            this.b = i;
                        }
                        this.c = com.github.catvod.spider.merge.y.c.a(locale);
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof i)) {
                            return false;
                        }
                        i iVar = (i) obj;
                        return this.a.equals(iVar.a) && this.b == iVar.b && this.c.equals(iVar.c);
                    }

                    public final int hashCode() {
                        return this.a.hashCode() + ((this.c.hashCode() + (this.b * 31)) * 31);
                    }
                }

                private static class j implements f {
                    private final Locale a;
                    private final int b;
                    private final String c;
                    private final String d;

                    j(TimeZone timeZone, Locale locale, int i) {
                        this.a = com.github.catvod.spider.merge.y.c.a(locale);
                        this.b = i;
                        this.c = e.h(timeZone, false, i, locale);
                        this.d = e.h(timeZone, true, i, locale);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        ((StringBuilder) appendable).append((CharSequence) e.h(calendar.getTimeZone(), calendar.get(16) != 0, this.b, this.a));
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return Math.max(this.c.length(), this.d.length());
                    }
                }

                private static class k implements f {
                    static final k b = new k(true);
                    static final k c = new k(false);
                    final boolean a;

                    k(boolean z) {
                        this.a = z;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        int i = calendar.get(16) + calendar.get(15);
                        if (i < 0) {
                            ((StringBuilder) appendable).append('-');
                            i = -i;
                        } else {
                            ((StringBuilder) appendable).append('+');
                        }
                        int i2 = i / 3600000;
                        e.a(appendable, i2);
                        if (this.a) {
                            ((StringBuilder) appendable).append(':');
                        }
                        e.a(appendable, (i / 60000) - (i2 * 60));
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 5;
                    }
                }

                private static class l implements d {
                    private final d a;

                    l(d dVar) {
                        this.a = dVar;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        this.a.a(appendable, i);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        int leastMaximum = calendar.get(10);
                        if (leastMaximum == 0) {
                            leastMaximum = calendar.getLeastMaximum(10) + 1;
                        }
                        this.a.a(appendable, leastMaximum);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.a.c();
                    }
                }

                private static class m implements d {
                    private final d a;

                    m(d dVar) {
                        this.a = dVar;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        this.a.a(appendable, i);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        int maximum = calendar.get(11);
                        if (maximum == 0) {
                            maximum = calendar.getMaximum(11) + 1;
                        }
                        this.a.a(appendable, maximum);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.a.c();
                    }
                }

                private static class n implements d {
                    static final n a = new n();

                    n() {
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        e.a(appendable, i);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        e.a(appendable, calendar.get(2) + 1);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 2;
                    }
                }

                private static class o implements d {
                    private final int a;

                    o(int i) {
                        this.a = i;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        if (i < 100) {
                            e.a(appendable, i);
                        } else {
                            e.b(appendable, i, 2);
                        }
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        a(appendable, calendar.get(this.a));
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 2;
                    }
                }

                private static class p implements d {
                    static final p a = new p();

                    p() {
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        e.a(appendable, i % 100);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        a(appendable, calendar.get(1) % 100);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 2;
                    }
                }

                private static class q implements d {
                    static final q a = new q();

                    q() {
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        if (i >= 10) {
                            e.a(appendable, i);
                        } else {
                            ((StringBuilder) appendable).append((char) (i + 48));
                        }
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        a(appendable, calendar.get(2) + 1);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 2;
                    }
                }

                private static class r implements d {
                    private final int a;

                    r(int i) {
                        this.a = i;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        if (i < 10) {
                            ((StringBuilder) appendable).append((char) (i + 48));
                        } else if (i < 100) {
                            e.a(appendable, i);
                        } else {
                            e.b(appendable, i, 1);
                        }
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        a(appendable, calendar.get(this.a));
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return 4;
                    }
                }

                private static class s implements d {
                    private final d a;

                    s(d dVar) {
                        this.a = dVar;
                    }

                    @Override // com.github.catvod.spider.merge.C.e.d
                    public final void a(Appendable appendable, int i) {
                        this.a.a(appendable, i);
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final void b(Appendable appendable, Calendar calendar) {
                        this.a.a(appendable, calendar.getWeekYear());
                    }

                    @Override // com.github.catvod.spider.merge.C.e.f
                    public final int c() {
                        return this.a.c();
                    }
                }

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
  0x01e9: PHI (r7v12 java.lang.Object) = (r7v29 java.lang.Object), (r7v30 java.lang.Object) binds: [B:113:0x01e1, B:68:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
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
                protected e(String str, TimeZone timeZone, Locale locale) {
                    int length;
                    int iC;
                    String[] strArr;
                    String string;
                    int i2;
                    int length2;
                    char cCharAt;
                    d dVarI;
                    Object sVar;
                    Object hVar;
                    Locale locale2;
                    int i3;
                    int i4;
                    int i5;
                    String strSubstring;
                    String[] strArr2;
                    this.a = str;
                    this.b = timeZone;
                    Locale localeA = com.github.catvod.spider.merge.y.c.a(locale);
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
                    char c2 = 0;
                    int i6 = 0;
                    while (i6 < length3) {
                        iArr[c2] = i6;
                        String str2 = this.a;
                        StringBuilder sb = new StringBuilder();
                        int i7 = iArr[c2];
                        int length4 = str2.length();
                        char cCharAt2 = str2.charAt(i7);
                        int i8 = length3;
                        if ((cCharAt2 < 'A' || cCharAt2 > 'Z') && (cCharAt2 < 'a' || cCharAt2 > 'z')) {
                            char c3 = '\'';
                            sb.append('\'');
                            boolean z = false;
                            while (true) {
                                if (i7 < length4) {
                                    char cCharAt3 = str2.charAt(i7);
                                    if (cCharAt3 == c3) {
                                        int i9 = i7 + 1;
                                        strArr = weekdays;
                                        if (i9 >= length4 || str2.charAt(i9) != '\'') {
                                            z = !z;
                                        } else {
                                            sb.append(cCharAt3);
                                            i7 = i9;
                                        }
                                    } else {
                                        strArr = weekdays;
                                        if (z || ((cCharAt3 < 'A' || cCharAt3 > 'Z') && (cCharAt3 < 'a' || cCharAt3 > 'z'))) {
                                            sb.append(cCharAt3);
                                        } else {
                                            i7--;
                                        }
                                    }
                                    i7++;
                                    c3 = '\'';
                                    weekdays = strArr;
                                }
                                iArr[0] = i7;
                                string = sb.toString();
                                i2 = iArr[0];
                                length2 = string.length();
                                if (length2 == 0) {
                                    f[] fVarArr = (f[]) arrayList.toArray(f);
                                    this.d = fVarArr;
                                    length = fVarArr.length;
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
                                            dVarI = p.a;
                                        } else {
                                            dVarI = i(1, Math.max(length2, 4));
                                        }
                                        hVar = dVarI;
                                        if (cCharAt == 'Y') {
                                            sVar = new s(dVarI);
                                        } else {
                                            sVar = hVar;
                                        }
                                    } else if (cCharAt != 'z') {
                                        i4 = 11;
                                        i5 = 10;
                                        switch (cCharAt) {
                                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                                strSubstring = string.substring(1);
                                                if (strSubstring.length() == 1) {
                                                    sVar = new g(strSubstring);
                                                } else {
                                                    sVar = new a(strSubstring.charAt(0));
                                                }
                                                break;
                                            case 'K':
                                                sVar = i(i5, length2);
                                                break;
                                            case 'M':
                                                if (length2 >= 4) {
                                                    sVar = new h(2, months);
                                                } else if (length2 == 3) {
                                                    hVar = new h(2, shortMonths);
                                                    sVar = hVar;
                                                } else if (length2 == 2) {
                                                    sVar = q.a;
                                                } else {
                                                    sVar = n.a;
                                                }
                                                break;
                                            case 'S':
                                                i5 = 14;
                                                sVar = i(i5, length2);
                                                break;
                                            case 'a':
                                                sVar = new h(9, amPmStrings);
                                                break;
                                            case 'd':
                                                i5 = 5;
                                                sVar = i(i5, length2);
                                                break;
                                            case 'h':
                                                sVar = new l(i(10, length2));
                                                break;
                                            case 'k':
                                                sVar = new m(i(11, length2));
                                                break;
                                            case 'm':
                                                i5 = 12;
                                                sVar = i(i5, length2);
                                                break;
                                            case 's':
                                                i5 = 13;
                                                sVar = i(i5, length2);
                                                break;
                                            case 'u':
                                                sVar = new b(i(7, length2));
                                                break;
                                            case 'w':
                                                i5 = 3;
                                                sVar = i(i5, length2);
                                                break;
                                            default:
                                                switch (cCharAt) {
                                                    case 'D':
                                                        i5 = 6;
                                                        sVar = i(i5, length2);
                                                        break;
                                                    case 'E':
                                                        if (length2 < 4) {
                                                            strArr2 = shortWeekdays;
                                                        } else {
                                                            strArr2 = strArr;
                                                        }
                                                        sVar = new h(7, strArr2);
                                                        break;
                                                    case 'F':
                                                        i5 = 8;
                                                        sVar = i(i5, length2);
                                                        break;
                                                    case 'G':
                                                        sVar = new h(0, eras);
                                                        break;
                                                    default:
                                                        switch (cCharAt) {
                                                            case 'W':
                                                                i4 = 4;
                                                                break;
                                                            case 'X':
                                                                if (length2 != 1) {
                                                                    sVar = c.b;
                                                                } else if (length2 != 2) {
                                                                    sVar = c.c;
                                                                } else {
                                                                    if (length2 == 3) {
                                                                        throw new IllegalArgumentException("invalid number of X");
                                                                    }
                                                                    sVar = c.d;
                                                                }
                                                                break;
                                                            case 'Y':
                                                                if (length2 == 2) {
                                                                    dVarI = p.a;
                                                                } else {
                                                                    dVarI = i(1, Math.max(length2, 4));
                                                                }
                                                                hVar = dVarI;
                                                                if (cCharAt == 'Y') {
                                                                    sVar = hVar;
                                                                } else {
                                                                    sVar = new s(dVarI);
                                                                }
                                                                break;
                                                            case 'Z':
                                                                if (length2 == 1) {
                                                                    sVar = k.c;
                                                                } else if (length2 == 2) {
                                                                    sVar = k.b;
                                                                } else {
                                                                    sVar = c.d;
                                                                }
                                                                break;
                                                            default:
                                                                throw new IllegalArgumentException(com.github.catvod.spider.merge.A.b.a("Illegal pattern component: ", string));
                                                        }
                                                    case 'H':
                                                        sVar = i(i4, length2);
                                                        break;
                                                }
                                                break;
                                        }
                                    } else {
                                        TimeZone timeZone2 = this.b;
                                        if (length2 >= 4) {
                                            locale2 = this.c;
                                            i3 = 1;
                                        } else {
                                            locale2 = this.c;
                                            i3 = 0;
                                        }
                                        sVar = new j(timeZone2, locale2, i3);
                                    }
                                    arrayList.add(sVar);
                                    i6 = i2 + 1;
                                    c2 = 0;
                                    length3 = i8;
                                    weekdays = strArr;
                                }
                            }
                        } else {
                            sb.append(cCharAt2);
                            while (true) {
                                int i10 = i7 + 1;
                                if (i10 < length4 && str2.charAt(i10) == cCharAt2) {
                                    sb.append(cCharAt2);
                                    i7 = i10;
                                }
                            }
                        }
                        strArr = weekdays;
                        iArr[0] = i7;
                        string = sb.toString();
                        i2 = iArr[0];
                        length2 = string.length();
                        if (length2 == 0) {
                            f[] fVarArr2 = (f[]) arrayList.toArray(f);
                            this.d = fVarArr2;
                            length = fVarArr2.length;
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
                                    dVarI = p.a;
                                } else {
                                    dVarI = i(1, Math.max(length2, 4));
                                }
                                hVar = dVarI;
                                if (cCharAt == 'Y') {
                                    sVar = new s(dVarI);
                                } else {
                                    sVar = hVar;
                                }
                            } else if (cCharAt != 'z') {
                                i4 = 11;
                                i5 = 10;
                                switch (cCharAt) {
                                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                        strSubstring = string.substring(1);
                                        if (strSubstring.length() == 1) {
                                            sVar = new g(strSubstring);
                                        } else {
                                            sVar = new a(strSubstring.charAt(0));
                                        }
                                        break;
                                    case 'K':
                                        sVar = i(i5, length2);
                                        break;
                                    case 'M':
                                        if (length2 >= 4) {
                                            sVar = new h(2, months);
                                        } else if (length2 == 3) {
                                            hVar = new h(2, shortMonths);
                                            sVar = hVar;
                                        } else if (length2 == 2) {
                                            sVar = q.a;
                                        } else {
                                            sVar = n.a;
                                        }
                                        break;
                                    case 'S':
                                        i5 = 14;
                                        sVar = i(i5, length2);
                                        break;
                                    case 'a':
                                        sVar = new h(9, amPmStrings);
                                        break;
                                    case 'd':
                                        i5 = 5;
                                        sVar = i(i5, length2);
                                        break;
                                    case 'h':
                                        sVar = new l(i(10, length2));
                                        break;
                                    case 'k':
                                        sVar = new m(i(11, length2));
                                        break;
                                    case 'm':
                                        i5 = 12;
                                        sVar = i(i5, length2);
                                        break;
                                    case 's':
                                        i5 = 13;
                                        sVar = i(i5, length2);
                                        break;
                                    case 'u':
                                        sVar = new b(i(7, length2));
                                        break;
                                    case 'w':
                                        i5 = 3;
                                        sVar = i(i5, length2);
                                        break;
                                    default:
                                        switch (cCharAt) {
                                            case 'D':
                                                i5 = 6;
                                                sVar = i(i5, length2);
                                                break;
                                            case 'E':
                                                if (length2 < 4) {
                                                    strArr2 = shortWeekdays;
                                                } else {
                                                    strArr2 = strArr;
                                                }
                                                sVar = new h(7, strArr2);
                                                break;
                                            case 'F':
                                                i5 = 8;
                                                sVar = i(i5, length2);
                                                break;
                                            case 'G':
                                                sVar = new h(0, eras);
                                                break;
                                            default:
                                                switch (cCharAt) {
                                                    case 'W':
                                                        i4 = 4;
                                                        break;
                                                    case 'X':
                                                        if (length2 != 1) {
                                                            sVar = c.b;
                                                        } else if (length2 != 2) {
                                                            sVar = c.c;
                                                        } else {
                                                            if (length2 == 3) {
                                                                throw new IllegalArgumentException("invalid number of X");
                                                            }
                                                            sVar = c.d;
                                                        }
                                                        break;
                                                    case 'Y':
                                                        if (length2 == 2) {
                                                            dVarI = p.a;
                                                        } else {
                                                            dVarI = i(1, Math.max(length2, 4));
                                                        }
                                                        hVar = dVarI;
                                                        if (cCharAt == 'Y') {
                                                            sVar = hVar;
                                                        } else {
                                                            sVar = new s(dVarI);
                                                        }
                                                        break;
                                                    case 'Z':
                                                        if (length2 == 1) {
                                                            sVar = k.c;
                                                        } else if (length2 == 2) {
                                                            sVar = k.b;
                                                        } else {
                                                            sVar = c.d;
                                                        }
                                                        break;
                                                    default:
                                                        throw new IllegalArgumentException(com.github.catvod.spider.merge.A.b.a("Illegal pattern component: ", string));
                                                }
                                            case 'H':
                                                sVar = i(i4, length2);
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                TimeZone timeZone3 = this.b;
                                if (length2 >= 4) {
                                    locale2 = this.c;
                                    i3 = 1;
                                } else {
                                    locale2 = this.c;
                                    i3 = 0;
                                }
                                sVar = new j(timeZone3, locale2, i3);
                            }
                            arrayList.add(sVar);
                            i6 = i2 + 1;
                            c2 = 0;
                            length3 = i8;
                            weekdays = strArr;
                        }
                    }
                    f[] fVarArr3 = (f[]) arrayList.toArray(f);
                    this.d = fVarArr3;
                    length = fVarArr3.length;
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

                static void a(Appendable appendable, int i2) {
                    StringBuilder sb = (StringBuilder) appendable;
                    sb.append((char) ((i2 / 10) + 48));
                    sb.append((char) ((i2 % 10) + 48));
                }

                static void b(Appendable appendable, int i2, int i3) {
                    int i4;
                    if (i2 < 10000) {
                        if (i2 >= 1000) {
                            i4 = 4;
                        } else if (i2 < 100) {
                            i4 = i2 < 10 ? 1 : 2;
                        } else {
                            i4 = 3;
                        }
                        for (int i5 = i3 - i4; i5 > 0; i5--) {
                            ((StringBuilder) appendable).append('0');
                        }
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    if (i4 != 4) {
                                        return;
                                    }
                                    ((StringBuilder) appendable).append((char) ((i2 / DescriptorProtos.Edition.EDITION_2023_VALUE) + 48));
                                    i2 %= DescriptorProtos.Edition.EDITION_2023_VALUE;
                                }
                                if (i2 >= 100) {
                                    ((StringBuilder) appendable).append((char) ((i2 / 100) + 48));
                                    i2 %= 100;
                                } else {
                                    ((StringBuilder) appendable).append('0');
                                }
                            }
                            if (i2 >= 10) {
                                ((StringBuilder) appendable).append((char) ((i2 / 10) + 48));
                                i2 %= 10;
                            } else {
                                ((StringBuilder) appendable).append('0');
                            }
                        }
                        ((StringBuilder) appendable).append((char) (i2 + 48));
                        return;
                    }
                    char[] cArr = new char[10];
                    int i6 = 0;
                    while (i2 != 0) {
                        cArr[i6] = (char) ((i2 % 10) + 48);
                        i2 /= 10;
                        i6++;
                    }
                    while (i6 < i3) {
                        ((StringBuilder) appendable).append('0');
                        i3--;
                    }
                    while (true) {
                        i6--;
                        if (i6 < 0) {
                            return;
                        } else {
                            ((StringBuilder) appendable).append(cArr[i6]);
                        }
                    }
                }

                private String c(Calendar calendar) throws IOException {
                    StringBuilder sb = new StringBuilder(this.e);
                    try {
                        for (f fVar : this.d) {
                            fVar.b(sb, calendar);
                        }
                        return sb.toString();
                    } catch (IOException e) {
                        throw e;
                    }
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<com.github.catvod.spider.merge.C.e$i, java.lang.String>] */
                static String h(TimeZone timeZone, boolean z, int i2, Locale locale) {
                    i iVar = new i(timeZone, z, i2, locale);
                    ?? r1 = g;
                    String str = (String) r1.get(iVar);
                    if (str != null) {
                        return str;
                    }
                    String displayName = timeZone.getDisplayName(z, i2, locale);
                    String str2 = (String) r1.putIfAbsent(iVar, displayName);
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
                            StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("Unknown class: ");
                            sbA.append(obj == null ? "<null>" : obj.getClass().getName());
                            throw new IllegalArgumentException(sbA.toString());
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
                        for (f fVar : this.d) {
                            fVar.b(sb, calendar3);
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
                    if (!(obj instanceof e)) {
                        return false;
                    }
                    e eVar = (e) obj;
                    return this.a.equals(eVar.a) && this.b.equals(eVar.b) && this.c.equals(eVar.c);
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

                protected final d i(int i2, int i3) {
                    if (i3 != 1) {
                        return i3 != 2 ? new C0001e(i2, i3) : new o(i2);
                    }
                    return new r(i2);
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("FastDatePrinter[");
                    sbA.append(this.a);
                    sbA.append(",");
                    sbA.append(this.c);
                    sbA.append(",");
                    sbA.append(this.b.getID());
                    sbA.append("]");
                    return sbA.toString();
                }
            }
