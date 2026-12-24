            package com.github.catvod.spider.merge.FM.X;

            import java.util.LinkedList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g implements com.github.catvod.spider.merge.FM.V.c {
                @Override // com.github.catvod.spider.merge.FM.V.c
                public final com.github.catvod.spider.merge.FM.V.f a(com.github.catvod.spider.merge.FM.V.e eVar, List<com.github.catvod.spider.merge.FM.V.f> list) {
                    LinkedList linkedList = (LinkedList) list;
                    if (linkedList.size() == 1) {
                        return new com.github.catvod.spider.merge.FM.V.f(Boolean.valueOf(!((com.github.catvod.spider.merge.FM.V.f) linkedList.get(0)).a().booleanValue()));
                    }
                    throw new com.github.catvod.spider.merge.FM.Z.e("error param in not(bool) function.Please check.");
                }

                @Override // com.github.catvod.spider.merge.FM.V.c
                public final String name() {
                    return "not";
                }
            }
