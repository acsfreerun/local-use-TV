            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class C {
                private String a;
                private String b;

                C(C0107a c0107a, String str) {
                    c0107a.getClass();
                    this.a = c0107a.v();
                    this.b = str;
                }

                C(C0107a c0107a, String str, Object... objArr) {
                    c0107a.getClass();
                    this.a = c0107a.v();
                    this.b = String.format(str, objArr);
                }

                public final String toString() {
                    StringBuilder sbB = P.b("<");
                    sbB.append(this.a);
                    sbB.append(">: ");
                    sbB.append(this.b);
                    return sbB.toString();
                }
            }
