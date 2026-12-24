            package com.github.catvod.spider.merge.FM.G;

            import com.google.protobuf.DescriptorProtos;
            import java.io.Serializable;
            import java.text.ParseException;
            import java.text.ParsePosition;
            import java.util.ArrayList;
            import java.util.Calendar;
            import java.util.Comparator;
            import java.util.Date;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.List;
            import java.util.ListIterator;
            import java.util.Locale;
            import java.util.Map;
            import java.util.TimeZone;
            import java.util.TreeSet;
            import java.util.concurrent.ConcurrentHashMap;
            import java.util.concurrent.ConcurrentMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class t implements Serializable {
                static final Locale g = new Locale("ja", "JP", "JP");
                private static final Comparator<String> h = Comparator.reverseOrder();
                private static final ConcurrentMap<Locale, AbstractC0104o>[] i = new ConcurrentMap[17];
                private static final C0094e j = new C0094e();
                private static final C0095f k = new C0095f();
                private static final C0102m l = new C0102m(1);
                private static final C0102m m = new C0102m(3);
                private static final C0102m n = new C0102m(4);
                private static final C0102m o = new C0102m(6);
                private static final C0102m p = new C0102m(5);
                private static final C0096g q = new C0096g();
                private static final C0102m r = new C0102m(8);
                private static final C0102m s = new C0102m(11);
                private static final C0097h t = new C0097h();
                private static final C0098i u = new C0098i();
                private static final C0102m v = new C0102m(10);
                private static final C0102m w = new C0102m(12);
                private static final C0102m x = new C0102m(13);
                private static final C0102m y = new C0102m(14);
                private final String a;
                private final TimeZone b;
                private final Locale c;
                private final int d;
                private final int e;
                private transient List<C0105p> f;

                /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.G.p>] */
                protected t(String str, TimeZone timeZone, Locale locale) {
                    int i2;
                    this.a = str;
                    this.b = timeZone;
                    Locale localeA = com.github.catvod.spider.merge.FM.C.c.a(locale);
                    this.c = localeA;
                    Calendar calendar = Calendar.getInstance(timeZone, localeA);
                    if (localeA.equals(g)) {
                        i2 = 0;
                    } else {
                        calendar.setTime(new Date());
                        i2 = calendar.get(1) - 80;
                    }
                    int i3 = (i2 / 100) * 100;
                    this.d = i3;
                    this.e = i2 - i3;
                    this.f = new ArrayList();
                    C0106q c0106q = new C0106q(this, calendar);
                    while (true) {
                        C0105p c0105pA = c0106q.a();
                        if (c0105pA == null) {
                            return;
                        } else {
                            this.f.add(c0105pA);
                        }
                    }
                }

                static AbstractC0104o b(t tVar, char c, int i2, Calendar calendar) {
                    int i3;
                    tVar.getClass();
                    if (c != 'y') {
                        if (c != 'z') {
                            switch (c) {
                                case 'D':
                                    return o;
                                case 'E':
                                    i3 = 7;
                                    break;
                                case 'F':
                                    return r;
                                case 'G':
                                    i3 = 0;
                                    break;
                                case 'H':
                                    return s;
                                default:
                                    switch (c) {
                                        case 'K':
                                            return v;
                                        case 'M':
                                            return i2 >= 3 ? tVar.g(2, calendar) : k;
                                        case 'S':
                                            return y;
                                        case 'a':
                                            i3 = 9;
                                            break;
                                        case 'd':
                                            return p;
                                        case 'h':
                                            return u;
                                        case 'k':
                                            return t;
                                        case 'm':
                                            return w;
                                        case 's':
                                            return x;
                                        case 'u':
                                            return q;
                                        case 'w':
                                            return m;
                                        default:
                                            switch (c) {
                                                case 'W':
                                                    return n;
                                                case 'X':
                                                    return C0101l.e(i2);
                                                case 'Y':
                                                    break;
                                                case 'Z':
                                                    if (i2 == 2) {
                                                        return C0101l.d;
                                                    }
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException("Format '" + c + "' not supported");
                                            }
                                            i3 = 15;
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            i3 = 15;
                        }
                        return tVar.g(i3, calendar);
                    }
                    return i2 > 2 ? l : j;
                }

                static Map c(Calendar calendar, Locale locale, int i2, StringBuilder sb) {
                    HashMap map = new HashMap();
                    Locale localeA = com.github.catvod.spider.merge.FM.C.c.a(locale);
                    Map<String, Integer> displayNames = calendar.getDisplayNames(i2, 0, localeA);
                    TreeSet treeSet = new TreeSet(h);
                    for (Map.Entry<String, Integer> entry : displayNames.entrySet()) {
                        String lowerCase = entry.getKey().toLowerCase(localeA);
                        if (treeSet.add(lowerCase)) {
                            map.put(lowerCase, entry.getValue());
                        }
                    }
                    Iterator it = treeSet.iterator();
                    while (it.hasNext()) {
                        j(sb, (String) it.next());
                        sb.append('|');
                    }
                    return map;
                }

                static int d(t tVar, int i2) {
                    int i3 = tVar.d + i2;
                    return i2 >= tVar.e ? i3 : i3 + 100;
                }

                static /* synthetic */ StringBuilder f(StringBuilder sb, String str) {
                    j(sb, str);
                    return sb;
                }

                private AbstractC0104o g(int i2, Calendar calendar) {
                    ConcurrentMap<Locale, AbstractC0104o> concurrentMap;
                    ConcurrentMap<Locale, AbstractC0104o>[] concurrentMapArr = i;
                    synchronized (concurrentMapArr) {
                        if (concurrentMapArr[i2] == null) {
                            concurrentMapArr[i2] = new ConcurrentHashMap(3);
                        }
                        concurrentMap = concurrentMapArr[i2];
                    }
                    AbstractC0104o sVar = concurrentMap.get(this.c);
                    if (sVar == null) {
                        sVar = i2 == 15 ? new s(this.c) : new C0099j(i2, calendar, this.c);
                        AbstractC0104o abstractC0104oPutIfAbsent = concurrentMap.putIfAbsent(this.c, sVar);
                        if (abstractC0104oPutIfAbsent != null) {
                            return abstractC0104oPutIfAbsent;
                        }
                    }
                    return sVar;
                }

                /* JADX WARN: Code duplicated, block: B:20:0x002f  */
                private static StringBuilder j(StringBuilder sb, String str) {
                    for (int i2 = 0; i2 < str.length(); i2++) {
                        char cCharAt = str.charAt(i2);
                        if (cCharAt != '$' && cCharAt != '.' && cCharAt != '?' && cCharAt != '^' && cCharAt != '[' && cCharAt != '\\' && cCharAt != '{' && cCharAt != '|') {
                            switch (cCharAt) {
                                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                case '*':
                                case '+':
                                    sb.append('\\');
                                    break;
                            }
                        } else {
                            sb.append('\\');
                        }
                        sb.append(cCharAt);
                    }
                    if (sb.charAt(sb.length() - 1) == '.') {
                        sb.append('?');
                    }
                    return sb;
                }

                public final boolean equals(Object obj) {
                    if (!(obj instanceof t)) {
                        return false;
                    }
                    t tVar = (t) obj;
                    return this.a.equals(tVar.a) && this.b.equals(tVar.b) && this.c.equals(tVar.c);
                }

                public final Date h(String str) throws ParseException {
                    ParsePosition parsePosition = new ParsePosition(0);
                    Date dateI = i(str, parsePosition);
                    if (dateI != null) {
                        return dateI;
                    }
                    if (!this.c.equals(g)) {
                        throw new ParseException(com.github.catvod.spider.merge.FM.p007g.j.b("Unparseable date: ", str), parsePosition.getErrorIndex());
                    }
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.L.P.b("(The ");
                    sbB.append(this.c);
                    sbB.append(" locale does not support dates before 1868 AD)\nUnparseable date: \"");
                    sbB.append(str);
                    throw new ParseException(sbB.toString(), parsePosition.getErrorIndex());
                }

                public final int hashCode() {
                    return (((this.c.hashCode() * 13) + this.b.hashCode()) * 13) + this.a.hashCode();
                }

                /* JADX WARN: Code duplicated, block: B:13:0x0042  */
                /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.G.p>] */
                public final Date i(String str, ParsePosition parsePosition) {
                    boolean z;
                    C0105p c0105p;
                    int i2;
                    Calendar calendar = Calendar.getInstance(this.b, this.c);
                    calendar.clear();
                    ListIterator listIterator = this.f.listIterator();
                    do {
                        z = false;
                        if (!listIterator.hasNext()) {
                            z = true;
                            break;
                        }
                        c0105p = (C0105p) listIterator.next();
                        if (c0105p.a.a() && listIterator.hasNext()) {
                            AbstractC0104o abstractC0104o = ((C0105p) listIterator.next()).a;
                            listIterator.previous();
                            if (abstractC0104o.a()) {
                                i2 = c0105p.b;
                            } else {
                                i2 = 0;
                            }
                        } else {
                            i2 = 0;
                        }
                    } while (c0105p.a.b(this, calendar, str, parsePosition, i2));
                    if (z) {
                        return calendar.getTime();
                    }
                    return null;
                }

                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.L.P.b("FastDateParser[");
                    sbB.append(this.a);
                    sbB.append(", ");
                    sbB.append(this.c);
                    sbB.append(", ");
                    sbB.append(this.b.getID());
                    sbB.append("]");
                    return sbB.toString();
                }
            }
