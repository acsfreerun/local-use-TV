            package com.github.catvod.spider.merge.p038m;

            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.I.c;
            import com.github.catvod.spider.merge.L.e;
            import java.util.Iterator;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.m.d, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0299d {
                public static c a(i iVar) {
                    c cVar = new c();
                    while (true) {
                        iVar = iVar.f0();
                        if (iVar == null) {
                            break;
                        }
                        cVar.add(iVar);
                    }
                    if (cVar.size() > 0) {
                        return cVar;
                    }
                    return null;
                }

                public static int b(i iVar, e eVar) {
                    Iterator<i> it = iVar.j0().V().iterator();
                    int i = 1;
                    while (it.hasNext()) {
                        i next = it.next();
                        if (iVar.r0().equals(next.r0()) && eVar.a().contains(next)) {
                            if (iVar == next) {
                                break;
                            }
                            i++;
                        }
                    }
                    return i;
                }

                public static c c(i iVar) {
                    c cVar = new c();
                    while (true) {
                        iVar = iVar.m0();
                        if (iVar == null) {
                            break;
                        }
                        cVar.add(iVar);
                    }
                    if (cVar.size() > 0) {
                        return cVar;
                    }
                    return null;
                }

                public static void d(i iVar, int i) {
                    iVar.c("EL_SAME_TAG_INDEX", String.valueOf(i));
                }

                public static void e(i iVar, int i) {
                    iVar.c("EL_SAME_TAG_ALL_NUM", String.valueOf(i));
                }
            }
