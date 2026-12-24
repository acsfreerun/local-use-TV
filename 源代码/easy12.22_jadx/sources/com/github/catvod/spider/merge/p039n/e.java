            package com.github.catvod.spider.merge.p039n;

            import android.util.Log;
            import com.github.catvod.spider.merge.A.b;
            import com.github.catvod.spider.merge.p038m.k;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {
                private final k c;
                private final int a = 2;
                private final boolean b = true;
                private final String d = "PRETTY_LOGGER";

                public static class a {
                    k a;

                    a() {
                    }
                }

                e(a aVar) {
                    this.c = aVar.a;
                }

                private void b(String str, String str2) {
                    str2.getClass();
                    this.c.getClass();
                    if (str == null) {
                        str = "NO_TAG";
                    }
                    Log.println(3, str, str2);
                }

                private void c(String str, String str2) {
                    str2.getClass();
                    for (String str3 : str2.split(System.getProperty("line.separator"))) {
                        b(str, b.a("│ ", str3));
                    }
                }

                private void d(String str) {
                    b(str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                }

                /* JADX WARN: Code duplicated, block: B:21:0x0045  */
                public final void a(String str, String str2) {
                    String str3;
                    int i;
                    str2.getClass();
                    if (str == null || str.length() == 0) {
                        str3 = this.d;
                    } else {
                        String str4 = this.d;
                        if (str4 == str ? true : (str4 == null || str == null || str4.length() != str.length()) ? false : str4.equals(str)) {
                            str3 = this.d;
                        } else {
                            str3 = this.d + "-" + str;
                        }
                    }
                    b(str3, "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    int length = this.a;
                    StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                    if (this.b) {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("│ Thread: ");
                        sbA.append(Thread.currentThread().getName());
                        b(str3, sbA.toString());
                        d(str3);
                    }
                    stackTrace.getClass();
                    int i2 = 5;
                    while (true) {
                        if (i2 >= stackTrace.length) {
                            i = -1;
                            break;
                        }
                        String className = stackTrace[i2].getClassName();
                        if (!className.equals(d.class.getName()) && !className.equals(c.class.getName())) {
                            i = i2 - 1;
                            break;
                        }
                        i2++;
                    }
                    int i3 = i + 0;
                    if (length + i3 > stackTrace.length) {
                        length = (stackTrace.length - i3) - 1;
                    }
                    String str5 = "";
                    while (length > 0) {
                        int i4 = length + i3;
                        if (i4 < stackTrace.length) {
                            StringBuilder sb = new StringBuilder();
                            sb.append((char) 9474);
                            sb.append(' ');
                            sb.append(str5);
                            String className2 = stackTrace[i4].getClassName();
                            className2.getClass();
                            sb.append(className2.substring(className2.lastIndexOf(".") + 1));
                            sb.append(".");
                            sb.append(stackTrace[i4].getMethodName());
                            sb.append(" ");
                            sb.append(" (");
                            sb.append(stackTrace[i4].getFileName());
                            sb.append(":");
                            sb.append(stackTrace[i4].getLineNumber());
                            sb.append(")");
                            str5 = str5 + "   ";
                            b(str3, sb.toString());
                        }
                        length--;
                    }
                    byte[] bytes = str2.getBytes();
                    int length2 = bytes.length;
                    if (length2 <= 4000) {
                        if (this.a > 0) {
                            d(str3);
                        }
                        c(str3, str2);
                        b(str3, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                        return;
                    }
                    if (this.a > 0) {
                        d(str3);
                    }
                    for (int i5 = 0; i5 < length2; i5 += 4000) {
                        c(str3, new String(bytes, i5, Math.min(length2 - i5, 4000)));
                    }
                    b(str3, "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                }
            }
