package com.github.catvod.spider.merge.js.p;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {
    public static final char[] t = null;
    public static final int[] u = null;
    public final com.github.catvod.spider.merge.js.p.a a;
    public final com.github.catvod.spider.merge.js.p.b0 b;
    public final com.github.catvod.spider.merge.js.p.c c;
    public com.github.catvod.spider.merge.js.p.l3 d;
    public com.github.catvod.spider.merge.js.p.r0 e;
    public boolean f;
    public final com.github.catvod.spider.merge.js.n.e g;
    public final com.github.catvod.spider.merge.js.p.n0 h;
    public final com.github.catvod.spider.merge.js.p.m0 i;
    public com.github.catvod.spider.merge.js.p.o0 j;
    public final com.github.catvod.spider.merge.js.p.i0 k;
    public final com.github.catvod.spider.merge.js.p.k0 l;
    public final com.github.catvod.spider.merge.js.p.j0 m;
    public final com.github.catvod.spider.merge.js.p.q0 n;
    public java.lang.String o;
    public int p;
    public int q;
    public final int[] r;
    public final int[] s;

    static {
            r0 = 7
            char[] r0 = new char[r0]
            r0 = {x0016: FILL_ARRAY_DATA , data: [9, 10, 13, 12, 32, 60, 38} // fill-array
            com.github.catvod.spider.merge.js.p.t0.t = r0
            r1 = 32
            int[] r1 = new int[r1]
            r1 = {x0022: FILL_ARRAY_DATA , data: [8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376} // fill-array
            com.github.catvod.spider.merge.js.p.t0.u = r1
            java.util.Arrays.sort(r0)
            return
    }

    public t0(com.github.catvod.spider.merge.js.p.c r4) {
            r3 = this;
            r3.<init>()
            com.github.catvod.spider.merge.js.p.e1 r0 = com.github.catvod.spider.merge.js.p.l3.a
            r3.d = r0
            r0 = 0
            r3.e = r0
            r0 = 0
            r3.f = r0
            com.github.catvod.spider.merge.js.n.e r1 = new com.github.catvod.spider.merge.js.n.e
            r1.<init>()
            r3.g = r1
            com.github.catvod.spider.merge.js.p.i0 r1 = new com.github.catvod.spider.merge.js.p.i0
            r1.<init>()
            r3.k = r1
            com.github.catvod.spider.merge.js.p.k0 r1 = new com.github.catvod.spider.merge.js.p.k0
            r1.<init>()
            r3.l = r1
            com.github.catvod.spider.merge.js.p.j0 r1 = new com.github.catvod.spider.merge.js.p.j0
            r1.<init>()
            r3.m = r1
            r3.q = r0
            r0 = 1
            int[] r1 = new int[r0]
            r3.r = r1
            r1 = 2
            int[] r2 = new int[r1]
            r3.s = r2
            r3.c = r4
            com.github.catvod.spider.merge.js.p.n0 r2 = new com.github.catvod.spider.merge.js.p.n0
            r2.<init>(r1, r4)
            r3.h = r2
            r3.j = r2
            com.github.catvod.spider.merge.js.p.m0 r1 = new com.github.catvod.spider.merge.js.p.m0
            r2 = 3
            r1.<init>(r2, r4)
            r3.i = r1
            com.github.catvod.spider.merge.js.p.q0 r1 = new com.github.catvod.spider.merge.js.p.q0
            r2 = 6
            r1.<init>(r2, r4)
            r1.m = r0
            r3.n = r1
            com.github.catvod.spider.merge.js.p.a r0 = r4.b
            r3.a = r0
            com.github.catvod.spider.merge.js.p.d0 r4 = r4.a
            com.github.catvod.spider.merge.js.p.b0 r4 = r4.a
            r3.b = r4
            return
    }

    public final void a(com.github.catvod.spider.merge.js.p.l3 r1) {
            r0 = this;
            r0.m(r1)
            com.github.catvod.spider.merge.js.p.a r0 = r0.a
            r0.a()
            return
    }

    public final void b(java.lang.String r4, java.lang.Object... r5) {
            r3 = this;
            com.github.catvod.spider.merge.js.p.b0 r0 = r3.b
            boolean r1 = r0.a()
            if (r1 == 0) goto L1c
            com.github.catvod.spider.merge.js.n.e r1 = new com.github.catvod.spider.merge.js.n.e
            java.lang.String r2 = "Invalid character reference: "
            java.lang.String r4 = r2.concat(r4)
            java.lang.String r4 = java.lang.String.format(r4, r5)
            com.github.catvod.spider.merge.js.p.a r3 = r3.a
            r1.<init>(r3, r4)
            r0.add(r1)
        L1c:
            return
    }

    public final int[] c(java.lang.Character r14, boolean r15) {
            r13 = this;
            com.github.catvod.spider.merge.js.p.a r0 = r13.a
            boolean r1 = r0.k()
            r2 = 0
            if (r1 == 0) goto Lb
            goto L1b0
        Lb:
            if (r14 == 0) goto L19
            char r14 = r14.charValue()
            char r1 = r0.j()
            if (r14 != r1) goto L19
            goto L1b0
        L19:
            r0.b()
            boolean r14 = r0.k()
            if (r14 != 0) goto L32
            char[] r14 = r0.c
            int r1 = r0.d
            char r14 = r14[r1]
            char[] r1 = com.github.catvod.spider.merge.js.p.t0.t
            int r14 = java.util.Arrays.binarySearch(r1, r14)
            if (r14 < 0) goto L32
            goto L1b0
        L32:
            int r14 = r0.e
            int r1 = r0.d
            int r14 = r14 - r1
            r1 = 1024(0x400, float:1.435E-42)
            r3 = 0
            if (r14 >= r1) goto L3e
            r0.f = r3
        L3e:
            r0.b()
            int r14 = r0.d
            r0.h = r14
            java.lang.String r14 = "#"
            boolean r14 = r0.l(r14)
            java.lang.String r1 = ";"
            java.lang.String r4 = ""
            r5 = -1
            int[] r6 = r13.r
            if (r14 == 0) goto L113
            java.lang.String r14 = "X"
            boolean r14 = r0.m(r14)
            if (r14 == 0) goto L81
            r0.b()
            int r15 = r0.d
            int r7 = r0.e
            char[] r8 = r0.c
            r9 = r15
        L66:
            if (r9 >= r7) goto L73
            char r10 = r8[r9]
            boolean r10 = com.github.catvod.spider.merge.js.n.j.h(r10)
            if (r10 == 0) goto L73
            int r9 = r9 + 1
            goto L66
        L73:
            r0.d = r9
            if (r9 <= r15) goto La7
            char[] r4 = r0.c
            java.lang.String[] r7 = r0.a
            int r9 = r9 - r15
            java.lang.String r4 = com.github.catvod.spider.merge.js.p.a.c(r4, r7, r15, r9)
            goto La7
        L81:
            r0.b()
            int r15 = r0.d
            int r7 = r0.e
            char[] r8 = r0.c
            r9 = r15
        L8b:
            if (r9 >= r7) goto L9a
            char r10 = r8[r9]
            r11 = 48
            if (r10 < r11) goto L9a
            r11 = 57
            if (r10 > r11) goto L9a
            int r9 = r9 + 1
            goto L8b
        L9a:
            r0.d = r9
            if (r9 <= r15) goto La7
            char[] r4 = r0.c
            java.lang.String[] r7 = r0.a
            int r9 = r9 - r15
            java.lang.String r4 = com.github.catvod.spider.merge.js.p.a.c(r4, r7, r15, r9)
        La7:
            boolean r15 = r4.isEmpty()
            if (r15 == 0) goto Lb8
            java.lang.String r14 = "numeric reference with no numerals"
            java.lang.Object[] r15 = new java.lang.Object[r3]
            r13.b(r14, r15)
            r0.t()
            return r2
        Lb8:
            r0.h = r5
            boolean r15 = r0.l(r1)
            if (r15 != 0) goto Lc9
            java.lang.String r15 = "missing semicolon on [&#%s]"
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            r13.b(r15, r0)
        Lc9:
            if (r14 == 0) goto Lce
            r14 = 16
            goto Ld0
        Lce:
            r14 = 10
        Ld0:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r4, r14)     // Catch: java.lang.NumberFormatException -> Ld9
            int r14 = r14.intValue()     // Catch: java.lang.NumberFormatException -> Ld9
            goto Lda
        Ld9:
            r14 = r5
        Lda:
            if (r14 == r5) goto L100
            r15 = 1114111(0x10ffff, float:1.561202E-39)
            if (r14 <= r15) goto Le2
            goto L100
        Le2:
            r15 = 128(0x80, float:1.794E-43)
            if (r14 < r15) goto Lfd
            r15 = 160(0xa0, float:2.24E-43)
            if (r14 >= r15) goto Lfd
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            java.lang.String r0 = "character [%s] is not a valid unicode code point"
            r13.b(r0, r15)
            int r14 = r14 + (-128)
            int[] r13 = com.github.catvod.spider.merge.js.p.t0.u
            r14 = r13[r14]
        Lfd:
            r6[r3] = r14
            goto L112
        L100:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r15 = "character [%s] outside of valid range"
            r13.b(r15, r14)
            r13 = 65533(0xfffd, float:9.1831E-41)
            r6[r3] = r13
        L112:
            return r6
        L113:
            r0.b()
            int r14 = r0.d
        L118:
            int r7 = r0.d
            int r8 = r0.e
            r9 = 1
            if (r7 >= r8) goto L12f
            char[] r8 = r0.c
            char r7 = r8[r7]
            boolean r7 = com.github.catvod.spider.merge.js.n.j.e(r7)
            if (r7 == 0) goto L12f
            int r7 = r0.d
            int r7 = r7 + r9
            r0.d = r7
            goto L118
        L12f:
            int r7 = r0.d
            int r8 = r0.e
            if (r7 < r8) goto L136
            goto L146
        L136:
            char[] r8 = r0.c
            char r7 = r8[r7]
            boolean r7 = com.github.catvod.spider.merge.js.n.j.g(r7)
            if (r7 == 0) goto L146
            int r7 = r0.d
            int r7 = r7 + r9
            r0.d = r7
            goto L12f
        L146:
            char[] r7 = r0.c
            java.lang.String[] r8 = r0.a
            int r10 = r0.d
            int r10 = r10 - r14
            java.lang.String r14 = com.github.catvod.spider.merge.js.p.a.c(r7, r8, r14, r10)
            r7 = 59
            boolean r7 = r0.n(r7)
            char[] r8 = com.github.catvod.spider.merge.js.o.s.a
            com.github.catvod.spider.merge.js.o.r r8 = com.github.catvod.spider.merge.js.o.r.f
            java.lang.String[] r10 = r8.a
            int r10 = java.util.Arrays.binarySearch(r10, r14)
            if (r10 < 0) goto L168
            int[] r8 = r8.b
            r8 = r8[r10]
            goto L169
        L168:
            r8 = r5
        L169:
            if (r8 == r5) goto L16c
            goto L1b5
        L16c:
            com.github.catvod.spider.merge.js.o.r r8 = com.github.catvod.spider.merge.js.o.r.g
            java.lang.String[] r10 = r8.a
            int r10 = java.util.Arrays.binarySearch(r10, r14)
            if (r10 < 0) goto L17b
            int[] r8 = r8.b
            r8 = r8[r10]
            goto L17c
        L17b:
            r8 = r5
        L17c:
            if (r8 == r5) goto L181
            if (r7 == 0) goto L181
            goto L1b5
        L181:
            r0.t()
            if (r7 == 0) goto L18f
            java.lang.String r7 = "invalid named reference [%s]"
            java.lang.Object[] r8 = new java.lang.Object[]{r14}
            r13.b(r7, r8)
        L18f:
            if (r15 == 0) goto L192
            goto L1b0
        L192:
            java.util.ArrayList r7 = com.github.catvod.spider.merge.js.o.s.c
            int r8 = r7.size()
            r10 = r3
        L199:
            if (r10 >= r8) goto L1aa
            java.lang.Object r11 = r7.get(r10)
            int r10 = r10 + 1
            java.lang.String r11 = (java.lang.String) r11
            boolean r12 = r14.startsWith(r11)
            if (r12 == 0) goto L199
            r4 = r11
        L1aa:
            boolean r14 = r4.isEmpty()
            if (r14 == 0) goto L1b1
        L1b0:
            return r2
        L1b1:
            r0.l(r4)
            r14 = r4
        L1b5:
            if (r15 == 0) goto L1e1
            boolean r15 = r0.p()
            if (r15 != 0) goto L1dd
            boolean r15 = r0.k()
            if (r15 == 0) goto L1c5
            r15 = r3
            goto L1cf
        L1c5:
            char[] r15 = r0.c
            int r4 = r0.d
            char r15 = r15[r4]
            boolean r15 = com.github.catvod.spider.merge.js.n.j.g(r15)
        L1cf:
            if (r15 != 0) goto L1dd
            r15 = 3
            char[] r15 = new char[r15]
            r15 = {x023a: FILL_ARRAY_DATA , data: [61, 45, 95} // fill-array
            boolean r15 = r0.o(r15)
            if (r15 == 0) goto L1e1
        L1dd:
            r0.t()
            return r2
        L1e1:
            r0.h = r5
            boolean r15 = r0.l(r1)
            if (r15 != 0) goto L1f2
            java.lang.String r15 = "missing semicolon on [&%s]"
            java.lang.Object[] r0 = new java.lang.Object[]{r14}
            r13.b(r15, r0)
        L1f2:
            java.util.HashMap r15 = com.github.catvod.spider.merge.js.o.s.b
            java.lang.Object r15 = r15.get(r14)
            java.lang.String r15 = (java.lang.String) r15
            r0 = 2
            int[] r13 = r13.s
            if (r15 == 0) goto L20d
            int r1 = r15.codePointAt(r3)
            r13[r3] = r1
            int r15 = r15.codePointAt(r9)
            r13[r9] = r15
            r15 = r0
            goto L224
        L20d:
            com.github.catvod.spider.merge.js.o.r r15 = com.github.catvod.spider.merge.js.o.r.g
            java.lang.String[] r1 = r15.a
            int r1 = java.util.Arrays.binarySearch(r1, r14)
            if (r1 < 0) goto L21c
            int[] r15 = r15.b
            r15 = r15[r1]
            goto L21d
        L21c:
            r15 = r5
        L21d:
            if (r15 == r5) goto L223
            r13[r3] = r15
            r15 = r9
            goto L224
        L223:
            r15 = r3
        L224:
            if (r15 != r9) goto L22b
            r13 = r13[r3]
            r6[r3] = r13
            return r6
        L22b:
            if (r15 != r0) goto L22e
            return r13
        L22e:
            java.lang.String r13 = "Unexpected characters returned for "
            java.lang.String r13 = r13.concat(r14)
            com.github.catvod.spider.merge.js.m.h r14 = new com.github.catvod.spider.merge.js.m.h
            r14.<init>(r13)
            throw r14
    }

    public final void d(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L8
            com.github.catvod.spider.merge.js.p.n0 r1 = r0.h
            r1.n()
            goto Ld
        L8:
            com.github.catvod.spider.merge.js.p.m0 r1 = r0.i
            r1.n()
        Ld:
            r0.j = r1
            return
    }

    public final void e(char r3) {
            r2 = this;
            com.github.catvod.spider.merge.js.p.i0 r0 = r2.k
            com.github.catvod.spider.merge.js.n.e r1 = r0.d
            r1.a(r3)
            int r3 = r2.q
            r0.b = r3
            com.github.catvod.spider.merge.js.p.a r2 = r2.a
            int r2 = r2.r()
            r0.c = r2
            return
    }

    public final void f(com.github.catvod.spider.merge.js.p.r0 r4) {
            r3 = this;
            boolean r0 = r3.f
            if (r0 != 0) goto L4f
            r3.e = r4
            r0 = 1
            r3.f = r0
            int r0 = r3.p
            r4.b = r0
            com.github.catvod.spider.merge.js.p.a r0 = r3.a
            int r1 = r0.r()
            r4.c = r1
            int r1 = r0.r()
            r3.q = r1
            int r1 = r4.a
            r2 = 2
            if (r1 != r2) goto L2b
            com.github.catvod.spider.merge.js.p.n0 r4 = (com.github.catvod.spider.merge.js.p.n0) r4
            com.github.catvod.spider.merge.js.n.e r4 = r4.d
            java.lang.String r4 = r4.g()
            r3.o = r4
            return
        L2b:
            r2 = 3
            if (r1 != r2) goto L4e
            com.github.catvod.spider.merge.js.p.m0 r4 = (com.github.catvod.spider.merge.js.p.m0) r4
            com.github.catvod.spider.merge.js.o.c r1 = r4.g
            if (r1 == 0) goto L4e
            java.lang.String r4 = r4.m()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            com.github.catvod.spider.merge.js.p.b0 r3 = r3.b
            boolean r1 = r3.a()
            if (r1 == 0) goto L4e
            com.github.catvod.spider.merge.js.n.e r1 = new com.github.catvod.spider.merge.js.n.e
            java.lang.String r2 = "Attributes incorrectly present on end tag [/%s]"
            r1.<init>(r0, r2, r4)
            r3.add(r1)
        L4e:
            return
        L4f:
            com.github.catvod.spider.merge.js.m.h r3 = new com.github.catvod.spider.merge.js.m.h
            java.lang.String r4 = "Must be false"
            r3.<init>(r4)
            throw r3
    }

    public final void g(java.lang.String r3) {
            r2 = this;
            com.github.catvod.spider.merge.js.p.i0 r0 = r2.k
            com.github.catvod.spider.merge.js.n.e r1 = r0.d
            r1.b(r3)
            int r3 = r2.q
            r0.b = r3
            com.github.catvod.spider.merge.js.p.a r2 = r2.a
            int r2 = r2.r()
            r0.c = r2
            return
    }

    public final void h() {
            r1 = this;
            com.github.catvod.spider.merge.js.p.j0 r0 = r1.m
            r1.f(r0)
            return
    }

    public final void i() {
            r1 = this;
            com.github.catvod.spider.merge.js.p.k0 r0 = r1.l
            r1.f(r0)
            return
    }

    public final void j() {
            r2 = this;
            com.github.catvod.spider.merge.js.p.o0 r0 = r2.j
            com.github.catvod.spider.merge.js.n.e r1 = r0.h
            boolean r1 = r1.d()
            if (r1 == 0) goto Ld
            r0.l()
        Ld:
            com.github.catvod.spider.merge.js.p.o0 r0 = r2.j
            r2.f(r0)
            return
    }

    public final void k(com.github.catvod.spider.merge.js.p.l3 r4) {
            r3 = this;
            com.github.catvod.spider.merge.js.p.b0 r0 = r3.b
            boolean r1 = r0.a()
            if (r1 == 0) goto L18
            com.github.catvod.spider.merge.js.n.e r1 = new com.github.catvod.spider.merge.js.n.e
            java.lang.String r2 = "Unexpectedly reached end of file (EOF) in input state [%s]"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            com.github.catvod.spider.merge.js.p.a r3 = r3.a
            r1.<init>(r3, r2, r4)
            r0.add(r1)
        L18:
            return
    }

    public final void l(com.github.catvod.spider.merge.js.p.l3 r4) {
            r3 = this;
            com.github.catvod.spider.merge.js.p.b0 r0 = r3.b
            boolean r1 = r0.a()
            if (r1 == 0) goto L20
            com.github.catvod.spider.merge.js.n.e r1 = new com.github.catvod.spider.merge.js.n.e
            com.github.catvod.spider.merge.js.p.a r3 = r3.a
            char r2 = r3.j()
            java.lang.Character r2 = java.lang.Character.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r4}
            java.lang.String r2 = "Unexpected character '%s' in input state [%s]"
            r1.<init>(r3, r2, r4)
            r0.add(r1)
        L20:
            return
    }

    public final void m(com.github.catvod.spider.merge.js.p.l3 r2) {
            r1 = this;
            com.github.catvod.spider.merge.js.p.j3 r0 = com.github.catvod.spider.merge.js.p.l3.h
            if (r2 != r0) goto Lc
            com.github.catvod.spider.merge.js.p.a r0 = r1.a
            int r0 = r0.r()
            r1.p = r0
        Lc:
            r1.d = r2
            return
    }
}
