            package com.github.catvod.spider.merge.FM.V;

            import com.base.model.proto.DramaDetailProto;
            import com.github.catvod.spider.merge.FM.C.h;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.M.C0160c;
            import com.github.catvod.spider.merge.FM.M.C0164g;
            import com.github.catvod.spider.merge.FM.M.C0175s;
            import com.github.catvod.spider.merge.FM.U.A;
            import com.github.catvod.spider.merge.FM.U.B;
            import com.github.catvod.spider.merge.FM.U.C;
            import com.github.catvod.spider.merge.FM.U.C0185c;
            import com.github.catvod.spider.merge.FM.U.C0186d;
            import com.github.catvod.spider.merge.FM.U.C0187e;
            import com.github.catvod.spider.merge.FM.U.E;
            import com.github.catvod.spider.merge.FM.U.i;
            import com.github.catvod.spider.merge.FM.U.j;
            import com.github.catvod.spider.merge.FM.U.k;
            import com.github.catvod.spider.merge.FM.U.l;
            import com.github.catvod.spider.merge.FM.U.m;
            import com.github.catvod.spider.merge.FM.U.n;
            import com.github.catvod.spider.merge.FM.U.o;
            import com.github.catvod.spider.merge.FM.U.p;
            import com.github.catvod.spider.merge.FM.U.q;
            import com.github.catvod.spider.merge.FM.U.r;
            import com.github.catvod.spider.merge.FM.U.s;
            import com.github.catvod.spider.merge.FM.U.t;
            import com.github.catvod.spider.merge.FM.U.u;
            import com.github.catvod.spider.merge.FM.U.v;
            import com.github.catvod.spider.merge.FM.U.w;
            import com.github.catvod.spider.merge.FM.U.x;
            import com.github.catvod.spider.merge.FM.U.y;
            import com.github.catvod.spider.merge.FM.U.z;
            import java.util.HashSet;
            import java.util.Iterator;
            import java.util.LinkedList;
            import java.util.List;
            import java.util.Stack;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class g extends com.github.catvod.spider.merge.FM.A.a implements E<f> {
                private Stack<e> a;
                private e b;

                public g(C0164g c0164g) {
                    com.github.catvod.spider.merge.FM.b0.c.d(g.class);
                    this.a = new Stack<>();
                    this.b = e.c(c0164g);
                    Stack<e> stack = this.a;
                    e eVarC = e.c(c0164g);
                    eVarC.j(this.b);
                    stack.push(eVarC);
                }

                private e G() {
                    return this.a.peek();
                }

                private void H(C0164g c0164g) {
                    this.a.peek().i(c0164g);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f A(l lVar) {
                    return (f) ((w) lVar.j(w.class)).b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f B(m mVar) {
                    return (f) ((mVar.m() == null || mVar.m().f()) ? (C0186d) mVar.j(C0186d.class) : mVar.m()).b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f C(j jVar) {
                    return (f) ((v) jVar.j(v.class)).b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f D(x xVar) {
                    f fVar;
                    List listK = xVar.k(C0187e.class);
                    if (listK.size() == 1) {
                        return (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    }
                    if (listK.size() != 2) {
                        StringBuilder sbB = P.b("error equalityExpr near:");
                        sbB.append(xVar.getText());
                        throw new com.github.catvod.spider.merge.FM.Z.e(sbB.toString());
                    }
                    f fVar2 = (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    f fVar3 = (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(1)).b(this);
                    switch (xVar.g.getType()) {
                        case 24:
                            fVar = new f(Boolean.valueOf(fVar2.compareTo(fVar3) < 0));
                            break;
                        case 25:
                            fVar = new f(Boolean.valueOf(fVar2.compareTo(fVar3) > 0));
                            break;
                        case 26:
                            fVar = new f(Boolean.valueOf(fVar2.compareTo(fVar3) <= 0));
                            break;
                        case 27:
                            fVar = new f(Boolean.valueOf(fVar2.compareTo(fVar3) >= 0));
                            break;
                        case 28:
                        case 29:
                        default:
                            StringBuilder sbB2 = P.b("unknown operator");
                            sbB2.append(xVar.g.getText());
                            throw new com.github.catvod.spider.merge.FM.Z.e(sbB2.toString());
                        case 30:
                            fVar = new f(Boolean.valueOf(fVar2.g().startsWith(fVar3.g())));
                            break;
                        case 31:
                            fVar = new f(Boolean.valueOf(fVar2.g().endsWith(fVar3.g())));
                            break;
                        case DramaDetailProto.DramaDetailBean.FAVORITE_FIELD_NUMBER /* 32 */:
                            fVar = new f(Boolean.valueOf(fVar2.g().contains(fVar3.g())));
                            break;
                        case 33:
                            fVar = new f(Boolean.valueOf(fVar2.g().matches(fVar3.g())));
                            break;
                        case 34:
                            fVar = new f(Boolean.valueOf(!fVar2.g().matches(fVar3.g())));
                            break;
                    }
                    return fVar;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f b(C0185c c0185c) {
                    if (!"..".equals(c0185c.getText())) {
                        return new f(G().a());
                    }
                    HashSet hashSet = new HashSet();
                    C0164g c0164g = new C0164g();
                    Iterator<com.github.catvod.spider.merge.FM.K.m> it = G().a().iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().k0());
                    }
                    c0164g.addAll(hashSet);
                    return new f(c0164g);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f c(C0187e c0187e) {
                    List listK = c0187e.k(o.class);
                    if (listK.size() == 1) {
                        return (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    }
                    Double dC = ((f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this)).c();
                    String text = null;
                    for (int i = 1; i < c0187e.d(); i++) {
                        com.github.catvod.spider.merge.FM.B.b bVarC = c0187e.c(i);
                        if (bVarC instanceof o) {
                            f fVar = (f) bVarC.b(this);
                            if ("+".equals(text)) {
                                dC = Double.valueOf(fVar.c().doubleValue() + dC.doubleValue());
                            } else {
                                if (!"-".equals(text)) {
                                    StringBuilder sbB = P.b("syntax error, ");
                                    sbB.append(c0187e.getText());
                                    throw new com.github.catvod.spider.merge.FM.Z.e(sbB.toString());
                                }
                                dC = Double.valueOf(dC.doubleValue() - fVar.c().doubleValue());
                            }
                        } else {
                            text = bVarC.getText();
                        }
                    }
                    return new f(dC);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f d(y yVar) {
                    f fVar = null;
                    for (int i = 0; i < yVar.d(); i++) {
                        com.github.catvod.spider.merge.FM.B.b bVarC = yVar.c(i);
                        if (bVarC instanceof z) {
                            fVar = (f) bVarC.b(this);
                            if (fVar.n()) {
                                H(fVar.d());
                            }
                        } else if ("//".equals(bVarC.getText())) {
                            G().h();
                        } else {
                            G().g();
                        }
                    }
                    return fVar;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f e(t tVar) {
                    com.github.catvod.spider.merge.FM.B.b bVarM;
                    if (tVar.m() == null || tVar.m().f()) {
                        com.github.catvod.spider.merge.FM.p023x.E e = tVar.g;
                        if (e == null) {
                            bVarM = (j) tVar.j(j.class);
                        } else {
                            if ("//".equals(e.getText())) {
                                G().h();
                            }
                            bVarM = (y) tVar.j(y.class);
                        }
                    } else {
                        bVarM = tVar.m();
                    }
                    return (f) bVarM.b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f h(com.github.catvod.spider.merge.FM.U.g gVar) {
                    if (gVar.l(7) != null) {
                        return com.github.catvod.spider.merge.FM.a0.a.c(gVar.l(7).getText()).a(G().a());
                    }
                    if (!"@".equals(gVar.getText())) {
                        return null;
                    }
                    f fVar = new f(null);
                    fVar.h();
                    return fVar;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f i(o oVar) {
                    if (oVar.m() == null || oVar.m().f()) {
                        return (f) ((A) oVar.j(A.class)).b(this);
                    }
                    f fVar = (f) ((A) oVar.j(A.class)).b(this);
                    f fVar2 = (f) oVar.m().b(this);
                    switch (oVar.g.getType()) {
                        case 17:
                            return new f(Double.valueOf(fVar2.c().doubleValue() * fVar.c().doubleValue()));
                        case 18:
                            return new f(Double.valueOf(fVar.c().doubleValue() / fVar2.c().doubleValue()));
                        case 19:
                            return new f(Double.valueOf(fVar.c().doubleValue() % fVar2.c().doubleValue()));
                        default:
                            StringBuilder sbB = P.b("syntax error, ");
                            sbB.append(oVar.getText());
                            throw new com.github.catvod.spider.merge.FM.Z.e(sbB.toString());
                    }
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f j(p pVar) {
                    f fVar = pVar.l(7) != null ? new f(pVar.l(7).getText()) : new f(pVar.l(41).getText());
                    fVar.j();
                    return fVar;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f k(n nVar) {
                    return (f) ((i) nVar.j(i.class)).b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f l(i iVar) {
                    return (f) ((s) iVar.j(s.class)).b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f m(q qVar) {
                    com.github.catvod.spider.merge.FM.B.b bVarM;
                    if ("*".equals(qVar.getText())) {
                        f fVar = new f("*");
                        fVar.j();
                        return fVar;
                    }
                    if (qVar.n() != null && !qVar.n().f()) {
                        bVarM = qVar.n();
                    } else {
                        if (qVar.m() == null || qVar.m().f()) {
                            return null;
                        }
                        bVarM = qVar.m();
                    }
                    return (f) bVarM.b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f n(v vVar) {
                    f fVar;
                    com.github.catvod.spider.merge.FM.B.b bVarN;
                    if (vVar.m() != null && !vVar.m().f()) {
                        bVarN = vVar.m();
                    } else {
                        if (vVar.n() == null || vVar.n().f()) {
                            if (vVar.l(39) != null) {
                                fVar = new f(vVar.l(39).getText());
                                fVar.j();
                            } else {
                                if (vVar.l(6) == null) {
                                    StringBuilder sbB = P.b("not support variableReference:");
                                    sbB.append(vVar.getText());
                                    throw new com.github.catvod.spider.merge.FM.Z.e(sbB.toString());
                                }
                                String text = vVar.l(6).getText();
                                fVar = new f(text == null ? null : Double.valueOf(text));
                            }
                            return fVar;
                        }
                        bVarN = vVar.n();
                    }
                    return (f) bVarN.b(this);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f o(u uVar) {
                    long j;
                    C0164g c0164g = new C0164g();
                    for (com.github.catvod.spider.merge.FM.K.m mVar : G().a()) {
                        Stack<e> stack = this.a;
                        e eVarB = e.b(mVar);
                        eVarB.j(G());
                        stack.push(eVarB);
                        f fVar = (f) ((i) uVar.j(i.class)).b(this);
                        this.a.pop();
                        if (fVar.q()) {
                            long jLongValue = fVar.f().longValue();
                            if (jLongValue < 0) {
                                String strT0 = mVar.t0();
                                if (strT0 == "JX_TEXT" || (strT0 != null && strT0.equals("JX_TEXT"))) {
                                    String strC = mVar.c("EL_SAME_TAG_ALL_NUM");
                                    jLongValue = ((long) (h.b(strC) ? -1 : Integer.parseInt(strC))) + jLongValue + 1;
                                    j = 0;
                                } else {
                                    e eVarG = G();
                                    C0164g c0164g2 = new C0164g();
                                    com.github.catvod.spider.merge.FM.K.m mVarK0 = mVar.k0();
                                    String strT1 = mVar.t0();
                                    mVarK0.getClass();
                                    com.github.catvod.spider.merge.FM.I.c.e(strT1);
                                    for (com.github.catvod.spider.merge.FM.K.m mVar2 : C0160c.a(new C0175s(com.github.catvod.spider.merge.FM.A.l.e(strT1), 1), mVarK0)) {
                                        if (eVarG.a().contains(mVar2)) {
                                            c0164g2.add(mVar2);
                                        }
                                    }
                                    jLongValue = ((long) c0164g2.size()) + jLongValue + 1;
                                    j = 0;
                                }
                                if (jLongValue < j) {
                                    jLongValue = 1;
                                }
                            }
                            String strT2 = mVar.t0();
                            if (strT2 == "JX_TEXT" || (strT2 != null && strT2.equals("JX_TEXT"))) {
                                String strC2 = mVar.c("EL_SAME_TAG_INDEX");
                                if (jLongValue == (h.b(strC2) ? -1 : Integer.parseInt(strC2))) {
                                    c0164g.add(mVar);
                                }
                            } else if (jLongValue == com.github.catvod.spider.merge.FM.A.p.b(mVar, G())) {
                                c0164g.add(mVar);
                            }
                        } else if (fVar.l()) {
                            if (fVar.a().booleanValue()) {
                                c0164g.add(mVar);
                            }
                        } else if (fVar.r()) {
                            if (h.d(fVar.g())) {
                                c0164g.add(mVar);
                            }
                        } else if (!fVar.n()) {
                            if (!fVar.p()) {
                                throw new com.github.catvod.spider.merge.FM.Z.e("unknown expr val:" + fVar);
                            }
                            if (fVar.e().size() > 0) {
                                c0164g.add(mVar);
                            }
                        } else if (fVar.d().size() > 0) {
                            c0164g.add(mVar);
                        }
                    }
                    return new f(c0164g);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f p(com.github.catvod.spider.merge.FM.U.f fVar) {
                    List listK = fVar.k(com.github.catvod.spider.merge.FM.U.h.class);
                    if (listK.size() <= 1) {
                        return (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    }
                    Boolean boolA = ((f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this)).a();
                    for (int i = 1; i < listK.size(); i++) {
                        boolA = Boolean.valueOf(boolA.booleanValue() & ((f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(i)).b(this)).a().booleanValue());
                    }
                    return new f(boolA);
                }

                /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
                /* JADX WARN: Code duplicated, block: B:89:0x0212 A[LOOP:6: B:87:0x020c->B:89:0x0212, LOOP_END] */
                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f q(z zVar) {
                    boolean z;
                    f fVar;
                    Iterator<u> it;
                    C0164g c0164gD;
                    f fVar2;
                    if (zVar.m() != null && !zVar.m().f()) {
                        return (f) zVar.m().b(this);
                    }
                    boolean z2 = false;
                    if (zVar.n() == null || zVar.n().f() || (fVar2 = (f) zVar.n().b(this)) == null) {
                        z = false;
                    } else {
                        if (fVar2.n()) {
                            H(fVar2.d());
                        } else if (fVar2.k()) {
                            z = true;
                            z2 = true;
                        }
                        z = true;
                    }
                    if (zVar.o() == null || zVar.o().f()) {
                        if (zVar.p() != null && zVar.p().size() > 0) {
                            it = zVar.p().iterator();
                            while (it.hasNext()) {
                                H(((f) it.next().b(this)).d());
                            }
                        }
                        fVar = new f(G().a());
                    } else {
                        f fVar3 = (f) zVar.o().b(this);
                        if (z2) {
                            C0164g c0164gA = G().a();
                            String strG = fVar3.g();
                            if (G().f()) {
                                if (c0164gA.size() == 1) {
                                    C0164g c0164gO0 = G().k().o0("[" + strG + "]");
                                    LinkedList linkedList = new LinkedList();
                                    Iterator<com.github.catvod.spider.merge.FM.K.m> it2 = c0164gO0.iterator();
                                    while (it2.hasNext()) {
                                        linkedList.add(it2.next().c(strG));
                                    }
                                    return new f(linkedList);
                                }
                                C0164g c0164g = new C0164g();
                                Iterator<com.github.catvod.spider.merge.FM.K.m> it3 = c0164gA.iterator();
                                while (it3.hasNext()) {
                                    c0164g.addAll(it3.next().o0("[" + strG + "]"));
                                }
                                LinkedList linkedList2 = new LinkedList();
                                Iterator<com.github.catvod.spider.merge.FM.K.m> it4 = c0164g.iterator();
                                while (it4.hasNext()) {
                                    linkedList2.add(it4.next().c(strG));
                                }
                                fVar = new f(linkedList2);
                            } else {
                                if (c0164gA.size() != 1) {
                                    LinkedList linkedList3 = new LinkedList();
                                    Iterator<com.github.catvod.spider.merge.FM.K.m> it5 = c0164gA.iterator();
                                    while (it5.hasNext()) {
                                        linkedList3.add(it5.next().c(strG));
                                    }
                                    return new f(linkedList3);
                                }
                                fVar = new f(G().k().c(strG));
                            }
                        } else {
                            if (fVar3.o()) {
                                String strG2 = fVar3.g();
                                C0164g c0164gA2 = G().a();
                                if (G().f()) {
                                    c0164gD = c0164gA2.h(strG2);
                                } else {
                                    C0164g c0164g2 = new C0164g();
                                    for (com.github.catvod.spider.merge.FM.K.m mVar : G().a()) {
                                        if (!z) {
                                            for (com.github.catvod.spider.merge.FM.K.m mVar2 : mVar.V()) {
                                                if (mVar2.s().equals(strG2) || "*".equals(strG2)) {
                                                    c0164g2.add(mVar2);
                                                }
                                            }
                                        } else if (mVar.s().equals(strG2) || "*".equals(strG2)) {
                                            c0164g2.add(mVar);
                                        }
                                    }
                                    H(c0164g2);
                                }
                                if (zVar.p() != null) {
                                    it = zVar.p().iterator();
                                    while (it.hasNext()) {
                                        H(((f) it.next().b(this)).d());
                                    }
                                }
                                fVar = new f(G().a());
                            } else {
                                if (!fVar3.n()) {
                                    return fVar3;
                                }
                                c0164gD = fVar3.d();
                            }
                            H(c0164gD);
                            if (zVar.p() != null) {
                                it = zVar.p().iterator();
                                while (it.hasNext()) {
                                    H(((f) it.next().b(this)).d());
                                }
                            }
                            fVar = new f(G().a());
                        }
                    }
                    return fVar;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f r(s sVar) {
                    List listK = sVar.k(com.github.catvod.spider.merge.FM.U.f.class);
                    if (listK.size() <= 1) {
                        return (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    }
                    Boolean boolA = ((f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this)).a();
                    for (int i = 1; i < listK.size(); i++) {
                        boolA = Boolean.valueOf(boolA.booleanValue() | ((f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(i)).b(this)).a().booleanValue());
                    }
                    return new f(boolA);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f s(C0186d c0186d) {
                    Stack<e> stack = this.a;
                    e eVarC = e.c(this.b.a());
                    eVarC.j(G());
                    stack.push(eVarC);
                    String text = c0186d.g.getText();
                    if (text == "//" || (text != null && text.equals("//"))) {
                        G().h();
                    }
                    f fVar = (f) ((y) c0186d.j(y.class)).b(this);
                    this.a.pop();
                    return fVar;
                }

                /* JADX WARN: Type inference failed for: r1v1, types: [com.github.catvod.spider.merge.FM.V.f, java.lang.Object] */
                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f t(C c) {
                    return g(c);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f u(k kVar) {
                    LinkedList linkedList = new LinkedList();
                    f fVar = (f) ((l) kVar.j(l.class)).b(this);
                    for (i iVar : kVar.k(i.class)) {
                        this.a.push(e.d(G()));
                        linkedList.add(iVar.b(this));
                        this.a.pop();
                    }
                    return com.github.catvod.spider.merge.FM.a0.a.a(fVar.g()).a(G(), linkedList);
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f v(B b) {
                    f fVar;
                    com.github.catvod.spider.merge.FM.K.m mVar;
                    if (b.m() == null && !b.m().f()) {
                        return (f) ((B) b.j(B.class)).b(this);
                    }
                    f fVar2 = (f) b.m().b(this);
                    if (b.g != null) {
                        this.a.push(e.d(G().e()));
                        f fVar3 = (f) ((B) b.j(B.class)).b(this);
                        this.a.pop();
                        if (!fVar2.n()) {
                            if (fVar2.r()) {
                                if (fVar3.n()) {
                                    mVar = new com.github.catvod.spider.merge.FM.K.m("V");
                                    mVar.P(fVar2.g());
                                    fVar3.d().add(mVar);
                                    return fVar3;
                                }
                                fVar = new f(fVar2.g() + fVar3.g());
                                return fVar;
                            }
                            if (fVar2.l()) {
                                if (fVar3.l()) {
                                    fVar = new f(Boolean.valueOf(fVar3.a().booleanValue() | fVar2.a().booleanValue()));
                                } else {
                                    if (fVar3.n()) {
                                        mVar = new com.github.catvod.spider.merge.FM.K.m("V");
                                        mVar.P(fVar2.g());
                                        fVar3.d().add(mVar);
                                        return fVar3;
                                    }
                                    if (!fVar3.r()) {
                                        StringBuilder sbB = P.b("can not merge val1=");
                                        sbB.append(fVar2.a());
                                        sbB.append(",val2=");
                                        sbB.append(fVar3.g());
                                        throw new com.github.catvod.spider.merge.FM.Z.d(sbB.toString());
                                    }
                                    fVar = new f(fVar2.a() + fVar3.g());
                                }
                                return fVar;
                            }
                            if (!fVar2.q()) {
                                LinkedList linkedList = new LinkedList();
                                if (h.d(fVar2.g())) {
                                    linkedList.add(fVar2.g());
                                }
                                if (h.d(fVar3.g())) {
                                    linkedList.add(fVar3.g());
                                }
                                fVar = new f(h.e(linkedList, ","));
                            } else {
                                if (!fVar3.r()) {
                                    if (fVar3.n()) {
                                        mVar = new com.github.catvod.spider.merge.FM.K.m("V");
                                        mVar.P(fVar2.g());
                                        fVar3.d().add(mVar);
                                        return fVar3;
                                    }
                                    StringBuilder sbB2 = P.b("can not merge val1=");
                                    sbB2.append(fVar2.c());
                                    sbB2.append(",val2=");
                                    sbB2.append(fVar3.g());
                                    throw new com.github.catvod.spider.merge.FM.Z.d(sbB2.toString());
                                }
                                fVar = new f(fVar2.c() + fVar3.g());
                            }
                            return fVar;
                        }
                        if (fVar3.n()) {
                            fVar2.d().addAll(fVar3.d());
                        } else {
                            com.github.catvod.spider.merge.FM.K.m mVar2 = new com.github.catvod.spider.merge.FM.K.m("V");
                            mVar2.P(fVar3.g());
                            fVar2.d().add(mVar2);
                        }
                    }
                    return fVar2;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f w(A a) {
                    f fVar = (f) ((B) a.j(B.class)).b(this);
                    return a.g == null ? fVar : new f(Double.valueOf(-fVar.c().doubleValue()));
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f x(w wVar) {
                    List listK = wVar.k(p.class);
                    if (listK == null) {
                        return null;
                    }
                    if (listK.size() <= 1) {
                        return (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    }
                    LinkedList linkedList = new LinkedList();
                    Iterator it = listK.iterator();
                    while (it.hasNext()) {
                        f fVar = (f) ((p) it.next()).b(this);
                        if (fVar != null) {
                            linkedList.add(fVar.g());
                        }
                    }
                    return new f(h.e(linkedList, ":"));
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f y(com.github.catvod.spider.merge.FM.U.h hVar) {
                    f fVar;
                    List listK = hVar.k(x.class);
                    boolean z = true;
                    boolean z2 = false;
                    if (listK.size() == 1) {
                        return (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    }
                    if (listK.size() != 2) {
                        StringBuilder sbB = P.b("error equalityExpr near:");
                        sbB.append(hVar.getText());
                        throw new com.github.catvod.spider.merge.FM.Z.e(sbB.toString());
                    }
                    f fVar2 = (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(0)).b(this);
                    f fVar3 = (f) ((com.github.catvod.spider.merge.FM.B.b) listK.get(1)).b(this);
                    if ("=".equals(hVar.g.getText())) {
                        if (fVar2.s().equals(fVar3.s())) {
                            if (fVar2 != fVar3 && !fVar2.equals(fVar3)) {
                                z = false;
                            }
                            fVar = new f(Boolean.valueOf(z));
                        } else {
                            String strG = fVar2.g();
                            String strG2 = fVar3.g();
                            if (strG != strG2 && (strG == null || !strG.equals(strG2))) {
                                z = false;
                            }
                            fVar = new f(Boolean.valueOf(z));
                        }
                    } else if (fVar2.s().equals(fVar3.s())) {
                        fVar = new f(Boolean.valueOf(!(fVar2 == fVar3 || fVar2.equals(fVar3))));
                    } else {
                        String strG3 = fVar2.g();
                        String strG4 = fVar3.g();
                        if (strG3 == strG4 || (strG3 != null && strG3.equals(strG4))) {
                            z2 = true;
                        }
                        fVar = new f(Boolean.valueOf(!z2));
                    }
                    return fVar;
                }

                @Override // com.github.catvod.spider.merge.FM.U.E
                public final f z(r rVar) {
                    if (((q) rVar.j(q.class)) != null) {
                        return (f) ((q) rVar.j(q.class)).b(this);
                    }
                    if (rVar.l(5) != null) {
                        return com.github.catvod.spider.merge.FM.a0.a.b(rVar.l(5).getText()).a(G());
                    }
                    return null;
                }
            }
