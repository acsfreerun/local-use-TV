            package com.github.catvod.spider.merge.FM.M;

            import java.util.Arrays;
            import java.util.List;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.M.e, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0162e extends AbstractC0163f {
                C0162e() {
                }

                C0162e(N... nArr) {
                    List listAsList = Arrays.asList(nArr);
                    if (this.b > 1) {
                        this.a.add(new C0161d(listAsList));
                    } else {
                        this.a.addAll(listAsList);
                    }
                    b();
                }

                @Override // com.github.catvod.spider.merge.FM.M.N
                public final boolean a(com.github.catvod.spider.merge.FM.K.m mVar, com.github.catvod.spider.merge.FM.K.m mVar2) {
                    for (int i = 0; i < this.b; i++) {
                        if (this.a.get(i).a(mVar, mVar2)) {
                            return true;
                        }
                    }
                    return false;
                }

                public final String toString() {
                    return com.github.catvod.spider.merge.FM.J.b.f(this.a, ", ");
                }
            }
