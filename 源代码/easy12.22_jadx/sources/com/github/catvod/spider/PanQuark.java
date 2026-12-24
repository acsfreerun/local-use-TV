            package com.github.catvod.spider;

            import android.app.ProgressDialog;
            import android.content.Context;
            import android.os.Handler;
            import android.os.Looper;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.FM.A.l;
            import com.github.catvod.spider.merge.p027b.w;
            import com.github.catvod.spider.merge.p038m.I;
            import java.io.BufferedInputStream;
            import java.io.File;
            import java.io.FileOutputStream;
            import java.io.InputStream;
            import java.util.ArrayList;
            import java.util.HashMap;
            import java.util.List;
            import okhttp3.OkHttpClient;
            import okhttp3.Request;
            import okhttp3.Response;
            import org.json.JSONArray;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanQuark extends Pan {
                private w h;
                public ProgressDialog i;
                public boolean j;

                private void b(String str, String str2, List<com.github.catvod.spider.merge.p028c.e> list, boolean z, boolean z2) {
                    ArrayList<com.github.catvod.spider.merge.p034i.a> arrayList = new ArrayList();
                    if (z) {
                        this.h.r(str2, arrayList);
                    } else {
                        this.h.u(str, "");
                        this.h.w(str, str2, 1, arrayList);
                    }
                    for (com.github.catvod.spider.merge.p034i.a aVar : arrayList) {
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        eVar.j(I.o(str, aVar.b(), str2, aVar.d()));
                        eVar.k(Pan.a(aVar.c()));
                        eVar.l(aVar.f() ? "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png" : "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.m(aVar.e());
                        if (eVar.b().contains(".apk")) {
                            eVar.r(eVar.a());
                        }
                        eVar.p(aVar.f() ? "folder" : "file");
                        if (!z2 || aVar.g()) {
                            list.add(eVar);
                        }
                    }
                }

                public String action(String str) {
                    try {
                        if (isBusy()) {
                            return "";
                        }
                        setBusy(true);
                        Init.run(new Runnable() { // from class: com.github.catvod.spider.PanQuark.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    PanQuark panQuark = PanQuark.this;
                                    ProgressDialog progressDialog = new ProgressDialog(Init.getActivity());
                                    panQuark.i = progressDialog;
                                    progressDialog.setProgressStyle(1);
                                    PanQuark.this.i.setMax(100);
                                    PanQuark.this.i.setCancelable(false);
                                    if (PanQuark.this.isBusy()) {
                                        PanQuark.this.i.show();
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                        JSONObject jSONObjectOptJSONObject = new JSONArray(str).optJSONObject(0);
                        Response responseExecute = new OkHttpClient().newCall(new Request.Builder().url(this.h.ss(new String[]{jSONObjectOptJSONObject.optString("folder"), jSONObjectOptJSONObject.optString("shareId"), jSONObjectOptJSONObject.optString("fileToken")}, "我的夸克原画")).build()).execute();
                        File file = new File(Init.context().getCacheDir(), "quark_" + System.currentTimeMillis() + ".apk");
                        InputStream inputStreamByteStream = responseExecute.body().byteStream();
                        double d = Double.parseDouble(responseExecute.header("Content-Length", "1"));
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamByteStream);
                        byte[] bArr = new byte[4096];
                        long j = 0;
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            j += (long) i;
                            fileOutputStream.write(bArr, 0, i);
                            double d2 = j;
                            Double.isNaN(d2);
                            final int i2 = (int) ((d2 / d) * 100.0d);
                            Init.run(new Runnable() { // from class: com.github.catvod.spider.PanQuark.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (PanQuark.this.i != null) {
                                            PanQuark.this.i.setProgress(i2);
                                        }
                                    } catch (Exception e) {
                                        e.printStackTrace();
                                    }
                                }
                            });
                        }
                        bufferedInputStream.close();
                        fileOutputStream.close();
                        if (file.getName().endsWith(".apk")) {
                            l.f(file);
                            new Handler(Looper.getMainLooper());
                        }
                        Init.run(new Runnable() { // from class: com.github.catvod.spider.PanQuark.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    PanQuark.this.setBusy(false);
                                    if (PanQuark.this.i != null) {
                                        PanQuark.this.i.dismiss();
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        });
                        return "";
                    } catch (Exception e) {
                        Init.run(new Runnable() { // from class: com.github.catvod.spider.PanQuark.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    PanQuark.this.setBusy(false);
                                    if (PanQuark.this.i != null) {
                                        PanQuark.this.i.dismiss();
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                        });
                        return "";
                    }
                }

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(str);
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                            String strOptString = jSONObjectOptJSONObject.optString("shareId");
                            b(strOptString, jSONObjectOptJSONObject.optString("folder"), arrayList, TextUtils.isEmpty(strOptString), false);
                        }
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.i(1, 1, 0, 0);
                        cVar.w(arrayList);
                        return cVar.toString();
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    JSONObject jSONObjectOptJSONObject = new JSONArray(list.get(0)).optJSONObject(0);
                    String strOptString = jSONObjectOptJSONObject.optString("shareId");
                    String strOptString2 = jSONObjectOptJSONObject.optString("parentId");
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(list.get(0));
                    eVar.k("");
                    eVar.l("https://img.youxiguancha.com/29/imgfile/20230817/17092205srh1.png");
                    eVar.m(TextUtils.join("$$$", Config.getMyQuarkOptions()));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<com.github.catvod.spider.merge.p028c.e> arrayList3 = new ArrayList();
                    b(strOptString, strOptString2, arrayList3, TextUtils.isEmpty(strOptString), true);
                    for (com.github.catvod.spider.merge.p028c.e eVar2 : arrayList3) {
                        JSONObject jSONObjectOptJSONObject2 = new JSONArray(eVar2.a()).optJSONObject(0);
                        arrayList2.add(eVar2.b() + "$" + jSONObjectOptJSONObject2.optString("folder") + "+" + strOptString + "+" + jSONObjectOptJSONObject2.optString("fileToken"));
                    }
                    for (int i = 0; i < Config.getMyQuarkOptions().size(); i++) {
                        arrayList.add(TextUtils.join("#", arrayList2));
                    }
                    eVar.n(TextUtils.join("$$$", arrayList));
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        JSONArray jSONArray = new JSONArray("[{\"name\":\"我的夸克网盘\",\"folders\":[{\"shareId\":\"\",\"folder\":\"0\"}]},{\"name\":\"软件商店\",\"folders\":[{\"shareId\":\"ced21ec9556e\",\"folder\":\"0\"}]}]");
                        w wVar = this.h;
                        if (wVar == null || TextUtils.isEmpty(wVar.j())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录夸克账号,请前往【配置中心】登录", "1"));
                        } else {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                arrayList.add(new com.github.catvod.spider.merge.p028c.a(jSONObjectOptJSONObject.optString("folders"), jSONObjectOptJSONObject.optString("name"), "1"));
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        this.h = w.e();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                public boolean isBusy() {
                    return this.j;
                }

                public void setBusy(boolean z) {
                    this.j = z;
                }
            }
