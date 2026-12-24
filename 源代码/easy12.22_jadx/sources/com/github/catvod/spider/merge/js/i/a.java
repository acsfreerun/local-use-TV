            package com.github.catvod.spider.merge.js.i;

            import android.text.TextUtils;
            import com.github.catvod.spider.merge.js.m.g;
            import com.github.catvod.spider.merge.js.n.b;
            import com.github.catvod.spider.merge.js.n.c;
            import com.github.catvod.spider.merge.js.n.j;
            import com.github.catvod.spider.merge.js.o.h;
            import com.github.catvod.spider.merge.js.o.i;
            import com.github.catvod.spider.merge.js.o.w;
            import com.github.catvod.spider.merge.js.o.y;
            import com.github.catvod.spider.merge.js.q.e;
            import com.github.catvod.spider.merge.js.q.f;
            import com.github.catvod.spider.merge.js.q.p;
            import com.github.catvod.spider.merge.js.q.v;
            import com.github.catvod.utils.UriUtil;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Locale;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import java.util.stream.Collectors;
            import java.util.stream.Stream;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class a {
                public final Pattern a = Pattern.compile("url\\((.*?)\\)", 40);
                public final Pattern b = Pattern.compile(":eq|:lt|:gt|:first|:last|:not|:even|:odd|:has|:contains|:matches|:empty|^body$|^#");
                public final Pattern c = Pattern.compile("(url|src|href|-original|-src|-play|-url|style)$|^(data-|url-|src-)", 10);
                public final Pattern d = Pattern.compile("^(ftp|magnet|thunder|ws):", 10);
                public final com.github.catvod.spider.merge.js.h.a e = new com.github.catvod.spider.merge.js.h.a();

                /* JADX WARN: Code duplicated, block: B:20:0x0086  */
                /* JADX WARN: Code duplicated, block: B:22:0x0098  */
                /* JADX WARN: Code duplicated, block: B:23:0x00a9  */
                /* JADX WARN: Code duplicated, block: B:25:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:28:0x00d7 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:29:0x00d9  */
                /* JADX WARN: Code duplicated, block: B:31:0x00e4  */
                /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
                /* JADX WARN: Code duplicated, block: B:33:0x00ff  */
                /* JADX WARN: Code duplicated, block: B:35:0x0105  */
                /* JADX WARN: Code duplicated, block: B:36:0x011a  */
                /* JADX WARN: Code duplicated, block: B:38:0x0121  */
                /* JADX WARN: Code duplicated, block: B:43:0x0132  */
                /* JADX WARN: Code duplicated, block: B:45:0x0143 A[LOOP:1: B:44:0x0141->B:45:0x0143, LOOP_END] */
                /* JADX WARN: Multi-variable type inference failed */
                public static e c(i iVar, String str, e eVar) {
                    String str2;
                    ArrayList arrayList;
                    int i;
                    e eVarH;
                    int i2;
                    e eVarH2;
                    int size;
                    int i3;
                    int size2;
                    p pVarJ;
                    Stream streamFilter;
                    ArrayList arrayList2 = null;
                    if (!str.contains(":eq")) {
                        if (str.contains("--")) {
                            String[] strArrSplit = str.split("--");
                            arrayList = new ArrayList(Arrays.asList(strArrSplit));
                            arrayList.remove(0);
                            str2 = strArrSplit[0];
                            i = 0;
                        } else {
                            str2 = str;
                        }
                        if (eVar.isEmpty()) {
                            iVar.getClass();
                            g.c(str2);
                            pVarJ = v.j(str2);
                            if (pVarJ.f()) {
                                pVarJ.e();
                                streamFilter = g.i(iVar, com.github.catvod.spider.merge.js.o.p.class).filter(new f(pVarJ, iVar, (byte) 0));
                            } else {
                                pVarJ.e();
                                streamFilter = g.i(iVar, com.github.catvod.spider.merge.js.o.p.class).filter(new f(pVarJ, iVar, (byte) 1));
                            }
                            eVarH = (e) streamFilter.collect(Collectors.toCollection(new c((byte) 5)));
                            pVarJ.e();
                        } else {
                            eVarH = g.h(str2, eVar);
                        }
                        if (str.contains(":eq")) {
                            if (i < 0) {
                                size2 = eVarH.size() + i;
                                if (eVarH.size() > size2) {
                                    eVarH = new e(Arrays.asList((com.github.catvod.spider.merge.js.o.p) eVarH.get(size2)));
                                } else {
                                    eVarH = new e();
                                }
                            } else if (eVarH.size() > i) {
                                eVarH = new e(Arrays.asList((com.github.catvod.spider.merge.js.o.p) eVarH.get(i)));
                            } else {
                                eVarH = new e();
                            }
                        }
                        if (arrayList != null) {
                            eVarH = eVarH.clone();
                            for (i2 = 0; i2 < arrayList.size(); i2++) {
                                eVarH2 = g.h((String) arrayList.get(i2), eVarH);
                                size = eVarH2.size();
                                i3 = 0;
                                while (i3 < size) {
                                    Object obj = eVarH2.get(i3);
                                    i3++;
                                    ((w) obj).y();
                                }
                            }
                        }
                        return eVarH;
                    }
                    str2 = str.split(":")[0];
                    String str3 = str.split(":")[1];
                    if (str2.contains("--")) {
                        String[] strArrSplit2 = str2.split("--");
                        arrayList2 = new ArrayList(Arrays.asList(strArrSplit2));
                        arrayList2.remove(0);
                        str2 = strArrSplit2[0];
                    } else if (str3.contains("--")) {
                        String[] strArrSplit3 = str3.split("--");
                        ArrayList arrayList3 = new ArrayList(Arrays.asList(strArrSplit3));
                        arrayList3.remove(0);
                        str3 = strArrSplit3[0];
                        arrayList2 = arrayList3;
                    }
                    try {
                        i = Integer.parseInt(str3.replace("eq(", "").replace(")", ""));
                    } catch (Exception unused) {
                        i = 0;
                    }
                    arrayList = arrayList2;
                    if (eVar.isEmpty()) {
                        iVar.getClass();
                        g.c(str2);
                        pVarJ = v.j(str2);
                        if (pVarJ.f()) {
                            pVarJ.e();
                            streamFilter = g.i(iVar, com.github.catvod.spider.merge.js.o.p.class).filter(new f(pVarJ, iVar, (byte) 0));
                        } else {
                            pVarJ.e();
                            streamFilter = g.i(iVar, com.github.catvod.spider.merge.js.o.p.class).filter(new f(pVarJ, iVar, (byte) 1));
                        }
                        eVarH = (e) streamFilter.collect(Collectors.toCollection(new c((byte) 5)));
                        pVarJ.e();
                    } else {
                        eVarH = g.h(str2, eVar);
                    }
                    if (str.contains(":eq")) {
                        if (i < 0) {
                            size2 = eVarH.size() + i;
                            if (eVarH.size() > size2) {
                                eVarH = new e(Arrays.asList((com.github.catvod.spider.merge.js.o.p) eVarH.get(size2)));
                            } else {
                                eVarH = new e();
                            }
                        } else if (eVarH.size() > i) {
                            eVarH = new e(Arrays.asList((com.github.catvod.spider.merge.js.o.p) eVarH.get(i)));
                        } else {
                            eVarH = new e();
                        }
                    }
                    if (arrayList != null && !eVarH.isEmpty()) {
                        eVarH = eVarH.clone();
                        while (i2 < arrayList.size()) {
                            eVarH2 = g.h((String) arrayList.get(i2), eVarH);
                            size = eVarH2.size();
                            i3 = 0;
                            while (i3 < size) {
                                Object obj2 = eVarH2.get(i3);
                                i3++;
                                ((w) obj2).y();
                            }
                        }
                    }
                    return eVarH;
                    i = 0;
                    arrayList = arrayList2;
                    if (eVar.isEmpty()) {
                        iVar.getClass();
                        g.c(str2);
                        pVarJ = v.j(str2);
                        if (pVarJ.f()) {
                            pVarJ.e();
                            streamFilter = g.i(iVar, com.github.catvod.spider.merge.js.o.p.class).filter(new f(pVarJ, iVar, (byte) 0));
                        } else {
                            pVarJ.e();
                            streamFilter = g.i(iVar, com.github.catvod.spider.merge.js.o.p.class).filter(new f(pVarJ, iVar, (byte) 1));
                        }
                        eVarH = (e) streamFilter.collect(Collectors.toCollection(new c((byte) 5)));
                        pVarJ.e();
                    } else {
                        eVarH = g.h(str2, eVar);
                    }
                    if (str.contains(":eq")) {
                        if (i < 0) {
                            size2 = eVarH.size() + i;
                            if (eVarH.size() > size2) {
                                eVarH = new e(Arrays.asList((com.github.catvod.spider.merge.js.o.p) eVarH.get(size2)));
                            } else {
                                eVarH = new e();
                            }
                        } else if (eVarH.size() > i) {
                            eVarH = new e(Arrays.asList((com.github.catvod.spider.merge.js.o.p) eVarH.get(i)));
                        } else {
                            eVarH = new e();
                        }
                    }
                    if (arrayList != null) {
                        eVarH = eVarH.clone();
                        while (i2 < arrayList.size()) {
                            eVarH2 = g.h((String) arrayList.get(i2), eVarH);
                            size = eVarH2.size();
                            i3 = 0;
                            while (i3 < size) {
                                Object obj3 = eVarH2.get(i3);
                                i3++;
                                ((w) obj3).y();
                            }
                        }
                    }
                    return eVarH;
                }

                public final String a(String str, String str2, String str3) {
                    String str4;
                    String strReplaceAll;
                    com.github.catvod.spider.merge.js.h.a aVar = this.e;
                    if (!str.equals(aVar.a)) {
                        aVar.a = str;
                        aVar.c = g.g(str);
                    }
                    i iVar = aVar.c;
                    if ("body&&Text".equals(str2) || "Text".equals(str2)) {
                        return iVar.R();
                    }
                    if ("body&&Html".equals(str2) || "Html".equals(str2)) {
                        iVar.getClass();
                        StringBuilder sbB = j.b();
                        b bVarE = b.e(sbB);
                        w wVarJ = iVar.j();
                        if (wVarJ != null) {
                            i iVarV = wVarJ.v();
                            if (iVarV == null) {
                                iVarV = new i();
                            }
                            h hVar = iVarV.j;
                            hVar.getClass();
                            y yVar = new y(wVarJ, bVarE, hVar);
                            yVar.d = false;
                            for (w wVar = wVarJ; wVar != null; wVar = wVar.a) {
                                if ((wVar instanceof com.github.catvod.spider.merge.js.o.p) && ((com.github.catvod.spider.merge.js.o.p) wVar).d.c(64)) {
                                    yVar.d = true;
                                    break;
                                }
                            }
                            while (wVarJ != null) {
                                g.j(yVar, wVarJ);
                                wVarJ = wVarJ.o();
                            }
                        }
                        String strL = j.l(sbB);
                        i iVarV2 = iVar.v();
                        if (iVarV2 == null) {
                            iVarV2 = new i();
                        }
                        iVarV2.j.getClass();
                        return strL.trim();
                    }
                    if (str2.contains("&&")) {
                        String[] strArrSplit = str2.split("&&");
                        str4 = strArrSplit[strArrSplit.length - 1];
                        ArrayList arrayList = new ArrayList(Arrays.asList(strArrSplit));
                        arrayList.remove(strArrSplit.length - 1);
                        str2 = TextUtils.join("&&", arrayList);
                    } else {
                        str4 = "";
                    }
                    String[] strArrSplit2 = b(str2, true).split(" ");
                    e eVar = new e();
                    for (String str5 : strArrSplit2) {
                        eVar = c(iVar, str5, eVar);
                        if (eVar.isEmpty()) {
                            return "";
                        }
                    }
                    if (TextUtils.isEmpty(str4)) {
                        return (String) eVar.stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 9)).collect(j.k("\n"));
                    }
                    if ("Text".equals(str4)) {
                        return (String) eVar.stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 8)).collect(j.k(" "));
                    }
                    if ("Html".equals(str4)) {
                        return (String) eVar.stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 7)).collect(j.k("\n"));
                    }
                    String strSubstring = "";
                    for (String str6 : str4.split("[||]")) {
                        int size = eVar.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                strReplaceAll = "";
                                break;
                            }
                            Object obj = eVar.get(i);
                            i++;
                            com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) obj;
                            if (pVar.k(str6)) {
                                strReplaceAll = pVar.b(str6);
                                break;
                            }
                        }
                        if (str6.toLowerCase(Locale.ROOT).contains("style") && strReplaceAll.contains("url(")) {
                            Matcher matcher = this.a.matcher(strReplaceAll);
                            if (matcher.find()) {
                                strReplaceAll = matcher.group(1);
                            }
                            strReplaceAll = strReplaceAll.replaceAll("^['|\"](.*)['|\"]$", "$1");
                        }
                        strSubstring = (strReplaceAll.isEmpty() || str3.isEmpty() || !this.c.matcher(str6).find() || this.d.matcher(strReplaceAll).find()) ? strReplaceAll : strReplaceAll.contains("http") ? strReplaceAll.substring(strReplaceAll.indexOf("http")) : UriUtil.resolve(str3, strReplaceAll);
                        if (!strSubstring.isEmpty()) {
                            return strSubstring;
                        }
                    }
                    return strSubstring;
                }

                public final String b(String str, boolean z) {
                    boolean zContains = str.contains("&&");
                    Pattern pattern = this.b;
                    if (!zContains) {
                        String[] strArrSplit = str.split(" ");
                        return (pattern.matcher(strArrSplit[strArrSplit.length + (-1)]).find() || !z) ? str : str.concat(":eq(0)");
                    }
                    String[] strArrSplit2 = str.split("&&");
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < strArrSplit2.length; i++) {
                        String[] strArrSplit3 = strArrSplit2[i].split(" ");
                        if (pattern.matcher(strArrSplit3[strArrSplit3.length - 1]).find()) {
                            arrayList.add(strArrSplit2[i]);
                        } else if (z || i < strArrSplit2.length - 1) {
                            arrayList.add(strArrSplit2[i] + ":eq(0)");
                        } else {
                            arrayList.add(strArrSplit2[i]);
                        }
                    }
                    return TextUtils.join(" ", arrayList);
                }
            }
