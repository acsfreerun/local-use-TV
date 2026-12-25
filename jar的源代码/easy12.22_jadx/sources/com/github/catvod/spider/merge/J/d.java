            package com.github.catvod.spider.merge.J;

            import java.util.Comparator;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d implements Comparator<JSONObject> {
                @Override // java.util.Comparator
                public final int compare(JSONObject jSONObject, JSONObject jSONObject2) {
                    int iOptInt = jSONObject2.optInt("bitrate");
                    int iOptInt2 = jSONObject.optInt("bitrate");
                    if (iOptInt == iOptInt2) {
                        return 0;
                    }
                    return iOptInt < iOptInt2 ? -1 : 1;
                }
            }
