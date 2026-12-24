            package com.github.catvod.spider.merge.FM.G;

            import java.util.Calendar;
            
            /* JADX INFO: loaded from: classes.dex */
            final class A implements z {
                private final String a;

                A(String str) {
                    this.a = str;
                }

                @Override // com.github.catvod.spider.merge.FM.G.z
                public final void b(Appendable appendable, Calendar calendar) {
                    ((StringBuilder) appendable).append((CharSequence) this.a);
                }

                @Override // com.github.catvod.spider.merge.FM.G.z
                public final int c() {
                    return this.a.length();
                }
            }
