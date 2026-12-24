            package com.github.catvod.spider.merge.Z;

            import android.os.Handler;
            import android.os.Looper;
            import android.text.TextUtils;
            import java.util.ArrayList;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class a0 implements Runnable {
                private C0285e a;
                private int b;
                private String c;
                private Runnable d;

                public a0(C0285e c0285e, int i, String str, Runnable runnable) {
                    this.a = c0285e;
                    this.b = i;
                    this.c = str;
                    this.d = runnable;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // java.lang.Runnable
                public void run() {
                    List<String> listMaiduidui;
                    C0285e c0285e = this.a;
                    int i = this.b;
                    String str = this.c;
                    Runnable runnable = this.d;
                    c0285e.getClass();
                    switch (i) {
                        case 1:
                            listMaiduidui = C0288h.iqiyi(str);
                            break;
                        case 2:
                            listMaiduidui = C0288h.youku(str);
                            break;
                        case 3:
                            listMaiduidui = C0288h.mango(str);
                            break;
                        case 4:
                            listMaiduidui = C0288h.bilibili(str);
                            break;
                        case 5:
                            listMaiduidui = C0288h.renren(str);
                            break;
                        case 6:
                            listMaiduidui = C0288h.hanjutv(str);
                            break;
                        case 7:
                            listMaiduidui = C0288h.xigua(str);
                            break;
                        case 8:
                            listMaiduidui = C0288h.leshi(str);
                            break;
                        case 9:
                            listMaiduidui = C0288h.maiduidui(str);
                            break;
                        default:
                            listMaiduidui = C0288h.tencent(str);
                            break;
                    }
                    c0285e.c.clear();
                    if (listMaiduidui != null && !listMaiduidui.isEmpty()) {
                        c0285e.c.addAll(listMaiduidui);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : c0285e.c) {
                        if (!TextUtils.isEmpty(str2)) {
                            String[] strArrSplit = str2.split("\\|");
                            if (strArrSplit.length >= 2) {
                                str2 = strArrSplit[0] + "|" + strArrSplit[1];
                            }
                            arrayList.add(str2);
                        }
                    }
                    new Handler(Looper.getMainLooper()).post(new k(c0285e, arrayList, runnable));
                }
            }
