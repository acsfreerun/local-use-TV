            package com.github.catvod.spider.merge.J;

            import com.github.catvod.spider.LocalFile;
            import java.io.File;
            import java.util.Comparator;
            
            /* JADX INFO: loaded from: classes.dex */
            public class r implements Comparator {
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int i = LocalFile.a;
                    return ((File) obj).getName().compareTo(((File) obj2).getName());
                }
            }
