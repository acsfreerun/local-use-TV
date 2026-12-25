            package com.github.catvod.spider.merge.js.j;

            import com.github.catvod.net.NetSocket;
            import com.github.catvod.spider.Demo;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class f implements NetSocket.Listener {
                public final /* synthetic */ JsonObject a;

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                public final void accept(NetSocket netSocket, NetSocket.Event event) {
                    JsonObject jsonObject = this.a;
                    Gson gson = Demo.e;
                    synchronized (jsonObject) {
                        try {
                            String str = event.type;
                            switch (str.hashCode()) {
                                case 3417674:
                                    if (str.equals("open")) {
                                        jsonObject.addProperty("state", "已連線");
                                        netSocket.send(new byte[]{0, 127, -128, -1});
                                    }
                                    break;
                                case 94756344:
                                    if (str.equals("close")) {
                                        jsonObject.addProperty("state", "已關閉");
                                    }
                                    break;
                                case 96784904:
                                    if (str.equals("error")) {
                                        jsonObject.addProperty("error", event.error);
                                    }
                                    break;
                                case 954925063:
                                    if (str.equals("message")) {
                                        String str2 = event.binary ? "binary" : "text";
                                        jsonObject.addProperty(str2, Integer.valueOf(jsonObject.get(str2).getAsInt() + 1));
                                    }
                                    break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
