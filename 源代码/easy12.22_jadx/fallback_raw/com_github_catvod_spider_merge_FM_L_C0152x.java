package com.github.catvod.spider.merge.FM.L;

/* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final enum C0152x extends com.github.catvod.spider.merge.FM.L.B {
    C0152x() {
            r3 = this;
            java.lang.String r0 = "InBody"
            r1 = 6
            r2 = 0
            r3.<init>(r0, r1, r2)
            return
    }

    @Override // com.github.catvod.spider.merge.FM.L.B
    final boolean d(com.github.catvod.spider.merge.FM.L.Q r43, com.github.catvod.spider.merge.FM.L.C0109b r44) {
            r42 = this;
            r0 = r42
            r1 = r43
            r2 = r44
            int r3 = r1.a
            int r3 = com.github.catvod.spider.merge.FM.p023x.C0211g.a(r3)
            if (r3 == 0) goto Lcfc
            java.lang.String r5 = "html"
            java.lang.String r6 = "h6"
            java.lang.String r7 = "h5"
            java.lang.String r8 = "h4"
            java.lang.String r9 = "h3"
            java.lang.String r10 = "h2"
            java.lang.String r11 = "h1"
            java.lang.String r12 = "dt"
            java.lang.String r13 = "dd"
            java.lang.String r14 = "br"
            java.lang.String r15 = "body"
            java.lang.String r4 = "li"
            r16 = r11
            java.lang.String r11 = "form"
            r25 = r10
            java.lang.String r10 = "span"
            r26 = r9
            java.lang.String r9 = "p"
            r28 = r8
            java.lang.String r8 = "template"
            r29 = r7
            r7 = 1
            if (r3 == r7) goto L405
            r7 = 2
            if (r3 == r7) goto L8f
            r7 = 3
            if (r3 == r7) goto L88
            r7 = 4
            if (r3 == r7) goto L55
            r4 = 5
            if (r3 == r4) goto L48
            goto L8d
        L48:
            int r3 = r44.t0()
            if (r3 <= 0) goto L8d
            com.github.catvod.spider.merge.FM.L.k r3 = com.github.catvod.spider.merge.FM.L.B.r
            boolean r1 = r2.f0(r1, r3)
            return r1
        L55:
            com.github.catvod.spider.merge.FM.L.I r1 = (com.github.catvod.spider.merge.FM.L.I) r1
            java.lang.String r3 = r1.l()
            java.lang.String r4 = com.github.catvod.spider.merge.FM.L.B.c()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L6a
            r2.t(r0)
            r1 = 0
            return r1
        L6a:
            boolean r3 = r44.v()
            if (r3 == 0) goto L7d
            boolean r3 = com.github.catvod.spider.merge.FM.L.B.a(r1)
            if (r3 == 0) goto L7d
            r44.j0()
            r2.K(r1)
            goto L8d
        L7d:
            r44.j0()
            r2.K(r1)
            r1 = 0
            r2.u(r1)
            goto L8d
        L88:
            com.github.catvod.spider.merge.FM.L.J r1 = (com.github.catvod.spider.merge.FM.L.J) r1
            r2.L(r1)
        L8d:
            r1 = 1
            return r1
        L8f:
            r3 = r1
            com.github.catvod.spider.merge.FM.L.M r3 = (com.github.catvod.spider.merge.FM.L.M) r3
            java.lang.String r7 = r3.e
            r7.getClass()
            int r33 = r7.hashCode()
            switch(r33) {
                case -1321546630: goto L11c;
                case 112: goto L111;
                case 3152: goto L105;
                case 3200: goto Lf9;
                case 3216: goto Led;
                case 3453: goto Le1;
                case 3029410: goto Ld5;
                case 3148996: goto Lc9;
                case 3213227: goto Lbd;
                case 3536714: goto Lb1;
                case 1869063452: goto La3;
                default: goto L9e;
            }
        L9e:
            switch(r33) {
                case 3273: goto L160;
                case 3274: goto L154;
                case 3275: goto L148;
                case 3276: goto L13c;
                case 3277: goto L130;
                case 3278: goto L126;
                default: goto La1;
            }
        La1:
            goto L16c
        La3:
            java.lang.String r4 = "sarcasm"
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto Lad
            goto L16c
        Lad:
            r31 = 16
            goto L16e
        Lb1:
            boolean r4 = r7.equals(r10)
            if (r4 != 0) goto Lb9
            goto L16c
        Lb9:
            r31 = 15
            goto L16e
        Lbd:
            boolean r4 = r7.equals(r5)
            if (r4 != 0) goto Lc5
            goto L16c
        Lc5:
            r31 = 14
            goto L16e
        Lc9:
            boolean r4 = r7.equals(r11)
            if (r4 != 0) goto Ld1
            goto L16c
        Ld1:
            r31 = 13
            goto L16e
        Ld5:
            boolean r4 = r7.equals(r15)
            if (r4 != 0) goto Ldd
            goto L16c
        Ldd:
            r31 = 12
            goto L16e
        Le1:
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto Le9
            goto L16c
        Le9:
            r31 = 11
            goto L16e
        Led:
            boolean r4 = r7.equals(r12)
            if (r4 != 0) goto Lf5
            goto L16c
        Lf5:
            r31 = 4
            goto L16e
        Lf9:
            boolean r4 = r7.equals(r13)
            if (r4 != 0) goto L101
            goto L16c
        L101:
            r31 = 3
            goto L16e
        L105:
            boolean r4 = r7.equals(r14)
            if (r4 != 0) goto L10d
            goto L16c
        L10d:
            r31 = 2
            goto L16e
        L111:
            boolean r4 = r7.equals(r9)
            if (r4 != 0) goto L119
            goto L16c
        L119:
            r31 = 1
            goto L16e
        L11c:
            boolean r4 = r7.equals(r8)
            if (r4 != 0) goto L123
            goto L16c
        L123:
            r31 = 0
            goto L16e
        L126:
            boolean r4 = r7.equals(r6)
            if (r4 != 0) goto L12d
            goto L16c
        L12d:
            r31 = 10
            goto L16e
        L130:
            r4 = r29
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L139
            goto L16c
        L139:
            r31 = 9
            goto L16e
        L13c:
            r4 = r28
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L145
            goto L16c
        L145:
            r31 = 8
            goto L16e
        L148:
            r4 = r26
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L151
            goto L16c
        L151:
            r31 = 7
            goto L16e
        L154:
            r4 = r25
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L15d
            goto L16c
        L15d:
            r31 = 6
            goto L16e
        L160:
            r4 = r16
            boolean r4 = r7.equals(r4)
            if (r4 != 0) goto L169
            goto L16c
        L169:
            r31 = 5
            goto L16e
        L16c:
            r31 = -1
        L16e:
            switch(r31) {
                case 0: goto L26c;
                case 1: goto L24f;
                case 2: goto L246;
                case 3: goto L230;
                case 4: goto L230;
                case 5: goto L1f5;
                case 6: goto L1f5;
                case 7: goto L1f5;
                case 8: goto L1f5;
                case 9: goto L1f5;
                case 10: goto L1f5;
                case 11: goto L1e1;
                case 12: goto L1cf;
                case 13: goto L190;
                case 14: goto L188;
                case 15: goto L182;
                case 16: goto L182;
                default: goto L171;
            }
        L171:
            java.lang.String[] r4 = com.github.catvod.spider.merge.FM.L.A.q
            boolean r4 = com.github.catvod.spider.merge.FM.J.b.c(r7, r4)
            if (r4 == 0) goto L3b5
            java.lang.String r3 = r3.e
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r4 = r2.e
            r5 = 0
        L17e:
            r7 = 8
            goto L273
        L182:
            boolean r4 = r42.e(r43, r44)
            goto L404
        L188:
            boolean r1 = r2.h(r15)
            if (r1 == 0) goto L403
            goto L25b
        L190:
            boolean r1 = r2.Y(r8)
            if (r1 != 0) goto L1ba
            com.github.catvod.spider.merge.FM.K.p r1 = r44.z()
            r44.p0()
            if (r1 == 0) goto L237
            r3 = 0
            boolean r3 = r2.E(r7, r3)
            if (r3 != 0) goto L1a8
            goto L237
        L1a8:
            r3 = 0
            r2.x(r3)
            boolean r3 = r2.b(r7)
            if (r3 != 0) goto L1b5
            r2.t(r0)
        L1b5:
            r2.l0(r1)
            goto L403
        L1ba:
            r3 = 0
            boolean r1 = r2.E(r7, r3)
            if (r1 != 0) goto L1c3
            goto L237
        L1c3:
            r1 = 0
            r2.x(r1)
            boolean r1 = r2.b(r7)
            if (r1 != 0) goto L3d3
            goto L3d0
        L1cf:
            r3 = 0
            boolean r3 = r2.E(r15, r3)
            if (r3 != 0) goto L1d7
            goto L237
        L1d7:
            r42.e(r43, r44)
            com.github.catvod.spider.merge.FM.L.l r1 = com.github.catvod.spider.merge.FM.L.B.s
            r2.u0(r1)
            goto L403
        L1e1:
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.L.C0109b.y
            boolean r1 = r2.E(r7, r1)
            if (r1 != 0) goto L1ea
            goto L237
        L1ea:
            r2.w(r7)
            boolean r1 = r2.b(r7)
            if (r1 != 0) goto L3d3
            goto L3d0
        L1f5:
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.L.A.i
            boolean r3 = r2.F(r1)
            if (r3 != 0) goto L1fe
            goto L237
        L1fe:
            r2.w(r7)
            boolean r3 = r2.b(r7)
            if (r3 != 0) goto L20a
            r2.t(r0)
        L20a:
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r3 = r2.e
            int r3 = r3.size()
            r4 = -1
            int r3 = r3 + r4
        L212:
            if (r3 < 0) goto L403
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r4 = r2.e
            java.lang.Object r4 = r4.get(r3)
            com.github.catvod.spider.merge.FM.K.m r4 = (com.github.catvod.spider.merge.FM.K.m) r4
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r5 = r2.e
            r5.remove(r3)
            java.lang.String r4 = r4.i0()
            boolean r4 = com.github.catvod.spider.merge.FM.J.b.c(r4, r1)
            if (r4 == 0) goto L22d
            goto L403
        L22d:
            int r3 = r3 + (-1)
            goto L212
        L230:
            r1 = 0
            boolean r1 = r2.E(r7, r1)
            if (r1 != 0) goto L23b
        L237:
            r2.t(r0)
            goto L24c
        L23b:
            r2.w(r7)
            boolean r1 = r2.b(r7)
            if (r1 != 0) goto L3d3
            goto L3d0
        L246:
            r2.t(r0)
            r2.j(r14)
        L24c:
            r4 = 0
            goto L404
        L24f:
            boolean r1 = r2.D(r7)
            if (r1 != 0) goto L261
            r2.t(r0)
            r2.j(r7)
        L25b:
            boolean r4 = r2.g(r3)
            goto L404
        L261:
            r2.w(r7)
            boolean r1 = r2.b(r7)
            if (r1 != 0) goto L3d3
            goto L3d0
        L26c:
            com.github.catvod.spider.merge.FM.L.u r3 = com.github.catvod.spider.merge.FM.L.B.d
            r2.f0(r1, r3)
            goto L403
        L273:
            if (r5 >= r7) goto L403
            com.github.catvod.spider.merge.FM.K.m r6 = r2.y(r3)
            if (r6 != 0) goto L281
            boolean r4 = r42.e(r43, r44)
            goto L404
        L281:
            boolean r8 = r2.X(r6)
            if (r8 != 0) goto L28b
            r2.t(r0)
            goto L2de
        L28b:
            java.lang.String r8 = r6.i0()
            r9 = 0
            boolean r8 = r2.E(r8, r9)
            if (r8 != 0) goto L29a
            r2.t(r0)
            goto L24c
        L29a:
            com.github.catvod.spider.merge.FM.K.m r8 = r44.a()
            if (r8 == r6) goto L2a3
            r2.t(r0)
        L2a3:
            int r8 = r4.size()
            r9 = 0
            r10 = -1
            r11 = 0
            r12 = 1
        L2ab:
            if (r12 >= r8) goto L2d4
            r13 = 64
            if (r12 >= r13) goto L2d4
            java.lang.Object r13 = r4.get(r12)
            com.github.catvod.spider.merge.FM.K.m r13 = (com.github.catvod.spider.merge.FM.K.m) r13
            if (r13 != r6) goto L2c8
            int r9 = r12 + (-1)
            java.lang.Object r9 = r4.get(r9)
            com.github.catvod.spider.merge.FM.K.m r9 = (com.github.catvod.spider.merge.FM.K.m) r9
            int r10 = r2.e0(r13)
            r11 = r9
            r9 = 1
            goto L2d1
        L2c8:
            if (r9 == 0) goto L2d1
            boolean r14 = r2.T(r13)
            if (r14 == 0) goto L2d1
            goto L2d5
        L2d1:
            int r12 = r12 + 1
            goto L2ab
        L2d4:
            r13 = 0
        L2d5:
            if (r13 != 0) goto L2e3
            java.lang.String r1 = r6.i0()
            r2.c0(r1)
        L2de:
            r2.k0(r6)
            goto L403
        L2e3:
            r9 = r13
            r12 = r9
            r8 = 0
        L2e6:
            r14 = 3
            if (r8 >= r14) goto L346
            boolean r15 = r2.X(r9)
            if (r15 == 0) goto L2f3
            com.github.catvod.spider.merge.FM.K.m r9 = r2.l(r9)
        L2f3:
            boolean r15 = r2.S(r9)
            if (r15 != 0) goto L2ff
            r2.l0(r9)
            r16 = r3
            goto L341
        L2ff:
            if (r9 != r6) goto L302
            goto L346
        L302:
            com.github.catvod.spider.merge.FM.K.m r15 = new com.github.catvod.spider.merge.FM.K.m
            java.lang.String r7 = r9.s()
            com.github.catvod.spider.merge.FM.L.E r14 = com.github.catvod.spider.merge.FM.L.E.d
            com.github.catvod.spider.merge.FM.L.G r7 = r2.k(r7, r14)
            java.lang.String r14 = r2.f
            r16 = r3
            r3 = 0
            r15.<init>(r7, r14, r3)
            r2.m0(r9, r15)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r3 = r2.e
            int r7 = r3.lastIndexOf(r9)
            r9 = -1
            if (r7 == r9) goto L324
            r9 = 1
            goto L325
        L324:
            r9 = 0
        L325:
            com.github.catvod.spider.merge.FM.I.c.c(r9)
            r3.set(r7, r15)
            if (r12 != r13) goto L333
            int r3 = r2.e0(r15)
            int r10 = r3 + 1
        L333:
            com.github.catvod.spider.merge.FM.K.m r3 = r12.k0()
            if (r3 == 0) goto L33c
            r12.B()
        L33c:
            r15.L(r12)
            r9 = r15
            r12 = r9
        L341:
            int r8 = r8 + 1
            r3 = r16
            goto L2e6
        L346:
            r16 = r3
            if (r11 == 0) goto L36f
            java.lang.String r3 = r11.i0()
            java.lang.String[] r7 = com.github.catvod.spider.merge.FM.L.A.r
            boolean r3 = com.github.catvod.spider.merge.FM.J.b.c(r3, r7)
            if (r3 == 0) goto L363
            com.github.catvod.spider.merge.FM.K.m r3 = r12.k0()
            if (r3 == 0) goto L35f
            r12.B()
        L35f:
            r2.O(r12)
            goto L36f
        L363:
            com.github.catvod.spider.merge.FM.K.m r3 = r12.k0()
            if (r3 == 0) goto L36c
            r12.B()
        L36c:
            r11.L(r12)
        L36f:
            com.github.catvod.spider.merge.FM.K.m r3 = new com.github.catvod.spider.merge.FM.K.m
            com.github.catvod.spider.merge.FM.L.G r7 = r6.s0()
            java.lang.String r8 = r2.f
            r9 = 0
            r3.<init>(r7, r8, r9)
            com.github.catvod.spider.merge.FM.K.c r7 = r3.d()
            com.github.catvod.spider.merge.FM.K.c r8 = r6.d()
            r7.e(r8)
            java.util.List r7 = r13.h()
            r3.M(r7)
            r13.L(r3)
            r2.k0(r6)
            r2.i0(r3, r10)
            r2.l0(r6)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r6 = r2.e
            int r6 = r6.lastIndexOf(r13)
            r7 = -1
            if (r6 == r7) goto L3a4
            r7 = 1
            goto L3a5
        L3a4:
            r7 = 0
        L3a5:
            com.github.catvod.spider.merge.FM.I.c.c(r7)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r7 = r2.e
            int r6 = r6 + 1
            r7.add(r6, r3)
            int r5 = r5 + 1
            r3 = r16
            goto L17e
        L3b5:
            java.lang.String[] r3 = com.github.catvod.spider.merge.FM.L.A.p
            boolean r3 = com.github.catvod.spider.merge.FM.J.b.c(r7, r3)
            if (r3 == 0) goto L3d7
            r3 = 0
            boolean r1 = r2.E(r7, r3)
            if (r1 != 0) goto L3c6
            goto L237
        L3c6:
            r1 = 0
            r2.x(r1)
            boolean r1 = r2.b(r7)
            if (r1 != 0) goto L3d3
        L3d0:
            r2.t(r0)
        L3d3:
            r2.c0(r7)
            goto L403
        L3d7:
            java.lang.String[] r3 = com.github.catvod.spider.merge.FM.L.A.l
            boolean r3 = com.github.catvod.spider.merge.FM.J.b.c(r7, r3)
            if (r3 == 0) goto L182
            java.lang.String r1 = "name"
            r3 = 0
            boolean r1 = r2.E(r1, r3)
            if (r1 != 0) goto L403
            boolean r1 = r2.E(r7, r3)
            if (r1 != 0) goto L3f0
            goto L237
        L3f0:
            r1 = 0
            r2.x(r1)
            boolean r1 = r2.b(r7)
            if (r1 != 0) goto L3fd
            r2.t(r0)
        L3fd:
            r2.c0(r7)
            r44.n()
        L403:
            r4 = 1
        L404:
            return r4
        L405:
            r0 = r16
            r7 = r28
            r3 = r29
            r16 = r8
            r8 = r26
            r41 = r25
            r25 = r9
            r9 = r41
            r2 = r1
            com.github.catvod.spider.merge.FM.L.N r2 = (com.github.catvod.spider.merge.FM.L.N) r2
            java.lang.String r1 = r2.e
            r1.getClass()
            r28 = r2
            int r2 = r1.hashCode()
            r29 = r0
            java.lang.String r0 = "isindex"
            r32 = r9
            java.lang.String r9 = "svg"
            r33 = r8
            java.lang.String r8 = "img"
            r34 = r7
            java.lang.String r7 = "nobr"
            r35 = r3
            java.lang.String r3 = "hr"
            r36 = r6
            java.lang.String r6 = "option"
            r37 = r6
            java.lang.String r6 = "button"
            r38 = r6
            java.lang.String r6 = "a"
            r39 = r6
            r6 = 97
            r40 = r14
            r14 = 24
            if (r2 == r6) goto L840
            r6 = 98
            if (r2 == r6) goto L82c
            switch(r2) {
                case -1644953643: goto L7c1;
                case -1377687758: goto L7af;
                case -1191214428: goto L799;
                case -1134665583: goto L786;
                case -1010136971: goto L775;
                case -1003243718: goto L760;
                case -906021636: goto L74d;
                case -891985998: goto L73a;
                case -891980137: goto L727;
                case -80773204: goto L714;
                case 105: goto L700;
                case 115: goto L6ec;
                case 117: goto L6d8;
                case 3152: goto L6c5;
                case 3200: goto L6b3;
                case 3216: goto L6a1;
                case 3240: goto L68d;
                case 3338: goto L67b;
                case 3453: goto L669;
                case 3646: goto L655;
                case 3650: goto L641;
                case 3712: goto L62d;
                case 97536: goto L619;
                case 104387: goto L607;
                case 111267: goto L5f3;
                case 114276: goto L5e1;
                case 117511: goto L5cd;
                case 118811: goto L5b9;
                case 3002509: goto L5a5;
                case 3029410: goto L593;
                case 3059181: goto L57f;
                case 3148879: goto L56b;
                case 3148996: goto L559;
                case 3213227: goto L547;
                case 3344136: goto L533;
                case 3386833: goto L521;
                case 3536714: goto L50f;
                case 96620249: goto L4fb;
                case 100313435: goto L4e7;
                case 100358090: goto L4d3;
                case 109548807: goto L4bf;
                case 110115790: goto L4ab;
                case 181975684: goto L497;
                case 1973234167: goto L483;
                case 2091304424: goto L471;
                case 2115613112: goto L45d;
                default: goto L454;
            }
        L454:
            r5 = r37
            r6 = r38
            switch(r2) {
                case 3273: goto L81e;
                case 3274: goto L810;
                case 3275: goto L802;
                case 3276: goto L7f4;
                case 3277: goto L7e5;
                case 3278: goto L7d5;
                default: goto L45b;
            }
        L45b:
            goto L838
        L45d:
            java.lang.String r2 = "noembed"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L467
            goto L71c
        L467:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 53
            goto L851
        L471:
            boolean r2 = r1.equals(r0)
            if (r2 != 0) goto L479
            goto L768
        L479:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 52
            goto L851
        L483:
            java.lang.String r2 = "plaintext"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L48d
            goto L768
        L48d:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 51
            goto L851
        L497:
            java.lang.String r2 = "listing"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4a1
            goto L768
        L4a1:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 50
            goto L851
        L4ab:
            java.lang.String r2 = "table"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4b5
            goto L768
        L4b5:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 49
            goto L851
        L4bf:
            java.lang.String r2 = "small"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4c9
            goto L768
        L4c9:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 48
            goto L851
        L4d3:
            java.lang.String r2 = "input"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4dd
            goto L768
        L4dd:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 47
            goto L851
        L4e7:
            java.lang.String r2 = "image"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L4f1
            goto L768
        L4f1:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 46
            goto L851
        L4fb:
            java.lang.String r2 = "embed"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L505
            goto L71c
        L505:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 45
            goto L851
        L50f:
            boolean r2 = r1.equals(r10)
            if (r2 != 0) goto L517
            goto L768
        L517:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 44
            goto L851
        L521:
            boolean r2 = r1.equals(r7)
            if (r2 != 0) goto L529
            goto L768
        L529:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 43
            goto L851
        L533:
            java.lang.String r2 = "math"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L53d
            goto L768
        L53d:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 42
            goto L851
        L547:
            boolean r2 = r1.equals(r5)
            if (r2 != 0) goto L54f
            goto L768
        L54f:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 41
            goto L851
        L559:
            boolean r2 = r1.equals(r11)
            if (r2 != 0) goto L561
            goto L768
        L561:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 40
            goto L851
        L56b:
            java.lang.String r2 = "font"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L575
            goto L768
        L575:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 39
            goto L851
        L57f:
            java.lang.String r2 = "code"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L589
            goto L768
        L589:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 38
            goto L851
        L593:
            boolean r2 = r1.equals(r15)
            if (r2 != 0) goto L59b
            goto L71c
        L59b:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 37
            goto L851
        L5a5:
            java.lang.String r2 = "area"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L5af
            goto L768
        L5af:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 36
            goto L851
        L5b9:
            java.lang.String r2 = "xmp"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L5c3
            goto L768
        L5c3:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 35
            goto L851
        L5cd:
            java.lang.String r2 = "wbr"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L5d7
            goto L768
        L5d7:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 34
            goto L851
        L5e1:
            boolean r2 = r1.equals(r9)
            if (r2 != 0) goto L5e9
            goto L768
        L5e9:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 33
            goto L851
        L5f3:
            java.lang.String r2 = "pre"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L5fd
            goto L768
        L5fd:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 32
            goto L851
        L607:
            boolean r2 = r1.equals(r8)
            if (r2 != 0) goto L60f
            goto L768
        L60f:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 31
            goto L851
        L619:
            java.lang.String r2 = "big"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L623
            goto L768
        L623:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 30
            goto L851
        L62d:
            java.lang.String r2 = "tt"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L637
            goto L71c
        L637:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 29
            goto L851
        L641:
            java.lang.String r2 = "rt"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L64b
            goto L768
        L64b:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 28
            goto L851
        L655:
            java.lang.String r2 = "rp"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L65f
            goto L768
        L65f:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 27
            goto L851
        L669:
            boolean r2 = r1.equals(r4)
            if (r2 != 0) goto L671
            goto L768
        L671:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 26
            goto L851
        L67b:
            boolean r2 = r1.equals(r3)
            if (r2 != 0) goto L683
            goto L768
        L683:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 25
            goto L851
        L68d:
            java.lang.String r2 = "em"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L697
            goto L768
        L697:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 18
            goto L851
        L6a1:
            boolean r2 = r1.equals(r12)
            if (r2 != 0) goto L6a9
            goto L768
        L6a9:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 17
            goto L851
        L6b3:
            boolean r2 = r1.equals(r13)
            if (r2 != 0) goto L6bb
            goto L768
        L6bb:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 16
            goto L851
        L6c5:
            r2 = r40
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L6ce
            goto L71c
        L6ce:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 15
            goto L851
        L6d8:
            java.lang.String r2 = "u"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L6e2
            goto L768
        L6e2:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 14
            goto L851
        L6ec:
            java.lang.String r2 = "s"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L6f6
            goto L768
        L6f6:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 13
            goto L851
        L700:
            java.lang.String r2 = "i"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L70a
            goto L768
        L70a:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 12
            goto L851
        L714:
            java.lang.String r2 = "optgroup"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L71d
        L71c:
            goto L768
        L71d:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 9
            goto L851
        L727:
            java.lang.String r2 = "strong"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L730
            goto L768
        L730:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 8
            goto L851
        L73a:
            java.lang.String r2 = "strike"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L743
            goto L768
        L743:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 7
            goto L851
        L74d:
            java.lang.String r2 = "select"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L756
            goto L768
        L756:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 6
            goto L851
        L760:
            java.lang.String r2 = "textarea"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L76b
        L768:
            r5 = r37
            goto L7a3
        L76b:
            r5 = r37
            r6 = r38
            r2 = r39
            r30 = 5
            goto L851
        L775:
            r5 = r37
            boolean r2 = r1.equals(r5)
            if (r2 != 0) goto L77e
            goto L7a3
        L77e:
            r6 = r38
            r2 = r39
            r30 = 4
            goto L851
        L786:
            r5 = r37
            java.lang.String r2 = "keygen"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L791
            goto L7a3
        L791:
            r6 = r38
            r2 = r39
            r30 = 3
            goto L851
        L799:
            r5 = r37
            java.lang.String r2 = "iframe"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L7a7
        L7a3:
            r6 = r38
            goto L838
        L7a7:
            r6 = r38
            r2 = r39
            r30 = 2
            goto L851
        L7af:
            r5 = r37
            r6 = r38
            boolean r2 = r1.equals(r6)
            if (r2 != 0) goto L7bb
            goto L838
        L7bb:
            r2 = r39
            r30 = 1
            goto L851
        L7c1:
            r5 = r37
            r6 = r38
            java.lang.String r2 = "frameset"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L7cf
            goto L838
        L7cf:
            r2 = r39
            r30 = 0
            goto L851
        L7d5:
            r2 = r36
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L7df
            goto L838
        L7df:
            r2 = r39
            r30 = 24
            goto L851
        L7e5:
            r2 = r35
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L7ee
            goto L838
        L7ee:
            r2 = r39
            r30 = 23
            goto L851
        L7f4:
            r2 = r34
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L7fd
            goto L838
        L7fd:
            r2 = r39
            r30 = 22
            goto L851
        L802:
            r2 = r33
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L80b
            goto L838
        L80b:
            r2 = r39
            r30 = 21
            goto L851
        L810:
            r2 = r32
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L819
            goto L838
        L819:
            r2 = r39
            r30 = 20
            goto L851
        L81e:
            r2 = r29
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L827
            goto L838
        L827:
            r2 = r39
            r30 = 19
            goto L851
        L82c:
            r5 = r37
            r6 = r38
            java.lang.String r2 = "b"
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L83b
        L838:
            r2 = r39
            goto L84c
        L83b:
            r2 = r39
            r30 = 11
            goto L851
        L840:
            r5 = r37
            r6 = r38
            r2 = r39
            boolean r10 = r1.equals(r2)
            if (r10 != 0) goto L84f
        L84c:
            r30 = -1
            goto L851
        L84f:
            r30 = 10
        L851:
            r10 = r42
            r12 = r44
            switch(r30) {
                case 0: goto Lc4e;
                case 1: goto Lc2f;
                case 2: goto Lc25;
                case 3: goto Lc1c;
                case 4: goto Lc0f;
                case 5: goto Lbf4;
                case 6: goto Lbaf;
                case 7: goto Lba1;
                case 8: goto Lba1;
                case 9: goto Lc0f;
                case 10: goto Lb86;
                case 11: goto Lba1;
                case 12: goto Lba1;
                case 13: goto Lba1;
                case 14: goto Lba1;
                case 15: goto Lc1c;
                case 16: goto Lb33;
                case 17: goto Lb33;
                case 18: goto Lba1;
                case 19: goto Lb0e;
                case 20: goto Lb0e;
                case 21: goto Lb0e;
                case 22: goto Lb0e;
                case 23: goto Lb0e;
                case 24: goto Lb0e;
                case 25: goto Laff;
                case 26: goto Labb;
                case 27: goto La7d;
                case 28: goto La7d;
                case 29: goto Lba1;
                case 30: goto Lba1;
                case 31: goto Lc1c;
                case 32: goto La64;
                case 33: goto La60;
                case 34: goto Lc1c;
                case 35: goto La4e;
                case 36: goto Lc1c;
                case 37: goto L9eb;
                case 38: goto Lba1;
                case 39: goto Lba1;
                case 40: goto L9c5;
                case 41: goto L97b;
                case 42: goto La60;
                case 43: goto L967;
                case 44: goto La60;
                case 45: goto Lc1c;
                case 46: goto L954;
                case 47: goto L93b;
                case 48: goto Lba1;
                case 49: goto L91a;
                case 50: goto La64;
                case 51: goto L901;
                case 52: goto L868;
                case 53: goto L864;
                default: goto L858;
            }
        L858:
            r0 = r25
            r13 = r28
            boolean r3 = com.github.catvod.spider.merge.FM.L.G.h(r1)
            if (r3 != 0) goto Lca4
            goto Lcf6
        L864:
            r13 = r28
            goto Lc2b
        L868:
            r13 = r28
            r12.t(r10)
            com.github.catvod.spider.merge.FM.K.p r1 = r44.z()
            if (r1 == 0) goto L875
            goto Lca2
        L875:
            r12.j(r11)
            java.lang.String r1 = "action"
            boolean r2 = r13.t(r1)
            if (r2 == 0) goto L899
            com.github.catvod.spider.merge.FM.K.p r2 = r44.z()
            if (r2 == 0) goto L899
            boolean r4 = r13.t(r1)
            if (r4 == 0) goto L899
            com.github.catvod.spider.merge.FM.K.c r4 = r13.n
            java.lang.String r4 = r4.l(r1)
            com.github.catvod.spider.merge.FM.K.c r2 = r2.d()
            r2.w(r1, r4)
        L899:
            r12.j(r3)
            java.lang.String r1 = "label"
            r12.j(r1)
            java.lang.String r1 = "prompt"
            boolean r1 = r13.t(r1)
            if (r1 == 0) goto L8b2
            com.github.catvod.spider.merge.FM.K.c r1 = r13.n
            java.lang.String r2 = "prompt"
            java.lang.String r1 = r1.l(r2)
            goto L8b4
        L8b2:
            java.lang.String r1 = "This is a searchable index. Enter search keywords: "
        L8b4:
            com.github.catvod.spider.merge.FM.L.I r2 = new com.github.catvod.spider.merge.FM.L.I
            r2.<init>()
            r2.k(r1)
            r12.g(r2)
            com.github.catvod.spider.merge.FM.K.c r1 = new com.github.catvod.spider.merge.FM.K.c
            r1.<init>()
            boolean r2 = r13.u()
            if (r2 == 0) goto L8ec
            com.github.catvod.spider.merge.FM.K.c r2 = r13.n
            java.util.Iterator r2 = r2.iterator()
        L8d0:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L8ec
            java.lang.Object r4 = r2.next()
            com.github.catvod.spider.merge.FM.K.a r4 = (com.github.catvod.spider.merge.FM.K.a) r4
            java.lang.String r5 = r4.a()
            java.lang.String[] r6 = com.github.catvod.spider.merge.FM.L.A.n
            boolean r5 = com.github.catvod.spider.merge.FM.J.b.c(r5, r6)
            if (r5 != 0) goto L8d0
            r1.v(r4)
            goto L8d0
        L8ec:
            java.lang.String r2 = "name"
            r1.w(r2, r0)
            r12.i(r1)
            java.lang.String r0 = "label"
            r12.h(r0)
            r12.j(r3)
            r12.h(r11)
            goto Lc40
        L901:
            r0 = r25
            r13 = r28
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto L90e
            r12.h(r0)
        L90e:
            r12.J(r13)
            com.github.catvod.spider.merge.FM.L.T r0 = r12.c
            com.github.catvod.spider.merge.FM.L.g1 r1 = com.github.catvod.spider.merge.FM.L.j1.g
            r0.v(r1)
            goto Lc40
        L91a:
            r0 = r25
            r13 = r28
            com.github.catvod.spider.merge.FM.K.h r1 = r12.d
            int r1 = r1.E0()
            r2 = 2
            if (r1 == r2) goto L930
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto L930
            r12.h(r0)
        L930:
            r12.J(r13)
            r0 = 0
            r12.u(r0)
            com.github.catvod.spider.merge.FM.L.z r0 = com.github.catvod.spider.merge.FM.L.B.i
            goto Lc0d
        L93b:
            r13 = r28
            r44.j0()
            com.github.catvod.spider.merge.FM.K.m r0 = r12.M(r13)
            java.lang.String r1 = "type"
            java.lang.String r0 = r0.c(r1)
            java.lang.String r1 = "hidden"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto Lc40
            goto Lc49
        L954:
            r13 = r28
            com.github.catvod.spider.merge.FM.K.m r0 = r12.A(r9)
            if (r0 != 0) goto L965
            r13.v(r8)
            boolean r4 = r12.g(r13)
            goto Lcfb
        L965:
            goto Lcf6
        L967:
            r13 = r28
            r44.j0()
            r0 = 0
            boolean r0 = r12.E(r7, r0)
            if (r0 == 0) goto Lba6
            r12.t(r10)
            r12.h(r7)
            goto Lba3
        L97b:
            r13 = r28
            r12.t(r10)
            r1 = r16
            boolean r0 = r12.Y(r1)
            if (r0 == 0) goto L98a
            goto Lca2
        L98a:
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r0 = r12.e
            int r0 = r0.size()
            if (r0 <= 0) goto Lc40
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r0 = r12.e
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.github.catvod.spider.merge.FM.K.m r0 = (com.github.catvod.spider.merge.FM.K.m) r0
            boolean r1 = r13.u()
            if (r1 == 0) goto Lc40
            com.github.catvod.spider.merge.FM.K.c r1 = r13.n
            java.util.Iterator r1 = r1.iterator()
        L9a7:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc40
            java.lang.Object r2 = r1.next()
            com.github.catvod.spider.merge.FM.K.a r2 = (com.github.catvod.spider.merge.FM.K.a) r2
            java.lang.String r3 = r2.a()
            boolean r3 = r0.n(r3)
            if (r3 != 0) goto L9a7
            com.github.catvod.spider.merge.FM.K.c r3 = r0.d()
            r3.v(r2)
            goto L9a7
        L9c5:
            r1 = r16
            r0 = r25
            r13 = r28
            com.github.catvod.spider.merge.FM.K.p r2 = r44.z()
            if (r2 == 0) goto L9dc
            boolean r1 = r12.Y(r1)
            if (r1 != 0) goto L9dc
        L9d7:
            r12.t(r10)
            goto Lca2
        L9dc:
            boolean r0 = r12.D(r0)
            if (r0 == 0) goto L9e5
            r44.s()
        L9e5:
            r0 = 1
            r12.N(r13, r0, r0)
            goto Lc40
        L9eb:
            r1 = r16
            r13 = r28
            r0 = 1
            r12.t(r10)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r2 = r12.e
            int r3 = r2.size()
            if (r3 == r0) goto Lca2
            int r3 = r2.size()
            r4 = 2
            if (r3 <= r4) goto La12
            java.lang.Object r2 = r2.get(r0)
            com.github.catvod.spider.merge.FM.K.m r2 = (com.github.catvod.spider.merge.FM.K.m) r2
            java.lang.String r0 = r2.i0()
            boolean r0 = r0.equals(r15)
            if (r0 == 0) goto Lca2
        La12:
            boolean r0 = r12.Y(r1)
            if (r0 == 0) goto La1a
            goto Lca2
        La1a:
            r0 = 0
            r12.u(r0)
            boolean r0 = r13.u()
            if (r0 == 0) goto Lc40
            com.github.catvod.spider.merge.FM.K.m r0 = r12.A(r15)
            if (r0 == 0) goto Lc40
            com.github.catvod.spider.merge.FM.K.c r1 = r13.n
            java.util.Iterator r1 = r1.iterator()
        La30:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc40
            java.lang.Object r2 = r1.next()
            com.github.catvod.spider.merge.FM.K.a r2 = (com.github.catvod.spider.merge.FM.K.a) r2
            java.lang.String r3 = r2.a()
            boolean r3 = r0.n(r3)
            if (r3 != 0) goto La30
            com.github.catvod.spider.merge.FM.K.c r3 = r0.d()
            r3.v(r2)
            goto La30
        La4e:
            r0 = r25
            r13 = r28
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto La5b
            r12.h(r0)
        La5b:
            r44.j0()
            goto Lc27
        La60:
            r13 = r28
        La62:
            goto Lcf3
        La64:
            r0 = r25
            r13 = r28
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto La71
            r12.h(r0)
        La71:
            r12.J(r13)
            com.github.catvod.spider.merge.FM.L.a r0 = r12.b
            java.lang.String r1 = "\n"
            r0.C(r1)
            goto Lc49
        La7d:
            r13 = r28
            java.lang.String r0 = "ruby"
            r1 = 0
            boolean r1 = r12.E(r0, r1)
            if (r1 == 0) goto Lc40
            r1 = 0
            r12.x(r1)
            boolean r1 = r12.b(r0)
            if (r1 != 0) goto L965
            r12.t(r10)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r1 = r12.e
            int r1 = r1.size()
            r2 = -1
            int r1 = r1 + r2
        La9d:
            if (r1 < 0) goto L965
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r2 = r12.e
            java.lang.Object r2 = r2.get(r1)
            com.github.catvod.spider.merge.FM.K.m r2 = (com.github.catvod.spider.merge.FM.K.m) r2
            java.lang.String r2 = r2.i0()
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto Lab3
            goto L965
        Lab3:
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r2 = r12.e
            r2.remove(r1)
            int r1 = r1 + (-1)
            goto La9d
        Labb:
            r0 = r25
            r13 = r28
            r1 = 0
            r12.u(r1)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r1 = r12.e
            int r2 = r1.size()
            r3 = 1
            int r2 = r2 - r3
        Lacb:
            if (r2 <= 0) goto Laf7
            java.lang.Object r3 = r1.get(r2)
            com.github.catvod.spider.merge.FM.K.m r3 = (com.github.catvod.spider.merge.FM.K.m) r3
            java.lang.String r5 = r3.i0()
            boolean r5 = r5.equals(r4)
            if (r5 == 0) goto Lae1
            r12.h(r4)
            goto Laf7
        Lae1:
            boolean r5 = r12.T(r3)
            if (r5 == 0) goto Laf4
            java.lang.String r3 = r3.i0()
            java.lang.String[] r5 = com.github.catvod.spider.merge.FM.L.A.j
            boolean r3 = com.github.catvod.spider.merge.FM.J.b.c(r3, r5)
            if (r3 != 0) goto Laf4
            goto Laf7
        Laf4:
            int r2 = r2 + (-1)
            goto Lacb
        Laf7:
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto L965
            goto Lb81
        Laff:
            r0 = r25
            r13 = r28
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto Lc21
            r12.h(r0)
            goto Lc21
        Lb0e:
            r0 = r25
            r13 = r28
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto Lb1b
            r12.h(r0)
        Lb1b:
            com.github.catvod.spider.merge.FM.K.m r0 = r44.a()
            java.lang.String r0 = r0.i0()
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.L.A.i
            boolean r0 = com.github.catvod.spider.merge.FM.J.b.c(r0, r1)
            if (r0 == 0) goto L965
            r12.t(r10)
            r44.b0()
            goto L965
        Lb33:
            r0 = r25
            r13 = r28
            r1 = 0
            r12.u(r1)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r1 = r12.e
            int r2 = r1.size()
            r3 = 1
            int r2 = r2 - r3
            if (r2 < r14) goto Lb48
            int r4 = r2 + (-24)
            goto Lb49
        Lb48:
            r4 = 0
        Lb49:
            if (r2 < r4) goto Lb7b
            java.lang.Object r3 = r1.get(r2)
            com.github.catvod.spider.merge.FM.K.m r3 = (com.github.catvod.spider.merge.FM.K.m) r3
            java.lang.String r5 = r3.i0()
            java.lang.String[] r6 = com.github.catvod.spider.merge.FM.L.A.k
            boolean r5 = com.github.catvod.spider.merge.FM.J.b.c(r5, r6)
            if (r5 == 0) goto Lb65
            java.lang.String r1 = r3.i0()
            r12.h(r1)
            goto Lb7b
        Lb65:
            boolean r5 = r12.T(r3)
            if (r5 == 0) goto Lb78
            java.lang.String r3 = r3.i0()
            java.lang.String[] r5 = com.github.catvod.spider.merge.FM.L.A.j
            boolean r3 = com.github.catvod.spider.merge.FM.J.b.c(r3, r5)
            if (r3 != 0) goto Lb78
            goto Lb7b
        Lb78:
            int r2 = r2 + (-1)
            goto Lb49
        Lb7b:
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto L965
        Lb81:
            r12.h(r0)
            goto L965
        Lb86:
            r13 = r28
            com.github.catvod.spider.merge.FM.K.m r0 = r12.y(r2)
            if (r0 == 0) goto Lba3
            r12.t(r10)
            r12.h(r2)
            com.github.catvod.spider.merge.FM.K.m r0 = r12.A(r2)
            if (r0 == 0) goto Lba3
            r12.k0(r0)
            r12.l0(r0)
            goto Lba3
        Lba1:
            r13 = r28
        Lba3:
            r44.j0()
        Lba6:
            com.github.catvod.spider.merge.FM.K.m r0 = r12.J(r13)
            r12.g0(r0)
            goto Lc40
        Lbaf:
            r13 = r28
            r44.j0()
            r12.J(r13)
            r0 = 0
            r12.u(r0)
            boolean r0 = r13.m
            if (r0 == 0) goto Lbc1
            goto Lc40
        Lbc1:
            com.github.catvod.spider.merge.FM.L.B r0 = r44.s0()
            com.github.catvod.spider.merge.FM.L.z r1 = com.github.catvod.spider.merge.FM.L.B.i
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lbf1
            com.github.catvod.spider.merge.FM.L.d r1 = com.github.catvod.spider.merge.FM.L.B.k
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lbf1
            com.github.catvod.spider.merge.FM.L.f r1 = com.github.catvod.spider.merge.FM.L.B.m
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lbf1
            com.github.catvod.spider.merge.FM.L.g r1 = com.github.catvod.spider.merge.FM.L.B.n
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto Lbf1
            com.github.catvod.spider.merge.FM.L.h r1 = com.github.catvod.spider.merge.FM.L.B.o
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lbee
            goto Lbf1
        Lbee:
            com.github.catvod.spider.merge.FM.L.i r0 = com.github.catvod.spider.merge.FM.L.B.p
            goto Lc0d
        Lbf1:
            com.github.catvod.spider.merge.FM.L.j r0 = com.github.catvod.spider.merge.FM.L.B.q
            goto Lc0d
        Lbf4:
            r13 = r28
            r12.J(r13)
            boolean r0 = r13.m
            if (r0 != 0) goto Lc40
            com.github.catvod.spider.merge.FM.L.T r0 = r12.c
            com.github.catvod.spider.merge.FM.L.A0 r1 = com.github.catvod.spider.merge.FM.L.j1.c
            r0.v(r1)
            r44.U()
            r0 = 0
            r12.u(r0)
            com.github.catvod.spider.merge.FM.L.y r0 = com.github.catvod.spider.merge.FM.L.B.h
        Lc0d:
            goto Lc9e
        Lc0f:
            r13 = r28
            boolean r0 = r12.b(r5)
            if (r0 == 0) goto La62
            r12.h(r5)
            goto La62
        Lc1c:
            r13 = r28
            r44.j0()
        Lc21:
            r12.M(r13)
            goto Lc49
        Lc25:
            r13 = r28
        Lc27:
            r0 = 0
            r12.u(r0)
        Lc2b:
            com.github.catvod.spider.merge.FM.L.B.b(r13, r12)
            goto Lc40
        Lc2f:
            r13 = r28
            boolean r0 = r12.D(r6)
            if (r0 == 0) goto Lc43
            r12.t(r10)
            r12.h(r6)
            r12.g(r13)
        Lc40:
            r4 = 1
            goto Lcfb
        Lc43:
            r44.j0()
            r12.J(r13)
        Lc49:
            r0 = 0
        Lc4a:
            r12.u(r0)
            goto Lc40
        Lc4e:
            r13 = r28
            r12.t(r10)
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r0 = r12.e
            int r1 = r0.size()
            r2 = 1
            if (r1 == r2) goto Lca2
            int r1 = r0.size()
            r3 = 2
            if (r1 <= r3) goto Lc74
            java.lang.Object r1 = r0.get(r2)
            com.github.catvod.spider.merge.FM.K.m r1 = (com.github.catvod.spider.merge.FM.K.m) r1
            java.lang.String r1 = r1.i0()
            boolean r1 = r1.equals(r15)
            if (r1 != 0) goto Lc74
            goto Lca2
        Lc74:
            boolean r1 = r44.v()
            if (r1 != 0) goto Lc7b
            goto Lca2
        Lc7b:
            java.lang.Object r1 = r0.get(r2)
            com.github.catvod.spider.merge.FM.K.m r1 = (com.github.catvod.spider.merge.FM.K.m) r1
            com.github.catvod.spider.merge.FM.K.m r3 = r1.k0()
            if (r3 == 0) goto Lc8a
            r1.B()
        Lc8a:
            int r1 = r0.size()
            if (r1 <= r2) goto Lc99
            int r1 = r0.size()
            int r1 = r1 - r2
            r0.remove(r1)
            goto Lc8a
        Lc99:
            r12.J(r13)
            com.github.catvod.spider.merge.FM.L.n r0 = com.github.catvod.spider.merge.FM.L.B.t
        Lc9e:
            r12.u0(r0)
            goto Lc40
        Lca2:
            r4 = 0
            goto Lcfb
        Lca4:
            java.lang.String[] r3 = com.github.catvod.spider.merge.FM.L.A.h
            boolean r3 = com.github.catvod.spider.merge.FM.J.b.c(r1, r3)
            if (r3 == 0) goto Lcb6
            boolean r1 = r12.D(r0)
            if (r1 == 0) goto Lcf6
            r12.h(r0)
            goto Lcf6
        Lcb6:
            java.lang.String[] r0 = com.github.catvod.spider.merge.FM.L.A.g
            boolean r0 = com.github.catvod.spider.merge.FM.J.b.c(r1, r0)
            if (r0 == 0) goto Lcc7
            com.github.catvod.spider.merge.FM.L.u r0 = com.github.catvod.spider.merge.FM.L.B.d
            r1 = r43
            boolean r4 = r12.f0(r1, r0)
            goto Lcfb
        Lcc7:
            r0 = r1
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.L.A.l
            boolean r1 = com.github.catvod.spider.merge.FM.J.b.c(r0, r1)
            if (r1 == 0) goto Lcdc
            r44.j0()
            r12.J(r13)
            r44.P()
            r0 = 0
            goto Lc4a
        Lcdc:
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.L.A.m
            boolean r1 = com.github.catvod.spider.merge.FM.J.b.c(r0, r1)
            if (r1 == 0) goto Lce9
            r12.M(r13)
            goto Lc40
        Lce9:
            java.lang.String[] r1 = com.github.catvod.spider.merge.FM.L.A.o
            boolean r0 = com.github.catvod.spider.merge.FM.J.b.c(r0, r1)
            if (r0 == 0) goto Lcf3
            goto L9d7
        Lcf3:
            r44.j0()
        Lcf6:
            r12.J(r13)
            goto Lc40
        Lcfb:
            return r4
        Lcfc:
            r10 = r0
            r12 = r2
            r12.t(r10)
            r0 = 0
            return r0
    }

    final boolean e(com.github.catvod.spider.merge.FM.L.Q r7, com.github.catvod.spider.merge.FM.L.C0109b r8) {
            r6 = this;
            r7.getClass()
            com.github.catvod.spider.merge.FM.L.M r7 = (com.github.catvod.spider.merge.FM.L.M) r7
            java.lang.String r7 = r7.e
            java.util.ArrayList<com.github.catvod.spider.merge.FM.K.m> r0 = r8.e
            com.github.catvod.spider.merge.FM.K.m r1 = r8.A(r7)
            r2 = 0
            if (r1 != 0) goto L14
            r8.t(r6)
            return r2
        L14:
            int r1 = r0.size()
            r3 = 1
            int r1 = r1 - r3
        L1a:
            if (r1 < 0) goto L49
            java.lang.Object r4 = r0.get(r1)
            com.github.catvod.spider.merge.FM.K.m r4 = (com.github.catvod.spider.merge.FM.K.m) r4
            java.lang.String r5 = r4.i0()
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L3c
            r8.w(r7)
            boolean r0 = r8.b(r7)
            if (r0 != 0) goto L38
            r8.t(r6)
        L38:
            r8.c0(r7)
            goto L49
        L3c:
            boolean r4 = r8.T(r4)
            if (r4 == 0) goto L46
            r8.t(r6)
            return r2
        L46:
            int r1 = r1 + (-1)
            goto L1a
        L49:
            return r3
    }
}
