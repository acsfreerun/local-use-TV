            package com.github.catvod.spider.merge.js.j;

            import com.github.catvod.spider.Demo;
            import com.google.gson.Gson;
            import java.util.AbstractMap;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.Map;
            import java.util.Objects;
            import java.util.concurrent.Callable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class c implements Callable {
                public final /* synthetic */ byte a = 0;

                public /* synthetic */ c() {
                }

                public /* synthetic */ c(Demo demo) {
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    switch (this.a) {
                        case 0:
                            Gson gson = Demo.e;
                            Map.Entry[] entryArr = {new AbstractMap.SimpleEntry("value", "範例資料")};
                            HashMap map = new HashMap(1);
                            Map.Entry entry = entryArr[0];
                            Object key = entry.getKey();
                            Objects.requireNonNull(key);
                            Object value = entry.getValue();
                            Objects.requireNonNull(value);
                            if (map.put(key, value) == null) {
                                return gson.toJson(Collections.unmodifiableMap(map));
                            }
                            a.a(key);
                            return null;
                        default:
                            return Demo.a();
                    }
                }
            }
