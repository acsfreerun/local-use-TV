            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.j;
            import java.util.Locale;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class u extends A {
                private final int f;

                public u(t tVar, InterfaceC0208d interfaceC0208d, int i) {
                    super(tVar, interfaceC0208d, null);
                    this.f = i;
                }

                @Override // java.lang.Throwable
                public final String toString() {
                    String string;
                    String str;
                    int i = this.f;
                    if (i < 0 || i >= ((InterfaceC0208d) b()).size()) {
                        string = "";
                    } else {
                        InterfaceC0208d interfaceC0208d = (InterfaceC0208d) b();
                        int i2 = this.f;
                        String strE = interfaceC0208d.e(j.b(i2, i2));
                        StringBuilder sb = new StringBuilder();
                        for (char c : strE.toCharArray()) {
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
                    return String.format(Locale.getDefault(), "%s('%s')", u.class.getSimpleName(), string);
                }
            }
