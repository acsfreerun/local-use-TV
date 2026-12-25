            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i extends p {
                public final String a;
                public final String b;
                public final /* synthetic */ byte c;

                public i(String str, String str2, byte b) {
                    this.c = b;
                    com.github.catvod.spider.merge.js.m.g.c(str);
                    this.a = com.github.catvod.spider.merge.js.n.b.d(str);
                    if ((str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""))) {
                        com.github.catvod.spider.merge.js.m.g.a("Quoted value must have content", str2.length() > 1);
                        str2 = str2.substring(1, str2.length() - 1);
                    }
                    this.b = com.github.catvod.spider.merge.js.n.b.c(str2);
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    switch (this.c) {
                        case 0:
                            return 3;
                        case 1:
                            return 6;
                        case 2:
                            return 4;
                        case 3:
                            return 3;
                        default:
                            return 4;
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    byte b = this.c;
                    String str = this.b;
                    String str2 = this.a;
                    switch (b) {
                        case 0:
                            return pVar2.k(str2) && str.equalsIgnoreCase(pVar2.b(str2));
                        case 1:
                            return pVar2.k(str2) && com.github.catvod.spider.merge.js.n.b.c(pVar2.b(str2)).contains(str);
                        case 2:
                            return pVar2.k(str2) && com.github.catvod.spider.merge.js.n.b.c(pVar2.b(str2)).endsWith(str);
                        case 3:
                            return !str.equalsIgnoreCase(pVar2.b(str2));
                        default:
                            return pVar2.k(str2) && com.github.catvod.spider.merge.js.n.b.c(pVar2.b(str2)).startsWith(str);
                    }
                }

                public final String toString() {
                    byte b = this.c;
                    String str = this.b;
                    String str2 = this.a;
                    switch (b) {
                        case 0:
                            return "[" + str2 + "=" + str + "]";
                        case 1:
                            return "[" + str2 + "*=" + str + "]";
                        case 2:
                            return "[" + str2 + "$=" + str + "]";
                        case 3:
                            return "[" + str2 + "!=" + str + "]";
                        default:
                            return "[" + str2 + "^=" + str + "]";
                    }
                }
            }
