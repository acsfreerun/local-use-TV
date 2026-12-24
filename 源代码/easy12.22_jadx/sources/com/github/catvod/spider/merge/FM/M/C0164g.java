            package com.github.catvod.spider.merge.FM.M;

            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.IdentityHashMap;
            import java.util.Iterator;
            import java.util.List;
            import javax.annotation.Nullable;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.M.g, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0164g extends ArrayList<com.github.catvod.spider.merge.FM.K.m> {
                public C0164g() {
                }

                public C0164g(int i) {
                    super(i);
                }

                public C0164g(List<com.github.catvod.spider.merge.FM.K.m> list) {
                    super(list);
                }

                public C0164g(com.github.catvod.spider.merge.FM.K.m... mVarArr) {
                    super(Arrays.asList(mVarArr));
                }

                public final String a(String str) {
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        if (mVar.n(str)) {
                            return mVar.c(str);
                        }
                    }
                    return "";
                }

                public final List<String> b(String str) {
                    ArrayList arrayList = new ArrayList(size());
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        if (mVar.n(str)) {
                            arrayList.add(mVar.c(str));
                        }
                    }
                    return arrayList;
                }

                public final List<String> c() {
                    ArrayList arrayList = new ArrayList(size());
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        if (mVar.b0()) {
                            arrayList.add(mVar.v0());
                        }
                    }
                    return arrayList;
                }

                @Override // java.util.ArrayList
                public final Object clone() {
                    C0164g c0164g = new C0164g(size());
                    Iterator<com.github.catvod.spider.merge.FM.K.m> it = iterator();
                    while (it.hasNext()) {
                        c0164g.add(it.next().i());
                    }
                    return c0164g;
                }

                public final C0164g d(int i) {
                    return size() > i ? new C0164g(get(i)) : new C0164g();
                }

                @Nullable
                public final com.github.catvod.spider.merge.FM.K.m e() {
                    if (isEmpty()) {
                        return null;
                    }
                    return get(0);
                }

                public final String f() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        if (sbB.length() != 0) {
                            sbB.append("\n");
                        }
                        sbB.append(mVar.c0());
                    }
                    return com.github.catvod.spider.merge.FM.J.b.h(sbB);
                }

                @Nullable
                public final com.github.catvod.spider.merge.FM.K.m g() {
                    if (isEmpty()) {
                        return null;
                    }
                    return get(size() - 1);
                }

                public final C0164g h(String str) {
                    com.github.catvod.spider.merge.FM.I.c.e(str);
                    N nJ = P.j(str);
                    C0164g c0164g = new C0164g();
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        com.github.catvod.spider.merge.FM.I.c.g(nJ);
                        com.github.catvod.spider.merge.FM.I.c.g(mVar);
                        for (com.github.catvod.spider.merge.FM.K.m mVar2 : C0160c.a(nJ, mVar)) {
                            if (identityHashMap.put(mVar2, Boolean.TRUE) == null) {
                                c0164g.add(mVar2);
                            }
                        }
                    }
                    return c0164g;
                }

                public final String i() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        if (sbB.length() != 0) {
                            sbB.append(" ");
                        }
                        sbB.append(mVar.v0());
                    }
                    return com.github.catvod.spider.merge.FM.J.b.h(sbB);
                }

                @Override // java.util.AbstractCollection
                public final String toString() {
                    StringBuilder sbB = com.github.catvod.spider.merge.FM.J.b.b();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : this) {
                        if (sbB.length() != 0) {
                            sbB.append("\n");
                        }
                        sbB.append(mVar.t());
                    }
                    return com.github.catvod.spider.merge.FM.J.b.h(sbB);
                }
            }
