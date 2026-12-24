            package com.github.catvod.spider.merge.N;

            import java.util.LinkedList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g implements com.github.catvod.spider.merge.L.c {
                @Override // com.github.catvod.spider.merge.L.c
                public final com.github.catvod.spider.merge.L.f a(com.github.catvod.spider.merge.L.e eVar, List<com.github.catvod.spider.merge.L.f> list) {
                    LinkedList linkedList = (LinkedList) list;
                    if (linkedList.size() == 1) {
                        return new com.github.catvod.spider.merge.L.f(Boolean.valueOf(!((com.github.catvod.spider.merge.L.f) linkedList.get(0)).a().booleanValue()));
                    }
                    throw new com.github.catvod.spider.merge.P.e("error param in not(bool) function.Please check.");
                }

                @Override // com.github.catvod.spider.merge.L.c
                public final String name() {
                    return "not";
                }
            }
