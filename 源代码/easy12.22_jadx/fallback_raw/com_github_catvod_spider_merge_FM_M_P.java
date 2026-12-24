package com.github.catvod.spider.merge.FM.M;

/* JADX INFO: loaded from: classes.dex */
public final class P {
    private static final java.lang.String[] d = null;
    private static final java.lang.String[] e = null;
    private static final java.util.regex.Pattern f = null;
    private static final java.util.regex.Pattern g = null;
    private final com.github.catvod.spider.merge.FM.L.S a;
    private final java.lang.String b;
    private final java.util.List<com.github.catvod.spider.merge.FM.M.N> c;

    static {
            r0 = 5
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r2 = ","
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = ">"
            r4 = 1
            r1[r4] = r2
            java.lang.String r2 = "+"
            r5 = 2
            r1[r5] = r2
            java.lang.String r2 = "~"
            r6 = 3
            r1[r6] = r2
            java.lang.String r2 = " "
            r7 = 4
            r1[r7] = r2
            com.github.catvod.spider.merge.FM.M.P.d = r1
            r1 = 6
            java.lang.String[] r1 = new java.lang.String[r1]
            java.lang.String r2 = "="
            r1[r3] = r2
            java.lang.String r2 = "!="
            r1[r4] = r2
            java.lang.String r2 = "^="
            r1[r5] = r2
            java.lang.String r2 = "$="
            r1[r6] = r2
            java.lang.String r2 = "*="
            r1[r7] = r2
            java.lang.String r2 = "~="
            r1[r0] = r2
            com.github.catvod.spider.merge.FM.M.P.e = r1
            java.lang.String r0 = "(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0, r5)
            com.github.catvod.spider.merge.FM.M.P.f = r0
            java.lang.String r0 = "([+-])?(\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.github.catvod.spider.merge.FM.M.P.g = r0
            return
    }

    private P(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.c = r0
            com.github.catvod.spider.merge.FM.I.c.e(r2)
            java.lang.String r2 = r2.trim()
            r1.b = r2
            com.github.catvod.spider.merge.FM.L.S r0 = new com.github.catvod.spider.merge.FM.L.S
            r0.<init>(r2)
            r1.a = r0
            return
    }

    private void a(char r10) {
            r9 = this;
            com.github.catvod.spider.merge.FM.L.S r0 = r9.a
            r0.h()
            java.lang.StringBuilder r0 = com.github.catvod.spider.merge.FM.J.b.b()
        L9:
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            boolean r1 = r1.i()
            if (r1 != 0) goto L6f
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            java.lang.String r2 = "("
            boolean r1 = r1.k(r2)
            if (r1 == 0) goto L2e
            r0.append(r2)
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            r2 = 40
            r3 = 41
            java.lang.String r1 = r1.a(r2, r3)
            r0.append(r1)
            java.lang.String r1 = ")"
            goto L4a
        L2e:
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            java.lang.String r2 = "["
            boolean r1 = r1.k(r2)
            if (r1 == 0) goto L4e
            r0.append(r2)
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            r2 = 91
            r3 = 93
            java.lang.String r1 = r1.a(r2, r3)
            r0.append(r1)
            java.lang.String r1 = "]"
        L4a:
            r0.append(r1)
            goto L9
        L4e:
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            java.lang.String[] r2 = com.github.catvod.spider.merge.FM.M.P.d
            boolean r1 = r1.l(r2)
            if (r1 == 0) goto L65
            int r1 = r0.length()
            if (r1 <= 0) goto L5f
            goto L6f
        L5f:
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            r1.c()
            goto L9
        L65:
            com.github.catvod.spider.merge.FM.L.S r1 = r9.a
            char r1 = r1.c()
            r0.append(r1)
            goto L9
        L6f:
            java.lang.String r0 = com.github.catvod.spider.merge.FM.J.b.h(r0)
            com.github.catvod.spider.merge.FM.M.N r0 = j(r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r9.c
            int r1 = r1.size()
            r2 = 44
            r3 = 0
            r4 = 1
            if (r1 != r4) goto La6
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r9.c
            java.lang.Object r1 = r1.get(r3)
            com.github.catvod.spider.merge.FM.M.N r1 = (com.github.catvod.spider.merge.FM.M.N) r1
            boolean r5 = r1 instanceof com.github.catvod.spider.merge.FM.M.C0162e
            if (r5 == 0) goto Lad
            if (r10 == r2) goto Lad
            r5 = r1
            com.github.catvod.spider.merge.FM.M.e r5 = (com.github.catvod.spider.merge.FM.M.C0162e) r5
            int r6 = r5.b
            if (r6 <= 0) goto La3
            java.util.ArrayList<com.github.catvod.spider.merge.FM.M.N> r5 = r5.a
            int r6 = r6 + (-1)
            java.lang.Object r5 = r5.get(r6)
            com.github.catvod.spider.merge.FM.M.N r5 = (com.github.catvod.spider.merge.FM.M.N) r5
            goto La4
        La3:
            r5 = 0
        La4:
            r6 = 1
            goto Laf
        La6:
            com.github.catvod.spider.merge.FM.M.d r1 = new com.github.catvod.spider.merge.FM.M.d
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r5 = r9.c
            r1.<init>(r5)
        Lad:
            r5 = r1
            r6 = 0
        Laf:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r7 = r9.c
            r7.clear()
            r7 = 32
            r8 = 2
            if (r10 == r7) goto L128
            r7 = 62
            if (r10 == r7) goto L117
            r7 = 126(0x7e, float:1.77E-43)
            if (r10 == r7) goto L106
            r7 = 43
            if (r10 == r7) goto Lf5
            if (r10 != r2) goto Le5
            boolean r10 = r5 instanceof com.github.catvod.spider.merge.FM.M.C0162e
            if (r10 == 0) goto Lce
            com.github.catvod.spider.merge.FM.M.e r5 = (com.github.catvod.spider.merge.FM.M.C0162e) r5
            goto Ldc
        Lce:
            com.github.catvod.spider.merge.FM.M.e r10 = new com.github.catvod.spider.merge.FM.M.e
            r10.<init>()
            java.util.ArrayList<com.github.catvod.spider.merge.FM.M.N> r2 = r10.a
            r2.add(r5)
            r10.b()
            r5 = r10
        Ldc:
            java.util.ArrayList<com.github.catvod.spider.merge.FM.M.N> r10 = r5.a
            r10.add(r0)
            r5.b()
            goto L139
        Le5:
            com.github.catvod.spider.merge.FM.M.Q r0 = new com.github.catvod.spider.merge.FM.M.Q
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Character r10 = java.lang.Character.valueOf(r10)
            r1[r3] = r10
            java.lang.String r10 = "Unknown combinator '%s'"
            r0.<init>(r10, r1)
            throw r0
        Lf5:
            com.github.catvod.spider.merge.FM.M.d r10 = new com.github.catvod.spider.merge.FM.M.d
            com.github.catvod.spider.merge.FM.M.N[] r2 = new com.github.catvod.spider.merge.FM.M.N[r8]
            com.github.catvod.spider.merge.FM.M.V r7 = new com.github.catvod.spider.merge.FM.M.V
            r7.<init>(r5)
            r2[r3] = r7
            r2[r4] = r0
            r10.<init>(r2)
            goto L138
        L106:
            com.github.catvod.spider.merge.FM.M.d r10 = new com.github.catvod.spider.merge.FM.M.d
            com.github.catvod.spider.merge.FM.M.N[] r2 = new com.github.catvod.spider.merge.FM.M.N[r8]
            com.github.catvod.spider.merge.FM.M.Y r7 = new com.github.catvod.spider.merge.FM.M.Y
            r7.<init>(r5)
            r2[r3] = r7
            r2[r4] = r0
            r10.<init>(r2)
            goto L138
        L117:
            com.github.catvod.spider.merge.FM.M.d r10 = new com.github.catvod.spider.merge.FM.M.d
            com.github.catvod.spider.merge.FM.M.N[] r2 = new com.github.catvod.spider.merge.FM.M.N[r8]
            com.github.catvod.spider.merge.FM.M.U r7 = new com.github.catvod.spider.merge.FM.M.U
            r7.<init>(r5)
            r2[r3] = r7
            r2[r4] = r0
            r10.<init>(r2)
            goto L138
        L128:
            com.github.catvod.spider.merge.FM.M.d r10 = new com.github.catvod.spider.merge.FM.M.d
            com.github.catvod.spider.merge.FM.M.N[] r2 = new com.github.catvod.spider.merge.FM.M.N[r8]
            com.github.catvod.spider.merge.FM.M.X r7 = new com.github.catvod.spider.merge.FM.M.X
            r7.<init>(r5)
            r2[r3] = r7
            r2[r4] = r0
            r10.<init>(r2)
        L138:
            r5 = r10
        L139:
            if (r6 == 0) goto L148
            r10 = r1
            com.github.catvod.spider.merge.FM.M.e r10 = (com.github.catvod.spider.merge.FM.M.C0162e) r10
            java.util.ArrayList<com.github.catvod.spider.merge.FM.M.N> r0 = r10.a
            int r10 = r10.b
            int r10 = r10 + (-1)
            r0.set(r10, r5)
            goto L149
        L148:
            r1 = r5
        L149:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r10 = r9.c
            r10.add(r1)
            return
    }

    private int b() {
            r5 = this;
            com.github.catvod.spider.merge.FM.L.S r0 = r5.a
            java.lang.String r0 = r0.b()
            java.lang.String r0 = r0.trim()
            int r1 = com.github.catvod.spider.merge.FM.J.b.f
            r1 = 0
            if (r0 == 0) goto L2c
            int r2 = r0.length()
            if (r2 != 0) goto L16
            goto L2c
        L16:
            int r2 = r0.length()
            r3 = 0
        L1b:
            if (r3 >= r2) goto L2b
            int r4 = r0.codePointAt(r3)
            boolean r4 = java.lang.Character.isDigit(r4)
            if (r4 != 0) goto L28
            goto L2c
        L28:
            int r3 = r3 + 1
            goto L1b
        L2b:
            r1 = 1
        L2c:
            java.lang.String r2 = "Index must be numeric"
            com.github.catvod.spider.merge.FM.I.c.d(r1, r2)
            int r0 = java.lang.Integer.parseInt(r0)
            return r0
    }

    private void c(boolean r5) {
            r4 = this;
            if (r5 == 0) goto L5
            java.lang.String r0 = ":containsOwn"
            goto L7
        L5:
            java.lang.String r0 = ":contains"
        L7:
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r1.d(r0)
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r2 = 40
            r3 = 41
            java.lang.String r1 = r1.a(r2, r3)
            java.lang.String r1 = com.github.catvod.spider.merge.FM.L.S.o(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "(text) query must not be empty"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.github.catvod.spider.merge.FM.I.c.f(r1, r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r4.c
            if (r5 == 0) goto L38
            com.github.catvod.spider.merge.FM.M.r r5 = new com.github.catvod.spider.merge.FM.M.r
            r5.<init>(r1)
            goto L3e
        L38:
            com.github.catvod.spider.merge.FM.M.s r5 = new com.github.catvod.spider.merge.FM.M.s
            r2 = 0
            r5.<init>(r1, r2)
        L3e:
            r0.add(r5)
            return
    }

    private void d(boolean r5) {
            r4 = this;
            if (r5 == 0) goto L5
            java.lang.String r0 = ":containsWholeOwnText"
            goto L7
        L5:
            java.lang.String r0 = ":containsWholeText"
        L7:
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r1.d(r0)
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r2 = 40
            r3 = 41
            java.lang.String r1 = r1.a(r2, r3)
            java.lang.String r1 = com.github.catvod.spider.merge.FM.L.S.o(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "(text) query must not be empty"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.github.catvod.spider.merge.FM.I.c.f(r1, r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r4.c
            if (r5 == 0) goto L39
            com.github.catvod.spider.merge.FM.M.t r5 = new com.github.catvod.spider.merge.FM.M.t
            r2 = 0
            r5.<init>(r1, r2)
            goto L3e
        L39:
            com.github.catvod.spider.merge.FM.M.u r5 = new com.github.catvod.spider.merge.FM.M.u
            r5.<init>(r1)
        L3e:
            r0.add(r5)
            return
    }

    private void e(boolean r9, boolean r10) {
            r8 = this;
            com.github.catvod.spider.merge.FM.L.S r0 = r8.a
            java.lang.String r0 = r0.b()
            java.lang.String r0 = com.github.catvod.spider.merge.FM.A.l.e(r0)
            java.util.regex.Pattern r1 = com.github.catvod.spider.merge.FM.M.P.f
            java.util.regex.Matcher r1 = r1.matcher(r0)
            java.util.regex.Pattern r2 = com.github.catvod.spider.merge.FM.M.P.g
            java.util.regex.Matcher r2 = r2.matcher(r0)
            java.lang.String r3 = "odd"
            boolean r3 = r3.equals(r0)
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L23
            r0 = 1
        L21:
            r4 = 2
            goto L73
        L23:
            java.lang.String r3 = "even"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L2d
            r0 = 0
            goto L21
        L2d:
            boolean r3 = r1.matches()
            java.lang.String r6 = ""
            java.lang.String r7 = "^\\+"
            if (r3 == 0) goto L61
            r0 = 3
            java.lang.String r0 = r1.group(r0)
            if (r0 == 0) goto L4a
            java.lang.String r0 = r1.group(r5)
            java.lang.String r0 = r0.replaceFirst(r7, r6)
            int r5 = java.lang.Integer.parseInt(r0)
        L4a:
            r0 = 4
            java.lang.String r2 = r1.group(r0)
            if (r2 == 0) goto L5e
            java.lang.String r0 = r1.group(r0)
            java.lang.String r0 = r0.replaceFirst(r7, r6)
            int r0 = java.lang.Integer.parseInt(r0)
            r4 = r0
        L5e:
            r0 = r4
            r4 = r5
            goto L73
        L61:
            boolean r1 = r2.matches()
            if (r1 == 0) goto L9c
            java.lang.String r0 = r2.group()
            java.lang.String r0 = r0.replaceFirst(r7, r6)
            int r0 = java.lang.Integer.parseInt(r0)
        L73:
            if (r10 == 0) goto L87
            if (r9 == 0) goto L7f
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r9 = r8.c
            com.github.catvod.spider.merge.FM.M.I r10 = new com.github.catvod.spider.merge.FM.M.I
            r10.<init>(r4, r0)
            goto L98
        L7f:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r9 = r8.c
            com.github.catvod.spider.merge.FM.M.J r10 = new com.github.catvod.spider.merge.FM.M.J
            r10.<init>(r4, r0)
            goto L98
        L87:
            if (r9 == 0) goto L91
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r9 = r8.c
            com.github.catvod.spider.merge.FM.M.H r10 = new com.github.catvod.spider.merge.FM.M.H
            r10.<init>(r4, r0)
            goto L98
        L91:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r9 = r8.c
            com.github.catvod.spider.merge.FM.M.G r10 = new com.github.catvod.spider.merge.FM.M.G
            r10.<init>(r4, r0)
        L98:
            r9.add(r10)
            return
        L9c:
            com.github.catvod.spider.merge.FM.M.Q r9 = new com.github.catvod.spider.merge.FM.M.Q
            java.lang.Object[] r10 = new java.lang.Object[r5]
            r10[r4] = r0
            java.lang.String r0 = "Could not parse nth-index '%s': unexpected format"
            r9.<init>(r0, r10)
            goto La9
        La8:
            throw r9
        La9:
            goto La8
    }

    private void f() {
            r10 = this;
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r1 = "#"
            boolean r0 = r0.j(r1)
            if (r0 == 0) goto L1f
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r0 = r0.e()
            com.github.catvod.spider.merge.FM.I.c.e(r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.w r2 = new com.github.catvod.spider.merge.FM.M.w
            r2.<init>(r0)
            r1.add(r2)
            goto L3e8
        L1f:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r1 = "."
            boolean r0 = r0.j(r1)
            r1 = 1
            if (r0 == 0) goto L43
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r0 = r0.e()
            com.github.catvod.spider.merge.FM.I.c.e(r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r2 = r10.c
            com.github.catvod.spider.merge.FM.M.i r3 = new com.github.catvod.spider.merge.FM.M.i
            java.lang.String r0 = r0.trim()
            r3.<init>(r0, r1)
            r2.add(r3)
            goto L3e8
        L43:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            boolean r0 = r0.m()
            java.lang.String r2 = "*|"
            r3 = 2
            r4 = 0
            if (r0 != 0) goto L39a
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            boolean r0 = r0.k(r2)
            if (r0 == 0) goto L59
            goto L39a
        L59:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = "["
            boolean r0 = r0.k(r2)
            if (r0 == 0) goto L138
            com.github.catvod.spider.merge.FM.L.S r0 = new com.github.catvod.spider.merge.FM.L.S
            com.github.catvod.spider.merge.FM.L.S r2 = r10.a
            r5 = 91
            r6 = 93
            java.lang.String r2 = r2.a(r5, r6)
            r0.<init>(r2)
            java.lang.String[] r2 = com.github.catvod.spider.merge.FM.M.P.e
            java.lang.String r2 = r0.g(r2)
            com.github.catvod.spider.merge.FM.I.c.e(r2)
            r0.h()
            boolean r5 = r0.i()
            if (r5 == 0) goto La4
            java.lang.String r0 = "^"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L98
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.k r3 = new com.github.catvod.spider.merge.FM.M.k
            java.lang.String r1 = r2.substring(r1)
            r3.<init>(r1, r4)
            goto L9f
        L98:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.i r3 = new com.github.catvod.spider.merge.FM.M.i
            r3.<init>(r2, r4)
        L9f:
            r0.add(r3)
            goto L3e8
        La4:
            java.lang.String r5 = "="
            boolean r5 = r0.j(r5)
            if (r5 == 0) goto Lb8
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.l r3 = new com.github.catvod.spider.merge.FM.M.l
            java.lang.String r0 = r0.n()
            r3.<init>(r2, r0)
            goto L11f
        Lb8:
            java.lang.String r5 = "!="
            boolean r5 = r0.j(r5)
            if (r5 == 0) goto Lcc
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.p r3 = new com.github.catvod.spider.merge.FM.M.p
            java.lang.String r0 = r0.n()
            r3.<init>(r2, r0)
            goto L11f
        Lcc:
            java.lang.String r5 = "^="
            boolean r5 = r0.j(r5)
            if (r5 == 0) goto Le0
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.q r3 = new com.github.catvod.spider.merge.FM.M.q
            java.lang.String r0 = r0.n()
            r3.<init>(r2, r0)
            goto L11f
        Le0:
            java.lang.String r5 = "$="
            boolean r5 = r0.j(r5)
            if (r5 == 0) goto Lf4
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.n r3 = new com.github.catvod.spider.merge.FM.M.n
            java.lang.String r0 = r0.n()
            r3.<init>(r2, r0)
            goto L11f
        Lf4:
            java.lang.String r5 = "*="
            boolean r5 = r0.j(r5)
            if (r5 == 0) goto L108
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.m r3 = new com.github.catvod.spider.merge.FM.M.m
            java.lang.String r0 = r0.n()
            r3.<init>(r2, r0)
            goto L11f
        L108:
            java.lang.String r5 = "~="
            boolean r5 = r0.j(r5)
            if (r5 == 0) goto L124
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.o r3 = new com.github.catvod.spider.merge.FM.M.o
            java.lang.String r0 = r0.n()
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            r3.<init>(r2, r0)
        L11f:
            r1.add(r3)
            goto L3e8
        L124:
            com.github.catvod.spider.merge.FM.M.Q r2 = new com.github.catvod.spider.merge.FM.M.Q
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r5 = r10.b
            r3[r4] = r5
            java.lang.String r0 = r0.n()
            r3[r1] = r0
            java.lang.String r0 = "Could not parse attribute query '%s': unexpected token at '%s'"
            r2.<init>(r0, r3)
            throw r2
        L138:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = "*"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L14e
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.h r1 = new com.github.catvod.spider.merge.FM.M.h
            r1.<init>()
            r0.add(r1)
            goto L3e8
        L14e:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":lt("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L168
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.A r1 = new com.github.catvod.spider.merge.FM.M.A
            int r2 = r10.b()
            r1.<init>(r2)
            r0.add(r1)
            goto L3e8
        L168:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":gt("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L182
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.z r1 = new com.github.catvod.spider.merge.FM.M.z
            int r2 = r10.b()
            r1.<init>(r2)
            r0.add(r1)
            goto L3e8
        L182:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":eq("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L19c
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.x r1 = new com.github.catvod.spider.merge.FM.M.x
            int r2 = r10.b()
            r1.<init>(r2)
            r0.add(r1)
            goto L3e8
        L19c:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":has("
            boolean r0 = r0.k(r2)
            r2 = 41
            r5 = 40
            if (r0 == 0) goto L1cc
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r1 = ":has"
            r0.d(r1)
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r0 = r0.a(r5, r2)
            java.lang.String r1 = ":has(selector) sub-select must not be empty"
            com.github.catvod.spider.merge.FM.I.c.f(r0, r1)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.T r2 = new com.github.catvod.spider.merge.FM.M.T
            com.github.catvod.spider.merge.FM.M.N r0 = j(r0)
            r2.<init>(r0)
            r1.add(r2)
            goto L3e8
        L1cc:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":contains("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L1db
            r10.c(r4)
            goto L3e8
        L1db:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":containsOwn("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L1ea
            r10.c(r1)
            goto L3e8
        L1ea:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":containsWholeText("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L1f9
            r10.d(r4)
            goto L3e8
        L1f9:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":containsWholeOwnText("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L208
            r10.d(r1)
            goto L3e8
        L208:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":containsData("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L234
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r3 = ":containsData"
            r0.d(r3)
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r0 = r0.a(r5, r2)
            java.lang.String r0 = com.github.catvod.spider.merge.FM.L.S.o(r0)
            java.lang.String r2 = ":containsData(text) query must not be empty"
            com.github.catvod.spider.merge.FM.I.c.f(r0, r2)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r2 = r10.c
            com.github.catvod.spider.merge.FM.M.k r3 = new com.github.catvod.spider.merge.FM.M.k
            r3.<init>(r0, r1)
            r2.add(r3)
            goto L3e8
        L234:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":matches("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L243
            r10.g(r4)
            goto L3e8
        L243:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":matchesOwn("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L252
            r10.g(r1)
            goto L3e8
        L252:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":matchesWholeText("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L261
            r10.h(r4)
            goto L3e8
        L261:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":matchesWholeOwnText("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L270
            r10.h(r1)
            goto L3e8
        L270:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r6 = ":not("
            boolean r0 = r0.k(r6)
            if (r0 == 0) goto L29c
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r1 = ":not"
            r0.d(r1)
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r0 = r0.a(r5, r2)
            java.lang.String r1 = ":not(selector) subselect must not be empty"
            com.github.catvod.spider.merge.FM.I.c.f(r0, r1)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r10.c
            com.github.catvod.spider.merge.FM.M.W r2 = new com.github.catvod.spider.merge.FM.M.W
            com.github.catvod.spider.merge.FM.M.N r0 = j(r0)
            r2.<init>(r0)
            r1.add(r2)
            goto L3e8
        L29c:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":nth-child("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L2ab
            r10.e(r4, r4)
            goto L3e8
        L2ab:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":nth-last-child("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L2ba
            r10.e(r1, r4)
            goto L3e8
        L2ba:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":nth-of-type("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L2c9
            r10.e(r4, r1)
            goto L3e8
        L2c9:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":nth-last-of-type("
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L2d8
            r10.e(r1, r1)
            goto L3e8
        L2d8:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":first-child"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L2eb
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.C r1 = new com.github.catvod.spider.merge.FM.M.C
            r1.<init>(r4)
            goto L380
        L2eb:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":last-child"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L2fe
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.E r1 = new com.github.catvod.spider.merge.FM.M.E
            r1.<init>(r4)
            goto L380
        L2fe:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":first-of-type"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L311
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.D r1 = new com.github.catvod.spider.merge.FM.M.D
            r1.<init>()
            goto L380
        L311:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":last-of-type"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L323
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.F r1 = new com.github.catvod.spider.merge.FM.M.F
            r1.<init>()
            goto L380
        L323:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":only-child"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L335
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.C r2 = new com.github.catvod.spider.merge.FM.M.C
            r2.<init>(r1)
            goto L36a
        L335:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":only-of-type"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L347
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.K r1 = new com.github.catvod.spider.merge.FM.M.K
            r1.<init>()
            goto L380
        L347:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":empty"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L359
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.B r1 = new com.github.catvod.spider.merge.FM.M.B
            r1.<init>()
            goto L380
        L359:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":root"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L36f
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.E r2 = new com.github.catvod.spider.merge.FM.M.E
            r2.<init>(r1)
        L36a:
            r0.add(r2)
            goto L3e8
        L36f:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r2 = ":matchText"
            boolean r0 = r0.j(r2)
            if (r0 == 0) goto L384
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r10.c
            com.github.catvod.spider.merge.FM.M.L r1 = new com.github.catvod.spider.merge.FM.M.L
            r1.<init>()
        L380:
            r0.add(r1)
            goto L3e8
        L384:
            com.github.catvod.spider.merge.FM.M.Q r0 = new com.github.catvod.spider.merge.FM.M.Q
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r3 = r10.b
            r2[r4] = r3
            com.github.catvod.spider.merge.FM.L.S r3 = r10.a
            java.lang.String r3 = r3.n()
            r2[r1] = r3
            java.lang.String r1 = "Could not parse query '%s': unexpected token at '%s'"
            r0.<init>(r1, r2)
            throw r0
        L39a:
            com.github.catvod.spider.merge.FM.L.S r0 = r10.a
            java.lang.String r0 = r0.f()
            java.lang.String r0 = com.github.catvod.spider.merge.FM.A.l.e(r0)
            com.github.catvod.spider.merge.FM.I.c.e(r0)
            boolean r5 = r0.startsWith(r2)
            java.lang.String r6 = ":"
            if (r5 == 0) goto L3d2
            java.lang.String r5 = r0.substring(r3)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r7 = r10.c
            com.github.catvod.spider.merge.FM.M.e r8 = new com.github.catvod.spider.merge.FM.M.e
            com.github.catvod.spider.merge.FM.M.N[] r3 = new com.github.catvod.spider.merge.FM.M.N[r3]
            com.github.catvod.spider.merge.FM.M.s r9 = new com.github.catvod.spider.merge.FM.M.s
            r9.<init>(r5, r1)
            r3[r4] = r9
            com.github.catvod.spider.merge.FM.M.t r4 = new com.github.catvod.spider.merge.FM.M.t
            java.lang.String r0 = r0.replace(r2, r6)
            r4.<init>(r0, r1)
            r3[r1] = r4
            r8.<init>(r3)
            r7.add(r8)
            goto L3e8
        L3d2:
            java.lang.String r2 = "|"
            boolean r3 = r0.contains(r2)
            if (r3 == 0) goto L3de
            java.lang.String r0 = r0.replace(r2, r6)
        L3de:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r2 = r10.c
            com.github.catvod.spider.merge.FM.M.s r3 = new com.github.catvod.spider.merge.FM.M.s
            r3.<init>(r0, r1)
            r2.add(r3)
        L3e8:
            return
    }

    private void g(boolean r5) {
            r4 = this;
            if (r5 == 0) goto L5
            java.lang.String r0 = ":matchesOwn"
            goto L7
        L5:
            java.lang.String r0 = ":matches"
        L7:
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r1.d(r0)
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r2 = 40
            r3 = 41
            java.lang.String r1 = r1.a(r2, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "(regex) query must not be empty"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.github.catvod.spider.merge.FM.I.c.f(r1, r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r4.c
            if (r5 == 0) goto L39
            com.github.catvod.spider.merge.FM.M.i r5 = new com.github.catvod.spider.merge.FM.M.i
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r2 = 2
            r5.<init>(r1, r2)
            goto L42
        L39:
            com.github.catvod.spider.merge.FM.M.M r5 = new com.github.catvod.spider.merge.FM.M.M
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r5.<init>(r1)
        L42:
            r0.add(r5)
            return
    }

    private void h(boolean r5) {
            r4 = this;
            if (r5 == 0) goto L5
            java.lang.String r0 = ":matchesWholeOwnText"
            goto L7
        L5:
            java.lang.String r0 = ":matchesWholeText"
        L7:
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r1.d(r0)
            com.github.catvod.spider.merge.FM.L.S r1 = r4.a
            r2 = 40
            r3 = 41
            java.lang.String r1 = r1.a(r2, r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "(regex) query must not be empty"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.github.catvod.spider.merge.FM.I.c.f(r1, r0)
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r4.c
            if (r5 == 0) goto L38
            com.github.catvod.spider.merge.FM.M.k r5 = new com.github.catvod.spider.merge.FM.M.k
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r5.<init>(r1)
            goto L41
        L38:
            com.github.catvod.spider.merge.FM.M.r r5 = new com.github.catvod.spider.merge.FM.M.r
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            r5.<init>(r1)
        L41:
            r0.add(r5)
            return
    }

    public static com.github.catvod.spider.merge.FM.M.N j(java.lang.String r1) {
            com.github.catvod.spider.merge.FM.M.P r0 = new com.github.catvod.spider.merge.FM.M.P     // Catch: java.lang.IllegalArgumentException -> La
            r0.<init>(r1)     // Catch: java.lang.IllegalArgumentException -> La
            com.github.catvod.spider.merge.FM.M.N r1 = r0.i()     // Catch: java.lang.IllegalArgumentException -> La
            return r1
        La:
            r1 = move-exception
            com.github.catvod.spider.merge.FM.M.Q r0 = new com.github.catvod.spider.merge.FM.M.Q
            java.lang.String r1 = r1.getMessage()
            r0.<init>(r1)
            throw r0
    }

    final com.github.catvod.spider.merge.FM.M.N i() {
            r4 = this;
            com.github.catvod.spider.merge.FM.L.S r0 = r4.a
            r0.h()
            com.github.catvod.spider.merge.FM.L.S r0 = r4.a
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.M.P.d
            boolean r0 = r0.l(r1)
            if (r0 == 0) goto L1b
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r4.c
            com.github.catvod.spider.merge.FM.M.Z r1 = new com.github.catvod.spider.merge.FM.M.Z
            r1.<init>()
            r0.add(r1)
            r0 = r4
            goto L37
        L1b:
            r0 = r4
        L1c:
            r0.f()
        L1f:
            com.github.catvod.spider.merge.FM.L.S r1 = r0.a
            boolean r1 = r1.i()
            if (r1 != 0) goto L46
            com.github.catvod.spider.merge.FM.L.S r1 = r0.a
            boolean r1 = r1.h()
            com.github.catvod.spider.merge.FM.L.S r2 = r0.a
            java.lang.String[] r3 = com.github.catvod.spider.merge.FM.M.P.d
            boolean r2 = r2.l(r3)
            if (r2 == 0) goto L3e
        L37:
            com.github.catvod.spider.merge.FM.L.S r1 = r0.a
            char r1 = r1.c()
            goto L42
        L3e:
            if (r1 == 0) goto L1c
            r1 = 32
        L42:
            r0.a(r1)
            goto L1f
        L46:
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r1 = r0.c
            int r1 = r1.size()
            r2 = 1
            if (r1 != r2) goto L59
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r0.c
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.FM.M.N r0 = (com.github.catvod.spider.merge.FM.M.N) r0
            return r0
        L59:
            com.github.catvod.spider.merge.FM.M.d r1 = new com.github.catvod.spider.merge.FM.M.d
            java.util.List<com.github.catvod.spider.merge.FM.M.N> r0 = r0.c
            r1.<init>(r0)
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.b
            return r0
    }
}
