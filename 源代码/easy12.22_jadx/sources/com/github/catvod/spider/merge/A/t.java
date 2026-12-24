            package com.github.catvod.spider.merge.A;

            import android.app.Activity;
            import android.app.AlertDialog;
            import android.content.ComponentName;
            import android.content.DialogInterface;
            import android.content.Intent;
            import android.content.pm.PackageManager;
            import android.graphics.drawable.GradientDrawable;
            import android.net.Uri;
            import android.text.TextUtils;
            import android.view.View;
            import android.view.Window;
            import android.widget.Button;
            import android.widget.ImageView;
            import android.widget.LinearLayout;
            import android.widget.TextView;
            import com.github.catvod.crawler.SpiderDebug;
            import com.github.catvod.spider.Init;
            import com.github.catvod.spider.merge.p038m.G;
            import com.github.catvod.spider.merge.p038m.I;
            import java.lang.reflect.InvocationTargetException;
            import java.util.HashMap;
            import java.util.concurrent.Executors;
            import java.util.concurrent.ScheduledExecutorService;
            import java.util.concurrent.TimeUnit;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class t {
                private ScheduledExecutorService c;
                private AlertDialog f;

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.A.t$1, reason: invalid class name */
                final class AnonymousClass1 {
                    static volatile t a = new t();
                }

                t() {
                }

                private void G(String str, String str2, String str3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", str);
                        jSONObject.put("app_ver", "1.8.8.3");
                        jSONObject.put("device_id", str2);
                        jSONObject.put("device_brand", z.device_brand);
                        jSONObject.put("platform", "tv");
                        jSONObject.put("device_name", z.device_name);
                        jSONObject.put("device_model", z.device_model);
                        jSONObject.put("build_device", z.build_device);
                        jSONObject.put("build_product", z.build_product);
                        jSONObject.put("activity_rect", "{}");
                        jSONObject.put("channel", "GENERAL");
                        jSONObject.put("code", str3);
                        HashMap map = new HashMap();
                        map.put("User-Agent", z.a());
                        map.put("Content-Type", "application/json; charset=utf-8");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("http://api.extscreen.com/quarkdrive/token", jSONObject.toString(), map).a());
                        if (jSONObject2.optInt("code") == 200) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                            jSONObjectOptJSONObject.put("start_time", System.currentTimeMillis() / 1000);
                            jSONObjectOptJSONObject.put("device_id", str2);
                            com.github.catvod.spider.merge.p038m.k.c(com.github.catvod.spider.merge.p038m.k.b("/quark_token.txt"), jSONObjectOptJSONObject.toString());
                        }
                    } catch (Exception e) {
                        SpiderDebug.log("getRefreshTokenByTV e:" + e);
                    }
                }

                private void S() {
                    ScheduledExecutorService scheduledExecutorService = this.c;
                    if (scheduledExecutorService != null) {
                        scheduledExecutorService.shutdownNow();
                    }
                    Init.run(new Runnable(this) { // from class: com.github.catvod.spider.merge.A.u
                        public final Object b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((t) this.b).s();
                        }
                    });
                }

                public static /* synthetic */ void b(t tVar, JSONObject jSONObject) {
                    tVar.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    String string = sb.toString();
                    String strOptString = jSONObject.optString("client_id");
                    String strOptString2 = jSONObject.optString("token");
                    String strOptString3 = jSONObject.optString("device_id");
                    String strA = I.a(strOptString3 + string);
                    String str = "https://open-api-drive.quark.cn/oauth/code?req_id=" + strA + "&access_token=&app_ver=1.8.8.3&device_id=" + strOptString3 + z.b() + strOptString + "&scope=netdisk&query_token=" + strOptString2;
                    String strB = a.b(String.format("GET&/oauth/code&%s&kw2dvtd7p4t3pjl2d9ed9yc8yej8kw2d", string));
                    HashMap map = new HashMap();
                    map.put("User-Agent", z.a());
                    map.put("x-pan-tm", string);
                    map.put("host", "open-api-drive.quark.cn");
                    map.put("x-pan-token", strB);
                    map.put("x-pan-client-id", strOptString);
                    try {
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str, map));
                        if (jSONObject2.optInt("status") == 0) {
                            I.i("夸克TV授权成功");
                            tVar.G(strA, strOptString3, jSONObject2.optString("code"));
                            tVar.S();
                        }
                    } catch (Exception e) {
                        SpiderDebug.log("e1: " + e);
                    }
                }

                public static void g(t tVar) {
                    tVar.s();
                }

                public static void j(final t tVar, final JSONObject jSONObject) {
                    try {
                        LinearLayout linearLayout = new LinearLayout(Init.context());
                        linearLayout.setOrientation(1);
                        linearLayout.setGravity(17);
                        linearLayout.setBackgroundColor(G.getBgColor());
                        int iC = I.c(20);
                        linearLayout.setPadding(iC, 0, iC, 0);
                        TextView textView = new TextView(Init.context());
                        textView.setText("请使用夸克浏览器扫描二维码");
                        textView.setTextSize(18.0f);
                        textView.setGravity(17);
                        textView.setTextColor(G.getButtonTextColor());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = I.c(20);
                        layoutParams.bottomMargin = I.c(10);
                        linearLayout.addView(textView, layoutParams);
                        ImageView imageView = new ImageView(Init.context());
                        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        if (!TextUtils.isEmpty(jSONObject.optString("url"))) {
                            imageView.setImageBitmap(com.github.catvod.spider.merge.p038m.m.a(jSONObject.optString("url")));
                        }
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams2.gravity = 17;
                        int iC2 = I.c(0);
                        layoutParams2.topMargin = iC2;
                        layoutParams2.bottomMargin = iC2;
                        linearLayout.addView(imageView, layoutParams2);
                        AlertDialog.Builder cancelable = new AlertDialog.Builder(Init.getActivity()).setView(linearLayout).setOnCancelListener(new DialogInterface.OnCancelListener(tVar) { // from class: com.github.catvod.spider.merge.A.v
                            public final t a;

                            {
                                this.a = tVar;
                            }

                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                                t.g(this.a);
                            }
                        }).setCancelable(true);
                        if (Init.context().getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            AlertDialog alertDialogShow = cancelable.show();
                            Window window = alertDialogShow.getWindow();
                            if (window != null) {
                                GradientDrawable gradientDrawable = new GradientDrawable();
                                gradientDrawable.setShape(0);
                                gradientDrawable.setColor(G.getBgColor());
                                gradientDrawable.setCornerRadius(G.r(24));
                                window.setBackgroundDrawable(gradientDrawable);
                            }
                            G.limitDialogWidthAuto(alertDialogShow);
                            tVar.f = alertDialogShow;
                        } else {
                            cancelable.setNeutralButton("APP授权", (DialogInterface.OnClickListener) null);
                            AlertDialog alertDialogShow2 = cancelable.show();
                            Window window2 = alertDialogShow2.getWindow();
                            if (window2 != null) {
                                GradientDrawable gradientDrawable2 = new GradientDrawable();
                                gradientDrawable2.setShape(0);
                                gradientDrawable2.setColor(G.getBgColor());
                                gradientDrawable2.setCornerRadius(G.r(24));
                                window2.setBackgroundDrawable(gradientDrawable2);
                            }
                            G.limitDialogWidthAuto(alertDialogShow2);
                            Button button = alertDialogShow2.getButton(-3);
                            if (button != null) {
                                button.setTextColor(G.getButtonTextColor());
                            }
                            tVar.f = alertDialogShow2;
                            Button button2 = tVar.f.getButton(-3);
                            if (button2 != null) {
                                button2.setOnClickListener(new View.OnClickListener(tVar, jSONObject) { // from class: com.github.catvod.spider.merge.A.t.2
                                    final t this$0;
                                    final JSONObject val$jsonObject;

                                    {
                                        this.this$0 = tVar;
                                        this.val$jsonObject = jSONObject;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, InvocationTargetException {
                                        String strOptString = this.val$jsonObject.optString("url");
                                        if (TextUtils.isEmpty(strOptString)) {
                                            SpiderDebug.log("URL为空");
                                            return;
                                        }
                                        Activity activity = Init.getActivity();
                                        if (activity == null) {
                                            SpiderDebug.log("Activity为空");
                                            return;
                                        }
                                        String str = "com.quark.browser";
                                        try {
                                            activity.getPackageManager().getPackageInfo("com.quark.browser", 0);
                                        } catch (PackageManager.NameNotFoundException unused) {
                                            str = "com.quark.clouddrive";
                                        }
                                        try {
                                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strOptString));
                                            intent.setComponent(new ComponentName(str, "com.ucpro.MainActivity"));
                                            activity.startActivity(intent);
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            SpiderDebug.log("启动失败：请确认已安装夸克浏览器或夸克网盘");
                                        }
                                    }
                                });
                            }
                        }
                        Init.execute(new Runnable(tVar, jSONObject) { // from class: com.github.catvod.spider.merge.A.y
                            public final t a;
                            public final JSONObject b;

                            {
                                this.a = tVar;
                                this.b = jSONObject;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                t.m(this.a, this.b);
                            }
                        });
                    } catch (Exception e) {
                    }
                }

                public static void m(final t tVar, final JSONObject jSONObject) {
                    tVar.getClass();
                    ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                    tVar.c = scheduledExecutorServiceNewScheduledThreadPool;
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new Runnable(tVar, jSONObject) { // from class: com.github.catvod.spider.merge.A.w
                        public final Object b;
                        public final Object c;

                        {
                            this.b = tVar;
                            this.c = jSONObject;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            t.b((t) this.b, (JSONObject) this.c);
                        }
                    }, 1L, 1L, TimeUnit.SECONDS);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void s() {
                    try {
                        AlertDialog alertDialog = this.f;
                        if (alertDialog != null) {
                            alertDialog.dismiss();
                        }
                        ScheduledExecutorService scheduledExecutorService = this.c;
                        if (scheduledExecutorService != null) {
                            scheduledExecutorService.shutdown();
                        }
                    } catch (Exception e) {
                    }
                }

                public static t t() {
                    return AnonymousClass1.a;
                }

                public final void D() {
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        String string = sb.toString();
                        String strA = I.a(string);
                        String strC = z.c(I.a(strA + string), strA, "d3194e61504e493eb6222857bccfed94");
                        String strB = a.b(String.format("GET&/oauth/authorize&%s&kw2dvtd7p4t3pjl2d9ed9yc8yej8kw2d", string));
                        HashMap map = new HashMap();
                        map.put("User-Agent", z.a());
                        map.put("x-pan-tm", string);
                        map.put("x-pan-token", strB);
                        map.put("content-type", "text/plain;charset=UTF-8");
                        map.put("x-pan-client-id", "d3194e61504e493eb6222857bccfed94");
                        String string2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(strC, map)).getString("query_token");
                        final JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", "https://su.quark.cn/9_iCoPh?uc_param_str=&token=" + string2 + "&client_id=530&uc_biz_str=S%3Acustom%7COPT%3ASAREA%400%7COPT%3AIMMERSIVE%401%7COPT%3ABACK_BTN_STYLE%400");
                        jSONObject.put("token", string2);
                        jSONObject.put("device_id", strA);
                        jSONObject.put("client_id", "d3194e61504e493eb6222857bccfed94");
                        Init.run(new Runnable(this, jSONObject) { // from class: com.github.catvod.spider.merge.A.x
                            public final t b;
                            public final JSONObject c;

                            {
                                this.b = this;
                                this.c = jSONObject;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                t.j(this.b, this.c);
                            }
                        });
                    } catch (Exception e) {
                        SpiderDebug.log("getQRCode e: " + e);
                    }
                }
            }
