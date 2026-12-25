            package com.github.catvod.spider.merge.js.n;

            import java.util.function.BiConsumer;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class g implements BiConsumer {
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    i iVar = (i) obj;
                    CharSequence charSequence = (CharSequence) obj2;
                    com.github.catvod.spider.merge.js.m.g.e(iVar.a);
                    if (!iVar.c) {
                        iVar.a.append(iVar.b);
                    }
                    iVar.a.append((Object) charSequence);
                    iVar.c = false;
                }
            }
