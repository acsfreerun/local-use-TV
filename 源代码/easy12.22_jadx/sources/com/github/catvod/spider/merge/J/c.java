            package com.github.catvod.spider.merge.J;

            import com.github.catvod.spider.QiShui;
            import java.util.Comparator;
            import java.util.HashMap;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c implements Comparator<com.github.catvod.spider.merge.p028c.e> {
                public final /* synthetic */ Map a;

                public c(HashMap map) {
                    this.a = map;
                }

                @Override // java.util.Comparator
                public final int compare(com.github.catvod.spider.merge.p028c.e eVar, com.github.catvod.spider.merge.p028c.e eVar2) {
                    com.github.catvod.spider.merge.p028c.e eVar3 = eVar;
                    com.github.catvod.spider.merge.p028c.e eVar4 = eVar2;
                    String strR = QiShui.r(eVar3.b());
                    Map map = this.a;
                    int iIntValue = map.containsKey(strR) ? ((Integer) map.get(QiShui.r(eVar3.b()))).intValue() : map.size();
                    int iIntValue2 = map.containsKey(QiShui.r(eVar4.b())) ? ((Integer) map.get(QiShui.r(eVar4.b()))).intValue() : map.size();
                    if (iIntValue == iIntValue2) {
                        return 0;
                    }
                    return iIntValue < iIntValue2 ? -1 : 1;
                }
            }
