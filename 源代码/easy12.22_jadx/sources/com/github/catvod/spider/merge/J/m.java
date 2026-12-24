            package com.github.catvod.spider.merge.J;

            import com.github.catvod.spider.DongPian;
            import java.io.File;
            import java.util.Comparator;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class m implements Comparator {
                public final /* synthetic */ int a;

                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    switch (this.a) {
                        case 0:
                            int i = DongPian.g;
                            return ((JSONObject) obj2).optInt("preference_weight") - ((JSONObject) obj).optInt("preference_weight");
                        default:
                            return ((File) obj).getName().compareTo(((File) obj2).getName());
                    }
                }
            }
