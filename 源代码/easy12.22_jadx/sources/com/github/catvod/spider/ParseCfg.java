            package com.github.catvod.spider;

            import android.app.Activity;
            import android.app.AlertDialog;
            import android.content.DialogInterface;
            import android.util.TypedValue;
            import android.widget.EditText;
            import android.widget.LinearLayout;
            import android.widget.TextView;
            import com.github.catvod.spider.merge.p038m.G;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import java.io.File;
            import java.lang.reflect.InvocationTargetException;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 23 */    public final class ParseCfg {
                private static final String CFG = "/config.json";
                public static final String FLAG = "parseCfg";
                private static final String KEY = "user_jiexi";
                private static final String SEP = "+++";

                public static String resolve(String str) {
                    return ParseFix.resolve(str);
                }

/* 24 */        private ParseCfg() {
                }

/* 28 */        public static boolean handle(String str) {
/* 29 */            if (!FLAG.equals(str)) {
                        return false;
                    }
/* 30 */            Init.run(new Runnable() { // from class: com.github.catvod.spider.ParseCfg.1
                        @Override // java.lang.Runnable
/* 30 */                public void run() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, InvocationTargetException {
/* 31 */                    ParseCfg.show();
                        }
                    });
/* 33 */            return true;
                }

                /* JADX INFO: Access modifiers changed from: private */
/* 36 */        public static void show() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, InvocationTargetException {
/* 37 */            Activity configActivity = Init.getConfigActivity();
/* 38 */            if (configActivity == null) {
                        configActivity = Init.getActivity();
                    }
/* 39 */            if (configActivity == null) {
/* 40 */                I.i("无法打开解析配置");
/* 41 */                return;
                    }
/* 44 */            String[] strArrLoad = load();
/* 45 */            final EditText[] editTextArr = new EditText[3];
/* 47 */            LinearLayout linearLayout = new LinearLayout(configActivity);
/* 48 */            linearLayout.setOrientation(1);
/* 48 */            int iApplyDimension = (int) TypedValue.applyDimension(1, 16.0f, configActivity.getResources().getDisplayMetrics());
/* 52 */            linearLayout.setPadding(iApplyDimension, iApplyDimension, iApplyDimension, 0);
/* 54 */            TextView textView = new TextView(configActivity);
/* 55 */            textView.setText("自定解析使用的解析接口 JSON格式");
/* 56 */            textView.setTextSize(14.0f);
/* 57 */            linearLayout.addView(textView);
/* 59 */            String[] strArr = {"解析地址1", "解析地址2", "解析地址3"};
/* 60 */            String[] strArr2 = {"请输入解析1", "请输入解析2", "请输入解析3"};
/* 45 */            for (int i = 0; i < 3; i++) {
/* 62 */                TextView textView2 = new TextView(configActivity);
/* 63 */                textView2.setText(strArr[i]);
/* 64 */                textView2.setTextSize(15.0f);
/* 65 */                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
/* 68 */                layoutParams.topMargin = iApplyDimension;
/* 69 */                linearLayout.addView(textView2, layoutParams);
/* 71 */                EditText editText = new EditText(configActivity);
/* 72 */                editText.setHint(strArr2[i]);
/* 73 */                editText.setText(strArrLoad[i]);
/* 74 */                editText.setSingleLine(true);
/* 75 */                editText.setInputType(17);
/* 76 */                linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
/* 79 */                editTextArr[i] = editText;
                    }
/* 82 */            AlertDialog.Builder builder = new AlertDialog.Builder(configActivity);
/* 83 */            builder.setTitle("自定义解析地址");
/* 84 */            builder.setView(linearLayout);
/* 85 */            builder.setNegativeButton("扫码输入", new ScanBtn(editTextArr));
/* 85 */            builder.setNeutralButton("取消", (DialogInterface.OnClickListener) null);
/* 86 */            builder.setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.ParseCfg.2
                        @Override // android.content.DialogInterface.OnClickListener
/* 87 */                public void onClick(DialogInterface dialogInterface, int i2) {
/* 88 */                    ParseCfg.save(editTextArr[0].getText().toString(), editTextArr[1].getText().toString(), editTextArr[2].getText().toString());
/* 91 */                    dialogInterface.dismiss();
                        }
                    });
/* 95 */            G.limitDialogWidthAuto(builder.show());
                }

/* 98 */        private static String[] load() {
                    String strA;
                    String strOptString;
/* 99 */            String[] strArr = new String[3];
                    strArr[0] = "";
                    strArr[1] = "";
                    strArr[2] = "";
                    try {
/* 101 */               File fileD = k.d(CFG);
/* 102 */               if (fileD != null && fileD.exists() && fileD.length() > 0 && (strA = k.a(fileD)) != null && strA.length() != 0 && (strOptString = new JSONObject(strA).optString(KEY, "")) != null && strOptString.length() != 0) {
/* 108 */                   String[] strArrSplit = strOptString.split("\\+\\+\\+");
/* 99 */                    for (int i = 0; i < 3 && i < strArrSplit.length; i++) {
/* 110 */                       strArr[i] = strArrSplit[i] == null ? "" : strArrSplit[i];
                            }
/* 113 */                   return strArr;
                        }
/* 107 */               return strArr;
                    } catch (Throwable th) {
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
/* 117 */       public static void save(String str, String str2, String str3) {
                    String strA;
                    try {
                        File fileD = k.d(CFG);
/* 119 */               JSONObject jSONObject = new JSONObject();
/* 120 */               if (fileD != null && fileD.exists() && fileD.length() > 0 && (strA = k.a(fileD)) != null && strA.length() > 0) {
                            jSONObject = new JSONObject(strA);
                        }
/* 124 */               jSONObject.put(KEY, str + SEP + str2 + SEP + str3);
/* 125 */               k.c(fileD, jSONObject.toString());
/* 126 */               I.i("配置成功");
                    } catch (Throwable th) {
                        I.i("配置失败: " + String.valueOf(th));
                    }
                }
            }
