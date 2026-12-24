            package com.github.catvod.spider.merge.C0.P;

            import com.github.catvod.spider.merge.C0.S.i;
            import java.util.Locale;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class t extends z {
                private final int h;

                public t(s sVar, InterfaceC0013d interfaceC0013d, int i) {
                    super(sVar, interfaceC0013d, null);
                    this.h = i;
                }

                @Override // java.lang.Throwable
                public final String toString() {
                    String string;
                    String str;
                    int i = this.h;
                    if (i < 0 || i >= ((InterfaceC0013d) b()).size()) {
                        string = "";
                    } else {
                        InterfaceC0013d interfaceC0013d = (InterfaceC0013d) b();
                        int i2 = this.h;
                        String strH = interfaceC0013d.h(i.b(i2, i2));
                        StringBuilder sb = new StringBuilder();
                        for (char c : strH.toCharArray()) {
                            if (c == '\t') {
                                str = "\\t";
                            } else if (c == '\n') {
                                str = "\\n";
                            } else {
                                if (c == '\r') {
                                    str = "\\r";
                                } else {
                                    sb.append(c);
                                }
                            }
                            sb.append(str);
                        }
                        string = sb.toString();
                    }
                    return String.format(Locale.getDefault(), "%s('%s')", t.class.getSimpleName(), string);
                }
            }
