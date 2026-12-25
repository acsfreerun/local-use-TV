            package com.github.catvod.spider.merge.A;

            import android.app.AlertDialog;
            import android.content.DialogInterface;
            import android.util.Log;
            import com.github.catvod.spider.merge.p038m.I;
            import java.io.File;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class f implements DialogInterface.OnClickListener {
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String str = null;
                    switch (((AlertDialog) dialogInterface).getListView().getCheckedItemPosition()) {
                        case 0:
                            str = "文件夹视图";
                            break;
                        case 1:
                            str = "文件列表视图";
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
                        jSONObject.put("panView", str);
                        com.github.catvod.spider.merge.p038m.k.c(fileD, jSONObject.toString());
                        Log.i("Config", "配置已保存到config.json, panView: " + str);
                        I.i("云盘搜索视图已设置: " + str);
                        dialogInterface.dismiss();
                    } catch (Exception e) {
                        I.i("搜索视图设置失败: " + e);
                        Log.e("Config", "保存配置失败", e);
                    }
                }
            }
