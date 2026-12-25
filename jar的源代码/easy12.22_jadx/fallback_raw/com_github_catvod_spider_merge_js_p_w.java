package com.github.catvod.spider.merge.js.p;

/* JADX INFO: loaded from: classes.dex */
public final enum w extends com.github.catvod.spider.merge.js.p.a0 {
    public w() {
            r2 = this;
            java.lang.String r0 = "InBody"
            r1 = 5
            r2.<init>(r0, r1)
            return
    }

    @Override // com.github.catvod.spider.merge.js.p.a0
    public final boolean d(com.github.catvod.spider.merge.js.p.r0 r34, com.github.catvod.spider.merge.js.p.c r35) {
            r33 = this;
            r0 = r33
            r1 = r34
            r2 = r35
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.r
            java.lang.String[] r4 = com.github.catvod.spider.merge.js.p.b.u
            java.lang.String[] r5 = com.github.catvod.spider.merge.js.p.b.y
            int r6 = r1.a
            int r6 = com.github.catvod.spider.merge.js.o.g.a(r6)
            if (r6 == 0) goto Lcde
            java.lang.String r8 = "h5"
            java.lang.String r9 = "h4"
            java.lang.String r11 = "h3"
            java.lang.String r12 = "h2"
            java.lang.String r13 = "h1"
            java.lang.String r14 = "dt"
            java.lang.String r15 = "dd"
            java.lang.String r10 = "p"
            java.lang.String r7 = "li"
            r18 = r3
            java.lang.String r3 = "br"
            r20 = r4
            com.github.catvod.spider.merge.js.p.u r4 = com.github.catvod.spider.merge.js.p.a0.d
            r22 = r4
            java.lang.String r4 = "template"
            r23 = r4
            java.lang.String r4 = "http://www.w3.org/1999/xhtml"
            r24 = r4
            java.lang.String r4 = "body"
            r25 = r10
            r10 = 1
            if (r6 == r10) goto L559
            r29 = r10
            r10 = 2
            if (r6 == r10) goto L9e
            r10 = 3
            if (r6 == r10) goto L97
            r10 = 4
            if (r6 == r10) goto L78
            r3 = 6
            if (r6 != r3) goto L66
            java.util.ArrayList r3 = r2.s
            int r3 = r3.size()
            if (r3 <= 0) goto L5c
            com.github.catvod.spider.merge.js.p.k r0 = com.github.catvod.spider.merge.js.p.a0.q
            boolean r0 = r0.d(r1, r2)
            return r0
        L5c:
            boolean r1 = r2.D(r5)
            if (r1 == 0) goto Lbfa
            r2.l(r0)
            return r29
        L66:
            int r0 = r1.a
            java.lang.String r0 = com.github.catvod.spider.merge.js.p.p0.a(r0)
            java.lang.String r1 = "Unexpected state: "
            java.lang.String r0 = r1.concat(r0)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L78:
            r0 = r1
            com.github.catvod.spider.merge.js.p.i0 r0 = (com.github.catvod.spider.merge.js.p.i0) r0
            boolean r1 = r2.w
            if (r1 == 0) goto L8d
            boolean r1 = com.github.catvod.spider.merge.js.p.a0.b(r0)
            if (r1 == 0) goto L8d
            r2.L()
            r1 = 0
            r2.t(r0, r1)
            return r29
        L8d:
            r1 = 0
            r2.L()
            r2.t(r0, r1)
            r2.w = r1
            return r29
        L97:
            r0 = r1
            com.github.catvod.spider.merge.js.p.j0 r0 = (com.github.catvod.spider.merge.js.p.j0) r0
            r2.v(r0)
            return r29
        L9e:
            r10 = 4
            r21 = 6
            r6 = r1
            com.github.catvod.spider.merge.js.p.m0 r6 = (com.github.catvod.spider.merge.js.p.m0) r6
            java.lang.String r10 = r6.m()
            r10.getClass()
            int r30 = r10.hashCode()
            switch(r30) {
                case -1321546630: goto L17e;
                case 112: goto L16f;
                case 3152: goto L162;
                case 3200: goto L155;
                case 3216: goto L148;
                case 3273: goto L13b;
                case 3274: goto L12e;
                case 3275: goto L121;
                case 3276: goto L114;
                case 3277: goto L108;
                case 3278: goto Lfc;
                case 3453: goto Lf2;
                case 3029410: goto Le8;
                case 3148996: goto Ldc;
                case 3213227: goto Ld0;
                case 3536714: goto Lc4;
                case 1869063452: goto Lb8;
                default: goto Lb2;
            }
        Lb2:
            r7 = r23
        Lb4:
            r28 = -1
            goto L18a
        Lb8:
            java.lang.String r7 = "sarcasm"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto Lc1
            goto Lb2
        Lc1:
            r7 = 16
            goto L111
        Lc4:
            java.lang.String r7 = "span"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto Lcd
            goto Lb2
        Lcd:
            r7 = 15
            goto L111
        Ld0:
            java.lang.String r7 = "html"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto Ld9
            goto Lb2
        Ld9:
            r7 = 14
            goto L111
        Ldc:
            java.lang.String r7 = "form"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto Le5
            goto Lb2
        Le5:
            r7 = 13
            goto L111
        Le8:
            boolean r7 = r10.equals(r4)
            if (r7 != 0) goto Lef
            goto Lb2
        Lef:
            r7 = 12
            goto L111
        Lf2:
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto Lf9
            goto Lb2
        Lf9:
            r7 = 11
            goto L111
        Lfc:
            java.lang.String r7 = "h6"
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L105
            goto Lb2
        L105:
            r7 = 10
            goto L111
        L108:
            boolean r7 = r10.equals(r8)
            if (r7 != 0) goto L10f
            goto Lb2
        L10f:
            r7 = 9
        L111:
            r28 = r7
            goto L138
        L114:
            boolean r7 = r10.equals(r9)
            if (r7 != 0) goto L11b
            goto Lb2
        L11b:
            r7 = r23
            r28 = 8
            goto L18a
        L121:
            boolean r7 = r10.equals(r11)
            if (r7 != 0) goto L128
            goto Lb2
        L128:
            r7 = r23
            r28 = 7
            goto L18a
        L12e:
            boolean r7 = r10.equals(r12)
            if (r7 != 0) goto L136
            goto Lb2
        L136:
            r28 = r21
        L138:
            r7 = r23
            goto L18a
        L13b:
            boolean r7 = r10.equals(r13)
            if (r7 != 0) goto L143
            goto Lb2
        L143:
            r7 = r23
            r28 = 5
            goto L18a
        L148:
            boolean r7 = r10.equals(r14)
            if (r7 != 0) goto L150
            goto Lb2
        L150:
            r7 = r23
            r28 = 4
            goto L18a
        L155:
            boolean r7 = r10.equals(r15)
            if (r7 != 0) goto L15d
            goto Lb2
        L15d:
            r7 = r23
            r28 = 3
            goto L18a
        L162:
            boolean r7 = r10.equals(r3)
            if (r7 != 0) goto L16a
            goto Lb2
        L16a:
            r7 = r23
            r28 = 2
            goto L18a
        L16f:
            r7 = r25
            boolean r7 = r10.equals(r7)
            if (r7 != 0) goto L179
            goto Lb2
        L179:
            r7 = r23
            r28 = r29
            goto L18a
        L17e:
            r7 = r23
            boolean r8 = r10.equals(r7)
            if (r8 != 0) goto L188
            goto Lb4
        L188:
            r28 = 0
        L18a:
            com.github.catvod.spider.merge.js.p.l r8 = com.github.catvod.spider.merge.js.p.a0.r
            switch(r28) {
                case 0: goto L550;
                case 1: goto L52a;
                case 2: goto L521;
                case 3: goto L501;
                case 4: goto L501;
                case 5: goto L48b;
                case 6: goto L48b;
                case 7: goto L48b;
                case 8: goto L48b;
                case 9: goto L48b;
                case 10: goto L48b;
                case 11: goto L46a;
                case 12: goto L44e;
                case 13: goto L405;
                case 14: goto L3e9;
                case 15: goto L3e4;
                case 16: goto L3e4;
                default: goto L18f;
            }
        L18f:
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.z
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r10, r3)
            if (r3 == 0) goto L382
            java.lang.String r3 = r6.e
            r5 = r24
            boolean r5 = r2.i(r3, r5)
            java.util.ArrayList r6 = r2.e
            if (r5 == 0) goto L1b3
            com.github.catvod.spider.merge.js.o.p r5 = r2.h()
            java.util.ArrayList r7 = r2.r
            boolean r5 = r7.contains(r5)
            if (r5 != 0) goto L1b3
            r2.E()
            return r29
        L1b3:
            r5 = 0
        L1b4:
            r7 = 8
            if (r5 < r7) goto L1bc
        L1b8:
            r7 = r29
            goto L24f
        L1bc:
            int r5 = r5 + 1
            java.util.ArrayList r8 = r2.r
            int r8 = r8.size()
            int r8 = r8 + (-1)
        L1c6:
            if (r8 < 0) goto L1e1
            java.util.ArrayList r9 = r2.r
            java.lang.Object r9 = r9.get(r8)
            com.github.catvod.spider.merge.js.o.p r9 = (com.github.catvod.spider.merge.js.o.p) r9
            if (r9 != 0) goto L1d3
            goto L1e1
        L1d3:
            com.github.catvod.spider.merge.js.p.e0 r10 = r9.d
            java.lang.String r10 = r10.c
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto L1de
            goto L1e2
        L1de:
            int r8 = r8 + (-1)
            goto L1c6
        L1e1:
            r9 = 0
        L1e2:
            if (r9 != 0) goto L1e9
            boolean r7 = r33.e(r34, r35)
            goto L24f
        L1e9:
            boolean r8 = r6.contains(r9)
            if (r8 != 0) goto L1f6
            r2.l(r0)
            r2.N(r9)
            goto L1b8
        L1f6:
            com.github.catvod.spider.merge.js.p.e0 r8 = r9.d
            java.lang.String r8 = r8.c
            r10 = r29
            boolean r8 = r2.s(r8, r10)
            if (r8 != 0) goto L207
            r2.l(r0)
            r7 = 0
            goto L24f
        L207:
            com.github.catvod.spider.merge.js.o.p r8 = r2.h()
            if (r8 == r9) goto L210
            r2.l(r0)
        L210:
            int r8 = r6.lastIndexOf(r9)
            r10 = -1
            if (r8 == r10) goto L230
        L217:
            int r8 = r8 + 1
            int r10 = r6.size()
            if (r8 >= r10) goto L230
            java.lang.Object r10 = r6.get(r8)
            com.github.catvod.spider.merge.js.o.p r10 = (com.github.catvod.spider.merge.js.o.p) r10
            com.github.catvod.spider.merge.js.p.e0 r11 = r10.d
            r12 = 128(0x80, float:1.794E-43)
            boolean r11 = r11.b(r12)
            if (r11 == 0) goto L217
            goto L231
        L230:
            r10 = 0
        L231:
            if (r10 != 0) goto L245
        L233:
            com.github.catvod.spider.merge.js.o.p r0 = r2.h()
            if (r0 == r9) goto L23d
            r2.E()
            goto L233
        L23d:
            r2.E()
            r2.N(r9)
        L243:
            r7 = 1
            goto L24f
        L245:
            com.github.catvod.spider.merge.js.o.p r8 = r2.a(r9)
            if (r8 != 0) goto L250
            r2.l(r0)
            goto L243
        L24f:
            return r7
        L250:
            r11 = 0
        L251:
            java.util.ArrayList r12 = r2.r
            int r12 = r12.size()
            if (r11 >= r12) goto L265
            java.util.ArrayList r12 = r2.r
            java.lang.Object r12 = r12.get(r11)
            if (r9 != r12) goto L262
            goto L266
        L262:
            int r11 = r11 + 1
            goto L251
        L265:
            r11 = -1
        L266:
            r13 = r10
            r14 = r13
            r12 = 0
        L269:
            r29 = 1
            int r12 = r12 + 1
            boolean r15 = r6.contains(r13)
            if (r15 != 0) goto L276
            com.github.catvod.spider.merge.js.o.p r13 = r13.a
            goto L27a
        L276:
            com.github.catvod.spider.merge.js.o.p r13 = r2.a(r13)
        L27a:
            if (r13 == 0) goto L282
            boolean r15 = r13.m(r4)
            if (r15 == 0) goto L288
        L282:
            r16 = r3
            r18 = r5
            goto L30e
        L288:
            if (r13 != r9) goto L290
        L28a:
            r16 = r3
            r18 = r5
            goto L311
        L290:
            r15 = 3
            if (r12 <= r15) goto L29f
            java.util.ArrayList r15 = r2.r
            boolean r15 = r15.contains(r13)
            if (r15 == 0) goto L29f
            r2.N(r13)
            goto L28a
        L29f:
            java.util.ArrayList r15 = r2.r
            boolean r15 = r15.contains(r13)
            if (r15 != 0) goto L2ab
            r2.O(r13)
            goto L269
        L2ab:
            boolean r15 = r6.contains(r13)
            if (r15 != 0) goto L2b8
            r2.l(r0)
            r2.N(r13)
            goto L28a
        L2b8:
            com.github.catvod.spider.merge.js.o.p r15 = com.github.catvod.spider.merge.js.p.c.M(r13)
            java.util.ArrayList r7 = r2.r
            r16 = r3
            int r3 = r7.lastIndexOf(r13)
            r18 = r5
            r5 = -1
            if (r3 == r5) goto L2cc
            r20 = 1
            goto L2ce
        L2cc:
            r20 = 0
        L2ce:
            com.github.catvod.spider.merge.js.m.g.b(r20)
            r7.set(r3, r15)
            int r3 = r6.lastIndexOf(r13)
            if (r3 == r5) goto L2dc
            r5 = 1
            goto L2dd
        L2dc:
            r5 = 0
        L2dd:
            com.github.catvod.spider.merge.js.m.g.b(r5)
            r6.set(r3, r15)
            if (r14 != r10) goto L301
            r3 = 0
        L2e6:
            java.util.ArrayList r5 = r2.r
            int r5 = r5.size()
            if (r3 >= r5) goto L2fc
            java.util.ArrayList r5 = r2.r
            java.lang.Object r5 = r5.get(r3)
            if (r15 != r5) goto L2f9
        L2f6:
            r29 = 1
            goto L2fe
        L2f9:
            int r3 = r3 + 1
            goto L2e6
        L2fc:
            r3 = -1
            goto L2f6
        L2fe:
            int r3 = r3 + 1
            r11 = r3
        L301:
            r15.E(r14)
            r13 = r15
            r14 = r13
            r3 = r16
            r5 = r18
            r7 = 8
            goto L269
        L30e:
            r2.l(r0)
        L311:
            r8.E(r14)
            com.github.catvod.spider.merge.js.o.p r3 = com.github.catvod.spider.merge.js.p.c.M(r9)
            com.github.catvod.spider.merge.js.o.n r5 = r10.e
            int r5 = r5.size()
            if (r5 != 0) goto L323
            java.util.List r5 = com.github.catvod.spider.merge.js.o.w.c
            goto L339
        L323:
            java.util.List r5 = r10.i()
            java.util.ArrayList r7 = new java.util.ArrayList
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            int r8 = r5.size()
            r7.<init>(r8)
            r7.addAll(r5)
            java.util.List r5 = java.util.Collections.unmodifiableList(r7)
        L339:
            java.util.Iterator r5 = r5.iterator()
        L33d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L34d
            java.lang.Object r7 = r5.next()
            com.github.catvod.spider.merge.js.o.w r7 = (com.github.catvod.spider.merge.js.o.w) r7
            r3.E(r7)
            goto L33d
        L34d:
            r10.E(r3)
            r2.N(r9)
            r2.b(r3)
            java.util.ArrayList r5 = r2.r     // Catch: java.lang.IndexOutOfBoundsException -> L35c
            r5.add(r11, r3)     // Catch: java.lang.IndexOutOfBoundsException -> L35c
            goto L361
        L35c:
            java.util.ArrayList r5 = r2.r
            r5.add(r3)
        L361:
            r2.O(r9)
            int r5 = r6.lastIndexOf(r10)
            r7 = -1
            if (r5 != r7) goto L375
            java.lang.String r5 = "Did not find element on stack to insert after"
            r8 = 0
            r2.m(r5, r8)
            r6.add(r3)
            goto L37a
        L375:
            int r5 = r5 + 1
            r6.add(r5, r3)
        L37a:
            r3 = r16
            r5 = r18
            r29 = 1
            goto L1b4
        L382:
            r5 = r24
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.x
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r10, r3)
            if (r3 == 0) goto L3a9
            r3 = 1
            boolean r1 = r2.s(r10, r3)
            if (r1 != 0) goto L398
            r2.l(r0)
            r1 = 0
            return r1
        L398:
            r1 = 0
            r2.o(r1)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L3a5
            r2.l(r0)
        L3a5:
            r2.F(r10)
            return r3
        L3a9:
            r6 = r20
            r3 = 1
            boolean r4 = com.github.catvod.spider.merge.js.n.j.d(r10, r6)
            if (r4 == 0) goto L3df
            java.lang.String r1 = "name"
            boolean r1 = r2.s(r1, r3)
            if (r1 != 0) goto L3db
            boolean r1 = r2.s(r10, r3)
            if (r1 != 0) goto L3c5
            r2.l(r0)
            r1 = 0
            return r1
        L3c5:
            r1 = 0
            r2.o(r1)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L3d2
            r2.l(r0)
        L3d2:
            r2.F(r10)
            r2.c()
            r29 = 1
            return r29
        L3db:
            r29 = r3
            goto Lbfa
        L3df:
            boolean r0 = r33.e(r34, r35)
            return r0
        L3e4:
            boolean r0 = r33.e(r34, r35)
            return r0
        L3e9:
            boolean r3 = r2.C(r4)
            if (r3 != 0) goto L3f5
            r2.l(r0)
            r17 = 0
            return r17
        L3f5:
            boolean r3 = r2.D(r5)
            if (r3 == 0) goto L3fe
            r2.l(r0)
        L3fe:
            r2.m = r8
            boolean r0 = r2.H(r1)
            return r0
        L405:
            r5 = r24
            boolean r1 = r2.C(r7)
            if (r1 != 0) goto L432
            com.github.catvod.spider.merge.js.o.t r1 = r2.q
            r8 = 0
            r2.q = r8
            if (r1 == 0) goto L41b
            r3 = 1
            boolean r4 = r2.s(r10, r3)
            if (r4 != 0) goto L41d
        L41b:
            r6 = 0
            goto L42e
        L41d:
            r6 = 0
            r2.o(r6)
            boolean r4 = r2.i(r10, r5)
            if (r4 != 0) goto L42a
            r2.l(r0)
        L42a:
            r2.O(r1)
            return r3
        L42e:
            r2.l(r0)
            return r6
        L432:
            r3 = 1
            r6 = 0
            boolean r1 = r2.s(r10, r3)
            if (r1 != 0) goto L43e
            r2.l(r0)
            return r6
        L43e:
            r2.o(r6)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L44a
            r2.l(r0)
        L44a:
            r2.F(r10)
            return r3
        L44e:
            r3 = r29
            r6 = 0
            boolean r1 = r2.s(r4, r3)
            if (r1 != 0) goto L45b
            r2.l(r0)
            return r6
        L45b:
            boolean r1 = r2.D(r5)
            if (r1 == 0) goto L464
            r2.l(r0)
        L464:
            r2.p(r4)
            r2.m = r8
            return r3
        L46a:
            r5 = r24
            r1 = 3
            boolean r1 = r2.s(r10, r1)
            if (r1 != 0) goto L479
            r2.l(r0)
            r17 = 0
            return r17
        L479:
            r2.n(r10)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L485
            r2.l(r0)
        L485:
            r2.F(r10)
            r29 = 1
            return r29
        L48b:
            r5 = r24
            java.util.ArrayList r1 = r2.e
            int r3 = r1.size()
            int r3 = r3 + (-1)
        L495:
            if (r3 < 0) goto L4fb
            java.lang.Object r4 = r1.get(r3)
            com.github.catvod.spider.merge.js.o.p r4 = (com.github.catvod.spider.merge.js.o.p) r4
            com.github.catvod.spider.merge.js.p.e0 r6 = r4.d
            java.lang.String r7 = r6.a
            boolean r7 = r5.equals(r7)
            if (r7 == 0) goto L4ec
            com.github.catvod.spider.merge.js.p.e0 r4 = r4.d
            java.lang.String r4 = r4.c
            r7 = r18
            boolean r4 = com.github.catvod.spider.merge.js.n.j.d(r4, r7)
            if (r4 == 0) goto L4ea
            r2.n(r10)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L4bf
            r2.l(r0)
        L4bf:
            java.util.ArrayList r0 = r2.e
            int r0 = r0.size()
            r29 = 1
            int r0 = r0 + (-1)
        L4c9:
            if (r0 < 0) goto L4e3
            com.github.catvod.spider.merge.js.o.p r1 = r2.E()
            com.github.catvod.spider.merge.js.p.e0 r3 = r1.d
            java.lang.String r3 = r3.c
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r3, r7)
            if (r3 == 0) goto L4e7
            com.github.catvod.spider.merge.js.p.e0 r1 = r1.d
            java.lang.String r1 = r1.a
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L4e7
        L4e3:
            r29 = 1
            goto Lbfa
        L4e7:
            int r0 = r0 + (-1)
            goto L4c9
        L4ea:
            r4 = 1
            goto L4ef
        L4ec:
            r7 = r18
            goto L4ea
        L4ef:
            boolean r6 = r6.b(r4)
            if (r6 == 0) goto L4f6
            goto L4fb
        L4f6:
            int r3 = r3 + (-1)
            r18 = r7
            goto L495
        L4fb:
            r2.l(r0)
            r17 = 0
            return r17
        L501:
            r5 = r24
            r4 = r29
            r17 = 0
            boolean r1 = r2.s(r10, r4)
            if (r1 != 0) goto L511
            r2.l(r0)
            return r17
        L511:
            r2.n(r10)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L51d
            r2.l(r0)
        L51d:
            r2.F(r10)
            return r4
        L521:
            r17 = 0
            r2.l(r0)
            r2.J(r3)
            return r17
        L52a:
            r5 = r24
            r1 = 5
            boolean r1 = r2.s(r10, r1)
            if (r1 != 0) goto L53e
            r2.l(r0)
            r2.J(r10)
            boolean r0 = r2.H(r6)
            return r0
        L53e:
            r2.n(r10)
            boolean r1 = r2.i(r10, r5)
            if (r1 != 0) goto L54a
            r2.l(r0)
        L54a:
            r2.F(r10)
            r29 = 1
            return r29
        L550:
            r2.getClass()
            r10 = r22
            r10.d(r1, r2)
            return r29
        L559:
            r31 = r18
            r6 = r20
            r10 = r22
            r32 = r23
            r5 = r25
            r19 = 8
            r21 = 6
            r26 = -1
            r27 = 3
            java.lang.String[] r0 = com.github.catvod.spider.merge.js.p.b.s
            r18 = r0
            r0 = r1
            com.github.catvod.spider.merge.js.p.n0 r0 = (com.github.catvod.spider.merge.js.p.n0) r0
            java.lang.String r6 = r0.m()
            r6.getClass()
            int r22 = r6.hashCode()
            switch(r22) {
                case -1644953643: goto L85d;
                case -1377687758: goto L851;
                case -1191214428: goto L845;
                case -1134665583: goto L839;
                case -1010136971: goto L82d;
                case -1003243718: goto L821;
                case -906021636: goto L815;
                case -891985998: goto L809;
                case -891980137: goto L7fb;
                case -80773204: goto L7eb;
                case 97: goto L7de;
                case 98: goto L7d1;
                case 105: goto L7c4;
                case 115: goto L7b7;
                case 117: goto L7aa;
                case 3152: goto L79f;
                case 3200: goto L794;
                case 3216: goto L788;
                case 3240: goto L77a;
                case 3273: goto L76e;
                case 3274: goto L762;
                case 3275: goto L756;
                case 3276: goto L74a;
                case 3277: goto L73e;
                case 3278: goto L730;
                case 3338: goto L722;
                case 3453: goto L716;
                case 3632: goto L708;
                case 3646: goto L6fa;
                case 3650: goto L6ec;
                case 3712: goto L6de;
                case 97536: goto L6d0;
                case 104387: goto L6c2;
                case 111267: goto L6b4;
                case 113249: goto L6a6;
                case 114276: goto L698;
                case 117511: goto L68a;
                case 118811: goto L67c;
                case 3002509: goto L66e;
                case 3029410: goto L662;
                case 3059181: goto L654;
                case 3148879: goto L646;
                case 3148996: goto L638;
                case 3213227: goto L62a;
                case 3344136: goto L61c;
                case 3386833: goto L60e;
                case 3536714: goto L600;
                case 96620249: goto L5f2;
                case 100313435: goto L5e4;
                case 100358090: goto L5d6;
                case 109548807: goto L5c8;
                case 110115790: goto L5ba;
                case 181975684: goto L5ac;
                case 1551550924: goto L59e;
                case 1973234167: goto L590;
                case 2115613112: goto L582;
                default: goto L580;
            }
        L580:
            goto L868
        L582:
            java.lang.String r3 = "noembed"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L58c
            goto L868
        L58c:
            r3 = 55
            goto L7f7
        L590:
            java.lang.String r3 = "plaintext"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L59a
            goto L868
        L59a:
            r3 = 54
            goto L7f7
        L59e:
            java.lang.String r3 = "noscript"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5a8
            goto L868
        L5a8:
            r3 = 53
            goto L7f7
        L5ac:
            java.lang.String r3 = "listing"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5b6
            goto L868
        L5b6:
            r3 = 52
            goto L7f7
        L5ba:
            java.lang.String r3 = "table"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5c4
            goto L868
        L5c4:
            r3 = 51
            goto L7f7
        L5c8:
            java.lang.String r3 = "small"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5d2
            goto L868
        L5d2:
            r3 = 50
            goto L7f7
        L5d6:
            java.lang.String r3 = "input"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5e0
            goto L868
        L5e0:
            r3 = 49
            goto L7f7
        L5e4:
            java.lang.String r3 = "image"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5ee
            goto L868
        L5ee:
            r3 = 48
            goto L7f7
        L5f2:
            java.lang.String r3 = "embed"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L5fc
            goto L868
        L5fc:
            r3 = 47
            goto L7f7
        L600:
            java.lang.String r3 = "span"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L60a
            goto L868
        L60a:
            r3 = 46
            goto L7f7
        L60e:
            java.lang.String r3 = "nobr"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L618
            goto L868
        L618:
            r3 = 45
            goto L7f7
        L61c:
            java.lang.String r3 = "math"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L626
            goto L868
        L626:
            r3 = 44
            goto L7f7
        L62a:
            java.lang.String r3 = "html"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L634
            goto L868
        L634:
            r3 = 43
            goto L7f7
        L638:
            java.lang.String r3 = "form"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L642
            goto L868
        L642:
            r3 = 42
            goto L7f7
        L646:
            java.lang.String r3 = "font"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L650
            goto L868
        L650:
            r3 = 41
            goto L7f7
        L654:
            java.lang.String r3 = "code"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L65e
            goto L868
        L65e:
            r3 = 40
            goto L7f7
        L662:
            boolean r3 = r6.equals(r4)
            if (r3 != 0) goto L66a
            goto L868
        L66a:
            r3 = 39
            goto L7f7
        L66e:
            java.lang.String r3 = "area"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L678
            goto L868
        L678:
            r3 = 38
            goto L7f7
        L67c:
            java.lang.String r3 = "xmp"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L686
            goto L868
        L686:
            r3 = 37
            goto L7f7
        L68a:
            java.lang.String r3 = "wbr"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L694
            goto L868
        L694:
            r3 = 36
            goto L7f7
        L698:
            java.lang.String r3 = "svg"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6a2
            goto L868
        L6a2:
            r3 = 35
            goto L7f7
        L6a6:
            java.lang.String r3 = "rtc"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6b0
            goto L868
        L6b0:
            r3 = 34
            goto L7f7
        L6b4:
            java.lang.String r3 = "pre"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6be
            goto L868
        L6be:
            r3 = 33
            goto L7f7
        L6c2:
            java.lang.String r3 = "img"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6cc
            goto L868
        L6cc:
            r3 = 32
            goto L7f7
        L6d0:
            java.lang.String r3 = "big"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6da
            goto L868
        L6da:
            r3 = 31
            goto L7f7
        L6de:
            java.lang.String r3 = "tt"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6e8
            goto L868
        L6e8:
            r3 = 30
            goto L7f7
        L6ec:
            java.lang.String r3 = "rt"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L6f6
            goto L868
        L6f6:
            r3 = 29
            goto L7f7
        L6fa:
            java.lang.String r3 = "rp"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L704
            goto L868
        L704:
            r3 = 28
            goto L7f7
        L708:
            java.lang.String r3 = "rb"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L712
            goto L868
        L712:
            r3 = 27
            goto L7f7
        L716:
            boolean r3 = r6.equals(r7)
            if (r3 != 0) goto L71e
            goto L868
        L71e:
            r3 = 26
            goto L7f7
        L722:
            java.lang.String r3 = "hr"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L72c
            goto L868
        L72c:
            r3 = 25
            goto L7f7
        L730:
            java.lang.String r3 = "h6"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L73a
            goto L868
        L73a:
            r3 = 24
            goto L7f7
        L73e:
            boolean r3 = r6.equals(r8)
            if (r3 != 0) goto L746
            goto L868
        L746:
            r3 = 23
            goto L7f7
        L74a:
            boolean r3 = r6.equals(r9)
            if (r3 != 0) goto L752
            goto L868
        L752:
            r3 = 22
            goto L7f7
        L756:
            boolean r3 = r6.equals(r11)
            if (r3 != 0) goto L75e
            goto L868
        L75e:
            r3 = 21
            goto L7f7
        L762:
            boolean r3 = r6.equals(r12)
            if (r3 != 0) goto L76a
            goto L868
        L76a:
            r3 = 20
            goto L7f7
        L76e:
            boolean r3 = r6.equals(r13)
            if (r3 != 0) goto L776
            goto L868
        L776:
            r3 = 19
            goto L7f7
        L77a:
            java.lang.String r3 = "em"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L784
            goto L868
        L784:
            r3 = 18
            goto L7f7
        L788:
            boolean r3 = r6.equals(r14)
            if (r3 != 0) goto L790
            goto L868
        L790:
            r3 = 17
            goto L7f7
        L794:
            boolean r3 = r6.equals(r15)
            if (r3 != 0) goto L79c
            goto L868
        L79c:
            r3 = 16
            goto L7f7
        L79f:
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7a7
            goto L868
        L7a7:
            r3 = 15
            goto L7f7
        L7aa:
            java.lang.String r3 = "u"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7b4
            goto L868
        L7b4:
            r3 = 14
            goto L7f7
        L7b7:
            java.lang.String r3 = "s"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7c1
            goto L868
        L7c1:
            r3 = 13
            goto L7f7
        L7c4:
            java.lang.String r3 = "i"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7ce
            goto L868
        L7ce:
            r3 = 12
            goto L7f7
        L7d1:
            java.lang.String r3 = "b"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7db
            goto L868
        L7db:
            r3 = 11
            goto L7f7
        L7de:
            java.lang.String r3 = "a"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7e8
            goto L868
        L7e8:
            r3 = 10
            goto L7f7
        L7eb:
            java.lang.String r3 = "optgroup"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L7f5
            goto L868
        L7f5:
            r3 = 9
        L7f7:
            r26 = r3
            goto L868
        L7fb:
            java.lang.String r3 = "strong"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L805
            goto L868
        L805:
            r26 = r19
            goto L868
        L809:
            java.lang.String r3 = "strike"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L812
            goto L868
        L812:
            r26 = 7
            goto L868
        L815:
            java.lang.String r3 = "select"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L81e
            goto L868
        L81e:
            r26 = r21
            goto L868
        L821:
            java.lang.String r3 = "textarea"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L82a
            goto L868
        L82a:
            r26 = 5
            goto L868
        L82d:
            java.lang.String r3 = "option"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L836
            goto L868
        L836:
            r26 = 4
            goto L868
        L839:
            java.lang.String r3 = "keygen"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L842
            goto L868
        L842:
            r26 = r27
            goto L868
        L845:
            java.lang.String r3 = "iframe"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L84e
            goto L868
        L84e:
            r26 = 2
            goto L868
        L851:
            java.lang.String r3 = "button"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L85a
            goto L868
        L85a:
            r26 = 1
            goto L868
        L85d:
            java.lang.String r3 = "frameset"
            boolean r3 = r6.equals(r3)
            if (r3 != 0) goto L866
            goto L868
        L866:
            r26 = 0
        L868:
            com.github.catvod.spider.merge.js.p.y r3 = com.github.catvod.spider.merge.js.p.a0.h
            java.lang.String r8 = "ruby"
            switch(r26) {
                case 0: goto Lc90;
                case 1: goto Lc70;
                case 2: goto Lc60;
                case 3: goto Lc55;
                case 4: goto Lc40;
                case 5: goto Lc30;
                case 6: goto Lbeb;
                case 7: goto Lbd9;
                case 8: goto Lbd9;
                case 9: goto Lc40;
                case 10: goto Lb8b;
                case 11: goto Lbd9;
                case 12: goto Lbd9;
                case 13: goto Lbd9;
                case 14: goto Lbd9;
                case 15: goto Lc55;
                case 16: goto Lb3a;
                case 17: goto Lb3a;
                case 18: goto Lbd9;
                case 19: goto Lb0c;
                case 20: goto Lb0c;
                case 21: goto Lb0c;
                case 22: goto Lb0c;
                case 23: goto Lb0c;
                case 24: goto Lb0c;
                case 25: goto Laf9;
                case 26: goto Lab0;
                case 27: goto La94;
                case 28: goto La70;
                case 29: goto La70;
                case 30: goto Lbd9;
                case 31: goto Lbd9;
                case 32: goto Lc55;
                case 33: goto La57;
                case 34: goto La94;
                case 35: goto La4d;
                case 36: goto Lc55;
                case 37: goto La30;
                case 38: goto Lc55;
                case 39: goto L9f7;
                case 40: goto Lbd9;
                case 41: goto Lbd9;
                case 42: goto L9c5;
                case 43: goto L9a0;
                case 44: goto L996;
                case 45: goto L972;
                case 46: goto L96a;
                case 47: goto Lc55;
                case 48: goto L953;
                case 49: goto L935;
                case 50: goto Lbd9;
                case 51: goto L91a;
                case 52: goto La57;
                case 53: goto L911;
                case 54: goto L8fa;
                case 55: goto L8ec;
                default: goto L86f;
            }
        L86f:
            com.github.catvod.spider.merge.js.p.e0 r3 = r2.T(r0)
            com.github.catvod.spider.merge.js.p.l3 r4 = r3.h()
            if (r4 == 0) goto L87f
            com.github.catvod.spider.merge.js.p.a0.a(r0, r2, r4)
            r29 = 1
            return r29
        L87f:
            r29 = 1
            int r3 = r3.d
            r3 = r3 & 1
            if (r3 == 0) goto L8e8
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.q
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r6, r3)
            if (r3 == 0) goto L89d
            r3 = 5
            boolean r1 = r2.s(r5, r3)
            if (r1 == 0) goto L899
            r2.I(r5)
        L899:
            r2.x(r0)
            return r29
        L89d:
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.p
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r6, r3)
            if (r3 == 0) goto L8aa
            boolean r0 = r10.d(r1, r2)
            return r0
        L8aa:
            r1 = r20
            boolean r1 = com.github.catvod.spider.merge.js.n.j.d(r6, r1)
            if (r1 == 0) goto L8c4
            r2.L()
            r2.x(r0)
            java.util.ArrayList r0 = r2.r
            r8 = 0
            r0.add(r8)
            r1 = 0
            r2.w = r1
            r29 = 1
            return r29
        L8c4:
            r1 = 0
            r29 = 1
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.v
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r6, r3)
            if (r3 == 0) goto L8d3
            r2.y(r0)
            return r29
        L8d3:
            java.lang.String[] r3 = com.github.catvod.spider.merge.js.p.b.w
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r6, r3)
            if (r3 == 0) goto L8e1
            r3 = r33
            r2.l(r3)
            return r1
        L8e1:
            r2.L()
            r2.x(r0)
            return r29
        L8e8:
            r2.x(r0)
            return r29
        L8ec:
            r29 = 1
            com.github.catvod.spider.merge.js.p.e0 r1 = r2.T(r0)
            com.github.catvod.spider.merge.js.p.l3 r1 = r1.h()
            com.github.catvod.spider.merge.js.p.a0.a(r0, r2, r1)
            return r29
        L8fa:
            r1 = 5
            r29 = 1
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto L906
            r2.I(r5)
        L906:
            r2.x(r0)
            com.github.catvod.spider.merge.js.p.t0 r0 = r2.c
            com.github.catvod.spider.merge.js.p.i3 r1 = com.github.catvod.spider.merge.js.p.l3.g
            r0.m(r1)
            return r29
        L911:
            r29 = 1
            r2.L()
            r2.S(r0)
            return r29
        L91a:
            com.github.catvod.spider.merge.js.o.i r1 = r2.d
            int r1 = r1.l
            r10 = 2
            if (r1 == r10) goto L92b
            r1 = 5
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto L92b
            r2.I(r5)
        L92b:
            r2.x(r0)
            r1 = 0
            r2.w = r1
            r2.m = r3
            r4 = 1
            return r4
        L935:
            r1 = 0
            r4 = 1
            r2.L()
            com.github.catvod.spider.merge.js.o.p r0 = r2.y(r0)
            java.lang.String r3 = "type"
            java.lang.String r0 = r0.b(r3)
            java.lang.String r3 = "hidden"
            boolean r0 = r0.equalsIgnoreCase(r3)
            if (r0 != 0) goto L94f
            r2.w = r1
            return r4
        L94f:
            r29 = r4
            goto Lbfa
        L953:
            r4 = 1
            java.lang.String r1 = "svg"
            com.github.catvod.spider.merge.js.o.p r1 = r2.p(r1)
            if (r1 != 0) goto L966
            java.lang.String r1 = "img"
            r0.k(r1)
            boolean r0 = r2.H(r0)
            return r0
        L966:
            r2.x(r0)
            return r4
        L96a:
            r4 = 1
            r2.L()
            r2.x(r0)
            return r4
        L972:
            r3 = r33
            r4 = 1
            r2.L()
            java.lang.String r1 = "nobr"
            boolean r5 = r2.s(r1, r4)
            if (r5 == 0) goto L989
            r2.l(r3)
            r2.I(r1)
            r2.L()
        L989:
            com.github.catvod.spider.merge.js.o.p r0 = r2.x(r0)
            r2.b(r0)
            java.util.ArrayList r1 = r2.r
            r1.add(r0)
            return r4
        L996:
            r4 = 1
            r2.L()
            java.lang.String r1 = "http://www.w3.org/1998/Math/MathML"
            r2.z(r0, r1)
            return r4
        L9a0:
            r3 = r33
            r4 = 1
            r2.l(r3)
            java.util.ArrayList r1 = r2.e
            r7 = r32
            boolean r2 = r2.C(r7)
            if (r2 == 0) goto L9b4
        L9b0:
            r17 = 0
            goto Lcdd
        L9b4:
            int r2 = r1.size()
            if (r2 <= 0) goto L94f
            r6 = 0
            java.lang.Object r1 = r1.get(r6)
            com.github.catvod.spider.merge.js.o.p r1 = (com.github.catvod.spider.merge.js.o.p) r1
            com.github.catvod.spider.merge.js.p.a0.c(r0, r1)
            return r4
        L9c5:
            r3 = r33
            r7 = r32
            r6 = 0
            com.github.catvod.spider.merge.js.o.t r1 = r2.q
            if (r1 == 0) goto L9d8
            boolean r1 = r2.C(r7)
            if (r1 != 0) goto L9d8
            r2.l(r3)
            return r6
        L9d8:
            r1 = 5
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto L9f2
            r2.n(r5)
            r1 = r24
            boolean r1 = r2.i(r5, r1)
            if (r1 != 0) goto L9ef
            com.github.catvod.spider.merge.js.p.a0 r1 = r2.m
            r2.l(r1)
        L9ef:
            r2.F(r5)
        L9f2:
            r10 = 1
            r2.A(r0, r10, r10)
            return r10
        L9f7:
            r3 = r33
            r7 = r32
            r10 = 1
            r2.l(r3)
            java.util.ArrayList r1 = r2.e
            int r3 = r1.size()
            r5 = 2
            if (r3 < r5) goto L9b0
            int r3 = r1.size()
            if (r3 <= r5) goto La1a
            java.lang.Object r1 = r1.get(r10)
            com.github.catvod.spider.merge.js.o.p r1 = (com.github.catvod.spider.merge.js.o.p) r1
            boolean r1 = r1.m(r4)
            if (r1 == 0) goto L9b0
        La1a:
            boolean r1 = r2.C(r7)
            if (r1 == 0) goto La21
            goto L9b0
        La21:
            r1 = 0
            r2.w = r1
            com.github.catvod.spider.merge.js.o.p r1 = r2.p(r4)
            if (r1 == 0) goto L4e3
            com.github.catvod.spider.merge.js.p.a0.c(r0, r1)
            r29 = 1
            return r29
        La30:
            r1 = 5
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto La3a
            r2.I(r5)
        La3a:
            r2.L()
            r1 = 0
            r2.w = r1
            com.github.catvod.spider.merge.js.p.e0 r1 = r2.T(r0)
            com.github.catvod.spider.merge.js.p.l3 r1 = r1.h()
            com.github.catvod.spider.merge.js.p.a0.a(r0, r2, r1)
            r4 = 1
            return r4
        La4d:
            r4 = 1
            r2.L()
            java.lang.String r1 = "http://www.w3.org/2000/svg"
            r2.z(r0, r1)
            return r4
        La57:
            r1 = 5
            r4 = 1
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto La62
            r2.I(r5)
        La62:
            r2.x(r0)
            com.github.catvod.spider.merge.js.p.a r0 = r2.b
            java.lang.String r1 = "\n"
            r0.l(r1)
            r1 = 0
            r2.w = r1
            return r4
        La70:
            r3 = r33
            r1 = r24
            r4 = 1
            boolean r5 = r2.s(r8, r4)
            if (r5 == 0) goto La8f
            java.lang.String r4 = "rtc"
            r2.n(r4)
            boolean r4 = r2.i(r4, r1)
            if (r4 != 0) goto La8f
            boolean r1 = r2.i(r8, r1)
            if (r1 != 0) goto La8f
            r2.l(r3)
        La8f:
            r2.x(r0)
            r4 = 1
            return r4
        La94:
            r3 = r33
            r1 = r24
            r4 = 1
            boolean r5 = r2.s(r8, r4)
            if (r5 == 0) goto Laac
            r6 = 0
            r2.o(r6)
            boolean r1 = r2.i(r8, r1)
            if (r1 != 0) goto Laac
            r2.l(r3)
        Laac:
            r2.x(r0)
            return r4
        Lab0:
            r4 = 1
            r6 = 0
            r2.w = r6
            java.util.ArrayList r1 = r2.e
            int r3 = r1.size()
            int r3 = r3 - r4
        Labb:
            if (r3 <= 0) goto Lace
            java.lang.Object r4 = r1.get(r3)
            com.github.catvod.spider.merge.js.o.p r4 = (com.github.catvod.spider.merge.js.o.p) r4
            boolean r6 = r4.m(r7)
            com.github.catvod.spider.merge.js.p.e0 r4 = r4.d
            if (r6 == 0) goto Lad0
            r2.I(r7)
        Lace:
            r1 = 5
            goto Laea
        Lad0:
            r12 = 128(0x80, float:1.794E-43)
            boolean r6 = r4.b(r12)
            if (r6 == 0) goto Lae3
            java.lang.String r4 = r4.c
            r6 = r18
            boolean r4 = com.github.catvod.spider.merge.js.n.j.d(r4, r6)
            if (r4 != 0) goto Lae5
            goto Lace
        Lae3:
            r6 = r18
        Lae5:
            int r3 = r3 + (-1)
            r18 = r6
            goto Labb
        Laea:
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto Laf3
            r2.I(r5)
        Laf3:
            r2.x(r0)
            r29 = 1
            return r29
        Laf9:
            r1 = 5
            r29 = 1
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto Lb05
            r2.I(r5)
        Lb05:
            r2.y(r0)
            r1 = 0
            r2.w = r1
            return r29
        Lb0c:
            r1 = 5
            r3 = r33
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto Lb18
            r2.I(r5)
        Lb18:
            boolean r1 = r2.q()
            if (r1 == 0) goto Lb34
            com.github.catvod.spider.merge.js.o.p r1 = r2.h()
            com.github.catvod.spider.merge.js.p.e0 r1 = r1.d
            java.lang.String r1 = r1.c
            r7 = r31
            boolean r1 = com.github.catvod.spider.merge.js.n.j.d(r1, r7)
            if (r1 == 0) goto Lb34
            r2.l(r3)
            r2.E()
        Lb34:
            r2.x(r0)
            r29 = 1
            return r29
        Lb3a:
            r6 = r18
            r1 = 0
            r2.w = r1
            java.util.ArrayList r1 = r2.e
            int r3 = r1.size()
            int r4 = r3 + (-1)
            r7 = 24
            if (r4 < r7) goto Lb4e
            int r7 = r3 + (-25)
            goto Lb4f
        Lb4e:
            r7 = 0
        Lb4f:
            if (r4 < r7) goto Lb68
            java.lang.Object r3 = r1.get(r4)
            com.github.catvod.spider.merge.js.o.p r3 = (com.github.catvod.spider.merge.js.o.p) r3
            com.github.catvod.spider.merge.js.p.e0 r3 = r3.d
            java.lang.String r8 = r3.c
            java.lang.String r9 = r3.c
            java.lang.String[] r10 = com.github.catvod.spider.merge.js.p.b.t
            boolean r8 = com.github.catvod.spider.merge.js.n.j.d(r8, r10)
            if (r8 == 0) goto Lb6a
            r2.I(r9)
        Lb68:
            r1 = 5
            goto Lb7c
        Lb6a:
            r12 = 128(0x80, float:1.794E-43)
            boolean r3 = r3.b(r12)
            if (r3 == 0) goto Lb79
            boolean r3 = com.github.catvod.spider.merge.js.n.j.d(r9, r6)
            if (r3 != 0) goto Lb79
            goto Lb68
        Lb79:
            int r4 = r4 + (-1)
            goto Lb4f
        Lb7c:
            boolean r1 = r2.s(r5, r1)
            if (r1 == 0) goto Lb85
            r2.I(r5)
        Lb85:
            r2.x(r0)
            r29 = 1
            return r29
        Lb8b:
            r8 = 0
            r3 = r33
            r29 = 1
            java.util.ArrayList r1 = r2.r
            int r1 = r1.size()
            int r1 = r1 + (-1)
        Lb98:
            java.lang.String r4 = "a"
            if (r1 < 0) goto Lbb2
            java.util.ArrayList r5 = r2.r
            java.lang.Object r5 = r5.get(r1)
            com.github.catvod.spider.merge.js.o.p r5 = (com.github.catvod.spider.merge.js.o.p) r5
            if (r5 != 0) goto Lba7
            goto Lbb2
        Lba7:
            boolean r6 = r5.m(r4)
            if (r6 == 0) goto Lbaf
            r10 = r5
            goto Lbb3
        Lbaf:
            int r1 = r1 + (-1)
            goto Lb98
        Lbb2:
            r10 = r8
        Lbb3:
            if (r10 == 0) goto Lbc7
            r2.l(r3)
            r2.I(r4)
            com.github.catvod.spider.merge.js.o.p r1 = r2.p(r4)
            if (r1 == 0) goto Lbc7
            r2.N(r1)
            r2.O(r1)
        Lbc7:
            r2.L()
            com.github.catvod.spider.merge.js.o.p r0 = r2.x(r0)
            r2.b(r0)
            java.util.ArrayList r1 = r2.r
            r1.add(r0)
            r29 = 1
            return r29
        Lbd9:
            r29 = 1
            r2.L()
            com.github.catvod.spider.merge.js.o.p r0 = r2.x(r0)
            r2.b(r0)
            java.util.ArrayList r1 = r2.r
            r1.add(r0)
            return r29
        Lbeb:
            r29 = 1
            r2.L()
            r2.x(r0)
            r1 = 0
            r2.w = r1
            boolean r0 = r0.f
            if (r0 == 0) goto Lbfb
        Lbfa:
            return r29
        Lbfb:
            com.github.catvod.spider.merge.js.p.a0 r0 = r2.m
            boolean r1 = r0.equals(r3)
            if (r1 != 0) goto Lc23
            com.github.catvod.spider.merge.js.p.d r1 = com.github.catvod.spider.merge.js.p.a0.j
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lc23
            com.github.catvod.spider.merge.js.p.f r1 = com.github.catvod.spider.merge.js.p.a0.l
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lc23
            com.github.catvod.spider.merge.js.p.g r1 = com.github.catvod.spider.merge.js.p.a0.m
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lc23
            com.github.catvod.spider.merge.js.p.h r1 = com.github.catvod.spider.merge.js.p.a0.n
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc25
        Lc23:
            r10 = 1
            goto Lc2b
        Lc25:
            com.github.catvod.spider.merge.js.p.i r0 = com.github.catvod.spider.merge.js.p.a0.o
            r2.m = r0
            r10 = 1
            return r10
        Lc2b:
            com.github.catvod.spider.merge.js.p.j r0 = com.github.catvod.spider.merge.js.p.a0.p
            r2.m = r0
            return r10
        Lc30:
            r1 = 0
            r10 = 1
            r2.w = r1
            com.github.catvod.spider.merge.js.p.e0 r1 = r2.T(r0)
            com.github.catvod.spider.merge.js.p.l3 r1 = r1.h()
            com.github.catvod.spider.merge.js.p.a0.a(r0, r2, r1)
            return r10
        Lc40:
            r1 = r24
            r10 = 1
            java.lang.String r3 = "option"
            boolean r1 = r2.i(r3, r1)
            if (r1 == 0) goto Lc4e
            r2.I(r3)
        Lc4e:
            r2.L()
            r2.x(r0)
            return r10
        Lc55:
            r10 = 1
            r2.L()
            r2.y(r0)
            r1 = 0
            r2.w = r1
            return r10
        Lc60:
            r1 = 0
            r10 = 1
            r2.w = r1
            com.github.catvod.spider.merge.js.p.e0 r1 = r2.T(r0)
            com.github.catvod.spider.merge.js.p.l3 r1 = r1.h()
            com.github.catvod.spider.merge.js.p.a0.a(r0, r2, r1)
            return r10
        Lc70:
            r3 = r33
            r10 = 1
            java.lang.String r1 = "button"
            r4 = 5
            boolean r4 = r2.s(r1, r4)
            if (r4 == 0) goto Lc86
            r2.l(r3)
            r2.I(r1)
            r2.H(r0)
            return r10
        Lc86:
            r2.L()
            r2.x(r0)
            r1 = 0
            r2.w = r1
            return r10
        Lc90:
            r3 = r33
            r10 = 1
            r2.l(r3)
            java.util.ArrayList r1 = r2.e
            int r3 = r1.size()
            r5 = 2
            if (r3 < r5) goto L9b0
            int r3 = r1.size()
            if (r3 <= r5) goto Lcb3
            java.lang.Object r3 = r1.get(r10)
            com.github.catvod.spider.merge.js.o.p r3 = (com.github.catvod.spider.merge.js.o.p) r3
            boolean r3 = r3.m(r4)
            if (r3 != 0) goto Lcb3
            goto L9b0
        Lcb3:
            boolean r3 = r2.w
            if (r3 != 0) goto Lcb9
            goto L9b0
        Lcb9:
            java.lang.Object r3 = r1.get(r10)
            com.github.catvod.spider.merge.js.o.p r3 = (com.github.catvod.spider.merge.js.o.p) r3
            com.github.catvod.spider.merge.js.o.p r4 = r3.a
            if (r4 == 0) goto Lcc6
            r3.y()
        Lcc6:
            int r3 = r1.size()
            if (r3 <= r10) goto Lcd5
            int r3 = r1.size()
            int r3 = r3 - r10
            r1.remove(r3)
            goto Lcc6
        Lcd5:
            r2.x(r0)
            com.github.catvod.spider.merge.js.p.m r0 = com.github.catvod.spider.merge.js.p.a0.s
            r2.m = r0
            return r10
        Lcdd:
            return r17
        Lcde:
            r3 = r0
            r17 = 0
            r2.l(r3)
            return r17
    }

    public final boolean e(com.github.catvod.spider.merge.js.p.r0 r7, com.github.catvod.spider.merge.js.p.c r8) {
            r6 = this;
            r7.getClass()
            com.github.catvod.spider.merge.js.p.m0 r7 = (com.github.catvod.spider.merge.js.p.m0) r7
            java.lang.String r7 = r7.e
            java.util.ArrayList r0 = r8.e
            com.github.catvod.spider.merge.js.o.p r1 = r8.p(r7)
            r2 = 0
            if (r1 != 0) goto L14
            r8.l(r6)
            return r2
        L14:
            int r1 = r0.size()
            r3 = 1
            int r1 = r1 - r3
        L1a:
            if (r1 < 0) goto L4b
            java.lang.Object r4 = r0.get(r1)
            com.github.catvod.spider.merge.js.o.p r4 = (com.github.catvod.spider.merge.js.o.p) r4
            boolean r5 = r4.m(r7)
            if (r5 == 0) goto L3a
            r8.n(r7)
            java.lang.String r0 = "http://www.w3.org/1999/xhtml"
            boolean r0 = r8.i(r7, r0)
            if (r0 != 0) goto L36
            r8.l(r6)
        L36:
            r8.F(r7)
            return r3
        L3a:
            com.github.catvod.spider.merge.js.p.e0 r4 = r4.d
            r5 = 128(0x80, float:1.794E-43)
            boolean r4 = r4.b(r5)
            if (r4 == 0) goto L48
            r8.l(r6)
            return r2
        L48:
            int r1 = r1 + (-1)
            goto L1a
        L4b:
            return r3
    }
}
