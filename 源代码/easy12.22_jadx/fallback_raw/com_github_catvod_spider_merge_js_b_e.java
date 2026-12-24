package com.github.catvod.spider.merge.js.b;

/* JADX INFO: loaded from: classes.dex */
public final class e implements java.util.Comparator {
    public final /* synthetic */ byte a;
    public java.lang.String b;
    public java.lang.String c;

    public /* synthetic */ e(byte r1) {
            r0 = this;
            r0.a = r1
            r0.<init>()
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            byte r0 = r9.a
            r1 = 2
            java.lang.String r2 = "size"
            r3 = 1
            java.lang.String r4 = "name"
            java.lang.String r5 = "date"
            r6 = -1
            java.lang.String r7 = "asc"
            r8 = 0
            switch(r0) {
                case 0: goto La2;
                default: goto L11;
            }
        L11:
            com.thegrizzlylabs.sardineandroid.DavResource r10 = (com.thegrizzlylabs.sardineandroid.DavResource) r10
            com.thegrizzlylabs.sardineandroid.DavResource r11 = (com.thegrizzlylabs.sardineandroid.DavResource) r11
            java.lang.String r0 = r9.c
            boolean r0 = r0.equals(r7)
            java.lang.String r9 = r9.b
            r9.getClass()
            int r7 = r9.hashCode()
            switch(r7) {
                case 3076014: goto L39;
                case 3373707: goto L30;
                case 3530753: goto L29;
                default: goto L27;
            }
        L27:
            r1 = r6
            goto L41
        L29:
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto L41
            goto L27
        L30:
            boolean r9 = r9.equals(r4)
            if (r9 != 0) goto L37
            goto L27
        L37:
            r1 = r3
            goto L41
        L39:
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L40
            goto L27
        L40:
            r1 = r8
        L41:
            switch(r1) {
                case 0: goto L89;
                case 1: goto L71;
                case 2: goto L45;
                default: goto L44;
            }
        L44:
            goto La1
        L45:
            if (r0 == 0) goto L5c
            java.lang.Long r9 = r10.getContentLength()
            long r9 = r9.longValue()
            java.lang.Long r11 = r11.getContentLength()
            long r0 = r11.longValue()
            int r8 = java.lang.Long.compare(r9, r0)
            goto La1
        L5c:
            java.lang.Long r9 = r11.getContentLength()
            long r0 = r9.longValue()
            java.lang.Long r9 = r10.getContentLength()
            long r9 = r9.longValue()
            int r8 = java.lang.Long.compare(r0, r9)
            goto La1
        L71:
            if (r0 == 0) goto L80
            java.lang.String r9 = r10.getName()
            java.lang.String r10 = r11.getName()
        L7b:
            int r8 = r9.compareTo(r10)
            goto La1
        L80:
            java.lang.String r9 = r11.getName()
            java.lang.String r10 = r10.getName()
            goto L7b
        L89:
            if (r0 == 0) goto L98
            java.util.Date r9 = r10.getModified()
            java.util.Date r10 = r11.getModified()
        L93:
            int r8 = r9.compareTo(r10)
            goto La1
        L98:
            java.util.Date r9 = r11.getModified()
            java.util.Date r10 = r10.getModified()
            goto L93
        La1:
            return r8
        La2:
            com.github.catvod.spider.merge.js.b.b r10 = (com.github.catvod.spider.merge.js.b.b) r10
            com.github.catvod.spider.merge.js.b.b r11 = (com.github.catvod.spider.merge.js.b.b) r11
            java.lang.String r0 = r9.c
            boolean r0 = r0.equals(r7)
            java.lang.String r9 = r9.b
            r9.getClass()
            int r7 = r9.hashCode()
            switch(r7) {
                case 3076014: goto Lca;
                case 3373707: goto Lc1;
                case 3530753: goto Lba;
                default: goto Lb8;
            }
        Lb8:
            r1 = r6
            goto Ld2
        Lba:
            boolean r9 = r9.equals(r2)
            if (r9 != 0) goto Ld2
            goto Lb8
        Lc1:
            boolean r9 = r9.equals(r4)
            if (r9 != 0) goto Lc8
            goto Lb8
        Lc8:
            r1 = r3
            goto Ld2
        Lca:
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto Ld1
            goto Lb8
        Ld1:
            r1 = r8
        Ld2:
            switch(r1) {
                case 0: goto L10a;
                case 1: goto Lf2;
                case 2: goto Ld6;
                default: goto Ld5;
            }
        Ld5:
            goto L122
        Ld6:
            if (r0 == 0) goto Le5
            long r9 = r10.c()
            long r0 = r11.c()
            int r8 = java.lang.Long.compare(r9, r0)
            goto L122
        Le5:
            long r0 = r11.c()
            long r9 = r10.c()
            int r8 = java.lang.Long.compare(r0, r9)
            goto L122
        Lf2:
            if (r0 == 0) goto L101
            java.lang.String r9 = r10.b()
            java.lang.String r10 = r11.b()
        Lfc:
            int r8 = r9.compareTo(r10)
            goto L122
        L101:
            java.lang.String r9 = r11.b()
            java.lang.String r10 = r10.b()
            goto Lfc
        L10a:
            if (r0 == 0) goto L119
            java.util.Date r9 = r10.a()
            java.util.Date r10 = r11.a()
        L114:
            int r8 = r9.compareTo(r10)
            goto L122
        L119:
            java.util.Date r9 = r11.a()
            java.util.Date r10 = r10.a()
            goto L114
        L122:
            return r8
    }
}
