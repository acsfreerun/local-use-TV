            package com.github.catvod.spider.merge.js.q;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class k extends p {
                public final int a;
                public final /* synthetic */ byte b;

                public k(int i, byte b) {
                    this.b = b;
                    this.a = i;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    byte b = this.b;
                    int i = this.a;
                    switch (b) {
                        case 0:
                            return pVar2.L() == i;
                        case 1:
                            return pVar2.L() > i;
                        default:
                            return pVar != pVar2 && pVar2.L() < i;
                    }
                }

                public final String toString() {
                    byte b = this.b;
                    int i = this.a;
                    switch (b) {
                        case 0:
                            return String.format(":eq(%d)", Integer.valueOf(i));
                        case 1:
                            return String.format(":gt(%d)", Integer.valueOf(i));
                        default:
                            return String.format(":lt(%d)", Integer.valueOf(i));
                    }
                }
            }
