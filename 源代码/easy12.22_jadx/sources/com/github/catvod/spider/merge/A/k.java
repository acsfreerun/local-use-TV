            package com.github.catvod.spider.merge.A;

            import android.app.AlertDialog;
            import android.content.DialogInterface;
            import android.util.Log;
            import com.github.catvod.spider.merge.p038m.I;
            import java.io.File;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class k implements DialogInterface.OnClickListener {
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String str = null;
                    switch (((AlertDialog) dialogInterface).getListView().getCheckedItemPosition()) {
                        case 0:
                            str = "Go多线程";
                            break;
                        case 1:
                            str = "Java多线程";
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
                        jSONObject.put("proxyMode", str);
                        com.github.catvod.spider.merge.p038m.k.c(fileD, jSONObject.toString());
                        Log.i("Config", "配置已保存到config.json, Multi: " + str);
                        I.i("多线程模式已设置: \n" + str);
                        dialogInterface.dismiss();
                    } catch (Exception e) {
                        I.i("多线程模式设置失败: " + e);
                        Log.e("Config", "保存配置失败", e);
                    }
                }
            }
