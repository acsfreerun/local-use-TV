            package com.github.catvod.spider.merge.H;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {
                private String a;
                private String b;

                d(a aVar, String str) {
                    aVar.getClass();
                    this.a = aVar.v();
                    this.b = str;
                }

                d(a aVar, String str, Object... objArr) {
                    aVar.getClass();
                    this.a = aVar.v();
                    this.b = String.format(str, objArr);
                }

                public final String toString() {
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("<");
                    sbA.append(this.a);
                    sbA.append(">: ");
                    sbA.append(this.b);
                    return sbA.toString();
                }
            }
