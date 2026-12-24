            package com.github.catvod.spider.merge.js.n;

            import java.util.function.BinaryOperator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class h implements BinaryOperator {
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    i iVar = (i) obj;
                    i iVar2 = (i) obj2;
                    String strL = j.l(iVar2.a);
                    iVar2.a = null;
                    com.github.catvod.spider.merge.js.m.g.e(iVar.a);
                    iVar.a.append((Object) strL);
                    return iVar;
                }
            }
