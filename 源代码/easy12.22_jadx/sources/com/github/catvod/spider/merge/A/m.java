            package com.github.catvod.spider.merge.A;

            import android.app.AlertDialog;
            import android.content.ComponentName;
            import android.content.DialogInterface;
            import android.content.Intent;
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
            import java.util.HashMap;
            import java.util.concurrent.Executors;
            import java.util.concurrent.ScheduledExecutorService;
            import java.util.concurrent.TimeUnit;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class m {
                private ScheduledExecutorService c;
                private AlertDialog f;

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.A.m$1, reason: invalid class name */
                final class AnonymousClass1 {
                    static volatile m a = new m();
                }

                m() {
                }

                private void G(String str, String str2, String str3) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("req_id", str);
                        jSONObject.put("app_ver", "1.7.8");
                        jSONObject.put("device_id", str2);
                        jSONObject.put("device_brand", s.device_brand);
                        jSONObject.put("platform", "tv");
                        jSONObject.put("device_name", s.device_name);
                        jSONObject.put("device_model", s.device_model);
                        jSONObject.put("build_device", s.build_device);
                        jSONObject.put("build_product", s.build_product);
                        jSONObject.put("activity_rect", "{}");
                        jSONObject.put("channel", "UCTVOFFICIALWEB");
                        jSONObject.put("code", str3);
                        HashMap map = new HashMap();
                        map.put("User-Agent", s.a());
                        map.put("Content-Type", "application/json; charset=utf-8");
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.f("http://api.extscreen.com/ucdrive/token", jSONObject.toString(), map).a());
                        if (jSONObject2.optInt("code") == 200) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
                            jSONObjectOptJSONObject.put("start_time", System.currentTimeMillis() / 1000);
                            jSONObjectOptJSONObject.put("device_id", str2);
                            com.github.catvod.spider.merge.p038m.k.c(com.github.catvod.spider.merge.p038m.k.b("/uc_token.txt"), jSONObjectOptJSONObject.toString());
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
                    Init.run(new Runnable(this) { // from class: com.github.catvod.spider.merge.A.n
                        public final Object b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((m) this.b).s();
                        }
                    });
                }

                public static /* synthetic */ void b(m mVar, JSONObject jSONObject) {
                    mVar.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    String string = sb.toString();
                    String strOptString = jSONObject.optString("client_id");
                    String strOptString2 = jSONObject.optString("token");
                    String strOptString3 = jSONObject.optString("device_id");
                    String strA = I.a(strOptString3 + string);
                    String str = "https://open-api-drive.uc.cn/oauth/code?req_id=" + strA + "&access_token=&app_ver=1.7.8&device_id=" + strOptString3 + s.b() + strOptString + "&scope=netdisk&query_token=" + strOptString2;
                    String strB = a.b(String.format("GET&/oauth/code&%s&l3srvtd7p42l0d0x1u8d7yc8ye9kki4d", string));
                    HashMap map = new HashMap();
                    map.put("User-Agent", s.a());
                    map.put("x-pan-tm", string);
                    map.put("host", "open-api-drive.uc.cn");
                    map.put("x-pan-token", strB);
                    map.put("x-pan-client-id", strOptString);
                    try {
                        JSONObject jSONObject2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(str, map));
                        if (jSONObject2.optInt("status") == 0) {
                            I.i("UC TV授权成功");
                            mVar.G(strA, strOptString3, jSONObject2.optString("code"));
                            mVar.S();
                        }
                    } catch (Exception e) {
                        SpiderDebug.log("e1: " + e);
                    }
                }

                public static void g(m mVar) {
                    mVar.s();
                }

                public static void j(final m mVar, final JSONObject jSONObject) {
                    try {
                        LinearLayout linearLayout = new LinearLayout(Init.context());
                        linearLayout.setOrientation(1);
                        linearLayout.setGravity(17);
                        linearLayout.setBackgroundColor(G.getBgColor());
                        int iC = I.c(20);
                        linearLayout.setPadding(iC, 0, iC, 0);
                        TextView textView = new TextView(Init.context());
                        textView.setText("请使用UC浏览器扫描二维码");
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
                        AlertDialog.Builder cancelable = new AlertDialog.Builder(Init.getActivity()).setView(linearLayout).setOnCancelListener(new DialogInterface.OnCancelListener(mVar) { // from class: com.github.catvod.spider.merge.A.o
                            public final m a;

                            {
                                this.a = mVar;
                            }

                            @Override // android.content.DialogInterface.OnCancelListener
                            public final void onCancel(DialogInterface dialogInterface) {
                                m.g(this.a);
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
                            mVar.f = alertDialogShow;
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
                            mVar.f = alertDialogShow2;
                            Button button2 = mVar.f.getButton(-3);
                            if (button2 != null) {
                                button2.setOnClickListener(new View.OnClickListener(mVar, jSONObject) { // from class: com.github.catvod.spider.merge.A.m.2
                                    final m this$0;
                                    final JSONObject val$jsonObject;

                                    {
                                        this.this$0 = mVar;
                                        this.val$jsonObject = jSONObject;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View view) {
                                        String strOptString = this.val$jsonObject.optString("url");
                                        if (TextUtils.isEmpty(strOptString)) {
                                            SpiderDebug.log("URL为空");
                                            return;
                                        }
                                        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strOptString));
                                        intent.setComponent(new ComponentName("com.UCMobile", "com.UCMobile.main.UCMobile"));
                                        Init.getActivity().startActivity(intent);
                                    }
                                });
                            }
                        }
                        Init.execute(new Runnable(mVar, jSONObject) { // from class: com.github.catvod.spider.merge.A.r
                            public final m a;
                            public final JSONObject b;

                            {
                                this.a = mVar;
                                this.b = jSONObject;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                m.m(this.a, this.b);
                            }
                        });
                    } catch (Exception e) {
                    }
                }

                public static void m(final m mVar, final JSONObject jSONObject) {
                    mVar.getClass();
                    ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                    mVar.c = scheduledExecutorServiceNewScheduledThreadPool;
                    scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new Runnable(mVar, jSONObject) { // from class: com.github.catvod.spider.merge.A.p
                        public final Object b;
                        public final Object c;

                        {
                            this.b = mVar;
                            this.c = jSONObject;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            m.b((m) this.b, (JSONObject) this.c);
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

                public static m t() {
                    return AnonymousClass1.a;
                }

                public final void D() {
                    try {
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        String string = sb.toString();
                        String strA = I.a(string);
                        String strC = s.c(I.a(strA + string), strA, "5acf882d27b74502b7040b0c65519aa7");
                        String strB = a.b(String.format("GET&/oauth/authorize&%s&l3srvtd7p42l0d0x1u8d7yc8ye9kki4d", string));
                        HashMap map = new HashMap();
                        map.put("User-Agent", s.a());
                        map.put("x-pan-tm", string);
                        map.put("x-pan-token", strB);
                        map.put("content-type", "text/plain;charset=UTF-8");
                        map.put("x-pan-client-id", "5acf882d27b74502b7040b0c65519aa7");
                        String string2 = new JSONObject(com.github.catvod.spider.merge.p036k.b.l(strC, map)).getString("query_token");
                        final JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", "https://su.uc.cn/9_iCI3h?uc_param_str=&token=" + string2 + "&client_id=528&uc_biz_str=S%3Acustom%7CC%3Atitlebar_fix");
                        jSONObject.put("token", string2);
                        jSONObject.put("device_id", strA);
                        jSONObject.put("client_id", "5acf882d27b74502b7040b0c65519aa7");
                        Init.run(new Runnable(this, jSONObject) { // from class: com.github.catvod.spider.merge.A.q
                            public final m b;
                            public final JSONObject c;

                            {
                                this.b = this;
                                this.c = jSONObject;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                m.j(this.b, this.c);
                            }
                        });
                    } catch (Exception e) {
                        SpiderDebug.log("getQRCode e: " + e);
                    }
                }
            }
