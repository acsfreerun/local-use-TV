package com.github.catvod.spider.merge.Z;

/* JADX INFO: renamed from: com.github.catvod.spider.merge.Z.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0283c {
    protected android.app.Activity a;
    protected boolean b;
    protected android.view.ViewTreeObserver.OnGlobalLayoutListener c;
    protected android.view.View d;
    private android.widget.ImageView e;
    private android.view.ViewGroup f;
    private java.lang.String g;

    public C0283c(android.app.Activity r7) {
            r6 = this;
            r6.<init>()
            r0 = 0
            r6.b = r0
            r6.a = r7     // Catch: java.lang.Exception -> Lb1
            java.lang.String r0 = r6.g(r7)     // Catch: java.lang.Exception -> Lb1
            r6.g = r0     // Catch: java.lang.Exception -> Lb1
            java.lang.String r1 = "ok"
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Exception -> Lb1
            java.lang.String r1 = "mobile"
            if (r0 == 0) goto L69
            java.lang.String r0 = r6.g     // Catch: java.lang.Exception -> Lb1
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto L4d
            java.lang.String r0 = "danmuSetting"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto L31
            android.view.ViewParent r0 = r0.getParent()     // Catch: java.lang.Exception -> Lb1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Exception -> Lb1
            r6.f = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L31:
            java.lang.String r0 = "danmaku"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto L42
            android.view.ViewParent r0 = r0.getParent()     // Catch: java.lang.Exception -> Lb1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Exception -> Lb1
            r6.f = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L42:
            java.lang.String r0 = "icon_lock"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            android.widget.ImageView r0 = (android.widget.ImageView) r0     // Catch: java.lang.Exception -> Lb1
            r6.e = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L4d:
            java.lang.String r0 = "danmu"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto L5e
            android.view.ViewParent r0 = r0.getParent()     // Catch: java.lang.Exception -> Lb1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Exception -> Lb1
            r6.f = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L5e:
            java.lang.String r0 = "icon_lock"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            android.widget.ImageView r0 = (android.widget.ImageView) r0     // Catch: java.lang.Exception -> Lb1
            r6.e = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L69:
            java.lang.String r0 = r6.g     // Catch: java.lang.Exception -> Lb1
            java.lang.String r2 = "tvbox"
            boolean r0 = r0.contains(r2)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto La7
            java.lang.String r0 = r6.g     // Catch: java.lang.Exception -> Lb1
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto L97
            java.lang.String r0 = "danmu"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto L8c
            android.view.ViewParent r0 = r0.getParent()     // Catch: java.lang.Exception -> Lb1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Exception -> Lb1
            r6.f = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L8c:
            java.lang.String r0 = "icon_lock"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            android.widget.ImageView r0 = (android.widget.ImageView) r0     // Catch: java.lang.Exception -> Lb1
            r6.e = r0     // Catch: java.lang.Exception -> Lb1
            goto La7
        L97:
            java.lang.String r0 = "play_next"
            android.view.View r0 = r6.f(r7, r0)     // Catch: java.lang.Exception -> Lb1
            android.widget.TextView r0 = (android.widget.TextView) r0     // Catch: java.lang.Exception -> Lb1
            android.view.ViewParent r0 = r0.getParent()     // Catch: java.lang.Exception -> Lb1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Exception -> Lb1
            r6.f = r0     // Catch: java.lang.Exception -> Lb1
        La7:
            android.widget.ImageView r7 = r6.e     // Catch: java.lang.Exception -> Lb1
            if (r7 == 0) goto Lac
            goto Lae
        Lac:
            android.view.ViewGroup r7 = r6.f     // Catch: java.lang.Exception -> Lb1
        Lae:
            r6.d = r7     // Catch: java.lang.Exception -> Lb1
            goto Lc7
        Lb1:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "ButtonMonitor 初始化失败: "
            r7.<init>(r0)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            com.github.catvod.crawler.SpiderDebug.log(r6)
        Lc7:
            return
    }

    public static void a(com.github.catvod.spider.merge.Z.C0283c r4) {
            android.widget.ImageView r0 = r4.e
            if (r0 == 0) goto L5
            goto L7
        L5:
            android.view.ViewGroup r0 = r4.f
        L7:
            r1 = 0
            if (r0 == 0) goto L12
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 == 0) goto L42
            android.widget.ImageView r0 = r4.e
            if (r0 == 0) goto L1a
            goto L1c
        L1a:
            android.view.ViewGroup r0 = r4.f
        L1c:
            com.github.catvod.spider.merge.Z.A r2 = new com.github.catvod.spider.merge.Z.A
            r3 = 0
            r2.<init>(r4, r3)
            r0.post(r2)
            boolean r0 = r4.b
            if (r0 != 0) goto L2a
            goto L42
        L2a:
            android.view.ViewTreeObserver$OnGlobalLayoutListener r0 = r4.c     // Catch: java.lang.Exception -> L42
            r2 = 0
            if (r0 == 0) goto L3e
            android.view.View r0 = r4.d     // Catch: java.lang.Exception -> L42
            if (r0 == 0) goto L3e
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()     // Catch: java.lang.Exception -> L42
            android.view.ViewTreeObserver$OnGlobalLayoutListener r3 = r4.c     // Catch: java.lang.Exception -> L42
            r0.removeOnGlobalLayoutListener(r3)     // Catch: java.lang.Exception -> L42
            r4.c = r2     // Catch: java.lang.Exception -> L42
        L3e:
            r4.d = r2     // Catch: java.lang.Exception -> L42
            r4.b = r1     // Catch: java.lang.Exception -> L42
        L42:
            return
    }

    public static void b(com.github.catvod.spider.merge.Z.C0283c r5) {
            r5.getClass()
            com.github.catvod.spider.merge.Z.e r0 = new com.github.catvod.spider.merge.Z.e
            android.app.Activity r1 = com.github.catvod.spider.Init.getActivity()
            r0.<init>(r1)
            boolean r1 = r5.h()
            if (r1 == 0) goto L13
            goto L52
        L13:
            android.app.Activity r1 = r5.a
            java.lang.String r2 = r5.g
            java.lang.String r3 = "tvbox_mobile"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L32
            java.lang.String r2 = "vodName"
            android.view.View r1 = r5.f(r1, r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L52
            java.lang.CharSequence r5 = r1.getText()
            java.lang.String r5 = r5.toString()
            goto L54
        L32:
            java.lang.String r2 = "name"
            android.view.View r1 = r5.f(r1, r2)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 != 0) goto L47
            android.app.Activity r1 = r5.a
            java.lang.String r2 = "tvName"
            android.view.View r5 = r5.f(r1, r2)
            r1 = r5
            android.widget.TextView r1 = (android.widget.TextView) r1
        L47:
            if (r1 == 0) goto L52
            java.lang.CharSequence r5 = r1.getText()
            java.lang.String r5 = r5.toString()
            goto L54
        L52:
            java.lang.String r5 = ""
        L54:
            r0.u(r5)
            java.lang.String r1 = "弹幕搜索中…"
            com.github.catvod.spider.merge.p038m.I.i(r1)
            return
    }

    public static void c(com.github.catvod.spider.merge.Z.C0283c r12) {
            android.widget.ImageView r0 = r12.e
            r1 = 2
            r2 = 0
            java.lang.String r3 = "aw_danmu_search_button"
            r4 = 0
            if (r0 == 0) goto Lac
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 != 0) goto L13
            goto L24f
        L13:
            android.view.View r5 = r0.findViewWithTag(r3)
            if (r5 == 0) goto L1b
            goto L24f
        L1b:
            android.widget.ImageView r5 = r12.e
            boolean r6 = r12.h()
            if (r6 == 0) goto L25
            goto La6
        L25:
            android.widget.ImageView r2 = new android.widget.ImageView
            android.app.Activity r6 = r12.a
            r2.<init>(r6)
            android.widget.LinearLayout$LayoutParams r6 = new android.widget.LinearLayout$LayoutParams     // Catch: java.lang.Exception -> La6
            r7 = -2
            r6.<init>(r7, r7)     // Catch: java.lang.Exception -> La6
            android.app.Activity r7 = r12.a     // Catch: java.lang.Exception -> La6
            android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Exception -> La6
            android.util.DisplayMetrics r7 = r7.getDisplayMetrics()     // Catch: java.lang.Exception -> La6
            float r7 = r7.density     // Catch: java.lang.Exception -> La6
            r8 = 8
            float r8 = (float) r8     // Catch: java.lang.Exception -> La6
            float r8 = r8 * r7
            r7 = 1056964608(0x3f000000, float:0.5)
            float r8 = r8 + r7
            int r7 = (int) r8     // Catch: java.lang.Exception -> La6
            r6.setMargins(r7, r4, r4, r4)     // Catch: java.lang.Exception -> La6
            r2.setLayoutParams(r6)     // Catch: java.lang.Exception -> La6
            int r4 = r5.getPaddingLeft()     // Catch: java.lang.Exception -> La6
            int r6 = r5.getPaddingTop()     // Catch: java.lang.Exception -> La6
            int r8 = r5.getPaddingRight()     // Catch: java.lang.Exception -> La6
            int r9 = r5.getPaddingBottom()     // Catch: java.lang.Exception -> La6
            r2.setPadding(r4, r6, r8, r9)     // Catch: java.lang.Exception -> La6
            boolean r4 = r5.isFocusable()     // Catch: java.lang.Exception -> La6
            r2.setFocusable(r4)     // Catch: java.lang.Exception -> La6
            boolean r4 = r5.isFocusableInTouchMode()     // Catch: java.lang.Exception -> La6
            r2.setFocusableInTouchMode(r4)     // Catch: java.lang.Exception -> La6
            boolean r4 = r5.isClickable()     // Catch: java.lang.Exception -> La6
            r2.setClickable(r4)     // Catch: java.lang.Exception -> La6
            android.graphics.drawable.Drawable r4 = r5.getBackground()     // Catch: java.lang.Exception -> La6
            if (r4 == 0) goto L85
            android.graphics.drawable.Drawable$ConstantState r4 = r4.getConstantState()     // Catch: java.lang.Exception -> La6
            android.graphics.drawable.Drawable r4 = r4.newDrawable()     // Catch: java.lang.Exception -> La6
            r2.setBackground(r4)     // Catch: java.lang.Exception -> La6
        L85:
            android.widget.ImageView$ScaleType r4 = r5.getScaleType()     // Catch: java.lang.Exception -> La6
            r2.setScaleType(r4)     // Catch: java.lang.Exception -> La6
            int r4 = r5.getHeight()     // Catch: java.lang.Exception -> La6
            android.app.Activity r5 = r12.a     // Catch: java.lang.Exception -> La6
            int r7 = r7 * r1
            int r4 = r4 - r7
            android.graphics.drawable.BitmapDrawable r1 = d(r5, r4)     // Catch: java.lang.Exception -> La6
            r2.setImageDrawable(r1)     // Catch: java.lang.Exception -> La6
            com.github.catvod.spider.merge.Z.B r1 = new com.github.catvod.spider.merge.Z.B     // Catch: java.lang.Exception -> La6
            r1.<init>(r12)     // Catch: java.lang.Exception -> La6
            r2.setOnClickListener(r1)     // Catch: java.lang.Exception -> La6
            r2.setTag(r3)     // Catch: java.lang.Exception -> La6
        La6:
            if (r2 == 0) goto L24f
            r0.addView(r2)
            return
        Lac:
            android.view.ViewGroup r0 = r12.f
            if (r0 == 0) goto L24f
            android.view.View r0 = r0.findViewWithTag(r3)
            if (r0 == 0) goto Lb8
            goto L24f
        Lb8:
            android.view.ViewGroup r0 = r12.f
            if (r0 != 0) goto Lbe
            r0 = r2
            goto L104
        Lbe:
            int r5 = r0.getChildCount()
            r6 = 0
            r4 = r6
            r7 = r2
        Lc5:
            if (r4 >= r5) goto Lf2
            android.view.View r8 = r0.getChildAt(r4)
            boolean r9 = r8 instanceof android.widget.TextView
            if (r9 == 0) goto Lef
            r9 = r8
            android.widget.TextView r9 = (android.widget.TextView) r9
            java.lang.CharSequence r10 = r9.getText()
            java.lang.String r10 = r10.toString()
            java.lang.String r11 = "弹幕"
            boolean r10 = r10.contains(r11)
            if (r10 == 0) goto Lef
            int r7 = r4 + 1
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            android.util.Pair r9 = new android.util.Pair
            r9.<init>(r8, r7)
            r7 = r9
            goto Lf2
        Lef:
            int r4 = r4 + 1
            goto Lc5
        Lf2:
            if (r7 == 0) goto Lf6
            r0 = r7
            goto L104
        Lf6:
            android.util.Pair r8 = new android.util.Pair
            android.view.View r9 = r0.getChildAt(r6)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            r8.<init>(r9, r10)
            r0 = r8
        L104:
            java.lang.Object r4 = r0.first
            android.view.View r4 = (android.view.View) r4
            boolean r5 = r12.h()
            if (r5 == 0) goto L110
            goto L240
        L110:
            android.app.Activity r5 = r12.a
            boolean r5 = isMoYingShi(r5)
            if (r5 == 0) goto L11a
            goto L1a7
        L11a:
            java.lang.String r5 = r12.g
            java.lang.String r6 = "tvbox"
            boolean r6 = r5.contains(r6)
            if (r6 != 0) goto L1a7
            java.lang.String r6 = "mobile"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L1a7
            android.app.Activity r5 = r12.a
            boolean r5 = isTVVersionApk(r5)
            if (r5 != 0) goto L1a7
            android.widget.ImageView r2 = new android.widget.ImageView
            android.app.Activity r5 = r12.a
            r2.<init>(r5)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            r2.setLayoutParams(r5)
            int r5 = r4.getPaddingLeft()
            int r6 = r4.getPaddingTop()
            int r7 = r4.getPaddingRight()
            int r8 = r4.getPaddingBottom()
            r2.setPadding(r5, r6, r7, r8)
            boolean r5 = r4.isFocusable()
            r2.setFocusable(r5)
            boolean r5 = r4.isFocusableInTouchMode()
            r2.setFocusableInTouchMode(r5)
            boolean r5 = r4.isClickable()
            r2.setClickable(r5)
            android.graphics.drawable.Drawable r5 = r4.getBackground()
            if (r5 == 0) goto L17b
            android.graphics.drawable.Drawable$ConstantState r5 = r5.getConstantState()
            android.graphics.drawable.Drawable r5 = r5.newDrawable()
            r2.setBackground(r5)
        L17b:
            boolean r5 = r4 instanceof android.widget.ImageView
            if (r5 == 0) goto L189
            r5 = r4
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            android.widget.ImageView$ScaleType r5 = r5.getScaleType()
            r2.setScaleType(r5)
        L189:
            android.app.Activity r5 = r12.a
            android.content.res.Resources r5 = r5.getResources()
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            float r5 = r5.density
            r6 = 1101004800(0x41a00000, float:20.0)
            float r5 = r5 * r6
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 + r6
            int r5 = (int) r5
            android.app.Activity r6 = r12.a
            android.graphics.drawable.BitmapDrawable r5 = d(r6, r5)
            r2.setImageDrawable(r5)
            goto L235
        L1a7:
            android.widget.TextView r2 = new android.widget.TextView
            android.app.Activity r5 = r12.a
            r2.<init>(r5)
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r5 = (android.widget.LinearLayout.LayoutParams) r5
            android.widget.LinearLayout$LayoutParams r6 = new android.widget.LinearLayout$LayoutParams
            int r7 = r5.width
            int r8 = r5.height
            r6.<init>(r7, r8)
            int r7 = r5.leftMargin
            int r8 = r5.topMargin
            int r9 = r5.rightMargin
            int r5 = r5.bottomMargin
            r6.setMargins(r7, r8, r9, r5)
            r2.setLayoutParams(r6)
            int r5 = r4.getPaddingLeft()
            int r6 = r4.getPaddingTop()
            int r7 = r4.getPaddingRight()
            int r8 = r4.getPaddingBottom()
            r2.setPadding(r5, r6, r7, r8)
            boolean r5 = r4.isFocusable()
            r2.setFocusable(r5)
            boolean r5 = r4.isFocusableInTouchMode()
            r2.setFocusableInTouchMode(r5)
            boolean r5 = r4.isClickable()
            r2.setClickable(r5)
            boolean r5 = r4 instanceof android.widget.TextView
            if (r5 == 0) goto L213
            r5 = r4
            android.widget.TextView r5 = (android.widget.TextView) r5
            android.content.res.ColorStateList r5 = r5.getTextColors()
            r2.setTextColor(r5)
            float r5 = r4.getTextSize()
            android.content.res.Resources r6 = r4.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = r6.scaledDensity
            float r5 = r5 / r6
            r2.setTextSize(r1, r5)
        L213:
            android.graphics.drawable.Drawable r1 = r4.getBackground()
            if (r1 == 0) goto L224
            android.graphics.drawable.Drawable$ConstantState r1 = r1.getConstantState()
            android.graphics.drawable.Drawable r1 = r1.newDrawable()
            r2.setBackground(r1)
        L224:
            com.github.catvod.spider.merge.Z.C r1 = new com.github.catvod.spider.merge.Z.C
            r1.<init>(r12)
            r2.setOnClickListener(r1)
            java.lang.String r1 = "弹幕搜索"
            r2.setText(r1)
            r2.setTag(r3)
            goto L240
        L235:
            com.github.catvod.spider.merge.Z.C r1 = new com.github.catvod.spider.merge.Z.C
            r1.<init>(r12)
            r2.setOnClickListener(r1)
            r2.setTag(r3)
        L240:
            if (r2 == 0) goto L24f
            android.view.ViewGroup r12 = r12.f
            java.lang.Object r0 = r0.second
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r12.addView(r2, r0)
        L24f:
            return
    }

    public static int compareVersion(java.lang.String r4, java.lang.String r5) {
            if (r4 == 0) goto L33
            if (r5 != 0) goto L5
            goto L33
        L5:
            java.lang.String r0 = "\\."
            java.lang.String[] r4 = r4.split(r0)
            java.lang.String[] r5 = r5.split(r0)
            r0 = 0
        L10:
            int r1 = r4.length
            int r2 = r5.length
            int r1 = java.lang.Math.min(r1, r2)
            if (r0 >= r1) goto L2b
            r1 = r4[r0]
            int r1 = java.lang.Integer.parseInt(r1)
            r2 = r5[r0]
            int r2 = java.lang.Integer.parseInt(r2)
            if (r1 == r2) goto L28
            int r1 = r1 - r2
            return r1
        L28:
            int r0 = r0 + 1
            goto L10
        L2b:
            int r4 = r4.length
            int r5 = r5.length
            int r4 = r4 - r5
            if (r4 == 0) goto L31
            return r4
        L31:
            r4 = 0
            return r4
        L33:
            r4 = -1
            return r4
    }

    public static android.graphics.drawable.BitmapDrawable d(android.content.Context r21, int r22) {
            android.content.res.Resources r0 = r21.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            r1 = 1103101952(0x41c00000, float:24.0)
            float r0 = r0 * r1
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 + r1
            int r0 = (int) r0
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r0, r0, r1)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r1)
            android.graphics.Paint r3 = new android.graphics.Paint
            r3.<init>()
            r4 = 1
            r3.setAntiAlias(r4)
            r4 = -1
            r3.setColor(r4)
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.FILL
            r3.setStyle(r4)
            float r0 = (float) r0
            r4 = 1103101952(0x41c00000, float:24.0)
            float r0 = r0 / r4
            android.graphics.Path r11 = new android.graphics.Path
            r11.<init>()
            r4 = 1096810496(0x41600000, float:14.0)
            float r12 = r0 * r4
            r4 = 1098383360(0x41780000, float:15.5)
            float r4 = r4 * r0
            r11.moveTo(r4, r12)
            r4 = -1085653647(0xffffffffbf4a3d71, float:-0.79)
            float r4 = r4 * r0
            r13 = 0
            r11.rLineTo(r4, r13)
            r4 = -1097901015(0xffffffffbe8f5c29, float:-0.28)
            float r4 = r4 * r0
            r5 = -1098236559(0xffffffffbe8a3d71, float:-0.27)
            float r5 = r5 * r0
            r11.rLineTo(r4, r5)
            r4 = 1098288988(0x41768f5c, float:15.41)
            float r14 = r0 * r4
            r4 = 1095332004(0x414970a4, float:12.59)
            float r15 = r0 * r4
            r4 = 1098907648(0x41800000, float:16.0)
            float r16 = r0 * r4
            r4 = 1093780111(0x4131c28f, float:11.11)
            float r17 = r0 * r4
            r4 = 1092091904(0x41180000, float:9.5)
            float r10 = r0 * r4
            r4 = r11
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r16
            r22 = r10
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r4 = 1086135992(0x40bd1eb8, float:5.91)
            float r18 = r0 * r4
            r4 = 1095856292(0x415170a4, float:13.09)
            float r19 = r0 * r4
            r4 = 1077936128(0x40400000, float:3.0)
            float r20 = r0 * r4
            r4 = r11
            r5 = r16
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r22
            r10 = r20
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r5 = r18
            r6 = r20
            r7 = r20
            r8 = r18
            r9 = r20
            r10 = r22
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r5 = r20
            r6 = r19
            r7 = r18
            r8 = r16
            r9 = r22
            r10 = r16
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r4 = 1096527380(0x415bae14, float:13.73)
            float r9 = r0 * r4
            r4 = 1097261384(0x4166e148, float:14.43)
            float r10 = r0 * r4
            r4 = r11
            r5 = r17
            r6 = r16
            r7 = r15
            r8 = r14
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r4 = 1049247089(0x3e8a3d71, float:0.27)
            float r4 = r4 * r0
            r5 = 1049582633(0x3e8f5c29, float:0.28)
            float r5 = r5 * r0
            r11.rLineTo(r4, r5)
            r4 = 1061830001(0x3f4a3d71, float:0.79)
            float r4 = r4 * r0
            r11.rLineTo(r13, r4)
            r4 = 1084227584(0x40a00000, float:5.0)
            float r13 = r0 * r4
            r4 = 1084206612(0x409fae14, float:4.99)
            float r4 = r4 * r0
            r11.rLineTo(r13, r4)
            r4 = 1101261701(0x41a3eb85, float:20.49)
            float r4 = r4 * r0
            r5 = 1100480512(0x41980000, float:19.0)
            float r5 = r5 * r0
            r11.lineTo(r4, r5)
            r4 = -1063277036(0xffffffffc09fae14, float:-4.99)
            float r4 = r4 * r0
            r5 = -1063256064(0xffffffffc0a00000, float:-5.0)
            float r5 = r5 * r0
            r11.rLineTo(r4, r5)
            r11.close()
            r14 = r22
            r11.moveTo(r14, r12)
            r4 = 1088442860(0x40e051ec, float:7.01)
            float r15 = r0 * r4
            r4 = 1094702858(0x413fd70a, float:11.99)
            float r0 = r0 * r4
            r4 = r11
            r5 = r15
            r6 = r12
            r7 = r13
            r8 = r0
            r9 = r13
            r10 = r14
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r5 = r13
            r6 = r15
            r7 = r15
            r8 = r13
            r9 = r14
            r10 = r13
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r5 = r0
            r6 = r13
            r7 = r12
            r8 = r15
            r9 = r12
            r10 = r14
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r5 = r12
            r6 = r0
            r7 = r0
            r8 = r12
            r9 = r14
            r10 = r12
            r4.cubicTo(r5, r6, r7, r8, r9, r10)
            r11.close()
            android.graphics.Path$FillType r0 = android.graphics.Path.FillType.EVEN_ODD
            r11.setFillType(r0)
            r2.drawPath(r11, r3)
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r2 = r21.getResources()
            r0.<init>(r2, r1)
            return r0
    }

    /* JADX DEBUG: Incorrect args count in method signature: <T:Landroid/view/View;>(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/Class<TT;>;)TT; */
    private android.view.View f(android.app.Activity r3, java.lang.String r4) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            android.content.res.Resources r2 = r3.getResources()
            java.lang.String r0 = "id"
            java.lang.String r1 = r3.getPackageName()
            int r2 = r2.getIdentifier(r4, r0, r1)
            android.view.View r2 = r3.findViewById(r2)
            return r2
    }

    private java.lang.String g(android.app.Activity r9) {
            r8 = this;
            java.lang.String r0 = r9.getPackageName()
            java.lang.Class r1 = r9.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r1 = r1.toLowerCase()
            android.content.pm.ApplicationInfo r2 = r9.getApplicationInfo()
            android.content.pm.PackageManager r3 = r9.getPackageManager()
            java.lang.CharSequence r2 = r2.loadLabel(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "com.fongmi.android.tv"
            boolean r3 = r0.contains(r3)
            if (r3 != 0) goto L40
            java.lang.String r3 = "com.silent.android.webhtv"
            boolean r3 = r0.contains(r3)
            if (r3 != 0) goto L40
            java.lang.String r3 = "xinghe.tv"
            boolean r3 = r0.contains(r3)
            if (r3 != 0) goto L40
            java.lang.String r3 = "com.layaboxhmhz.gamehmhz.okys"
            boolean r3 = r0.contains(r3)
            if (r3 == 0) goto L91
        L40:
            java.lang.String r3 = "videoactivity"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L91
            java.lang.String r3 = "默影视"
            boolean r7 = r2.equals(r3)
            if (r7 == 0) goto L51
            goto L76
        L51:
            java.lang.String r3 = "星落"
            boolean r7 = r2.equals(r3)
            if (r7 == 0) goto L5a
            goto L76
        L5a:
            java.lang.String r3 = "影视"
            boolean r7 = r2.equals(r3)
            if (r7 == 0) goto L79
            java.lang.String r2 = getAppVersion(r9)
            if (r2 == 0) goto L91
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L91
            java.lang.String r3 = "5.4.0"
            int r2 = compareVersion(r2, r3)
            if (r2 < 0) goto L91
        L76:
            java.lang.String r0 = "danmaku"
            goto L7b
        L79:
            java.lang.String r0 = "danmuSetting"
        L7b:
            android.view.View r0 = r8.f(r9, r0)
            if (r0 == 0) goto L84
            java.lang.String r8 = "ok_mobile"
            return r8
        L84:
            java.lang.String r0 = "actionLayout"
            android.view.View r8 = r8.f(r9, r0)
            if (r8 == 0) goto L8f
            java.lang.String r8 = "ok_tv"
            return r8
        L8f:
            r8 = 0
            return r8
        L91:
            java.lang.String r8 = "com.huawei.himovceie"
            boolean r8 = r0.contains(r8)
            if (r8 != 0) goto La1
            java.lang.String r8 = "com.github"
            boolean r8 = r0.contains(r8)
            if (r8 == 0) goto Lac
        La1:
            java.lang.String r8 = "detailactivity"
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto Lac
            java.lang.String r8 = "tvbox_tv"
            return r8
        Lac:
            java.lang.String r8 = ".ysc"
            boolean r8 = r0.contains(r8)
            if (r8 == 0) goto Lbf
            java.lang.String r8 = "playactivity"
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto Lbf
            java.lang.String r8 = "tvbox_mobile"
            return r8
        Lbf:
            r8 = 0
            return r8
    }

    public static java.lang.String getAppVersion(android.content.Context r3) {
            android.content.pm.PackageManager r0 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            java.lang.String r3 = r3.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            r1 = 0
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r3, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            java.lang.String r3 = r3.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L10
            return r3
        L10:
            r3 = move-exception
            r3.printStackTrace()
            r3 = 0
            return r3
    }

    public static boolean isMoYingShi(android.app.Activity r5) {
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            android.content.pm.ApplicationInfo r1 = r5.getApplicationInfo()     // Catch: java.lang.Exception -> L1b
            android.content.pm.PackageManager r2 = r5.getPackageManager()     // Catch: java.lang.Exception -> L1b
            java.lang.CharSequence r1 = r1.loadLabel(r2)     // Catch: java.lang.Exception -> L1b
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L1b
            java.lang.String r2 = "默影视"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L1b
            return r1
        L1b:
            return r0
    }

    public static boolean isTVVersionApk(android.app.Activity r2) {
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch: java.lang.Exception -> Lc
            int r2 = r2.banner     // Catch: java.lang.Exception -> Lc
            if (r2 == 0) goto La
            r2 = 1
            return r2
        La:
            r2 = 0
            return r2
        Lc:
            r2 = move-exception
            r2 = 0
            return r2
    }

    protected final void e() {
            r2 = this;
            android.widget.ImageView r0 = r2.e
            java.lang.String r1 = "aw_danmu_search_button"
            if (r0 == 0) goto L1f
            android.view.ViewParent r0 = r0.getParent()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L15
            android.view.View r0 = r0.findViewWithTag(r1)
            if (r0 == 0) goto L15
            return
        L15:
            com.github.catvod.spider.merge.Z.f r0 = new com.github.catvod.spider.merge.Z.f
            r0.<init>(r2)
            r2.c = r0
            android.widget.ImageView r0 = r2.e
            goto L33
        L1f:
            android.view.ViewGroup r0 = r2.f
            if (r0 == 0) goto L3c
            android.view.View r0 = r0.findViewWithTag(r1)
            if (r0 == 0) goto L2a
            return
        L2a:
            com.github.catvod.spider.merge.Z.f r0 = new com.github.catvod.spider.merge.Z.f
            r0.<init>(r2)
            r2.c = r0
            android.view.ViewGroup r0 = r2.f
        L33:
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            android.view.ViewTreeObserver$OnGlobalLayoutListener r2 = r2.c
            r0.addOnGlobalLayoutListener(r2)
        L3c:
            return
    }

    protected final boolean h() {
            r1 = this;
            android.app.Activity r0 = r1.a
            if (r0 == 0) goto L15
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L15
            android.app.Activity r1 = r1.a
            boolean r1 = r1.isDestroyed()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = 1
        L16:
            return r1
    }
}
