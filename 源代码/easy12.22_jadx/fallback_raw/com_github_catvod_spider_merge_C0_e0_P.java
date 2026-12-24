package com.github.catvod.spider.merge.C0.e0;

/* JADX INFO: loaded from: classes.dex */
public final class P {
    private static final java.lang.String[] d = null;
    private static final java.lang.String[] e = null;
    private static final java.util.regex.Pattern f = null;
    private static final java.util.regex.Pattern g = null;
    private final com.github.catvod.spider.merge.C0.d0.P a;
    private final java.lang.String b;
    private final java.util.List<com.github.catvod.spider.merge.C0.e0.N> c;

    static {
            r6 = 4
            r5 = 3
            r4 = 1
            r2 = 0
            r3 = 2
            r0 = 5
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = ","
            r0[r2] = r1
            java.lang.String r1 = ">"
            r0[r4] = r1
            java.lang.String r1 = "+"
            r0[r3] = r1
            java.lang.String r1 = "~"
            r0[r5] = r1
            java.lang.String r1 = " "
            r0[r6] = r1
            com.github.catvod.spider.merge.C0.e0.P.d = r0
            r0 = 6
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "="
            r0[r2] = r1
            java.lang.String r1 = "!="
            r0[r4] = r1
            java.lang.String r1 = "^="
            r0[r3] = r1
            java.lang.String r1 = "$="
            r0[r5] = r1
            java.lang.String r1 = "*="
            r0[r6] = r1
            r1 = 5
            java.lang.String r2 = "~="
            r0[r1] = r2
            com.github.catvod.spider.merge.C0.e0.P.e = r0
            java.lang.String r0 = "(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r3)
            com.github.catvod.spider.merge.C0.e0.P.f = r0
            java.lang.String r0 = "([+-])?(\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.github.catvod.spider.merge.C0.e0.P.g = r0
            return
    }

    private P(java.lang.String r3) {
            r2 = this;
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.c = r0
            com.github.catvod.spider.merge.C0.N.a.i(r3)
            java.lang.String r0 = r3.trim()
            r2.b = r0
            com.github.catvod.spider.merge.C0.d0.P r1 = new com.github.catvod.spider.merge.C0.d0.P
            r1.<init>(r0)
            r2.a = r1
            return
    }

    private void a(char r10) {
            r9 = this;
            r8 = 44
            r7 = 2
            r4 = 1
            r5 = 0
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            r0.h()
            java.lang.StringBuilder r1 = com.github.catvod.spider.merge.C0.b0.b.a()
        Le:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            boolean r0 = r0.i()
            if (r0 != 0) goto L61
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r2 = "("
            boolean r0 = r0.k(r2)
            if (r0 == 0) goto L38
            java.lang.String r0 = "("
            r1.append(r0)
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            r2 = 40
            r3 = 41
            java.lang.String r0 = r0.a(r2, r3)
            r1.append(r0)
            java.lang.String r0 = ")"
        L34:
            r1.append(r0)
            goto Le
        L38:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r2 = "["
            boolean r0 = r0.k(r2)
            if (r0 == 0) goto L57
            java.lang.String r0 = "["
            r1.append(r0)
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            r2 = 91
            r3 = 93
            java.lang.String r0 = r0.a(r2, r3)
            r1.append(r0)
            java.lang.String r0 = "]"
            goto L34
        L57:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String[] r2 = com.github.catvod.spider.merge.C0.e0.P.d
            boolean r0 = r0.l(r2)
            if (r0 == 0) goto Lcd
        L61:
            java.lang.String r0 = com.github.catvod.spider.merge.C0.b0.b.g(r1)
            com.github.catvod.spider.merge.C0.e0.N r6 = h(r0)
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            int r0 = r0.size()
            if (r0 != r4) goto Lda
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            java.lang.Object r0 = r0.get(r5)
            com.github.catvod.spider.merge.C0.e0.N r0 = (com.github.catvod.spider.merge.C0.e0.N) r0
            boolean r1 = r0 instanceof com.github.catvod.spider.merge.C0.e0.C0069e
            if (r1 == 0) goto Le1
            if (r10 == r8) goto Le1
            r1 = r0
            com.github.catvod.spider.merge.C0.e0.e r1 = (com.github.catvod.spider.merge.C0.e0.C0069e) r1
            int r2 = r1.b
            if (r2 <= 0) goto Ld8
            java.util.ArrayList<com.github.catvod.spider.merge.C0.e0.N> r1 = r1.a
            int r2 = r2 + (-1)
            java.lang.Object r1 = r1.get(r2)
            com.github.catvod.spider.merge.C0.e0.N r1 = (com.github.catvod.spider.merge.C0.e0.N) r1
        L90:
            r2 = r0
            r3 = r4
        L92:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            r0.clear()
            r0 = 32
            if (r10 == r0) goto L143
            r0 = 62
            if (r10 == r0) goto L130
            r0 = 126(0x7e, float:1.77E-43)
            if (r10 == r0) goto L11e
            r0 = 43
            if (r10 == r0) goto L10c
            if (r10 != r8) goto Lf3
            boolean r0 = r1 instanceof com.github.catvod.spider.merge.C0.e0.C0069e
            if (r0 == 0) goto Le5
            r0 = r1
            com.github.catvod.spider.merge.C0.e0.e r0 = (com.github.catvod.spider.merge.C0.e0.C0069e) r0
        Lb0:
            java.util.ArrayList<com.github.catvod.spider.merge.C0.e0.N> r1 = r0.a
            r1.add(r6)
            r0.b()
            r1 = r0
        Lb9:
            if (r3 == 0) goto L156
            r0 = r2
            com.github.catvod.spider.merge.C0.e0.e r0 = (com.github.catvod.spider.merge.C0.e0.C0069e) r0
            java.util.ArrayList<com.github.catvod.spider.merge.C0.e0.N> r3 = r0.a
            int r0 = r0.b
            int r0 = r0 + (-1)
            r3.set(r0, r1)
        Lc7:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            r0.add(r2)
            return
        Lcd:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            char r0 = r0.c()
            r1.append(r0)
            goto Le
        Ld8:
            r1 = 0
            goto L90
        Lda:
            com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            r0.<init>(r1)
        Le1:
            r1 = r0
            r2 = r0
            r3 = r5
            goto L92
        Le5:
            com.github.catvod.spider.merge.C0.e0.e r0 = new com.github.catvod.spider.merge.C0.e0.e
            r0.<init>()
            java.util.ArrayList<com.github.catvod.spider.merge.C0.e0.N> r4 = r0.a
            r4.add(r1)
            r0.b()
            goto Lb0
        Lf3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown combinator: "
            r0.append(r1)
            r0.append(r10)
            com.github.catvod.spider.merge.C0.e0.Q r1 = new com.github.catvod.spider.merge.C0.e0.Q
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r1.<init>(r0, r2)
            throw r1
        L10c:
            com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
            com.github.catvod.spider.merge.C0.e0.N[] r7 = new com.github.catvod.spider.merge.C0.e0.N[r7]
            com.github.catvod.spider.merge.C0.e0.U r8 = new com.github.catvod.spider.merge.C0.e0.U
            r8.<init>(r1)
            r7[r5] = r8
            r7[r4] = r6
            r0.<init>(r7)
            r1 = r0
            goto Lb9
        L11e:
            com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
            com.github.catvod.spider.merge.C0.e0.N[] r7 = new com.github.catvod.spider.merge.C0.e0.N[r7]
            com.github.catvod.spider.merge.C0.e0.X r8 = new com.github.catvod.spider.merge.C0.e0.X
            r8.<init>(r1)
            r7[r5] = r8
            r7[r4] = r6
            r0.<init>(r7)
            r1 = r0
            goto Lb9
        L130:
            com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
            com.github.catvod.spider.merge.C0.e0.N[] r7 = new com.github.catvod.spider.merge.C0.e0.N[r7]
            com.github.catvod.spider.merge.C0.e0.T r8 = new com.github.catvod.spider.merge.C0.e0.T
            r8.<init>(r1)
            r7[r5] = r8
            r7[r4] = r6
            r0.<init>(r7)
            r1 = r0
            goto Lb9
        L143:
            com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
            com.github.catvod.spider.merge.C0.e0.N[] r7 = new com.github.catvod.spider.merge.C0.e0.N[r7]
            com.github.catvod.spider.merge.C0.e0.W r8 = new com.github.catvod.spider.merge.C0.e0.W
            r8.<init>(r1)
            r7[r5] = r8
            r7[r4] = r6
            r0.<init>(r7)
            r1 = r0
            goto Lb9
        L156:
            r2 = r1
            goto Lc7
    }

    private int b() {
            r5 = this;
            r0 = 0
            com.github.catvod.spider.merge.C0.d0.P r1 = r5.a
            java.lang.String r1 = r1.b()
            java.lang.String r2 = r1.trim()
            int r1 = com.github.catvod.spider.merge.C0.b0.b.d
            if (r2 == 0) goto L15
            int r1 = r2.length()
            if (r1 != 0) goto L1c
        L15:
            if (r0 == 0) goto L32
            int r0 = java.lang.Integer.parseInt(r2)
            return r0
        L1c:
            int r3 = r2.length()
            r1 = r0
        L21:
            if (r1 >= r3) goto L30
            int r4 = r2.codePointAt(r1)
            boolean r4 = java.lang.Character.isDigit(r4)
            if (r4 == 0) goto L15
            int r1 = r1 + 1
            goto L21
        L30:
            r0 = 1
            goto L15
        L32:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Index must be numeric"
            r0.<init>(r1)
            throw r0
    }

    private void c(boolean r4) {
            r3 = this;
            com.github.catvod.spider.merge.C0.d0.P r1 = r3.a
            if (r4 == 0) goto L29
            java.lang.String r0 = ":containsOwn"
        L6:
            r1.d(r0)
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            r1 = 40
            r2 = 41
            java.lang.String r0 = r0.a(r1, r2)
            java.lang.String r2 = com.github.catvod.spider.merge.C0.d0.P.o(r0)
            java.lang.String r0 = ":contains(text) query must not be empty"
            com.github.catvod.spider.merge.C0.N.a.j(r2, r0)
            if (r4 == 0) goto L2c
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            com.github.catvod.spider.merge.C0.e0.r r1 = new com.github.catvod.spider.merge.C0.e0.r
            r1.<init>(r2)
        L25:
            r0.add(r1)
            return
        L29:
            java.lang.String r0 = ":contains"
            goto L6
        L2c:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            com.github.catvod.spider.merge.C0.e0.s r1 = new com.github.catvod.spider.merge.C0.e0.s
            r1.<init>(r2)
            goto L25
    }

    private void d(boolean r8, boolean r9) {
            r7 = this;
            r6 = 4
            r0 = 1
            r1 = 0
            com.github.catvod.spider.merge.C0.d0.P r2 = r7.a
            java.lang.String r2 = r2.b()
            java.lang.String r2 = com.github.catvod.spider.merge.C0.x.a.d(r2)
            java.util.regex.Pattern r3 = com.github.catvod.spider.merge.C0.e0.P.f
            java.util.regex.Matcher r3 = r3.matcher(r2)
            java.util.regex.Pattern r4 = com.github.catvod.spider.merge.C0.e0.P.g
            java.util.regex.Matcher r4 = r4.matcher(r2)
            java.lang.String r5 = "odd"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L33
        L21:
            r1 = 2
            r2 = r1
            r3 = r0
        L24:
            if (r9 == 0) goto L94
            if (r8 == 0) goto L8c
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r7.c
            com.github.catvod.spider.merge.C0.e0.G r0 = new com.github.catvod.spider.merge.C0.e0.G
            r0.<init>(r2, r3)
        L2f:
            r1.add(r0)
            return
        L33:
            java.lang.String r5 = "even"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L3d
            r0 = r1
            goto L21
        L3d:
            boolean r5 = r3.matches()
            if (r5 == 0) goto L73
            r2 = 3
            java.lang.String r2 = r3.group(r2)
            if (r2 == 0) goto L5a
            java.lang.String r0 = r3.group(r0)
            java.lang.String r2 = "^\\+"
            java.lang.String r4 = ""
            java.lang.String r0 = r0.replaceFirst(r2, r4)
            int r0 = java.lang.Integer.parseInt(r0)
        L5a:
            java.lang.String r2 = r3.group(r6)
            if (r2 == 0) goto L70
            java.lang.String r1 = r3.group(r6)
            java.lang.String r2 = "^\\+"
            java.lang.String r3 = ""
            java.lang.String r1 = r1.replaceFirst(r2, r3)
            int r1 = java.lang.Integer.parseInt(r1)
        L70:
            r2 = r0
            r3 = r1
            goto L24
        L73:
            boolean r3 = r4.matches()
            if (r3 == 0) goto La6
            java.lang.String r0 = r4.group()
            java.lang.String r2 = "^\\+"
            java.lang.String r3 = ""
            java.lang.String r0 = r0.replaceFirst(r2, r3)
            int r0 = java.lang.Integer.parseInt(r0)
            r2 = r1
            r3 = r0
            goto L24
        L8c:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r7.c
            com.github.catvod.spider.merge.C0.e0.H r0 = new com.github.catvod.spider.merge.C0.e0.H
            r0.<init>(r2, r3)
            goto L2f
        L94:
            if (r8 == 0) goto L9e
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r7.c
            com.github.catvod.spider.merge.C0.e0.F r0 = new com.github.catvod.spider.merge.C0.e0.F
            r0.<init>(r2, r3)
            goto L2f
        L9e:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r7.c
            com.github.catvod.spider.merge.C0.e0.E r0 = new com.github.catvod.spider.merge.C0.e0.E
            r0.<init>(r2, r3)
            goto L2f
        La6:
            com.github.catvod.spider.merge.C0.e0.Q r3 = new com.github.catvod.spider.merge.C0.e0.Q
            java.lang.String r4 = "Could not parse nth-index '%s': unexpected format"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r1] = r2
            r3.<init>(r4, r0)
            throw r3
    }

    private void e() {
            r9 = this;
            r3 = 41
            r2 = 40
            r8 = 2
            r5 = 0
            r7 = 1
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = "#"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L25
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r0 = r0.e()
            com.github.catvod.spider.merge.C0.N.a.i(r0)
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.u r2 = new com.github.catvod.spider.merge.C0.e0.u
            r2.<init>(r0)
            r1.add(r2)
        L24:
            return
        L25:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = "."
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L47
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r0 = r0.e()
            com.github.catvod.spider.merge.C0.N.a.i(r0)
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.i r2 = new com.github.catvod.spider.merge.C0.e0.i
            java.lang.String r0 = r0.trim()
            r2.<init>(r0, r7)
            r1.add(r2)
            goto L24
        L47:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            boolean r0 = r0.m()
            if (r0 != 0) goto L59
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = "*|"
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L91
        L59:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r0 = r0.f()
            java.lang.String r0 = com.github.catvod.spider.merge.C0.x.a.d(r0)
            com.github.catvod.spider.merge.C0.N.a.i(r0)
            java.lang.String r1 = "*|"
            boolean r1 = r0.startsWith(r1)
            if (r1 == 0) goto L391
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.e r2 = new com.github.catvod.spider.merge.C0.e0.e
            com.github.catvod.spider.merge.C0.e0.N[] r3 = new com.github.catvod.spider.merge.C0.e0.N[r8]
            com.github.catvod.spider.merge.C0.e0.M r4 = new com.github.catvod.spider.merge.C0.e0.M
            r4.<init>(r0)
            r3[r5] = r4
            com.github.catvod.spider.merge.C0.e0.i r4 = new com.github.catvod.spider.merge.C0.e0.i
            java.lang.String r5 = "*|"
            java.lang.String r6 = ":"
            java.lang.String r0 = r0.replace(r5, r6)
            r4.<init>(r0, r8)
            r3[r7] = r4
            r2.<init>(r3)
            r1.add(r2)
            goto L24
        L91:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = "["
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L170
            com.github.catvod.spider.merge.C0.d0.P r2 = new com.github.catvod.spider.merge.C0.d0.P
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            r1 = 91
            r3 = 93
            java.lang.String r0 = r0.a(r1, r3)
            r2.<init>(r0)
            java.lang.String[] r0 = com.github.catvod.spider.merge.C0.e0.P.e
            java.lang.String r3 = r2.g(r0)
            com.github.catvod.spider.merge.C0.N.a.i(r3)
            r2.h()
            boolean r0 = r2.i()
            if (r0 == 0) goto Ldc
            java.lang.String r0 = "^"
            boolean r0 = r3.startsWith(r0)
            if (r0 == 0) goto Ld4
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.k r1 = new com.github.catvod.spider.merge.C0.e0.k
            java.lang.String r2 = r3.substring(r7)
            r1.<init>(r2, r5)
        Lcf:
            r0.add(r1)
            goto L24
        Ld4:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.i r1 = new com.github.catvod.spider.merge.C0.e0.i
            r1.<init>(r3, r5)
            goto Lcf
        Ldc:
            java.lang.String r0 = "="
            boolean r0 = r2.j(r0)
            if (r0 == 0) goto Lf4
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.l r0 = new com.github.catvod.spider.merge.C0.e0.l
            java.lang.String r2 = r2.n()
            r0.<init>(r3, r2)
        Lef:
            r1.add(r0)
            goto L24
        Lf4:
            java.lang.String r0 = "!="
            boolean r0 = r2.j(r0)
            if (r0 == 0) goto L108
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.p r0 = new com.github.catvod.spider.merge.C0.e0.p
            java.lang.String r2 = r2.n()
            r0.<init>(r3, r2)
            goto Lef
        L108:
            java.lang.String r0 = "^="
            boolean r0 = r2.j(r0)
            if (r0 == 0) goto L11c
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.q r0 = new com.github.catvod.spider.merge.C0.e0.q
            java.lang.String r2 = r2.n()
            r0.<init>(r3, r2)
            goto Lef
        L11c:
            java.lang.String r0 = "$="
            boolean r0 = r2.j(r0)
            if (r0 == 0) goto L130
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.n r0 = new com.github.catvod.spider.merge.C0.e0.n
            java.lang.String r2 = r2.n()
            r0.<init>(r3, r2)
            goto Lef
        L130:
            java.lang.String r0 = "*="
            boolean r0 = r2.j(r0)
            if (r0 == 0) goto L144
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.m r0 = new com.github.catvod.spider.merge.C0.e0.m
            java.lang.String r2 = r2.n()
            r0.<init>(r3, r2)
            goto Lef
        L144:
            java.lang.String r0 = "~="
            boolean r0 = r2.j(r0)
            if (r0 == 0) goto L15c
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.o r0 = new com.github.catvod.spider.merge.C0.e0.o
            java.lang.String r2 = r2.n()
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r0.<init>(r3, r2)
            goto Lef
        L15c:
            com.github.catvod.spider.merge.C0.e0.Q r0 = new com.github.catvod.spider.merge.C0.e0.Q
            java.lang.String r1 = "Could not parse attribute query '%s': unexpected token at '%s'"
            java.lang.Object[] r3 = new java.lang.Object[r8]
            java.lang.String r4 = r9.b
            r3[r5] = r4
            java.lang.String r2 = r2.n()
            r3[r7] = r2
            r0.<init>(r1, r3)
            throw r0
        L170:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = "*"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L186
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.h r1 = new com.github.catvod.spider.merge.C0.e0.h
            r1.<init>()
            r0.add(r1)
            goto L24
        L186:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":lt("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L1a0
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.y r1 = new com.github.catvod.spider.merge.C0.e0.y
            int r2 = r9.b()
            r1.<init>(r2)
            r0.add(r1)
            goto L24
        L1a0:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":gt("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L1ba
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.x r1 = new com.github.catvod.spider.merge.C0.e0.x
            int r2 = r9.b()
            r1.<init>(r2)
            r0.add(r1)
            goto L24
        L1ba:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":eq("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L1d4
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.v r1 = new com.github.catvod.spider.merge.C0.e0.v
            int r2 = r9.b()
            r1.<init>(r2)
            r0.add(r1)
            goto L24
        L1d4:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":has("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L200
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":has"
            r0.d(r1)
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r0 = r0.a(r2, r3)
            java.lang.String r1 = ":has(el) subselect must not be empty"
            com.github.catvod.spider.merge.C0.N.a.j(r0, r1)
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.S r2 = new com.github.catvod.spider.merge.C0.e0.S
            com.github.catvod.spider.merge.C0.e0.N r0 = h(r0)
            r2.<init>(r0)
            r1.add(r2)
            goto L24
        L200:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":contains("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L20f
            r9.c(r5)
            goto L24
        L20f:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":containsOwn("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L21e
            r9.c(r7)
            goto L24
        L21e:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":containsData("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L24a
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":containsData"
            r0.d(r1)
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r0 = r0.a(r2, r3)
            java.lang.String r0 = com.github.catvod.spider.merge.C0.d0.P.o(r0)
            java.lang.String r1 = ":containsData(text) query must not be empty"
            com.github.catvod.spider.merge.C0.N.a.j(r0, r1)
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.k r2 = new com.github.catvod.spider.merge.C0.e0.k
            r2.<init>(r0, r7)
            r1.add(r2)
            goto L24
        L24a:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":matches("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L259
            r9.f(r5)
            goto L24
        L259:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":matchesOwn("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L268
            r9.f(r7)
            goto L24
        L268:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":not("
            boolean r0 = r0.k(r1)
            if (r0 == 0) goto L294
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":not"
            r0.d(r1)
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r0 = r0.a(r2, r3)
            java.lang.String r1 = ":not(selector) subselect must not be empty"
            com.github.catvod.spider.merge.C0.N.a.j(r0, r1)
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.V r2 = new com.github.catvod.spider.merge.C0.e0.V
            com.github.catvod.spider.merge.C0.e0.N r0 = h(r0)
            r2.<init>(r0)
            r1.add(r2)
            goto L24
        L294:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":nth-child("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L2a3
            r9.d(r5, r5)
            goto L24
        L2a3:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":nth-last-child("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L2b2
            r9.d(r7, r5)
            goto L24
        L2b2:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":nth-of-type("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L2c1
            r9.d(r5, r7)
            goto L24
        L2c1:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":nth-last-of-type("
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L2d0
            r9.d(r7, r7)
            goto L24
        L2d0:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":first-child"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L2e6
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.A r0 = new com.github.catvod.spider.merge.C0.e0.A
            r0.<init>(r5)
        L2e1:
            r1.add(r0)
            goto L24
        L2e6:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":last-child"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L2f8
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.C r0 = new com.github.catvod.spider.merge.C0.e0.C
            r0.<init>(r5)
            goto L2e1
        L2f8:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":first-of-type"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L30a
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.B r0 = new com.github.catvod.spider.merge.C0.e0.B
            r0.<init>()
            goto L2e1
        L30a:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":last-of-type"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L31c
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.D r0 = new com.github.catvod.spider.merge.C0.e0.D
            r0.<init>()
            goto L2e1
        L31c:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":only-child"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L332
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.A r1 = new com.github.catvod.spider.merge.C0.e0.A
            r1.<init>(r7)
        L32d:
            r0.add(r1)
            goto L24
        L332:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":only-of-type"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L344
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.I r0 = new com.github.catvod.spider.merge.C0.e0.I
            r0.<init>()
            goto L2e1
        L344:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":empty"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L356
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.z r0 = new com.github.catvod.spider.merge.C0.e0.z
            r0.<init>()
            goto L2e1
        L356:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":root"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L368
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r9.c
            com.github.catvod.spider.merge.C0.e0.C r1 = new com.github.catvod.spider.merge.C0.e0.C
            r1.<init>(r7)
            goto L32d
        L368:
            com.github.catvod.spider.merge.C0.d0.P r0 = r9.a
            java.lang.String r1 = ":matchText"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L37b
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.J r0 = new com.github.catvod.spider.merge.C0.e0.J
            r0.<init>()
            goto L2e1
        L37b:
            com.github.catvod.spider.merge.C0.e0.Q r0 = new com.github.catvod.spider.merge.C0.e0.Q
            java.lang.String r1 = "Could not parse query '%s': unexpected token at '%s'"
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.String r3 = r9.b
            r2[r5] = r3
            com.github.catvod.spider.merge.C0.d0.P r3 = r9.a
            java.lang.String r3 = r3.n()
            r2[r7] = r3
            r0.<init>(r1, r2)
            throw r0
        L391:
            java.lang.String r1 = "|"
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L3a1
            java.lang.String r1 = "|"
            java.lang.String r2 = ":"
            java.lang.String r0 = r0.replace(r1, r2)
        L3a1:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r9.c
            com.github.catvod.spider.merge.C0.e0.M r2 = new com.github.catvod.spider.merge.C0.e0.M
            r2.<init>(r0)
            r1.add(r2)
            goto L24
    }

    private void f(boolean r4) {
            r3 = this;
            com.github.catvod.spider.merge.C0.d0.P r1 = r3.a
            if (r4 == 0) goto L29
            java.lang.String r0 = ":matchesOwn"
        L6:
            r1.d(r0)
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            r1 = 40
            r2 = 41
            java.lang.String r2 = r0.a(r1, r2)
            java.lang.String r0 = ":matches(regex) query must not be empty"
            com.github.catvod.spider.merge.C0.N.a.j(r2, r0)
            if (r4 == 0) goto L2c
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            com.github.catvod.spider.merge.C0.e0.L r1 = new com.github.catvod.spider.merge.C0.e0.L
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r1.<init>(r2)
        L25:
            r0.add(r1)
            return
        L29:
            java.lang.String r0 = ":matches"
            goto L6
        L2c:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            com.github.catvod.spider.merge.C0.e0.K r1 = new com.github.catvod.spider.merge.C0.e0.K
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            r1.<init>(r2)
            goto L25
    }

    public static com.github.catvod.spider.merge.C0.e0.N h(java.lang.String r3) {
            com.github.catvod.spider.merge.C0.e0.P r0 = new com.github.catvod.spider.merge.C0.e0.P     // Catch: java.lang.IllegalArgumentException -> La
            r0.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> La
            com.github.catvod.spider.merge.C0.e0.N r0 = r0.g()     // Catch: java.lang.IllegalArgumentException -> La
            return r0
        La:
            r0 = move-exception
            com.github.catvod.spider.merge.C0.e0.Q r1 = new com.github.catvod.spider.merge.C0.e0.Q
            java.lang.String r0 = r0.getMessage()
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.<init>(r0, r2)
            throw r1
    }

    final com.github.catvod.spider.merge.C0.e0.N g() {
            r3 = this;
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            r0.h()
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            java.lang.String[] r1 = com.github.catvod.spider.merge.C0.e0.P.d
            boolean r0 = r0.l(r1)
            if (r0 == 0) goto L3f
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            com.github.catvod.spider.merge.C0.e0.Y r1 = new com.github.catvod.spider.merge.C0.e0.Y
            r1.<init>()
            r0.add(r1)
        L19:
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            char r0 = r0.c()
        L1f:
            r3.a(r0)
        L22:
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            boolean r0 = r0.i()
            if (r0 != 0) goto L43
            com.github.catvod.spider.merge.C0.d0.P r0 = r3.a
            boolean r0 = r0.h()
            com.github.catvod.spider.merge.C0.d0.P r1 = r3.a
            java.lang.String[] r2 = com.github.catvod.spider.merge.C0.e0.P.d
            boolean r1 = r1.l(r2)
            if (r1 != 0) goto L19
            if (r0 == 0) goto L3f
            r0 = 32
            goto L1f
        L3f:
            r3.e()
            goto L22
        L43:
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L56
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r0 = r3.c
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.C0.e0.N r0 = (com.github.catvod.spider.merge.C0.e0.N) r0
        L55:
            return r0
        L56:
            com.github.catvod.spider.merge.C0.e0.d r0 = new com.github.catvod.spider.merge.C0.e0.d
            java.util.List<com.github.catvod.spider.merge.C0.e0.N> r1 = r3.c
            r0.<init>(r1)
            goto L55
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.b
            return r0
    }
}
