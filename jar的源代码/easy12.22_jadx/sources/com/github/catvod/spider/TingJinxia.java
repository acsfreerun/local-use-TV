            package com.github.catvod.spider;

            import android.content.Context;
            import android.text.TextUtils;
            import com.github.catvod.crawler.Spider;
            import com.github.catvod.spider.merge.G.f;
            import com.github.catvod.spider.merge.G.i;
            import com.github.catvod.spider.merge.H.g;
            import com.github.catvod.spider.merge.p027b.h;
            import com.github.catvod.spider.merge.p027b.v;
            import java.net.URLEncoder;
            import java.nio.charset.StandardCharsets;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Iterator;
            import java.util.LinkedHashMap;
            import java.util.List;
            import java.util.Map;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public class TingJinxia extends Spider {
                public static String a = "https://m.ting15.com";

                /* JADX INFO: renamed from: a, reason: collision with other field name */
                public static final String[][] f9a = {new String[]{"wuxiaxuanhuan", "武侠玄幻"}, new String[]{"kongbulingyi", "恐怖灵异"}, new String[]{"tuilixuanyi", "推理悬疑"}, new String[]{"dushiyanqing", "都市言情"}, new String[]{"jiatinglunli", "家庭伦理"}, new String[]{"wenxuemingzhu", "文学名著"}, new String[]{"jingdianpingshu", "经典评书"}, new String[]{"quyixiqu", "曲艺戏曲"}, new String[]{"xiangshengxiaopin", "相声小品"}};

                public static String b(String str, f fVar) {
                    Iterator<i> it = fVar.n0(".binfo p").iterator();
                    while (it.hasNext()) {
                        String strTrim = it.next().t0().trim();
                        if (strTrim.startsWith(str) && strTrim.length() > str.length()) {
                            return strTrim.substring(str.length()).trim().replace("：", "");
                        }
                    }
                    return "";
                }

                public final f a(String str) {
                    StringBuilder sb;
                    if (TextUtils.isEmpty(str)) {
                        str = a;
                    } else if (!str.startsWith("http")) {
                        if (str.startsWith("//")) {
                            str = "https:".concat(str);
                        } else {
                            if (str.startsWith("/")) {
                                sb = new StringBuilder();
                                sb.append(a);
                            } else {
                                sb = new StringBuilder();
                                sb.append(a);
                                sb.append("/");
                            }
                            sb.append(str);
                            str = sb.toString();
                        }
                    }
                    HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    com.github.catvod.spider.merge.A.a.A(new StringBuilder(), a, "/", mapB, "Referer");
                    mapB.put("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8");
                    return g.d(com.github.catvod.spider.merge.p036k.b.l(str, mapB));
                }

                public final ArrayList c(f fVar) {
                    String str;
                    int iIndexOf;
                    int i;
                    ArrayList arrayList = new ArrayList();
                    com.github.catvod.spider.merge.I.c cVarN0 = fVar.n0(".clist > a[href]");
                    if (cVarN0.isEmpty()) {
                        cVarN0 = fVar.n0("section a[href$=.html]:has(h3)");
                    }
                    for (i iVar : cVarN0) {
                        try {
                            String strTrim = iVar.d("href").trim();
                            if (!strTrim.isEmpty() && !strTrim.startsWith("http") && !strTrim.startsWith("javascript:")) {
                                String strTrim2 = iVar.n0("h3").c().trim();
                                if (strTrim2.startsWith("[") && strTrim2.contains("]") && (iIndexOf = strTrim2.indexOf("]")) >= 0 && (i = iIndexOf + 1) < strTrim2.length()) {
                                    strTrim2 = strTrim2.substring(i).trim();
                                }
                                if (TextUtils.isEmpty(strTrim2)) {
                                    strTrim2 = iVar.t0().trim();
                                }
                                String str2 = strTrim2;
                                String strA = iVar.n0("dt img").a("src");
                                if (TextUtils.isEmpty(strA)) {
                                    strA = iVar.n0("img").a("src");
                                }
                                if (!TextUtils.isEmpty(strA) && !strA.contains("@Referer=")) {
                                    strA = strA + "@Referer=https://m.ting15.com/@User-Agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36";
                                }
                                String str3 = strA;
                                Iterator<i> it = iVar.n0("dd p").iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        str = "听书";
                                        break;
                                    }
                                    String strTrim3 = it.next().t0().trim();
                                    if (strTrim3.startsWith("连载") || strTrim3.startsWith("状态")) {
                                        String strTrim4 = strTrim3.replace("状态：", "").replace("状态:", "").trim();
                                        if (strTrim4.startsWith("连载")) {
                                            strTrim4 = strTrim4.replace("连载：", "").replace("连载:", "").trim();
                                        }
                                        str = strTrim4;
                                        break;
                                    }
                                }
                                if (!TextUtils.isEmpty(str2)) {
                                    arrayList.add(new com.github.catvod.spider.merge.p028c.e(strTrim, str2, str3, str, com.github.catvod.spider.merge.c.e.a.c()));
                                }
                                if (arrayList.size() >= 95) {
                                    break;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    return arrayList;
                }

                /* JADX WARN: Code duplicated, block: B:23:0x0076  */
                /* JADX WARN: Code duplicated, block: B:36:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:39:0x008b A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:42:0x0070 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:43:0x0070 A[SYNTHETIC] */
                public String categoryContent(String str, String str2, boolean z, HashMap<String, String> map) {
                    int iMax;
                    String str3;
                    StringBuilder sb;
                    Iterator<i> it;
                    int iMax2;
                    String strTrim;
                    String[] strArrSplit;
                    try {
                        iMax = Math.max(Integer.parseInt(str2), 1);
                    } catch (Exception unused) {
                        iMax = 1;
                    }
                    if (map == null || !map.containsKey("order") || (str3 = map.get("order")) == null) {
                        str3 = "";
                    }
                    if (TextUtils.isEmpty(str3)) {
                        sb = new StringBuilder("/");
                        sb.append(str);
                        if (iMax <= 1) {
                            sb.append("/");
                        } else {
                            sb.append("/index");
                            sb.append(iMax);
                        }
                        f fVarA = a(sb.toString());
                        ArrayList arrayListC = c(fVarA);
                        it = fVarA.n0(".cpage span").iterator();
                        while (it.hasNext()) {
                            strTrim = it.next().t0().trim();
                            if (!strTrim.contains("/")) {
                                strArrSplit = strTrim.split("/");
                                if (strArrSplit.length >= 2) {
                                    try {
                                        iMax2 = Math.max(Integer.parseInt(strArrSplit[1].trim()), iMax);
                                        return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(arrayListC.size()), Integer.valueOf(arrayListC.size()), arrayListC);
                                    } catch (Exception unused2) {
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        iMax2 = iMax;
                        return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(arrayListC.size()), Integer.valueOf(arrayListC.size()), arrayListC);
                    }
                    sb = new StringBuilder("/");
                    sb.append(str);
                    sb.append("/index");
                    sb.append(iMax);
                    sb.append("-order-");
                    sb.append(str3);
                    sb.append(".html");
                    f fVarA2 = a(sb.toString());
                    ArrayList arrayListC2 = c(fVarA2);
                    it = fVarA2.n0(".cpage span").iterator();
                    while (it.hasNext()) {
                        strTrim = it.next().t0().trim();
                        if (!strTrim.contains("/")) {
                            strArrSplit = strTrim.split("/");
                            if (strArrSplit.length >= 2) {
                                iMax2 = Math.max(Integer.parseInt(strArrSplit[1].trim()), iMax);
                                return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(arrayListC2.size()), Integer.valueOf(arrayListC2.size()), arrayListC2);
                            }
                            continue;
                        }
                    }
                    iMax2 = iMax;
                    return com.github.catvod.spider.merge.p028c.c.b(Integer.valueOf(iMax), Integer.valueOf(iMax2), Integer.valueOf(arrayListC2.size()), Integer.valueOf(arrayListC2.size()), arrayListC2);
                }

                public String detailContent(List<String> list) {
                    String strTrim;
                    String str = list.get(0);
                    f fVarA = a(str);
                    String strTrim2 = fVarA.n0(".binfo h1").c().trim();
                    String strA = fVarA.n0(".bimg img").a("src");
                    if (!TextUtils.isEmpty(strA) && !strA.contains("@Referer=")) {
                        strA = strA.concat("@Referer=https://m.ting15.com/@User-Agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    }
                    String strB = b("作者", fVarA);
                    String strB2 = b("类型", fVarA);
                    String strB3 = b("状态", fVarA);
                    String strB4 = b("播音", fVarA);
                    Iterator<i> it = fVarA.n0(".intro p").iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            strTrim = "";
                            break;
                        }
                        strTrim = it.next().t0().trim();
                        if (!strTrim.isEmpty() && !strTrim.contains("看APP") && strTrim.length() > 20) {
                            break;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (i iVar : fVarA.n0(".plist a.f")) {
                        String strTrim3 = iVar.d("href").trim();
                        String strTrim4 = iVar.t0().trim();
                        if (!strTrim3.isEmpty() && !strTrim4.isEmpty()) {
                            com.github.catvod.spider.merge.A.a.B(strTrim4, "$", strTrim3, arrayList);
                        }
                    }
                    com.github.catvod.spider.merge.p028c.e eVar = new com.github.catvod.spider.merge.p028c.e();
                    eVar.j(str);
                    eVar.k(strTrim2);
                    eVar.l(strA);
                    eVar.h(strTrim);
                    eVar.f(strB);
                    eVar.i(strB4);
                    eVar.e(strB2);
                    eVar.o(strB3);
                    eVar.m("堇夏");
                    eVar.n(TextUtils.join("#", arrayList));
                    return com.github.catvod.spider.merge.p028c.c.m(eVar);
                }

                public String homeContent(boolean z) {
                    ArrayList arrayList = new ArrayList();
                    String[][] strArr = f9a;
                    for (int i = 0; i < 9; i++) {
                        String[] strArr2 = strArr[i];
                        arrayList.add(new com.github.catvod.spider.merge.p028c.a(strArr2[0], strArr2[1]));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        arrayList2 = c(a("/"));
                    } catch (Exception unused) {
                    }
                    if (!z) {
                        return com.github.catvod.spider.merge.p028c.c.p(arrayList, arrayList2);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List listAsList = Arrays.asList(new com.github.catvod.spider.merge.p028c.b("order", "排序", Arrays.asList(new com.github.catvod.spider.merge.c.b.a("全部", ""), new com.github.catvod.spider.merge.c.b.a("热门", "hits"), new com.github.catvod.spider.merge.c.b.a("最新", "addtime"))));
                    for (int i2 = 0; i2 < 9; i2++) {
                        linkedHashMap.put(strArr[i2][0], listAsList);
                    }
                    return com.github.catvod.spider.merge.p028c.c.q(arrayList, arrayList2, linkedHashMap);
                }

                public void init(Context context, String str) {
                    if (!TextUtils.isEmpty(str)) {
                        a = str.trim();
                    }
                    if (a.endsWith("/")) {
                        String str2 = a;
                        a = str2.substring(0, str2.length() - 1);
                    }
                }

                public String playerContent(String str, String str2, List list) {
                    return ParseCfg.resolve(playerContent$EasyParse(str, str2, list));
                }

                public String playerContent$EasyParse(String str, String str2, List<String> list) {
                    com.github.catvod.spider.merge.p028c.c cVarU;
                    if (str2.contains("$")) {
                        str2 = com.github.catvod.spider.merge.A.a.C(str2, 36, 1);
                    }
                    if (!str2.startsWith("/")) {
                        str2 = "/".concat(str2);
                    }
                    f fVarA = a(str2);
                    String strA = fVarA.n0("meta[name=_b]").a("content");
                    String strA2 = fVarA.n0("meta[name=_p]").a("content");
                    String strA3 = fVarA.n0("meta[name=_cp]").a("content");
                    String strA4 = fVarA.n0("meta[name=_c]").a("content");
                    String strA5 = "";
                    if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strA2)) {
                        HashMap mapC = h.c("bookId", strA, "isPay", strA2);
                        if (TextUtils.isEmpty(strA3)) {
                            strA3 = "1";
                        }
                        mapC.put("page", strA3);
                        if (!TextUtils.isEmpty(strA4)) {
                            mapC.put("xt", strA4);
                        }
                        HashMap mapB = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                        com.github.catvod.spider.merge.A.a.A(new StringBuilder(), a, str2, mapB, "Referer");
                        try {
                            String strA6 = com.github.catvod.spider.merge.p036k.b.g(a + "/?s=api-getneoplay", mapC, mapB).a();
                            if (strA6.startsWith("\ufeff")) {
                                strA6 = strA6.substring(1);
                            }
                            JSONObject jSONObject = new JSONObject(strA6);
                            if (jSONObject.optInt("status", 0) == 1) {
                                String strOptString = jSONObject.optString("url", "");
                                try {
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = jSONObject.optString("ourl", "");
                                    }
                                } catch (Exception unused) {
                                }
                                strA5 = strOptString;
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    if (TextUtils.isEmpty(strA5)) {
                        strA5 = fVarA.n0("audio#player").a("src");
                    }
                    HashMap mapB2 = v.b("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36");
                    com.github.catvod.spider.merge.A.a.A(new StringBuilder(), a, "/", mapB2, "Referer");
                    if (TextUtils.isEmpty(strA5)) {
                        cVarU = com.github.catvod.spider.merge.p028c.c.e().u(a + str2);
                    } else {
                        cVarU = com.github.catvod.spider.merge.p028c.c.e().u(strA5);
                    }
                    return cVarU.e((Map<String, String>) mapB2).k(0).toString();
                }

                public String searchContent(String str, boolean z) {
                    return com.github.catvod.spider.merge.p028c.c.n(c(a("/?s=ting-search-wd-" + URLEncoder.encode(str, StandardCharsets.UTF_8.name()))));
                }
            }
