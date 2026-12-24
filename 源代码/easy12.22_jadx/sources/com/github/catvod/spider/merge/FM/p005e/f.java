            package com.github.catvod.spider.merge.FM.p005e;

            import java.util.Collections;
            import java.util.Comparator;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class f implements Comparator<c> {
                private final String a;
                private final String b;

                public f(String str, String str2) {
                    this.a = str;
                    this.b = str2;
                }

                public static void a(String str, String str2, List<c> list) {
                    Collections.sort(list, new f(str, str2));
                }

                /* JADX WARN: Code duplicated, block: B:18:0x0043  */
                @Override // java.util.Comparator
                public final int compare(c cVar, c cVar2) {
                    byte b;
                    int iCompareTo;
                    long jE;
                    long jE2;
                    c cVar3 = cVar;
                    c cVar4 = cVar2;
                    boolean zEquals = this.b.equals("asc");
                    String str = this.a;
                    int iHashCode = str.hashCode();
                    if (iHashCode != 3076014) {
                        if (iHashCode != 3373707) {
                            if (iHashCode == 3530753 && str.equals("size")) {
                                b = 1;
                            } else {
                                b = -1;
                            }
                        } else if (str.equals("name")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                    } else if (str.equals("date")) {
                        b = 2;
                    } else {
                        b = -1;
                    }
                    if (b == 0) {
                        iCompareTo = zEquals ? cVar3.c().compareTo(cVar4.c()) : cVar4.c().compareTo(cVar3.c());
                    } else {
                        if (b == 1) {
                            if (zEquals) {
                                jE = cVar3.e();
                                jE2 = cVar4.e();
                            } else {
                                jE = cVar4.e();
                                jE2 = cVar3.e();
                            }
                            return (jE > jE2 ? 1 : (jE == jE2 ? 0 : -1));
                        }
                        if (b != 2) {
                            return -1;
                        }
                        iCompareTo = zEquals ? cVar3.b().compareTo(cVar4.b()) : cVar4.b().compareTo(cVar3.b());
                    }
                    return iCompareTo;
                }
            }
