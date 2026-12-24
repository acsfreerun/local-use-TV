package com.github.catvod.spider.merge.C0.d0;

/* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final enum C0057w extends com.github.catvod.spider.merge.C0.d0.A {
    C0057w() {
            r3 = this;
            java.lang.String r0 = "InBody"
            r1 = 6
            r2 = 0
            r3.<init>(r0, r1, r2)
            return
    }

    @Override // com.github.catvod.spider.merge.C0.d0.A
    final boolean d(com.github.catvod.spider.merge.C0.d0.O r17, com.github.catvod.spider.merge.C0.d0.C0016b r18) {
            r16 = this;
            r0 = r17
            int r2 = r0.a
            int r2 = com.github.catvod.spider.merge.C0.l.a.a(r2)
            if (r2 == 0) goto Lb8d
            r3 = 5
            r4 = 1
            if (r2 == r4) goto L45a
            r4 = 2
            if (r2 == r4) goto L64
            r3 = 3
            if (r2 == r3) goto L5a
            r3 = 4
            if (r2 == r3) goto L19
        L17:
            r2 = 1
        L18:
            return r2
        L19:
            com.github.catvod.spider.merge.C0.d0.H r17 = (com.github.catvod.spider.merge.C0.d0.H) r17
            java.lang.String r2 = r17.j()
            java.lang.String r3 = com.github.catvod.spider.merge.C0.d0.A.c()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L32
            r0 = r18
            r1 = r16
            r0.n(r1)
            r2 = 0
            goto L18
        L32:
            boolean r2 = r18.p()
            if (r2 == 0) goto L49
            boolean r2 = com.github.catvod.spider.merge.C0.d0.A.a(r17)
            if (r2 == 0) goto L49
            r18.a0()
            r0 = r18
            r1 = r17
            r0.E(r1)
            goto L17
        L49:
            r18.a0()
            r0 = r18
            r1 = r17
            r0.E(r1)
            r2 = 0
            r0 = r18
            r0.o(r2)
            goto L17
        L5a:
            com.github.catvod.spider.merge.C0.d0.I r17 = (com.github.catvod.spider.merge.C0.d0.I) r17
            r0 = r18
            r1 = r17
            r0.F(r1)
            goto L17
        L64:
            r2 = r17
            com.github.catvod.spider.merge.C0.d0.L r2 = (com.github.catvod.spider.merge.C0.d0.L) r2
            java.lang.String r4 = r2.c
            r4.getClass()
            int r5 = r4.hashCode()
            switch(r5) {
                case 112: goto Lfe;
                case 3152: goto Lf3;
                case 3200: goto Le9;
                case 3216: goto Ldf;
                case 3453: goto Ld4;
                case 3029410: goto Lc9;
                case 3148996: goto Lbe;
                case 3213227: goto Lb3;
                case 3536714: goto La8;
                case 1869063452: goto L9d;
                default: goto L74;
            }
        L74:
            switch(r5) {
                case 3273: goto L141;
                case 3274: goto L137;
                case 3275: goto L12c;
                case 3276: goto L121;
                case 3277: goto L115;
                case 3278: goto L109;
                default: goto L77;
            }
        L77:
            r3 = -1
        L78:
            switch(r3) {
                case 0: goto L257;
                case 1: goto L247;
                case 2: goto L22a;
                case 3: goto L22a;
                case 4: goto L1da;
                case 5: goto L1da;
                case 6: goto L1da;
                case 7: goto L1da;
                case 8: goto L1da;
                case 9: goto L1da;
                case 10: goto L1b0;
                case 11: goto L19d;
                case 12: goto L164;
                case 13: goto L152;
                case 14: goto L14c;
                case 15: goto L14c;
                default: goto L7b;
            }
        L7b:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.s
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r4, r3)
            if (r3 == 0) goto L3fe
            java.lang.String r11 = r2.c
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r12 = r0.e
            r2 = 0
            r8 = r2
        L8b:
            r2 = 8
            if (r8 >= r2) goto L19a
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r13 = r0.r(r11)
            if (r13 != 0) goto L282
            boolean r2 = r16.e(r17, r18)
            goto L18
        L9d:
            java.lang.String r3 = "sarcasm"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 15
            goto L78
        La8:
            java.lang.String r3 = "span"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 14
            goto L78
        Lb3:
            java.lang.String r3 = "html"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 13
            goto L78
        Lbe:
            java.lang.String r3 = "form"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 12
            goto L78
        Lc9:
            java.lang.String r3 = "body"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 11
            goto L78
        Ld4:
            java.lang.String r3 = "li"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 10
            goto L78
        Ldf:
            java.lang.String r3 = "dt"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 3
            goto L78
        Le9:
            java.lang.String r3 = "dd"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 2
            goto L78
        Lf3:
            java.lang.String r3 = "br"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 1
            goto L78
        Lfe:
            java.lang.String r3 = "p"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 0
            goto L78
        L109:
            java.lang.String r3 = "h6"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 9
            goto L78
        L115:
            java.lang.String r3 = "h5"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 8
            goto L78
        L121:
            java.lang.String r3 = "h4"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 7
            goto L78
        L12c:
            java.lang.String r3 = "h3"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 6
            goto L78
        L137:
            java.lang.String r5 = "h2"
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L78
            goto L77
        L141:
            java.lang.String r3 = "h1"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L77
            r3 = 4
            goto L78
        L14c:
            boolean r2 = r16.e(r17, r18)
            goto L18
        L152:
            java.lang.String r3 = "body"
            r0 = r18
            boolean r3 = r0.d(r3)
            if (r3 == 0) goto L19a
        L15c:
            r0 = r18
            boolean r2 = r0.c(r2)
            goto L18
        L164:
            com.github.catvod.spider.merge.C0.c0.o r2 = r18.s()
            r18.f0()
            if (r2 == 0) goto L176
            r3 = 0
            r0 = r18
            boolean r3 = r0.x(r4, r3)
            if (r3 != 0) goto L180
        L176:
            r0 = r18
            r1 = r16
            r0.n(r1)
        L17d:
            r2 = 0
            goto L18
        L180:
            com.github.catvod.spider.merge.C0.c0.l r3 = r18.a()
            java.lang.String r3 = r3.d0()
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L195
            r0 = r18
            r1 = r16
            r0.n(r1)
        L195:
            r0 = r18
            r0.c0(r2)
        L19a:
            r2 = 1
            goto L18
        L19d:
            java.lang.String r2 = "body"
            r3 = 0
            r0 = r18
            boolean r2 = r0.x(r2, r3)
            if (r2 == 0) goto L176
            com.github.catvod.spider.merge.C0.d0.k r2 = com.github.catvod.spider.merge.C0.d0.A.t
            r0 = r18
            r0.j0(r2)
            goto L19a
        L1b0:
            java.lang.String[] r2 = com.github.catvod.spider.merge.C0.d0.C0016b.w
            r0 = r18
            boolean r2 = r0.x(r4, r2)
            if (r2 == 0) goto L176
            r0 = r18
            r0.q(r4)
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            java.lang.String r2 = r2.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1d4
        L1cd:
            r0 = r18
            r1 = r16
            r0.n(r1)
        L1d4:
            r0 = r18
            r0.V(r4)
            goto L19a
        L1da:
            java.lang.String[] r5 = com.github.catvod.spider.merge.C0.d0.C0063z.i
            r0 = r18
            boolean r2 = r0.y(r5)
            if (r2 == 0) goto L176
            r0 = r18
            r0.q(r4)
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            java.lang.String r2 = r2.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1fe
            r0 = r18
            r1 = r16
            r0.n(r1)
        L1fe:
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r2 = r0.e
            int r2 = r2.size()
            int r2 = r2 + (-1)
            r3 = r2
        L209:
            if (r3 < 0) goto L19a
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r2 = r0.e
            java.lang.Object r2 = r2.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r2 = (com.github.catvod.spider.merge.C0.c0.l) r2
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r4 = r0.e
            r4.remove(r3)
            java.lang.String r2 = r2.d0()
            boolean r2 = com.github.catvod.spider.merge.C0.b0.b.b(r2, r5)
            if (r2 != 0) goto L19a
            int r2 = r3 + (-1)
            r3 = r2
            goto L209
        L22a:
            r2 = 0
            r0 = r18
            boolean r2 = r0.x(r4, r2)
            if (r2 == 0) goto L176
            r0 = r18
            r0.q(r4)
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            java.lang.String r2 = r2.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1d4
            goto L1cd
        L247:
            r0 = r18
            r1 = r16
            r0.n(r1)
            java.lang.String r2 = "br"
            r0 = r18
            r0.f(r2)
            goto L17d
        L257:
            r0 = r18
            boolean r3 = r0.w(r4)
            if (r3 != 0) goto L26d
            r0 = r18
            r1 = r16
            r0.n(r1)
            r0 = r18
            r0.f(r4)
            goto L15c
        L26d:
            r0 = r18
            r0.q(r4)
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            java.lang.String r2 = r2.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1d4
            goto L1cd
        L282:
            r0 = r18
            boolean r2 = r0.S(r13)
            if (r2 != 0) goto L298
            r0 = r18
            r1 = r16
            r0.n(r1)
        L291:
            r0 = r18
            r0.b0(r13)
            goto L19a
        L298:
            java.lang.String r2 = r13.d0()
            r3 = 0
            r0 = r18
            boolean r2 = r0.x(r2, r3)
            if (r2 != 0) goto L2ae
            r0 = r18
            r1 = r16
            r0.n(r1)
            goto L17d
        L2ae:
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            if (r2 == r13) goto L2bb
            r0 = r18
            r1 = r16
            r0.n(r1)
        L2bb:
            int r7 = r12.size()
            r2 = 0
            r5 = 0
            r3 = 0
            r4 = -1
            r6 = r2
        L2c4:
            if (r6 >= r7) goto L2fd
            r2 = 64
            if (r6 >= r2) goto L2fd
            java.lang.Object r2 = r12.get(r6)
            com.github.catvod.spider.merge.C0.c0.l r2 = (com.github.catvod.spider.merge.C0.c0.l) r2
            if (r2 != r13) goto L2e6
            int r3 = r6 + (-1)
            java.lang.Object r3 = r12.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            r0 = r18
            int r2 = r0.W(r2)
            r4 = 1
            r5 = r4
        L2e2:
            int r6 = r6 + 1
            r4 = r2
            goto L2c4
        L2e6:
            if (r5 == 0) goto Lb9a
            r0 = r18
            boolean r9 = r0.O(r2)
            if (r9 == 0) goto Lb9a
            r9 = r2
        L2f1:
            if (r9 != 0) goto L2ff
            java.lang.String r2 = r13.d0()
            r0 = r18
            r0.V(r2)
            goto L291
        L2fd:
            r9 = 0
            goto L2f1
        L2ff:
            r6 = 0
            r5 = r9
            r2 = r9
            r10 = r6
        L303:
            r6 = 3
            if (r10 >= r6) goto L329
            r0 = r18
            boolean r6 = r0.S(r2)
            if (r6 == 0) goto L314
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r2 = r0.g(r2)
        L314:
            r0 = r18
            boolean r6 = r0.N(r2)
            if (r6 != 0) goto L327
            r0 = r18
            r0.c0(r2)
            r7 = r2
        L322:
            int r6 = r10 + 1
            r2 = r7
            r10 = r6
            goto L303
        L327:
            if (r2 != r13) goto L377
        L329:
            if (r3 == 0) goto L345
            java.lang.String r2 = r3.d0()
            java.lang.String[] r6 = com.github.catvod.spider.merge.C0.d0.C0063z.t
            boolean r2 = com.github.catvod.spider.merge.C0.b0.b.b(r2, r6)
            if (r2 == 0) goto L3bf
            com.github.catvod.spider.merge.C0.c0.l r2 = r5.f0()
            if (r2 == 0) goto L340
            r5.C()
        L340:
            r0 = r18
            r0.I(r5)
        L345:
            com.github.catvod.spider.merge.C0.d0.F r2 = r13.m0()
            r0 = r18
            java.lang.String r3 = r0.f
            com.github.catvod.spider.merge.C0.c0.l r5 = new com.github.catvod.spider.merge.C0.c0.l
            r6 = 0
            r5.<init>(r2, r3, r6)
            com.github.catvod.spider.merge.C0.c0.c r2 = r5.d()
            com.github.catvod.spider.merge.C0.c0.c r3 = r13.d()
            r2.e(r3)
            java.util.List r2 = r9.i()
            r3 = 0
            com.github.catvod.spider.merge.C0.c0.r[] r3 = new com.github.catvod.spider.merge.C0.c0.r[r3]
            java.lang.Object[] r2 = r2.toArray(r3)
            com.github.catvod.spider.merge.C0.c0.r[] r2 = (com.github.catvod.spider.merge.C0.c0.r[]) r2
            int r6 = r2.length
            r3 = 0
        L36d:
            if (r3 >= r6) goto L3cd
            r7 = r2[r3]
            r5.L(r7)
            int r3 = r3 + 1
            goto L36d
        L377:
            java.lang.String r6 = r2.t()
            com.github.catvod.spider.merge.C0.d0.D r7 = com.github.catvod.spider.merge.C0.d0.D.d
            com.github.catvod.spider.merge.C0.d0.F r7 = com.github.catvod.spider.merge.C0.d0.F.l(r6, r7)
            r0 = r18
            java.lang.String r14 = r0.f
            com.github.catvod.spider.merge.C0.c0.l r6 = new com.github.catvod.spider.merge.C0.c0.l
            r15 = 0
            r6.<init>(r7, r14, r15)
            r0 = r18
            r0.d0(r2, r6)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r7 = r0.e
            int r14 = r7.lastIndexOf(r2)
            r2 = -1
            if (r14 == r2) goto L3bd
            r2 = 1
        L39c:
            com.github.catvod.spider.merge.C0.N.a.f(r2)
            r7.set(r14, r6)
            if (r5 != r9) goto Lb97
            r0 = r18
            int r2 = r0.W(r6)
            int r2 = r2 + 1
        L3ac:
            com.github.catvod.spider.merge.C0.c0.l r4 = r5.f0()
            if (r4 == 0) goto L3b5
            r5.C()
        L3b5:
            r6.L(r5)
            r5 = r6
            r7 = r6
            r4 = r2
            goto L322
        L3bd:
            r2 = 0
            goto L39c
        L3bf:
            com.github.catvod.spider.merge.C0.c0.l r2 = r5.f0()
            if (r2 == 0) goto L3c8
            r5.C()
        L3c8:
            r3.L(r5)
            goto L345
        L3cd:
            r9.L(r5)
            r0 = r18
            r0.b0(r13)
            r0 = r18
            r0.Z(r5, r4)
            r0 = r18
            r0.c0(r13)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r2 = r0.e
            int r3 = r2.lastIndexOf(r9)
            r2 = -1
            if (r3 == r2) goto L3fc
            r2 = 1
        L3eb:
            com.github.catvod.spider.merge.C0.N.a.f(r2)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r2 = r0.e
            int r3 = r3 + 1
            r2.add(r3, r5)
            int r2 = r8 + 1
            r8 = r2
            goto L8b
        L3fc:
            r2 = 0
            goto L3eb
        L3fe:
            java.lang.String[] r2 = com.github.catvod.spider.merge.C0.d0.C0063z.r
            boolean r2 = com.github.catvod.spider.merge.C0.b0.b.b(r4, r2)
            if (r2 == 0) goto L41f
            r2 = 0
            r0 = r18
            boolean r2 = r0.x(r4, r2)
            if (r2 == 0) goto L176
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            java.lang.String r2 = r2.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L1d4
            goto L1cd
        L41f:
            java.lang.String[] r2 = com.github.catvod.spider.merge.C0.d0.C0063z.m
            boolean r2 = com.github.catvod.spider.merge.C0.b0.b.b(r4, r2)
            if (r2 == 0) goto L14c
            java.lang.String r2 = "name"
            r3 = 0
            r0 = r18
            boolean r2 = r0.x(r2, r3)
            if (r2 != 0) goto L19a
            r2 = 0
            r0 = r18
            boolean r2 = r0.x(r4, r2)
            if (r2 == 0) goto L176
            com.github.catvod.spider.merge.C0.c0.l r2 = r18.a()
            java.lang.String r2 = r2.d0()
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L450
            r0 = r18
            r1 = r16
            r0.n(r1)
        L450:
            r0 = r18
            r0.V(r4)
            r18.i()
            goto L19a
        L45a:
            com.github.catvod.spider.merge.C0.d0.y r3 = com.github.catvod.spider.merge.C0.d0.A.k
            r2 = r17
            com.github.catvod.spider.merge.C0.d0.M r2 = (com.github.catvod.spider.merge.C0.d0.M) r2
            java.lang.String r5 = r2.c
            r5.getClass()
            int r4 = r5.hashCode()
            switch(r4) {
                case -1644953643: goto L5d8;
                case -1377687758: goto L5cd;
                case -1191214428: goto L5c2;
                case -1010136971: goto L5b7;
                case -1003243718: goto L5ac;
                case -906021636: goto L5a1;
                case -80773204: goto L596;
                case 97: goto L58b;
                case 3200: goto L57f;
                case 3216: goto L573;
                case 3338: goto L567;
                case 3453: goto L55b;
                case 3646: goto L54f;
                case 3650: goto L543;
                case 111267: goto L537;
                case 114276: goto L52b;
                case 118811: goto L51f;
                case 3029410: goto L513;
                case 3148996: goto L507;
                case 3213227: goto L4fb;
                case 3344136: goto L4ef;
                case 3386833: goto L4e4;
                case 3536714: goto L4d9;
                case 100313435: goto L4ce;
                case 100358090: goto L4c3;
                case 110115790: goto L4b8;
                case 181975684: goto L4ad;
                case 1973234167: goto L4a2;
                case 2091304424: goto L497;
                case 2115613112: goto L48c;
                default: goto L46c;
            }
        L46c:
            switch(r4) {
                case 3273: goto L61f;
                case 3274: goto L613;
                case 3275: goto L607;
                case 3276: goto L5fb;
                case 3277: goto L5ef;
                case 3278: goto L5e3;
                default: goto L46f;
            }
        L46f:
            r4 = -1
        L470:
            switch(r4) {
                case 0: goto Labc;
                case 1: goto La93;
                case 2: goto L878;
                case 3: goto La77;
                case 4: goto La58;
                case 5: goto La18;
                case 6: goto La77;
                case 7: goto L9ea;
                case 8: goto L998;
                case 9: goto L998;
                case 10: goto L96b;
                case 11: goto L96b;
                case 12: goto L96b;
                case 13: goto L96b;
                case 14: goto L96b;
                case 15: goto L96b;
                case 16: goto L953;
                case 17: goto L8fd;
                case 18: goto L8a6;
                case 19: goto L8a6;
                case 20: goto L885;
                case 21: goto La8e;
                case 22: goto L864;
                case 23: goto L801;
                case 24: goto L7d9;
                case 25: goto L79d;
                case 26: goto La8e;
                case 27: goto L771;
                case 28: goto La8e;
                case 29: goto L75a;
                case 30: goto L73b;
                case 31: goto L70c;
                case 32: goto L885;
                case 33: goto L6eb;
                case 34: goto L62b;
                case 35: goto L87e;
                default: goto L473;
            }
        L473:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.n
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto Lb18
            r18.a0()
            r0 = r18
            r0.G(r2)
        L483:
            r2 = 0
            r0 = r18
            r0.o(r2)
        L489:
            r2 = 1
            goto L18
        L48c:
            java.lang.String r4 = "noembed"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 35
            goto L470
        L497:
            java.lang.String r4 = "isindex"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 34
            goto L470
        L4a2:
            java.lang.String r4 = "plaintext"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 33
            goto L470
        L4ad:
            java.lang.String r4 = "listing"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 32
            goto L470
        L4b8:
            java.lang.String r4 = "table"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 31
            goto L470
        L4c3:
            java.lang.String r4 = "input"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 30
            goto L470
        L4ce:
            java.lang.String r4 = "image"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 29
            goto L470
        L4d9:
            java.lang.String r4 = "span"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 28
            goto L470
        L4e4:
            java.lang.String r4 = "nobr"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 27
            goto L470
        L4ef:
            java.lang.String r4 = "math"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 26
            goto L470
        L4fb:
            java.lang.String r4 = "html"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 25
            goto L470
        L507:
            java.lang.String r4 = "form"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 24
            goto L470
        L513:
            java.lang.String r4 = "body"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 23
            goto L470
        L51f:
            java.lang.String r4 = "xmp"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 22
            goto L470
        L52b:
            java.lang.String r4 = "svg"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 21
            goto L470
        L537:
            java.lang.String r4 = "pre"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 20
            goto L470
        L543:
            java.lang.String r4 = "rt"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 19
            goto L470
        L54f:
            java.lang.String r4 = "rp"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 18
            goto L470
        L55b:
            java.lang.String r4 = "li"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 17
            goto L470
        L567:
            java.lang.String r4 = "hr"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 16
            goto L470
        L573:
            java.lang.String r4 = "dt"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 9
            goto L470
        L57f:
            java.lang.String r4 = "dd"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 8
            goto L470
        L58b:
            java.lang.String r4 = "a"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 7
            goto L470
        L596:
            java.lang.String r4 = "optgroup"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 6
            goto L470
        L5a1:
            java.lang.String r4 = "select"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 5
            goto L470
        L5ac:
            java.lang.String r4 = "textarea"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 4
            goto L470
        L5b7:
            java.lang.String r4 = "option"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 3
            goto L470
        L5c2:
            java.lang.String r4 = "iframe"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 2
            goto L470
        L5cd:
            java.lang.String r4 = "button"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 1
            goto L470
        L5d8:
            java.lang.String r4 = "frameset"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 0
            goto L470
        L5e3:
            java.lang.String r4 = "h6"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 15
            goto L470
        L5ef:
            java.lang.String r4 = "h5"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 14
            goto L470
        L5fb:
            java.lang.String r4 = "h4"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 13
            goto L470
        L607:
            java.lang.String r4 = "h3"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 12
            goto L470
        L613:
            java.lang.String r4 = "h2"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 11
            goto L470
        L61f:
            java.lang.String r4 = "h1"
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L46f
            r4 = 10
            goto L470
        L62b:
            r0 = r18
            r1 = r16
            r0.n(r1)
            com.github.catvod.spider.merge.C0.c0.o r3 = r18.s()
            if (r3 == 0) goto L63b
        L638:
            r2 = 0
            goto L18
        L63b:
            java.lang.String r3 = "form"
            r0 = r18
            r0.f(r3)
            com.github.catvod.spider.merge.C0.c0.c r3 = r2.j
            if (r3 == 0) goto L6c1
            java.lang.String r4 = "action"
            boolean r3 = r3.l(r4)
            if (r3 == 0) goto L6c1
            r3 = 1
        L64f:
            if (r3 == 0) goto L662
            com.github.catvod.spider.merge.C0.c0.o r3 = r18.s()
            com.github.catvod.spider.merge.C0.c0.c r4 = r2.j
            java.lang.String r5 = "action"
            java.lang.String r4 = r4.j(r5)
            java.lang.String r5 = "action"
            r3.b(r5, r4)
        L662:
            java.lang.String r3 = "hr"
            r0 = r18
            r0.f(r3)
            java.lang.String r3 = "label"
            r0 = r18
            r0.f(r3)
            com.github.catvod.spider.merge.C0.c0.c r3 = r2.j
            if (r3 == 0) goto L6c3
            java.lang.String r4 = "prompt"
            boolean r3 = r3.l(r4)
            if (r3 == 0) goto L6c3
            r3 = 1
        L67d:
            if (r3 == 0) goto L6c5
            com.github.catvod.spider.merge.C0.c0.c r3 = r2.j
            java.lang.String r4 = "prompt"
            java.lang.String r3 = r3.j(r4)
        L687:
            com.github.catvod.spider.merge.C0.d0.H r4 = new com.github.catvod.spider.merge.C0.d0.H
            r4.<init>()
            r4.i(r3)
            r0 = r18
            r0.c(r4)
            com.github.catvod.spider.merge.C0.c0.c r3 = new com.github.catvod.spider.merge.C0.c0.c
            r3.<init>()
            boolean r4 = r2.r()
            if (r4 == 0) goto L6c8
            com.github.catvod.spider.merge.C0.c0.c r2 = r2.j
            java.util.Iterator r4 = r2.iterator()
        L6a5:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L6c8
            java.lang.Object r2 = r4.next()
            com.github.catvod.spider.merge.C0.c0.a r2 = (com.github.catvod.spider.merge.C0.c0.a) r2
            java.lang.String r5 = r2.a()
            java.lang.String[] r6 = com.github.catvod.spider.merge.C0.d0.C0063z.p
            boolean r5 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r6)
            if (r5 != 0) goto L6a5
            r3.s(r2)
            goto L6a5
        L6c1:
            r3 = 0
            goto L64f
        L6c3:
            r3 = 0
            goto L67d
        L6c5:
            java.lang.String r3 = "This is a searchable index. Enter search keywords: "
            goto L687
        L6c8:
            java.lang.String r2 = "name"
            java.lang.String r4 = "isindex"
            r3.t(r2, r4)
            r0 = r18
            r0.e(r3)
            java.lang.String r2 = "label"
            r0 = r18
            r0.d(r2)
            java.lang.String r2 = "hr"
            r0 = r18
            r0.f(r2)
            java.lang.String r2 = "form"
            r0 = r18
            r0.d(r2)
            goto L489
        L6eb:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L6fc
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
        L6fc:
            r0 = r18
            r0.D(r2)
            r0 = r18
            com.github.catvod.spider.merge.C0.d0.Q r2 = r0.c
            com.github.catvod.spider.merge.C0.d0.e1 r3 = com.github.catvod.spider.merge.C0.d0.h1.i
            r2.u(r3)
            goto L489
        L70c:
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.h r4 = r0.d
            int r4 = r4.w0()
            r5 = 2
            if (r4 == r5) goto L728
            java.lang.String r4 = "p"
            r0 = r18
            boolean r4 = r0.w(r4)
            if (r4 == 0) goto L728
            java.lang.String r4 = "p"
            r0 = r18
            r0.d(r4)
        L728:
            r0 = r18
            r0.D(r2)
            r2 = 0
            r0 = r18
            r0.o(r2)
            r2 = r3
        L734:
            r0 = r18
            r0.j0(r2)
            goto L489
        L73b:
            r18.a0()
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r2 = r0.G(r2)
            java.lang.String r3 = "type"
            java.lang.String r2 = r2.c(r3)
            java.lang.String r3 = "hidden"
            boolean r2 = r2.equalsIgnoreCase(r3)
            if (r2 != 0) goto L489
        L752:
            r2 = 0
            r0 = r18
            r0.o(r2)
            goto L489
        L75a:
            java.lang.String r3 = "svg"
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r3 = r0.t(r3)
            if (r3 != 0) goto L8eb
            java.lang.String r3 = "img"
            r2.s(r3)
            r0 = r18
            boolean r2 = r0.c(r2)
            goto L18
        L771:
            r18.a0()
            java.lang.String r3 = "nobr"
            r4 = 0
            r0 = r18
            boolean r3 = r0.x(r3, r4)
            if (r3 == 0) goto L790
            r0 = r18
            r1 = r16
            r0.n(r1)
            java.lang.String r3 = "nobr"
            r0 = r18
            r0.d(r3)
        L78d:
            r18.a0()
        L790:
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r2 = r0.D(r2)
            r0 = r18
            r0.Y(r2)
            goto L489
        L79d:
            r0 = r18
            r1 = r16
            r0.n(r1)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r3 = r0.e
            r4 = 0
            java.lang.Object r3 = r3.get(r4)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            boolean r4 = r2.r()
            if (r4 == 0) goto L489
            com.github.catvod.spider.merge.C0.c0.c r2 = r2.j
            java.util.Iterator r4 = r2.iterator()
        L7bb:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L489
            java.lang.Object r2 = r4.next()
            com.github.catvod.spider.merge.C0.c0.a r2 = (com.github.catvod.spider.merge.C0.c0.a) r2
            java.lang.String r5 = r2.a()
            boolean r5 = r3.o(r5)
            if (r5 != 0) goto L7bb
            com.github.catvod.spider.merge.C0.c0.c r5 = r3.d()
            r5.s(r2)
            goto L7bb
        L7d9:
            com.github.catvod.spider.merge.C0.c0.o r3 = r18.s()
            if (r3 == 0) goto L7e8
        L7df:
            r0 = r18
            r1 = r16
            r0.n(r1)
            goto L638
        L7e8:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L7f9
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
        L7f9:
            r3 = 1
            r0 = r18
            r0.H(r2, r3)
            goto L489
        L801:
            r0 = r18
            r1 = r16
            r0.n(r1)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r4 = r0.e
            int r3 = r4.size()
            r5 = 1
            if (r3 == r5) goto L638
            int r3 = r4.size()
            r5 = 2
            if (r3 <= r5) goto L82d
            r3 = 1
            java.lang.Object r3 = r4.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            java.lang.String r3 = r3.d0()
            java.lang.String r5 = "body"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L638
        L82d:
            r3 = 0
            r0 = r18
            r0.o(r3)
            r3 = 1
            java.lang.Object r3 = r4.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            boolean r4 = r2.r()
            if (r4 == 0) goto L489
            com.github.catvod.spider.merge.C0.c0.c r2 = r2.j
            java.util.Iterator r4 = r2.iterator()
        L846:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L489
            java.lang.Object r2 = r4.next()
            com.github.catvod.spider.merge.C0.c0.a r2 = (com.github.catvod.spider.merge.C0.c0.a) r2
            java.lang.String r5 = r2.a()
            boolean r5 = r3.o(r5)
            if (r5 != 0) goto L846
            com.github.catvod.spider.merge.C0.c0.c r5 = r3.d()
            r5.s(r2)
            goto L846
        L864:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L875
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
        L875:
            r18.a0()
        L878:
            r3 = 0
            r0 = r18
            r0.o(r3)
        L87e:
            r0 = r18
            com.github.catvod.spider.merge.C0.d0.A.b(r2, r0)
            goto L489
        L885:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L896
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
        L896:
            r0 = r18
            r0.D(r2)
            r0 = r18
            com.github.catvod.spider.merge.C0.d0.a r2 = r0.b
            java.lang.String r3 = "\n"
            r2.w(r3)
            goto L752
        L8a6:
            java.lang.String r3 = "ruby"
            r4 = 0
            r0 = r18
            boolean r3 = r0.x(r3, r4)
            if (r3 == 0) goto L489
            com.github.catvod.spider.merge.C0.c0.l r3 = r18.a()
            java.lang.String r3 = r3.d0()
            java.lang.String r4 = "ruby"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L8eb
            r0 = r18
            r1 = r16
            r0.n(r1)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r3 = r0.e
            int r3 = r3.size()
            int r3 = r3 + (-1)
            r4 = r3
        L8d3:
            if (r4 < 0) goto L8eb
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r3 = r0.e
            java.lang.Object r3 = r3.get(r4)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            java.lang.String r3 = r3.d0()
            java.lang.String r5 = "ruby"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L8f2
        L8eb:
            r0 = r18
            r0.D(r2)
            goto L489
        L8f2:
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r3 = r0.e
            r3.remove(r4)
            int r3 = r4 + (-1)
            r4 = r3
            goto L8d3
        L8fd:
            r3 = 0
            r0 = r18
            r0.o(r3)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r5 = r0.e
            int r3 = r5.size()
            int r3 = r3 + (-1)
            r4 = r3
        L90e:
            if (r4 <= 0) goto L929
            java.lang.Object r3 = r5.get(r4)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            java.lang.String r6 = r3.d0()
            java.lang.String r7 = "li"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L93b
            java.lang.String r3 = "li"
            r0 = r18
            r0.d(r3)
        L929:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L8eb
        L933:
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
            goto L8eb
        L93b:
            r0 = r18
            boolean r6 = r0.O(r3)
            if (r6 == 0) goto L94f
            java.lang.String r3 = r3.d0()
            java.lang.String[] r6 = com.github.catvod.spider.merge.C0.d0.C0063z.j
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r3, r6)
            if (r3 == 0) goto L929
        L94f:
            int r3 = r4 + (-1)
            r4 = r3
            goto L90e
        L953:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L964
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
        L964:
            r0 = r18
            r0.G(r2)
            goto L752
        L96b:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L97c
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
        L97c:
            com.github.catvod.spider.merge.C0.c0.l r3 = r18.a()
            java.lang.String r3 = r3.d0()
            java.lang.String[] r4 = com.github.catvod.spider.merge.C0.d0.C0063z.i
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r3, r4)
            if (r3 == 0) goto L8eb
            r0 = r18
            r1 = r16
            r0.n(r1)
            r18.U()
            goto L8eb
        L998:
            r3 = 0
            r0 = r18
            r0.o(r3)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r5 = r0.e
            int r3 = r5.size()
            int r3 = r3 + (-1)
            r4 = r3
        L9a9:
            if (r4 <= 0) goto L9c6
            java.lang.Object r3 = r5.get(r4)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            java.lang.String r6 = r3.d0()
            java.lang.String[] r7 = com.github.catvod.spider.merge.C0.d0.C0063z.k
            boolean r6 = com.github.catvod.spider.merge.C0.b0.b.b(r6, r7)
            if (r6 == 0) goto L9d2
            java.lang.String r3 = r3.d0()
            r0 = r18
            r0.d(r3)
        L9c6:
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L8eb
            goto L933
        L9d2:
            r0 = r18
            boolean r6 = r0.O(r3)
            if (r6 == 0) goto L9e6
            java.lang.String r3 = r3.d0()
            java.lang.String[] r6 = com.github.catvod.spider.merge.C0.d0.C0063z.j
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r3, r6)
            if (r3 == 0) goto L9c6
        L9e6:
            int r3 = r4 + (-1)
            r4 = r3
            goto L9a9
        L9ea:
            java.lang.String r3 = "a"
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r3 = r0.r(r3)
            if (r3 == 0) goto L78d
            r0 = r18
            r1 = r16
            r0.n(r1)
            java.lang.String r3 = "a"
            r0 = r18
            r0.d(r3)
            java.lang.String r3 = "a"
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r3 = r0.t(r3)
            if (r3 == 0) goto L78d
            r0 = r18
            r0.b0(r3)
            r0 = r18
            r0.c0(r3)
            goto L78d
        La18:
            r18.a0()
            r0 = r18
            r0.D(r2)
            r2 = 0
            r0 = r18
            r0.o(r2)
            com.github.catvod.spider.merge.C0.d0.A r2 = r18.i0()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto La50
            com.github.catvod.spider.merge.C0.d0.d r3 = com.github.catvod.spider.merge.C0.d0.A.m
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto La50
            com.github.catvod.spider.merge.C0.d0.f r3 = com.github.catvod.spider.merge.C0.d0.A.o
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto La50
            com.github.catvod.spider.merge.C0.d0.g r3 = com.github.catvod.spider.merge.C0.d0.A.p
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto La50
            com.github.catvod.spider.merge.C0.d0.h r3 = com.github.catvod.spider.merge.C0.d0.A.q
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto La54
        La50:
            com.github.catvod.spider.merge.C0.d0.j r2 = com.github.catvod.spider.merge.C0.d0.A.s
            goto L734
        La54:
            com.github.catvod.spider.merge.C0.d0.i r2 = com.github.catvod.spider.merge.C0.d0.A.r
            goto L734
        La58:
            r0 = r18
            r0.D(r2)
            boolean r2 = r2.i
            if (r2 != 0) goto L489
            r0 = r18
            com.github.catvod.spider.merge.C0.d0.Q r2 = r0.c
            com.github.catvod.spider.merge.C0.d0.y0 r3 = com.github.catvod.spider.merge.C0.d0.h1.e
            r2.u(r3)
            r18.P()
            r2 = 0
            r0 = r18
            r0.o(r2)
            com.github.catvod.spider.merge.C0.d0.x r2 = com.github.catvod.spider.merge.C0.d0.A.j
            goto L734
        La77:
            com.github.catvod.spider.merge.C0.c0.l r3 = r18.a()
            java.lang.String r3 = r3.d0()
            java.lang.String r4 = "option"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto La8e
            java.lang.String r3 = "option"
            r0 = r18
            r0.d(r3)
        La8e:
            r18.a0()
            goto L8eb
        La93:
            java.lang.String r3 = "button"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto Lab2
            r0 = r18
            r1 = r16
            r0.n(r1)
            java.lang.String r3 = "button"
            r0 = r18
            r0.d(r3)
            r0 = r18
            r0.c(r2)
            goto L489
        Lab2:
            r18.a0()
            r0 = r18
            r0.D(r2)
            goto L752
        Labc:
            r0 = r18
            r1 = r16
            r0.n(r1)
            r0 = r18
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r4 = r0.e
            int r3 = r4.size()
            r5 = 1
            if (r3 == r5) goto L638
            int r3 = r4.size()
            r5 = 2
            if (r3 <= r5) goto Lae8
            r3 = 1
            java.lang.Object r3 = r4.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            java.lang.String r3 = r3.d0()
            java.lang.String r5 = "body"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L638
        Lae8:
            boolean r3 = r18.p()
            if (r3 == 0) goto L638
            r3 = 1
            java.lang.Object r3 = r4.get(r3)
            com.github.catvod.spider.merge.C0.c0.l r3 = (com.github.catvod.spider.merge.C0.c0.l) r3
            com.github.catvod.spider.merge.C0.c0.l r5 = r3.f0()
            if (r5 == 0) goto Lafe
            r3.C()
        Lafe:
            int r3 = r4.size()
            r5 = 1
            if (r3 <= r5) goto Lb0f
            int r3 = r4.size()
            int r3 = r3 + (-1)
            r4.remove(r3)
            goto Lafe
        Lb0f:
            r0 = r18
            r0.D(r2)
            com.github.catvod.spider.merge.C0.d0.l r2 = com.github.catvod.spider.merge.C0.d0.A.u
            goto L734
        Lb18:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.h
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto Lb33
            java.lang.String r3 = "p"
            r0 = r18
            boolean r3 = r0.w(r3)
            if (r3 == 0) goto L8eb
            java.lang.String r3 = "p"
            r0 = r18
            r0.d(r3)
            goto L8eb
        Lb33:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.g
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto Lb47
            com.github.catvod.spider.merge.C0.d0.t r2 = com.github.catvod.spider.merge.C0.d0.A.f
            r0 = r18
            r1 = r17
            boolean r2 = r0.X(r1, r2)
            goto L18
        Lb47:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.l
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto Lb5f
            r18.a0()
            r0 = r18
            com.github.catvod.spider.merge.C0.c0.l r2 = r0.D(r2)
            r0 = r18
            r0.Y(r2)
            goto L489
        Lb5f:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.m
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto Lb74
            r18.a0()
            r0 = r18
            r0.D(r2)
            r18.J()
            goto L483
        Lb74:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.o
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto Lb83
            r0 = r18
            r0.G(r2)
            goto L489
        Lb83:
            java.lang.String[] r3 = com.github.catvod.spider.merge.C0.d0.C0063z.q
            boolean r3 = com.github.catvod.spider.merge.C0.b0.b.b(r5, r3)
            if (r3 == 0) goto La8e
            goto L7df
        Lb8d:
            r0 = r18
            r1 = r16
            r0.n(r1)
            r2 = 0
            goto L18
        Lb97:
            r2 = r4
            goto L3ac
        Lb9a:
            r2 = r4
            goto L2e2
    }

    final boolean e(com.github.catvod.spider.merge.C0.d0.O r6, com.github.catvod.spider.merge.C0.d0.C0016b r7) {
            r5 = this;
            r6.getClass()
            com.github.catvod.spider.merge.C0.d0.L r6 = (com.github.catvod.spider.merge.C0.d0.L) r6
            java.lang.String r2 = r6.c
            java.util.ArrayList<com.github.catvod.spider.merge.C0.c0.l> r3 = r7.e
            int r0 = r3.size()
            int r0 = r0 + (-1)
            r1 = r0
        L10:
            if (r1 < 0) goto L39
            java.lang.Object r0 = r3.get(r1)
            com.github.catvod.spider.merge.C0.c0.l r0 = (com.github.catvod.spider.merge.C0.c0.l) r0
            java.lang.String r4 = r0.d0()
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L3b
            r7.q(r2)
            com.github.catvod.spider.merge.C0.c0.l r0 = r7.a()
            java.lang.String r0 = r0.d0()
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L36
            r7.n(r5)
        L36:
            r7.V(r2)
        L39:
            r0 = 1
        L3a:
            return r0
        L3b:
            boolean r0 = r7.O(r0)
            if (r0 == 0) goto L46
            r7.n(r5)
            r0 = 0
            goto L3a
        L46:
            int r0 = r1 + (-1)
            r1 = r0
            goto L10
    }
}
