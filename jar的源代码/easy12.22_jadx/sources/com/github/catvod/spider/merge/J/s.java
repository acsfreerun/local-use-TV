            package com.github.catvod.spider.merge.J;

            import com.github.catvod.spider.AnimeGHG;
            import java.util.function.Function;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class s implements Function {
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    byte[] bArr = AnimeGHG.d;
                    return ((JSONObject) obj).optString("desc");
                }
            }
