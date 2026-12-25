            package com.github.catvod.spider.merge.js.o;

            import java.util.ArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class n extends ArrayList {
                public boolean a;

                public n(int i) {
                    super(i);
                    this.a = true;
                }

                public final void a() {
                    ((ArrayList) this).modCount++;
                }

                public final int b() {
                    return ((ArrayList) this).modCount;
                }
            }
