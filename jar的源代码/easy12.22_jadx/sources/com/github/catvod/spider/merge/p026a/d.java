            package com.github.catvod.spider.merge.p026a;

            import android.app.AlertDialog;
            import android.content.DialogInterface;
            import android.util.Log;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import java.io.File;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class d implements DialogInterface.OnClickListener {
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String str = null;
                    switch (((AlertDialog) dialogInterface).getListView().getCheckedItemPosition()) {
                        case 0:
                            str = "UC原画";
                            break;
                        case 1:
                            str = "UC普画";
                            break;
                        case 2:
                            str = "UC无限";
                            break;
                        case 3:
                            str = "UC原画|UC普画";
                            break;
                        case 4:
                            str = "UC普画|UC原画";
                            break;
                    }
                    try {
                        File fileD = k.d("/config.json");
                        JSONObject jSONObject = new JSONObject();
                        if (fileD.exists() && ((int) fileD.length()) > 0) {
                            String strA = k.a(fileD);
                            if (strA.length() > 0) {
                                jSONObject = new JSONObject(strA);
                            }
                        }
                        jSONObject.put("ucQuality", str);
                        k.c(fileD, jSONObject.toString());
                        Log.i("Config", "配置已保存到config.json, ucQuality: " + str);
                        I.i("UC画质已更新: " + str);
                        dialogInterface.dismiss();
                    } catch (Exception e) {
                        I.i("画质设置失败: " + e);
                        Log.e("Config", "保存配置失败", e);
                    }
                }
            }
