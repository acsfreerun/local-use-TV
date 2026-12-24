            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.spider.merge.p027b.j;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class PanBaidu extends Pan {
                private j g;

                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                    ArrayList arrayList = new ArrayList();
                    j jVar = this.g;
                    ArrayList<com.github.catvod.spider.merge.p030e.a> arrayList2 = new ArrayList();
                    jVar.d(str, arrayList2);
                    Collections.sort(arrayList2);
                    for (com.github.catvod.spider.merge.p030e.a aVar : arrayList2) {
                        com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                        String strDd = aVar.dd();
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        if (!str.endsWith("/")) {
                            sb.append("/");
                        }
                        sb.append(strDd);
                        eVar.j(sb.toString());
                        if (aVar.b() == 1) {
                            eVar.k(strDd);
                        } else {
                            eVar.k(strDd + aVar.f());
                        }
                        eVar.l(aVar.b() == 1 ? "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_f.png" : "https://images.cnblogs.com/cnblogs_com/blogs/815326/galleries/2404886/o_240619005852_v.png");
                        eVar.p(aVar.e());
                        arrayList.add(eVar);
                    }
                    arrayList.size();
                    cVar.i(1, 1, Integer.MAX_VALUE, Integer.MAX_VALUE);
                    cVar.w(arrayList);
                    return cVar.toString();
                }

                @Override // com.github.catvod.spider.Pan
                public String detailContent(List<String> list) {
                    String str = list.get(0);
                    int iLastIndexOf = str.lastIndexOf("/");
                    String strSubstring = iLastIndexOf > 0 ? str.substring(0, iLastIndexOf) : str;
                    int iLastIndexOf2 = strSubstring.lastIndexOf("/");
                    String strSubstring2 = iLastIndexOf2 >= 0 ? strSubstring.substring(iLastIndexOf2 + 1) : strSubstring;
                    j jVar = this.g;
                    ArrayList<com.github.catvod.spider.merge.p030e.a> arrayList = new ArrayList();
                    jVar.d(strSubstring, arrayList);
                    Collections.sort(arrayList);
                    StringBuilder sb = new StringBuilder();
                    boolean z = false;
                    for (com.github.catvod.spider.merge.p030e.a aVar : arrayList) {
                        if (aVar.b() != 1) {
                            if (z) {
                                sb.append("#");
                            } else {
                                z = true;
                            }
                            String strDd = aVar.dd();
                            sb.append(strDd);
                            sb.append("$");
                            sb.append(strSubstring);
                            sb.append("/");
                            sb.append(strDd);
                        }
                    }
                    String string = sb.toString();
                    List<String> myBaiduOptions = Config.getMyBaiduOptions();
                    ArrayList arrayList2 = new ArrayList();
                    for (int i = 0; i < myBaiduOptions.size(); i++) {
                        arrayList2.add(string);
                    }
                    String strJoin = TextUtils.join("$$$", arrayList2);
                    String strJoin2 = TextUtils.join("$$$", myBaiduOptions);
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(strSubstring);
                    eVar.k(strSubstring2);
                    eVar.l("https://img1.baidu.com/it/u=3771019812,1738333604&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=500");
                    eVar.m(strJoin2);
                    eVar.n(strJoin);
                    eVar.p("folder");
                    return com.github.catvod.spider.merge.p026a.a.processVodData(com.github.catvod.spider.merge.p028c.c.m(eVar));
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        if (TextUtils.isEmpty(this.g.j())) {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("0", "还未登录百度账号,请前往【配置中心】登录", "1"));
                        } else {
                            arrayList.add(new com.github.catvod.spider.merge.p028c.a("/", "我的百度网盘", "1"));
                        }
                    } catch (Exception unused) {
                    }
                    return com.github.catvod.spider.merge.p028c.c.p(arrayList, new ArrayList());
                }

                @Override // com.github.catvod.spider.Pan
                public void init(Context context, String str) {
                    try {
                        this.g = j.f();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
