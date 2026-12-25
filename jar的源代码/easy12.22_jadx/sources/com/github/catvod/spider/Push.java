            package com.github.catvod.spider;

            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import java.io.File;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class Push extends Spider {
                private Pan a = new Pan();

                public String detailContent(List<String> list) {
                    try {
                        String str = list.get(0);
                        if (TextUtils.isEmpty(str)) {
                            return "";
                        }
                        if (!str.contains("aliyundrive.com") && !str.contains("alipan.com") && !str.contains("pan.quark.cn") && !str.contains("uc.cn") && !str.contains(".189.") && !str.contains(".123") && !str.contains("//123") && !str.contains(".baidu") && !str.contains(".xunlei") && !str.contains(".guangya") && !str.contains(".139")) {
                            if (str.startsWith("file://")) {
                                com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                                eVar.j(str);
                                eVar.n(str);
                                eVar.k("本地视频");
                                eVar.m("本地");
                                eVar.h("");
                                return com.github.catvod.spider.merge.p028c.c.m(eVar);
                            }
                            if (new File(str).exists()) {
                            }
                            com.github.catvod.spider.merge.p028c.e eVar2 = new com.github.catvod.spider.merge.p028c.e();
                            eVar2.j(str);
                            eVar2.n(str);
                            eVar2.k("在线视频");
                            eVar2.m("直连$$$嗅探$$$解析");
                            eVar2.n(str + "$$$" + str + "$$$" + str);
                            eVar2.h("");
                            return com.github.catvod.spider.merge.p028c.c.m(eVar2);
                        }
                        return this.a.detailContent(list);
                    } catch (Exception e) {
                        e.printStackTrace();
                        return "";
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    if (str.contains("阿里") || str.contains("夸克") || str.contains("UC") || str.contains("天翼") || str.contains("123") || str.contains("百度") || str.contains("迅雷") || str.contains("光鸭") || str.contains("移动")) {
                        return this.a.playerContent(str, str2, list);
                    }
                    if (str.equals("直连")) {
                        com.github.catvod.spider.merge.p028c.c cVar = new com.github.catvod.spider.merge.p028c.c();
                        cVar.k(0);
                        cVar.u(str2);
                        return cVar.toString();
                    }
                    if (str.equals("嗅探")) {
                        com.github.catvod.spider.merge.p028c.c cVar2 = new com.github.catvod.spider.merge.p028c.c();
                        cVar2.k(1);
                        cVar2.u(str2);
                        return cVar2.toString();
                    }
                    if (!str.equals("解析")) {
                        com.github.catvod.spider.merge.p028c.c cVar3 = new com.github.catvod.spider.merge.p028c.c();
                        cVar3.u(str2);
                        return cVar3.toString();
                    }
                    com.github.catvod.spider.merge.p028c.c cVar4 = new com.github.catvod.spider.merge.p028c.c();
                    cVar4.k(2);
                    cVar4.f();
                    cVar4.u(str2);
                    return cVar4.toString();
                }
            }
