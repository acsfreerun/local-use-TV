            package com.github.catvod.spider.merge.p027b;

            import com.github.catvod.spider.merge.p038m.I;
            import org.json.JSONException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class Xd implements Runnable {
                public final /* synthetic */ int a;
                public final /* synthetic */ JSONObject b;

                public /* synthetic */ Xd(JSONObject jSONObject, int i) {
                    this.a = i;
                    this.b = jSONObject;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject = this.b;
                    switch (this.a) {
                        case 0:
                            try {
                                I.i(jSONObject.getString("error_description"));
                            } catch (JSONException unused) {
                                return;
                            }
                            break;
                        case 1:
                            try {
                                I.i(jSONObject.getString("share_status_text"));
                            } catch (JSONException unused2) {
                                return;
                            }
                            break;
                        default:
                            try {
                                I.i(jSONObject.getString("message"));
                            } catch (JSONException unused3) {
                                return;
                            }
                            break;
                    }
                }
            }
