            package com.github.catvod.spider.merge.p037l;

            import java.io.File;
            import java.util.Comparator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class e implements Comparator {
                public static final /* synthetic */ e a = new e();

                private /* synthetic */ e() {
                }

                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((File) obj).getName().compareTo(((File) obj2).getName());
                }
            }
