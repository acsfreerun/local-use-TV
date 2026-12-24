            package com.github.catvod.spider.merge.A;

            import android.app.AlertDialog;
            import android.content.DialogInterface;
            import android.util.Log;
            import com.github.catvod.spider.merge.p038m.I;
            import java.io.File;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class j implements DialogInterface.OnClickListener {
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String str = null;
                    switch (((AlertDialog) dialogInterface).getListView().getCheckedItemPosition()) {
                        case 0:
                            str = "https://so.252035.xyz";
                            break;
                        case 1:
                            str = "https://pansou.app";
                            break;
                    }
                    try {
                        File fileD = com.github.catvod.spider.merge.p038m.k.d("/config.json");
                        JSONObject jSONObject = new JSONObject();
                        if (fileD.exists() && ((int) fileD.length()) > 0) {
                            String strA = com.github.catvod.spider.merge.p038m.k.a(fileD);
                            if (strA.length() > 0) {
                                jSONObject = new JSONObject(strA);
                            }
                        }
                        jSONObject.put("pansouUrl", str);
                        com.github.catvod.spider.merge.p038m.k.c(fileD, jSONObject.toString());
                        Log.i("Config", "配置已保存到config.json, PansouURL: " + str);
                        I.i("盘搜域名已设置: \n" + str);
                        dialogInterface.dismiss();
                    } catch (Exception e) {
                        I.i("域名设置失败: " + e);
                        Log.e("Config", "保存配置失败", e);
                    }
                }
            }
