            package com.github.catvod.spider.merge.FM.G;

            import java.util.Calendar;
            import java.util.regex.Pattern;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.G.l, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final class C0101l extends AbstractC0103n {
                private static final C0101l b = new C0101l("(Z|(?:[+-]\\d{2}))");
                private static final C0101l c = new C0101l("(Z|(?:[+-]\\d{2}\\d{2}))");
                private static final C0101l d = new C0101l("(Z|(?:[+-]\\d{2}(?::)\\d{2}))");

                C0101l(String str) {
                    this.a = Pattern.compile(str);
                }

                static AbstractC0104o e(int i) {
                    if (i == 1) {
                        return b;
                    }
                    if (i == 2) {
                        return c;
                    }
                    if (i == 3) {
                        return d;
                    }
                    throw new IllegalArgumentException("invalid number of X");
                }

                @Override // com.github.catvod.spider.merge.FM.G.AbstractC0103n
                final void c(Calendar calendar, String str) {
                    calendar.setTimeZone(O.a(str));
                }
            }
