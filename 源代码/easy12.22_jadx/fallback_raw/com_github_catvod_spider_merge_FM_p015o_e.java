package com.github.catvod.spider.merge.FM.p015o;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final java.util.regex.Pattern a = null;
    public static final java.lang.String b = null;

    static {
            r0 = 114(0x72, float:1.6E-43)
            byte[] r0 = new byte[r0]
            r0 = {x0022: FILL_ARRAY_DATA , data: [89, 62, 127, 116, 35, -20, 103, -1, 33, 127, 53, 61, 103, -41, 111, -66, 112, 62, 114, 110, 111, -50, 82, -16, 37, 97, 43, 45, 116, -96, 81, -71, 122, 103, 49, 38, 111, -8, 48, -28, 61, 113, 68, 109, 63, -20, 99, -121, 113, 51, 78, 116, 59, -81, 51, -29, 35, 127, 54, 43, 111, -88, 77, -104, 64, 28, 73, 49, 111, -20, 111, -69, 113, 113, 66, 120, 44, -21, 105, -7, 52, 18, 109, 111, 32, -19, 99, -1, 45, 101, 43, 45, 97, -76, 48, -32, 34, 127, 48, 41, 111, -45, 103, -74, 117, 35, 108, 50, 122, -77, 49, -2, 39, 103} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0060: FILL_ARRAY_DATA , data: [20, 81, 5, 29, 79, -128, 6, -48} // fill-array
            com.github.catvod.spider.merge.FM.p001a.a.b(r0, r2)
            java.lang.String r0 = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36"
            com.github.catvod.spider.merge.FM.p015o.e.b = r0
            java.lang.String r0 = "http((?!http).){26,}?\\.(m3u8|mp4)\\?.*|http((?!http).){26,}\\.(m3u8|mp4)|http((?!http).){26,}?/m3u8\\?pt=m3u8.*|http((?!http).)*?default\\.ixigua\\.com/.*|http((?!http).)*?cdn-tos[^\\?]*|http((?!http).)*?/obj/tos[^\\?]*|http.*?/player/m3u8play\\.php\\?url=.*|http.*?/player/.*?[pP]lay\\.php\\?url=.*|http.*?/playlist/m3u8/\\?vid=.*|http.*?\\.php\\?type=m3u8&.*|http.*?/download.aspx\\?.*|http.*?/api/up_api.php\\?.*|https.*?\\.66yk\\.cn.*|http((?!http).)*?netease\\.com/file/.*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.github.catvod.spider.merge.FM.p015o.e.a = r0
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.ISO_8859_1
            return
    }

    public static java.lang.String a(java.lang.String r12, java.lang.String r13) {
            java.lang.String r1 = "//"
            boolean r1 = r13.startsWith(r1)     // Catch: java.lang.Exception -> L50
            if (r1 == 0) goto L27
            android.net.Uri r12 = android.net.Uri.parse(r12)     // Catch: java.lang.Exception -> L50
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L50
            r1.<init>()     // Catch: java.lang.Exception -> L50
            java.lang.String r12 = r12.getScheme()     // Catch: java.lang.Exception -> L50
            r1.append(r12)     // Catch: java.lang.Exception -> L50
            java.lang.String r12 = ":"
            r1.append(r12)     // Catch: java.lang.Exception -> L50
            r1.append(r13)     // Catch: java.lang.Exception -> L50
        L20:
            java.lang.String r12 = r1.toString()     // Catch: java.lang.Exception -> L50
            r13 = r12
            goto L54
        L27:
            java.lang.String r1 = "://"
            boolean r1 = r13.contains(r1)     // Catch: java.lang.Exception -> L50
            if (r1 != 0) goto L54
            android.net.Uri r12 = android.net.Uri.parse(r12)     // Catch: java.lang.Exception -> L50
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L50
            r1.<init>()     // Catch: java.lang.Exception -> L50
            java.lang.String r5 = r12.getScheme()     // Catch: java.lang.Exception -> L50
            r1.append(r5)     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = "://"
            r1.append(r0)     // Catch: java.lang.Exception -> L50
            java.lang.String r12 = r12.getHost()     // Catch: java.lang.Exception -> L50
            r1.append(r12)     // Catch: java.lang.Exception -> L50
            r1.append(r13)     // Catch: java.lang.Exception -> L50
            goto L20
        L50:
            r12 = move-exception
            com.github.catvod.crawler.SpiderDebug.log(r12)
        L54:
            return r13
    }

    public static boolean b(java.lang.String r27) {
            r0 = r27
            r1 = 0
            android.net.Uri r2 = android.net.Uri.parse(r27)     // Catch: java.lang.Exception -> L18c
            java.lang.String r2 = r2.getHost()     // Catch: java.lang.Exception -> L18c
            r3 = 11
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Exception -> L18c
            r8 = 1
            r10 = 2
            r11 = 3
            r12 = 4
            r13 = 5
            r14 = 6
            r15 = 7
            r3 = 8
            java.lang.String r6 = "iqiyi.com"
            r4[r1] = r6     // Catch: java.lang.Exception -> L18c
            r19 = 66
            java.lang.String r6 = "v.qq.com"
            r4[r8] = r6     // Catch: java.lang.Exception -> L18c
            r21 = -33
            java.lang.String r6 = "youku.com"
            r4[r10] = r6     // Catch: java.lang.Exception -> L18c
            java.lang.String r6 = "le.com"
            r4[r11] = r6     // Catch: java.lang.Exception -> L18c
            java.lang.String r5 = "tudou.com"
            r4[r12] = r5     // Catch: java.lang.Exception -> L18c
            java.lang.String r5 = "mgtv.com"
            r4[r13] = r5     // Catch: java.lang.Exception -> L18c
            java.lang.String r5 = "sohu.com"
            r4[r14] = r5     // Catch: java.lang.Exception -> L18c
            java.lang.String r5 = "acfun.cn"
            r4[r15] = r5     // Catch: java.lang.Exception -> L18c
            r5 = 12
            r17 = 10
            r25 = 22
            java.lang.String r6 = "bilibili.com"
            r4[r3] = r6     // Catch: java.lang.Exception -> L18c
            java.lang.String r6 = "baofeng.com"
            r9 = 9
            r4[r9] = r6     // Catch: java.lang.Exception -> L18c
            java.lang.String r6 = "pptv.com"
            r4[r17] = r6     // Catch: java.lang.Exception -> L18c
            r6 = 0
        L51:
            r9 = 11
            if (r6 >= r9) goto L18c
            r9 = r4[r6]     // Catch: java.lang.Exception -> L18c
            boolean r9 = r2.contains(r9)     // Catch: java.lang.Exception -> L18c
            if (r9 == 0) goto L186
            java.lang.String r7 = "iqiyi.com"
            r9 = r4[r6]     // Catch: java.lang.Exception -> L18c
            boolean r7 = r7.equals(r9)     // Catch: java.lang.Exception -> L18c
            if (r7 == 0) goto L184
            byte[] r7 = new byte[r5]     // Catch: java.lang.Exception -> L18c
            r9 = -7
            r7[r1] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -94
            r7[r8] = r9     // Catch: java.lang.Exception -> L18c
            r9 = 62
            r7[r10] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -80
            r7[r11] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -122(0xffffffffffffff86, float:NaN)
            r7[r12] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -10
            r7[r13] = r9     // Catch: java.lang.Exception -> L18c
            r9 = 92
            r7[r14] = r9     // Catch: java.lang.Exception -> L18c
            r9 = 78
            r7[r15] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -3
            r7[r3] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -4
            r23 = 9
            r7[r23] = r9     // Catch: java.lang.Exception -> L18c
            r9 = 54
            r7[r17] = r9     // Catch: java.lang.Exception -> L18c
            r9 = -106(0xffffffffffffff96, float:NaN)
            r16 = 11
            r7[r16] = r9     // Catch: java.lang.Exception -> L18c
            byte[] r9 = new byte[r3]     // Catch: java.lang.Exception -> L18c
            r26 = -112(0xffffffffffffff90, float:NaN)
            r9[r1] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -45
            r9[r8] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 87
            r9[r10] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -55
            r9[r11] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -17
            r9[r12] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -40
            r9[r13] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 63
            r9[r14] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 33
            r9[r15] = r26     // Catch: java.lang.Exception -> L18c
            java.lang.String r7 = com.github.catvod.spider.merge.FM.p001a.a.b(r7, r9)     // Catch: java.lang.Exception -> L18c
            boolean r7 = r0.contains(r7)     // Catch: java.lang.Exception -> L18c
            if (r7 != 0) goto L184
            byte[] r7 = new byte[r5]     // Catch: java.lang.Exception -> L18c
            r9 = -95
            r7[r1] = r9     // Catch: java.lang.Exception -> L18c
            r9 = 52
            r7[r8] = r9     // Catch: java.lang.Exception -> L18c
            r7[r10] = r19     // Catch: java.lang.Exception -> L18c
            r7[r11] = r25     // Catch: java.lang.Exception -> L18c
            r18 = 85
            r7[r12] = r18     // Catch: java.lang.Exception -> L18c
            r18 = 13
            r7[r13] = r18     // Catch: java.lang.Exception -> L18c
            r18 = 108(0x6c, float:1.51E-43)
            r7[r14] = r18     // Catch: java.lang.Exception -> L18c
            r18 = 126(0x7e, float:1.77E-43)
            r7[r15] = r18     // Catch: java.lang.Exception -> L18c
            r18 = -91
            r7[r3] = r18     // Catch: java.lang.Exception -> L18c
            r18 = 106(0x6a, float:1.49E-43)
            r23 = 9
            r7[r23] = r18     // Catch: java.lang.Exception -> L18c
            r18 = 92
            r7[r17] = r18     // Catch: java.lang.Exception -> L18c
            r18 = 48
            r16 = 11
            r7[r16] = r18     // Catch: java.lang.Exception -> L18c
            byte[] r9 = new byte[r3]     // Catch: java.lang.Exception -> L18c
            r26 = -56
            r9[r1] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 69
            r9[r8] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 43
            r9[r10] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 111(0x6f, float:1.56E-43)
            r9[r11] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 60
            r9[r12] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 35
            r9[r13] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 15
            r9[r14] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 17
            r9[r15] = r26     // Catch: java.lang.Exception -> L18c
            java.lang.String r7 = com.github.catvod.spider.merge.FM.p001a.a.b(r7, r9)     // Catch: java.lang.Exception -> L18c
            boolean r7 = r0.contains(r7)     // Catch: java.lang.Exception -> L18c
            if (r7 != 0) goto L184
            byte[] r7 = new byte[r5]     // Catch: java.lang.Exception -> L18c
            r9 = 95
            r7[r1] = r9     // Catch: java.lang.Exception -> L18c
            r20 = -16
            r7[r8] = r20     // Catch: java.lang.Exception -> L18c
            r20 = -23
            r7[r10] = r20     // Catch: java.lang.Exception -> L18c
            r20 = -91
            r7[r11] = r20     // Catch: java.lang.Exception -> L18c
            r7[r12] = r21     // Catch: java.lang.Exception -> L18c
            r20 = -27
            r7[r13] = r20     // Catch: java.lang.Exception -> L18c
            r20 = -111(0xffffffffffffff91, float:NaN)
            r7[r14] = r20     // Catch: java.lang.Exception -> L18c
            r20 = 74
            r7[r15] = r20     // Catch: java.lang.Exception -> L18c
            r20 = 91
            r7[r3] = r20     // Catch: java.lang.Exception -> L18c
            r20 = -82
            r23 = 9
            r7[r23] = r20     // Catch: java.lang.Exception -> L18c
            r20 = -10
            r7[r17] = r20     // Catch: java.lang.Exception -> L18c
            r20 = -125(0xffffffffffffff83, float:NaN)
            r16 = 11
            r7[r16] = r20     // Catch: java.lang.Exception -> L18c
            byte[] r5 = new byte[r3]     // Catch: java.lang.Exception -> L18c
            r26 = 54
            r5[r1] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -127(0xffffffffffffff81, float:NaN)
            r5[r8] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -128(0xffffffffffffff80, float:NaN)
            r5[r10] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -36
            r5[r11] = r26     // Catch: java.lang.Exception -> L18c
            r26 = -74
            r5[r12] = r26     // Catch: java.lang.Exception -> L18c
            r24 = -53
            r5[r13] = r24     // Catch: java.lang.Exception -> L18c
            r26 = -14
            r5[r14] = r26     // Catch: java.lang.Exception -> L18c
            r26 = 37
            r5[r15] = r26     // Catch: java.lang.Exception -> L18c
            java.lang.String r5 = com.github.catvod.spider.merge.FM.p001a.a.b(r7, r5)     // Catch: java.lang.Exception -> L18c
            boolean r5 = r0.contains(r5)     // Catch: java.lang.Exception -> L18c
            if (r5 == 0) goto L186
        L184:
            r1 = 1
            goto L18c
        L186:
            int r6 = r6 + 1
            r5 = 12
            goto L51
        L18c:
            return r1
    }

    public static org.json.JSONObject c(java.lang.String r12, java.lang.String r13) {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r13)
            r2 = 8
            java.lang.String r1 = "data"
            boolean r1 = r0.has(r1)
            if (r1 == 0) goto L1c
            java.lang.String r1 = "data"
            org.json.JSONObject r1 = r0.getJSONObject(r1)
            java.lang.String r4 = "url"
            java.lang.String r1 = r1.getString(r4)
            goto L22
        L1c:
            java.lang.String r1 = "url"
            java.lang.String r1 = r0.getString(r1)
        L22:
            java.lang.String r4 = "//"
            boolean r4 = r1.startsWith(r4)
            r5 = 6
            if (r4 == 0) goto L3e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            byte[] r6 = new byte[r5]
            r6 = {x0134: FILL_ARRAY_DATA , data: [18, -36, 27, 77, -105, 116} // fill-array
            byte[] r7 = new byte[r2]
            r7 = {x013c: FILL_ARRAY_DATA , data: [122, -88, 111, 61, -28, 78, 45, -40} // fill-array
            java.lang.String r1 = com.github.catvod.spider.merge.FM.p002b.r.b(r6, r7, r4, r1)
        L3e:
            java.lang.String r13 = "http"
            boolean r13 = r1.startsWith(r13)
            r4 = 0
            if (r13 != 0) goto L48
            return r4
        L48:
            boolean r13 = r1.equals(r12)
            r6 = 0
            if (r13 == 0) goto L77
            boolean r13 = b(r1)
            if (r13 != 0) goto L76
            java.util.regex.Pattern r13 = com.github.catvod.spider.merge.FM.p015o.e.a
            java.util.regex.Matcher r13 = r13.matcher(r1)
            boolean r13 = r13.find()
            if (r13 == 0) goto L73
            java.lang.String r13 = "cdn-tos"
            boolean r13 = r1.contains(r13)
            if (r13 == 0) goto L71
            java.lang.String r13 = ".js"
            boolean r13 = r1.contains(r13)
            if (r13 != 0) goto L73
        L71:
            r13 = 1
            goto L74
        L73:
            r13 = 0
        L74:
            if (r13 != 0) goto L77
        L76:
            return r4
        L77:
            java.lang.String r8 = "973973.xyz"
            boolean r8 = r1.contains(r8)
            if (r8 != 0) goto L87
            java.lang.String r8 = ".fit:"
            boolean r8 = r1.contains(r8)
            if (r8 == 0) goto L88
        L87:
            r6 = 1
        L88:
            if (r6 == 0) goto L8b
            return r4
        L8b:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r6 = "user-agent"
            java.lang.String r8 = ""
            java.lang.String r6 = r0.optString(r6, r8)
            java.lang.String r9 = r6.trim()
            int r9 = r9.length()
            java.lang.String r10 = " "
            if (r9 <= 0) goto Lb8
            java.lang.String r9 = "User-Agent"
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            r11.append(r6)
            java.lang.String r6 = r11.toString()
            r4.put(r9, r6)
        Lb8:
            java.lang.String r6 = "referer"
            java.lang.String r0 = r0.optString(r6, r8)
            java.lang.String r6 = r0.trim()
            int r6 = r6.length()
            if (r6 <= 0) goto Ldc
            java.lang.String r6 = "Referer"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r10)
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            r4.put(r6, r0)
        Ldc:
            java.lang.String r6 = "www.mgtv.com"
            boolean r6 = r12.contains(r6)
            if (r6 == 0) goto Lef
            java.lang.String r12 = "Referer"
            r4.put(r12, r10)
            java.lang.String r12 = "User-Agent"
            java.lang.String r13 = " Mozilla/5.0"
            goto L121
        Lef:
            java.lang.String r6 = "titan.mgtv"
            boolean r6 = r1.contains(r6)
            if (r6 == 0) goto L101
            java.lang.String r12 = "Referer"
            r4.put(r12, r10)
            java.lang.String r12 = "User-Agent"
            java.lang.String r13 = " Mozilla/5.0"
            goto L121
        L101:
            java.lang.String r0 = "bilibili"
            boolean r0 = r12.contains(r0)
            if (r0 == 0) goto L115
            java.lang.String r12 = "Referer"
            java.lang.String r0 = " https://www.bilibili.com/"
            r4.put(r12, r0)
            java.lang.String r12 = "User-Agent"
            java.lang.String r13 = " Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/158.0.0.0 Safari/537.36"
            goto L121
        L115:
            java.lang.String r0 = "moagent"
            boolean r12 = r12.contains(r0)
            if (r12 == 0) goto L124
            java.lang.String r12 = "User-Agent"
            java.lang.String r13 = com.github.catvod.spider.merge.FM.p015o.e.b
        L121:
            r4.put(r12, r13)
        L124:
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            java.lang.String r13 = "header"
            r12.put(r13, r4)
            java.lang.String r13 = "url"
            r12.put(r13, r1)
            return r12
    }
}
