            package com.github.catvod.spider.merge.J;

            import com.github.catvod.spider.DongPian;
            import java.util.Comparator;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class l implements Comparator {
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int i = DongPian.g;
                    return ((JSONObject) obj2).optInt("preference_weight") - ((JSONObject) obj).optInt("preference_weight");
                }
            }
