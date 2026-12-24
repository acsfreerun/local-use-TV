            package com.github.catvod.spider;

            import android.app.AlertDialog;
            import android.content.Context;
            import android.content.DialogInterface;
            import android.graphics.Bitmap;
            import android.net.wifi.WifiManager;
            import android.os.Handler;
            import android.os.Looper;
            import android.util.TypedValue;
            import android.widget.EditText;
            import android.widget.ImageView;
            import android.widget.LinearLayout;
            import android.widget.TextView;
            import com.github.catvod.spider.merge.p038m.G;
            import com.github.catvod.spider.merge.p038m.I;
            import com.github.catvod.spider.merge.p038m.k;
            import com.github.catvod.spider.merge.p038m.m;
            import java.io.ByteArrayOutputStream;
            import java.io.File;
            import java.io.InputStream;
            import java.io.OutputStream;
            import java.net.Inet4Address;
            import java.net.InetAddress;
            import java.net.NetworkInterface;
            import java.net.ServerSocket;
            import java.net.Socket;
            import java.net.URLDecoder;
            import java.util.Enumeration;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
/* 33 */    public final class ParseScan {
                private static volatile EditText[] fields;
                private static volatile AlertDialog qrDialog;
                private static ServerSocket server;
                private static volatile TextView statusView;
                private static Thread worker;

/* 34 */        private ParseScan() {
                }

/* 38 */        public static void open(Context context, EditText[] editTextArr) {
                    Bitmap bitmapA;
                    try {
/* 39 */                fields = editTextArr;
/* 40 */                String ip = getIp(context);
/* 41 */                if (ip == null) {
/* 42 */                    I.i("无法获取局域网IP，请检查WiFi");
/* 43 */                    return;
                        }
/* 45 */                if (!startServer(context)) {
/* 46 */                    I.i("启动扫码服务失败");
/* 47 */                    return;
                        }
                        String str = "http://" + ip + ":" + server.getLocalPort() + "/";
                        try {
/* 52 */                    bitmapA = m.a(str);
                        } catch (Throwable th) {
                            bitmapA = null;
                        }
/* 54 */                if (bitmapA == null) {
/* 55 */                    I.i("二维码生成失败");
/* 56 */                    stopServer();
/* 57 */                    return;
                        }
/* 59 */                LinearLayout linearLayout = new LinearLayout(context);
/* 60 */                linearLayout.setOrientation(1);
/* 60 */                int iApplyDimension = (int) TypedValue.applyDimension(1, 16.0f, context.getResources().getDisplayMetrics());
/* 64 */                linearLayout.setPadding(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
/* 65 */                TextView textView = new TextView(context);
/* 66 */                textView.setText("手机扫码后填写解析地址，提交后自动填回");
/* 67 */                textView.setTextSize(14.0f);
/* 68 */                linearLayout.addView(textView);
/* 69 */                ImageView imageView = new ImageView(context);
/* 70 */                imageView.setImageBitmap(bitmapA);
/* 71 */                imageView.setAdjustViewBounds(true);
/* 72 */                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
/* 75 */                layoutParams.topMargin = iApplyDimension;
/* 76 */                linearLayout.addView(imageView, layoutParams);
/* 77 */                TextView textView2 = new TextView(context);
/* 78 */                textView2.setText(str);
/* 79 */                textView2.setTextSize(12.0f);
/* 80 */                linearLayout.addView(textView2);
/* 81 */                TextView textView3 = new TextView(context);
/* 82 */                textView3.setText("等待手机提交...");
/* 83 */                textView3.setTextSize(14.0f);
/* 84 */                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
/* 87 */                layoutParams2.topMargin = iApplyDimension;
/* 88 */                linearLayout.addView(textView3, layoutParams2);
/* 89 */                statusView = textView3;
/* 90 */                AlertDialog.Builder builder = new AlertDialog.Builder(context);
/* 91 */                builder.setTitle("扫码输入");
/* 92 */                builder.setView(linearLayout);
/* 93 */                builder.setNegativeButton("关闭", new DialogInterface.OnClickListener() { // from class: com.github.catvod.spider.ParseScan.1
                            @Override // android.content.DialogInterface.OnClickListener
/* 93 */                    public void onClick(DialogInterface dialogInterface, int i) {
/* 94 */                        dialogInterface.dismiss();
                            }
                        });
/* 96 */                qrDialog = builder.show();
/* 97 */                qrDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.github.catvod.spider.ParseScan.2
                            @Override // android.content.DialogInterface.OnDismissListener
/* 97 */                    public void onDismiss(DialogInterface dialogInterface) {
/* 98 */                        ParseScan.stopServer();
                            }
                        });
/* 100 */               G.limitDialogWidthAuto(qrDialog);
                    } catch (Throwable th2) {
/* 102 */               stopServer();
                    }
                }

/* 107 */       private static String getIp(Context context) {
                    int ipAddress;
/* 109 */           WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
/* 110 */           if (wifiManager != null && (ipAddress = wifiManager.getConnectionInfo().getIpAddress()) != 0) {
                        return (ipAddress & 255) + "." + ((ipAddress >> 8) & 255) + "." + ((ipAddress >> 16) & 255) + "." + ((ipAddress >> 24) & 255);
                    }
                    try {
/* 119 */               Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
/* 120 */               while (networkInterfaces.hasMoreElements()) {
/* 121 */                   NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
/* 122 */                   if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
/* 123 */                       Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
/* 124 */                       while (inetAddresses.hasMoreElements()) {
/* 125 */                           InetAddress inetAddressNextElement = inetAddresses.nextElement();
/* 126 */                           if ((inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
/* 128 */                               return inetAddressNextElement.getHostAddress();
                                    }
                                }
                            }
                        }
/* 133 */               return null;
                    } catch (Throwable th) {
/* 133 */               return null;
                    }
                }

/* 137 */       private static boolean startServer(final Context context) {
                    try {
/* 138 */               server = new ServerSocket(0, 50, InetAddress.getByName("0.0.0.0"));
/* 139 */               worker = new Thread(new Runnable() { // from class: com.github.catvod.spider.ParseScan.3
                            @Override // java.lang.Runnable
/* 140 */                   public void run() {
                                while (ParseScan.server != null && !ParseScan.server.isClosed()) {
                                    try {
/* 143 */                               final Socket socketAccept = ParseScan.server.accept();
/* 144 */                               socketAccept.setSoTimeout(12000);
                                        final Context context2 = context;
/* 145 */                               Thread thread = new Thread(new Runnable(this) { // from class: com.github.catvod.spider.ParseScan.3.1
                                            final /* synthetic */ AnonymousClass3 this$0;

                                            {
                                                this.this$0 = this;
                                            }

                                            @Override // java.lang.Runnable
/* 145 */                                   public void run() {
/* 146 */                                       ParseScan.handle(context2, socketAccept);
                                            }
                                        });
/* 148 */                               thread.setDaemon(true);
/* 149 */                               thread.start();
                                    } catch (Throwable th) {
/* 152 */                               return;
                                    }
                                }
                            }
                        }, "EasyParseScan");
/* 154 */               worker.setDaemon(true);
/* 155 */               worker.start();
                        return true;
                    } catch (Throwable th) {
/* 138 */               return false;
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
/* 162 */       public static void stopServer() {
                    try {
/* 163 */               if (server != null) {
                            server.close();
                        }
                    } catch (Throwable th) {
                    }
/* 164 */           server = null;
                }

                /* JADX INFO: Access modifiers changed from: private */
/* 168 */       public static void handle(Context context, Socket socket) {
                    String str;
                    int iIndexOf;
                    int i;
                    try {
                        InputStream inputStream = socket.getInputStream();
/* 170 */               ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
/* 171 */               byte[] bArr = new byte[4096];
/* 174 */               int i2 = 0;
                        int i3 = -1;
                        int i4 = 0;
                        int i5 = 0;
                        while (true) {
                            byte b = 10;
                            byte b2 = 13;
/* 176 */                   if (i4 >= 262144 || (i = inputStream.read(bArr)) < 0) {
                                break;
                                break;
                            }
/* 179 */                   byteArrayOutputStream.write(bArr, i2, i);
/* 180 */                   i4 += i;
/* 181 */                   byte[] byteArray = byteArrayOutputStream.toByteArray();
/* 182 */                   if (i3 < 0) {
/* 183 */                       int i6 = 0;
                                while (true) {
                                    int i7 = i6 + 3;
                                    if (i7 >= byteArray.length) {
                                        break;
                                    }
/* 184 */                           if (byteArray[i6] != b2 || byteArray[i6 + 1] != b || byteArray[i6 + 2] != b2 || byteArray[i7] != b) {
/* 183 */                               i6++;
                                        b = 10;
                                        b2 = 13;
                                    } else {
/* 186 */                               int i8 = i6 + 4;
                                        int i9 = i5;
                                        for (String str2 : new String(byteArray, 0, i6, "ISO-8859-1").split("\r\n")) {
/* 191 */                                   if (str2.toLowerCase().startsWith("content-length:")) {
                                                try {
/* 193 */                                           i9 = Integer.parseInt(str2.substring(15).trim());
                                                } catch (Throwable th) {
                                                }
                                            }
                                        }
/* 198 */                               i3 = i8;
                                        i5 = i9;
                                        break;
                                    }
                                }
                            }
/* 202 */                   if (i3 >= 0 && i4 >= i3 + i5) {
                                break;
                            } else {
/* 203 */                       i2 = 0;
                            }
                        }
/* 204 */               byte[] byteArray2 = byteArrayOutputStream.toByteArray();
/* 206 */               int i10 = 0;
/* 207 */               while (i10 < byteArray2.length && byteArray2[i10] != 13 && byteArray2[i10] != 10) {
                            i10++;
                        }
/* 209 */               String[] strArrSplit = new String(byteArray2, 0, i10, "ISO-8859-1").split(" ");
/* 210 */               String str3 = strArrSplit.length > 1 ? strArrSplit[1] : "/";
                        if (i3 > 0 && i5 > 0 && byteArray2.length >= i3 + i5) {
/* 213 */                   str = new String(byteArray2, i3, i5, "UTF-8");
                        } else {
/* 215 */                   str = "";
                        }
                        final String[] strArr = {"", "", ""};
                        for (String str4 : ((str.length() != 0 || (iIndexOf = str3.indexOf(63)) < 0) ? str : str3.substring(iIndexOf + 1)).split("&")) {
/* 223 */                   int iIndexOf2 = str4.indexOf(61);
/* 224 */                   if (iIndexOf2 > 0) {
                                try {
/* 212 */                           String strDecode = URLDecoder.decode(str4.substring(0, iIndexOf2), "UTF-8");
/* 212 */                           String strDecode2 = URLDecoder.decode(str4.substring(iIndexOf2 + 1), "UTF-8");
/* 231 */                           if (strDecode.equals("a")) {
                                        strArr[0] = strDecode2;
                                    } else if (strDecode.equals("b")) {
                                        strArr[1] = strDecode2;
                                    } else if (strDecode.equals("c")) {
                                        strArr[2] = strDecode2;
                                    }
                                } catch (Throwable th2) {
                                }
                            }
                        }
/* 235 */               if (str3.startsWith("/submit")) {
/* 238 */                   new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.github.catvod.spider.ParseScan.4
                                @Override // java.lang.Runnable
/* 239 */                       public void run() {
/* 240 */                           ParseScan.apply(strArr);
                                }
                            });
/* 169 */                   sendHtml(socket, "<meta charset='utf-8'><h1>" + ("提交成功<br>len=" + i5 + " body=" + str.replace("<", "&lt;") + "<br>1=" + strArr[0].replace("<", "&lt;") + "<br>2=" + strArr[1].replace("<", "&lt;") + "<br>3=" + strArr[2].replace("<", "&lt;") + "<br>请回到电视点击确定保存") + "</h1>");
/* 280 */                   return;
                        }
                        String[] strArr2 = {"<!DOCTYPE html><html><head><meta charset=\"utf-8\">", "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">", "<title>Easy: 自定义地址</title>", "<style>", "body{margin:0;padding:16px;background:#f2f2f2;font-family:-webkit-system-ui,Arial,sans-serif}", "h1{font-size:22px;text-align:center;margin:8px 0 20px}", "label{display:block;font-size:15px;color:#333;margin-top:16px}", "input{width:100%;box-sizing:border-box;font-size:16px;padding:12px;margin-top:6px;", "border:1px solid #ccc;border-radius:6px;background:#fff}", "button{width:100%;font-size:17px;padding:14px;margin-top:24px;color:#fff;", "background:#ff9800;border:0;border-radius:6px}", "p{font-size:14px;color:#666;text-align:center}", "</style></head><body>", "<h1>Easy: 自定义地址</h1>", "<form action=\"/submit\" method=\"post\">", "<label>解析地址1</label><input name=\"a\" placeholder=\"请输入解析1\">", "<label>解析地址2</label><input name=\"b\" placeholder=\"请输入解析2\">", "<label>解析地址3</label><input name=\"c\" placeholder=\"请输入解析3\">", "<button type=\"submit\">提交到电视</button>", "</form></body></html>"};
/* 273 */               StringBuilder sb = new StringBuilder();
                        for (int i11 = 0; i11 < 20; i11++) {
                            sb.append(strArr2[i11]);
                        }
/* 169 */               sendHtml(socket, sb.toString());
                    } catch (Throwable th3) {
                        try {
/* 278 */                   socket.close();
                        } catch (Throwable th4) {
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Code duplicated, block: B:38:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
/* 282 */       public static void apply(String[] strArr) {
                    Object th;
                    int i;
/* 284 */           StringBuilder sb = new StringBuilder();
/* 286 */           int i2 = 0;
                    try {
                        if (fields != null) {
/* 287 */                   i = 0;
                            while (i2 < 3) {
                                try {
                                    if (i2 >= strArr.length) {
                                        break;
                                    }
                                    try {
/* 289 */                               if (strArr[i2] != null && strArr[i2].length() > 0) {
/* 290 */                                   fields[i2].setText(strArr[i2]);
/* 291 */                                   i++;
                                        }
                                    } catch (Throwable th2) {
/* 283 */                               sb.append("e" + i2 + "=" + th2.getClass().getSimpleName() + " ");
                                    }
/* 287 */                           i2++;
                                } catch (Throwable th3) {
/* 300 */                           th = th3;
/* 283 */                           sb.append("outer=" + th.getClass().getSimpleName() + " ");
                                    i2 = i;
/* 304 */                           persist(strArr);
/* 305 */                           if (statusView != null) {
                                        try {
/* 306 */                                   statusView.setText("已回填电视 " + i2 + "/3 " + String.valueOf(sb));
                                        } catch (Throwable th4) {
                                        }
                                    }
                                    I.i("已回填电视 " + i2 + "/3 " + String.valueOf(sb));
                                }
                            }
/* 287 */                   i2 = i;
                        } else {
/* 298 */                   sb.append("fields=null ");
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        i = 0;
                    }
/* 304 */           persist(strArr);
/* 305 */           if (statusView != null) {
/* 306 */               statusView.setText("已回填电视 " + i2 + "/3 " + String.valueOf(sb));
                    }
                    I.i("已回填电视 " + i2 + "/3 " + String.valueOf(sb));
                }

/* 314 */       private static void persist(String[] strArr) {
                    String strA;
                    try {
/* 315 */               File fileD = k.d("/config.json");
/* 316 */               JSONObject jSONObject = new JSONObject();
/* 317 */               if (fileD != null && fileD.exists() && fileD.length() > 0 && (strA = k.a(fileD)) != null && strA.length() > 0) {
                            jSONObject = new JSONObject(strA);
                        }
/* 321 */               StringBuilder sb = new StringBuilder();
/* 322 */               int i = 0;
                        while (i < 3) {
/* 323 */                   if (i > 0) {
                                sb.append("+++");
                            }
/* 324 */                   sb.append((i >= strArr.length || strArr[i] == null) ? "" : strArr[i]);
/* 322 */                   i++;
                        }
/* 326 */               jSONObject.put("user_jiexi", sb.toString());
/* 327 */               k.c(fileD, jSONObject.toString());
                    } catch (Throwable th) {
                    }
                }

/* 332 */       private static void sendHtml(Socket socket, String str) {
                    try {
/* 333 */               byte[] bytes = str.getBytes("UTF-8");
/* 334 */               OutputStream outputStream = socket.getOutputStream();
/* 339 */               outputStream.write(("HTTP/1.1 200 OK\r\nContent-Type: text/html; charset=utf-8\r\nContent-Length: " + bytes.length + "\r\nConnection: close\r\n\r\n").getBytes("ASCII"));
/* 340 */               outputStream.write(bytes);
/* 341 */               outputStream.flush();
                    } catch (Throwable th) {
                    }
                    try {
/* 343 */               socket.close();
                    } catch (Throwable th2) {
                    }
                }
            }
