            package com.github.catvod.spider.merge.Z;

            import android.app.Activity;
            import android.app.Application;
            import android.os.Bundle;
            import android.text.TextUtils;
            import com.github.catvod.crawler.SpiderDebug;
            import org.json.JSONObject;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.Z.b, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final class C0282b implements Application.ActivityLifecycleCallbacks {
                C0282b() {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    String lowerCase = activity.getClass().getName().toLowerCase();
                    SpiderDebug.log("activityName: " + lowerCase);
                    if (lowerCase.contains("videoactivity") || lowerCase.contains("detailactivity") || lowerCase.contains("playactivity")) {
                        String strA = com.github.catvod.spider.merge.p038m.k.a(com.github.catvod.spider.merge.p038m.k.d("/config.json"));
                        String str = "开启";
                        if (!TextUtils.isEmpty(strA)) {
                            try {
                                String strOptString = new JSONObject(strA).optString("danmuSearch");
                                if (!TextUtils.isEmpty(strOptString)) {
                                    str = strOptString;
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if ("关闭".equals(str)) {
                            return;
                        }
                        C0283c c0283c = new C0283c(activity);
                        try {
                            c0283c.e();
                            c0283c.b = true;
                        } catch (Exception unused2) {
                        }
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                }
            }
