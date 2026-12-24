            package com.github.catvod.spider.merge.C0.d0;

            import java.util.Locale;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum T extends h1 {
                T() {
                    super("RcdataLessthanSign", 10, null);
                }

                /* JADX WARN: Code duplicated, block: B:19:0x0061  */
                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    if (c0014a.y('/')) {
                        q.h();
                        q.a(h1.n);
                        return;
                    }
                    if (!c0014a.C() || q.b() == null) {
                        q.k("<");
                        h1Var = h1.e;
                    } else {
                        StringBuilder sbB = com.github.catvod.spider.merge.C0.d.d.b("</");
                        sbB.append(q.b());
                        String string = sbB.toString();
                        Locale locale = Locale.ENGLISH;
                        if (c0014a.D(string.toLowerCase(locale)) > -1 || c0014a.D(string.toUpperCase(locale)) > -1) {
                            q.k("<");
                            h1Var = h1.e;
                        } else {
                            N nG = q.g(false);
                            nG.s(q.b());
                            q.i = nG;
                            q.o();
                            h1Var = h1.j;
                        }
                    }
                    q.u(h1Var);
                }
            }
