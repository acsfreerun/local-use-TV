            package com.github.catvod.spider.merge.C0.d0;

            import com.base.model.proto.DramaDetailProto;
            import java.util.ArrayList;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.w, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0057w extends A {
                C0057w() {
                    super("InBody", 6, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
                /* JADX WARN: Code duplicated, block: B:217:0x046f  */
                /* JADX WARN: Code duplicated, block: B:27:0x0077  */
                /* JADX WARN: Code duplicated, block: B:439:0x0933  */
                /* JADX WARN: Code restructure failed: missing block: B:529:0x0b89, code lost:
                
                    if (com.github.catvod.spider.merge.C0.b0.b.b(r5, com.github.catvod.spider.merge.C0.d0.C0063z.q) != false) goto L393;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x015a, code lost:
                
                    if (r18.d("body") != false) goto L88;
                 */
                /* JADX WARN: Failed to clean up code after switch over string restore
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v1 int, still in use, count: 1, list:
  (r4v1 int) from 0x0469: SWITCH (r4v1 int)
 case -1644953643: goto B:311:0x05d8
 case -1377687758: goto B:308:0x05cd
 case -1191214428: goto B:305:0x05c2
 case -1010136971: goto B:302:0x05b7
 case -1003243718: goto B:299:0x05ac
 case -906021636: goto B:296:0x05a1
 case -80773204: goto B:293:0x0596
 case 97: goto B:290:0x058b
 case 3200: goto B:287:0x057f
 case 3216: goto B:284:0x0573
 case 3338: goto B:281:0x0567
 case 3453: goto B:278:0x055b
 case 3646: goto B:275:0x054f
 case 3650: goto B:272:0x0543
 case 111267: goto B:269:0x0537
 case 114276: goto B:266:0x052b
 case 118811: goto B:263:0x051f
 case 3029410: goto B:260:0x0513
 case 3148996: goto B:257:0x0507
 case 3213227: goto B:254:0x04fb
 case 3344136: goto B:251:0x04ef
 case 3386833: goto B:248:0x04e4
 case 3536714: goto B:245:0x04d9
 case 100313435: goto B:242:0x04ce
 case 100358090: goto B:239:0x04c3
 case 110115790: goto B:236:0x04b8
 case 181975684: goto B:233:0x04ad
 case 1973234167: goto B:230:0x04a2
 case 2091304424: goto B:227:0x0497
 case 2115613112: goto B:224:0x048c
 default: goto B:216:0x046c A[RegionRef:SW:215]
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
                	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
                 */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r18v0, types: [com.github.catvod.spider.merge.C0.d0.b, com.github.catvod.spider.merge.C0.d0.i1] */
                /* JADX WARN: Type inference failed for: r2v111 */
                /* JADX WARN: Type inference failed for: r2v112, types: [com.github.catvod.spider.merge.C0.c0.l] */
                /* JADX WARN: Type inference failed for: r2v129, types: [com.github.catvod.spider.merge.C0.c0.l, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v138 */
                /* JADX WARN: Type inference failed for: r2v152 */
                /* JADX WARN: Type inference failed for: r2v153 */
                /* JADX WARN: Type inference failed for: r3v207 */
                /* JADX WARN: Type inference failed for: r3v208, types: [com.github.catvod.spider.merge.C0.c0.l] */
                /* JADX WARN: Type inference failed for: r3v218 */
                /* JADX WARN: Type inference failed for: r3v221, types: [com.github.catvod.spider.merge.C0.c0.l] */
                /* JADX WARN: Type inference failed for: r3v241 */
                /* JADX WARN: Type inference failed for: r5v27 */
                /* JADX WARN: Type inference failed for: r5v28, types: [com.github.catvod.spider.merge.C0.c0.l, com.github.catvod.spider.merge.C0.c0.r] */
                /* JADX WARN: Type inference failed for: r5v30 */
                /* JADX WARN: Type inference failed for: r5v31 */
                /* JADX WARN: Type inference failed for: r5v36 */
                /* JADX WARN: Type inference failed for: r6v20, types: [com.github.catvod.spider.merge.C0.c0.l, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r7v7 */
                /* JADX WARN: Type inference failed for: r7v8 */
                /* JADX WARN: Type inference failed for: r7v9 */
                @Override // com.github.catvod.spider.merge.C0.d0.A
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                final boolean d(O o, C0016b c0016b) {
                    byte b;
                    A a;
                    com.github.catvod.spider.merge.C0.c0.l lVarR;
                    com.github.catvod.spider.merge.C0.c0.l lVar;
                    ?? r7;
                    int iW;
                    int iA = com.github.catvod.spider.merge.C0.l.a.a(o.a);
                    if (iA == 0) {
                        c0016b.n(this);
                        return false;
                    }
                    byte b2 = 5;
                    if (iA == 1) {
                        C0061y c0061y = A.k;
                        M m = (M) o;
                        String str = m.c;
                        str.getClass();
                        switch (str.hashCode()) {
                            case -1644953643:
                                if (str.equals("frameset")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -1377687758:
                                if (str.equals("button")) {
                                    b = 1;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -1191214428:
                                if (str.equals("iframe")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -1010136971:
                                if (str.equals("option")) {
                                    b = 3;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -1003243718:
                                if (str.equals("textarea")) {
                                    b = 4;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -906021636:
                                if (str.equals("select")) {
                                    b = 5;
                                } else {
                                    b = -1;
                                }
                                break;
                            case -80773204:
                                if (str.equals("optgroup")) {
                                    b = 6;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 97:
                                if (str.equals("a")) {
                                    b = 7;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3200:
                                if (str.equals("dd")) {
                                    b = 8;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3216:
                                if (str.equals("dt")) {
                                    b = 9;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3338:
                                if (str.equals("hr")) {
                                    b = 16;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3453:
                                if (str.equals("li")) {
                                    b = 17;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3646:
                                if (str.equals("rp")) {
                                    b = 18;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3650:
                                if (str.equals("rt")) {
                                    b = 19;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 111267:
                                if (str.equals("pre")) {
                                    b = 20;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 114276:
                                if (str.equals("svg")) {
                                    b = 21;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 118811:
                                if (str.equals("xmp")) {
                                    b = 22;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3029410:
                                if (str.equals("body")) {
                                    b = 23;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3148996:
                                if (str.equals("form")) {
                                    b = 24;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3213227:
                                if (str.equals("html")) {
                                    b = 25;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3344136:
                                if (str.equals("math")) {
                                    b = 26;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3386833:
                                if (str.equals("nobr")) {
                                    b = 27;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 3536714:
                                if (str.equals("span")) {
                                    b = 28;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 100313435:
                                if (str.equals("image")) {
                                    b = 29;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 100358090:
                                if (str.equals("input")) {
                                    b = 30;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 110115790:
                                if (str.equals("table")) {
                                    b = 31;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 181975684:
                                if (str.equals("listing")) {
                                    b = 32;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 1973234167:
                                if (str.equals("plaintext")) {
                                    b = 33;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2091304424:
                                if (str.equals("isindex")) {
                                    b = 34;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2115613112:
                                if (str.equals("noembed")) {
                                    b = 35;
                                } else {
                                    b = -1;
                                }
                                break;
                            default:
                                switch (str) {
                                    case "h1":
                                        b = 10;
                                        break;
                                    case "h2":
                                        b = 11;
                                        break;
                                    case "h3":
                                        b = 12;
                                        break;
                                    case "h4":
                                        b = 13;
                                        break;
                                    case "h5":
                                        b = 14;
                                        break;
                                    case "h6":
                                        b = 15;
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                break;
                        }
                        switch (b) {
                            case 0:
                                c0016b.n(this);
                                ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList = c0016b.e;
                                if (arrayList.size() != 1 && ((arrayList.size() <= 2 || arrayList.get(1).d0().equals("body")) && c0016b.p())) {
                                    com.github.catvod.spider.merge.C0.c0.l lVar2 = arrayList.get(1);
                                    if (lVar2.f0() != null) {
                                        lVar2.C();
                                    }
                                    while (arrayList.size() > 1) {
                                        arrayList.remove(arrayList.size() - 1);
                                    }
                                    c0016b.D(m);
                                    a = A.u;
                                    c0016b.j0(a);
                                    return true;
                                }
                                return false;
                            case 1:
                                if (c0016b.w("button")) {
                                    c0016b.n(this);
                                    c0016b.d("button");
                                    c0016b.c(m);
                                } else {
                                    c0016b.a0();
                                    c0016b.D(m);
                                    c0016b.o(false);
                                }
                                return true;
                            case 2:
                                c0016b.o(false);
                                A.b(m, c0016b);
                                return true;
                            case 3:
                            case 6:
                                if (c0016b.a().d0().equals("option")) {
                                    c0016b.d("option");
                                }
                                c0016b.a0();
                                c0016b.D(m);
                                return true;
                            case 4:
                                c0016b.D(m);
                                if (!m.i) {
                                    c0016b.c.u(h1.e);
                                    c0016b.P();
                                    c0016b.o(false);
                                    a = A.j;
                                    c0016b.j0(a);
                                }
                                return true;
                            case 5:
                                c0016b.a0();
                                c0016b.D(m);
                                c0016b.o(false);
                                A aI0 = c0016b.i0();
                                a = (aI0.equals(c0061y) || aI0.equals(A.m) || aI0.equals(A.o) || aI0.equals(A.p) || aI0.equals(A.q)) ? A.s : A.r;
                                c0016b.j0(a);
                                return true;
                            case 7:
                                if (c0016b.r("a") != null) {
                                    c0016b.n(this);
                                    c0016b.d("a");
                                    com.github.catvod.spider.merge.C0.c0.l lVarT = c0016b.t("a");
                                    if (lVarT != null) {
                                        c0016b.b0(lVarT);
                                        c0016b.c0(lVarT);
                                    }
                                }
                                c0016b.a0();
                                c0016b.Y(c0016b.D(m));
                                return true;
                            case 8:
                            case 9:
                                c0016b.o(false);
                                ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList2 = c0016b.e;
                                for (int size = arrayList2.size() - 1; size > 0; size--) {
                                    com.github.catvod.spider.merge.C0.c0.l lVar3 = arrayList2.get(size);
                                    if (com.github.catvod.spider.merge.C0.b0.b.b(lVar3.d0(), C0063z.k)) {
                                        c0016b.d(lVar3.d0());
                                    } else if (!c0016b.O(lVar3) || com.github.catvod.spider.merge.C0.b0.b.b(lVar3.d0(), C0063z.j)) {
                                    }
                                    if (c0016b.w("p")) {
                                        c0016b.d("p");
                                    }
                                    c0016b.D(m);
                                    return true;
                                }
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.D(m);
                                return true;
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                if (com.github.catvod.spider.merge.C0.b0.b.b(c0016b.a().d0(), C0063z.i)) {
                                    c0016b.n(this);
                                    c0016b.U();
                                }
                                c0016b.D(m);
                                return true;
                            case 16:
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.G(m);
                                c0016b.o(false);
                                return true;
                            case 17:
                                c0016b.o(false);
                                ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList3 = c0016b.e;
                                for (int size2 = arrayList3.size() - 1; size2 > 0; size2--) {
                                    com.github.catvod.spider.merge.C0.c0.l lVar4 = arrayList3.get(size2);
                                    if (lVar4.d0().equals("li")) {
                                        c0016b.d("li");
                                    } else if (!c0016b.O(lVar4) || com.github.catvod.spider.merge.C0.b0.b.b(lVar4.d0(), C0063z.j)) {
                                    }
                                    if (c0016b.w("p")) {
                                        c0016b.d("p");
                                    }
                                    c0016b.D(m);
                                    return true;
                                }
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.D(m);
                                return true;
                            case 18:
                            case 19:
                                if (c0016b.x("ruby", null)) {
                                    if (!c0016b.a().d0().equals("ruby")) {
                                        c0016b.n(this);
                                        for (int size3 = c0016b.e.size() - 1; size3 >= 0 && !c0016b.e.get(size3).d0().equals("ruby"); size3--) {
                                            c0016b.e.remove(size3);
                                        }
                                    }
                                    c0016b.D(m);
                                }
                                return true;
                            case 20:
                            case DramaDetailProto.DramaDetailBean.FAVORITE_FIELD_NUMBER /* 32 */:
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.D(m);
                                c0016b.b.w("\n");
                                c0016b.o(false);
                                return true;
                            case 21:
                            case 26:
                            case 28:
                                c0016b.a0();
                                c0016b.D(m);
                                return true;
                            case 22:
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.a0();
                                c0016b.o(false);
                                A.b(m, c0016b);
                                return true;
                            case 23:
                                c0016b.n(this);
                                ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList4 = c0016b.e;
                                if (arrayList4.size() != 1 && (arrayList4.size() <= 2 || arrayList4.get(1).d0().equals("body"))) {
                                    c0016b.o(false);
                                    com.github.catvod.spider.merge.C0.c0.l lVar5 = arrayList4.get(1);
                                    if (m.r()) {
                                        for (com.github.catvod.spider.merge.C0.c0.a aVar : m.j) {
                                            if (!lVar5.o(aVar.a())) {
                                                lVar5.d().s(aVar);
                                            }
                                        }
                                    }
                                    return true;
                                }
                                return false;
                            case 24:
                                if (c0016b.s() == null) {
                                    if (c0016b.w("p")) {
                                        c0016b.d("p");
                                    }
                                    c0016b.H(m, true);
                                    return true;
                                }
                                c0016b.n(this);
                                return false;
                            case 25:
                                c0016b.n(this);
                                com.github.catvod.spider.merge.C0.c0.l lVar6 = c0016b.e.get(0);
                                if (m.r()) {
                                    for (com.github.catvod.spider.merge.C0.c0.a aVar2 : m.j) {
                                        if (!lVar6.o(aVar2.a())) {
                                            lVar6.d().s(aVar2);
                                        }
                                    }
                                }
                                return true;
                            case 27:
                                c0016b.a0();
                                if (c0016b.x("nobr", null)) {
                                    c0016b.n(this);
                                    c0016b.d("nobr");
                                    c0016b.a0();
                                }
                                c0016b.Y(c0016b.D(m));
                                return true;
                            case 29:
                                if (c0016b.t("svg") == null) {
                                    m.s("img");
                                    return c0016b.c(m);
                                }
                                c0016b.D(m);
                                return true;
                            case 30:
                                c0016b.a0();
                                if (!c0016b.G(m).c("type").equalsIgnoreCase("hidden")) {
                                    c0016b.o(false);
                                }
                                return true;
                            case 31:
                                if (c0016b.d.w0() != 2 && c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.D(m);
                                c0016b.o(false);
                                a = c0061y;
                                c0016b.j0(a);
                                return true;
                            case 33:
                                if (c0016b.w("p")) {
                                    c0016b.d("p");
                                }
                                c0016b.D(m);
                                c0016b.c.u(h1.i);
                                return true;
                            case 34:
                                c0016b.n(this);
                                if (c0016b.s() == null) {
                                    c0016b.f("form");
                                    com.github.catvod.spider.merge.C0.c0.c cVar = m.j;
                                    if (cVar != null && cVar.l("action")) {
                                        c0016b.s().b("action", m.j.j("action"));
                                    }
                                    c0016b.f("hr");
                                    c0016b.f("label");
                                    com.github.catvod.spider.merge.C0.c0.c cVar2 = m.j;
                                    String strJ = cVar2 != null && cVar2.l("prompt") ? m.j.j("prompt") : "This is a searchable index. Enter search keywords: ";
                                    H h = new H();
                                    h.i(strJ);
                                    c0016b.c(h);
                                    com.github.catvod.spider.merge.C0.c0.c cVar3 = new com.github.catvod.spider.merge.C0.c0.c();
                                    if (m.r()) {
                                        for (com.github.catvod.spider.merge.C0.c0.a aVar3 : m.j) {
                                            if (!com.github.catvod.spider.merge.C0.b0.b.b(aVar3.a(), C0063z.p)) {
                                                cVar3.s(aVar3);
                                            }
                                        }
                                    }
                                    cVar3.t("name", "isindex");
                                    c0016b.e(cVar3);
                                    c0016b.d("label");
                                    c0016b.f("hr");
                                    c0016b.d("form");
                                    return true;
                                }
                                return false;
                            case 35:
                                A.b(m, c0016b);
                                return true;
                            default:
                                if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.n)) {
                                    if (!com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.h)) {
                                        if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.g)) {
                                            return c0016b.X(o, A.f);
                                        }
                                        if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.l)) {
                                            c0016b.a0();
                                            c0016b.Y(c0016b.D(m));
                                        } else if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.m)) {
                                            c0016b.a0();
                                            c0016b.D(m);
                                            c0016b.J();
                                        } else if (com.github.catvod.spider.merge.C0.b0.b.b(str, C0063z.o)) {
                                            c0016b.G(m);
                                        }
                                        break;
                                    } else {
                                        if (c0016b.w("p")) {
                                            c0016b.d("p");
                                        }
                                        c0016b.D(m);
                                    }
                                    return true;
                                }
                                c0016b.a0();
                                c0016b.G(m);
                                c0016b.o(false);
                                return true;
                        }
                    }
                    if (iA != 2) {
                        if (iA == 3) {
                            c0016b.F((I) o);
                        } else if (iA == 4) {
                            H h2 = (H) o;
                            if (h2.j().equals(A.z)) {
                                c0016b.n(this);
                                return false;
                            }
                            if (c0016b.p() && A.a(h2)) {
                                c0016b.a0();
                                c0016b.E(h2);
                            } else {
                                c0016b.a0();
                                c0016b.E(h2);
                                c0016b.o(false);
                            }
                        }
                        return true;
                    }
                    L l = (L) o;
                    String str2 = l.c;
                    str2.getClass();
                    int iHashCode = str2.hashCode();
                    switch (iHashCode) {
                        case 112:
                            if (str2.equals("p")) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3152:
                            if (str2.equals("br")) {
                                b2 = 1;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3200:
                            if (str2.equals("dd")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3216:
                            if (str2.equals("dt")) {
                                b2 = 3;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3453:
                            if (str2.equals("li")) {
                                b2 = 10;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3029410:
                            if (str2.equals("body")) {
                                b2 = 11;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3148996:
                            if (str2.equals("form")) {
                                b2 = 12;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3213227:
                            if (str2.equals("html")) {
                                b2 = 13;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 3536714:
                            if (str2.equals("span")) {
                                b2 = 14;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1869063452:
                            if (str2.equals("sarcasm")) {
                                b2 = 15;
                            } else {
                                b2 = -1;
                            }
                            break;
                        default:
                            switch (iHashCode) {
                                case 3273:
                                    if (str2.equals("h1")) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3274:
                                    if (!str2.equals("h2")) {
                                        b2 = -1;
                                    }
                                    break;
                                case 3275:
                                    if (str2.equals("h3")) {
                                        b2 = 6;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3276:
                                    if (str2.equals("h4")) {
                                        b2 = 7;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3277:
                                    if (str2.equals("h5")) {
                                        b2 = 8;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3278:
                                    if (str2.equals("h6")) {
                                        b2 = 9;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    b2 = -1;
                                    break;
                            }
                            break;
                    }
                    switch (b2) {
                        case 0:
                            if (!c0016b.w(str2)) {
                                c0016b.n(this);
                                c0016b.f(str2);
                                return c0016b.c(l);
                            }
                            c0016b.q(str2);
                            if (!c0016b.a().d0().equals(str2)) {
                                c0016b.n(this);
                            }
                            c0016b.V(str2);
                            return true;
                        case 1:
                            c0016b.n(this);
                            c0016b.f("br");
                            return false;
                        case 2:
                        case 3:
                            if (c0016b.x(str2, null)) {
                                c0016b.q(str2);
                                if (!c0016b.a().d0().equals(str2)) {
                                    c0016b.n(this);
                                }
                                c0016b.V(str2);
                                return true;
                            }
                            c0016b.n(this);
                            return false;
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                            String[] strArr = C0063z.i;
                            if (c0016b.y(strArr)) {
                                c0016b.q(str2);
                                if (!c0016b.a().d0().equals(str2)) {
                                    c0016b.n(this);
                                }
                                for (int size4 = c0016b.e.size() - 1; size4 >= 0; size4--) {
                                    com.github.catvod.spider.merge.C0.c0.l lVar7 = c0016b.e.get(size4);
                                    c0016b.e.remove(size4);
                                    if (com.github.catvod.spider.merge.C0.b0.b.b(lVar7.d0(), strArr)) {
                                        return true;
                                    }
                                }
                                return true;
                            }
                            c0016b.n(this);
                            return false;
                        case 10:
                            if (c0016b.x(str2, C0016b.w)) {
                                c0016b.q(str2);
                                if (!c0016b.a().d0().equals(str2)) {
                                    c0016b.n(this);
                                }
                                c0016b.V(str2);
                                return true;
                            }
                            c0016b.n(this);
                            return false;
                        case 11:
                            if (c0016b.x("body", null)) {
                                c0016b.j0(A.t);
                                return true;
                            }
                            c0016b.n(this);
                            return false;
                        case 12:
                            com.github.catvod.spider.merge.C0.c0.o oVarS = c0016b.s();
                            c0016b.f0();
                            if (oVarS != null && c0016b.x(str2, null)) {
                                if (!c0016b.a().d0().equals(str2)) {
                                    c0016b.n(this);
                                }
                                c0016b.c0(oVarS);
                                return true;
                            }
                            c0016b.n(this);
                            return false;
                        case 13:
                            break;
                        default:
                            if (!com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.s)) {
                                if (com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.r)) {
                                    if (c0016b.x(str2, null)) {
                                        if (!c0016b.a().d0().equals(str2)) {
                                            c0016b.n(this);
                                        }
                                        c0016b.V(str2);
                                    }
                                } else if (com.github.catvod.spider.merge.C0.b0.b.b(str2, C0063z.m)) {
                                    if (!c0016b.x("name", null)) {
                                        if (c0016b.x(str2, null)) {
                                            if (!c0016b.a().d0().equals(str2)) {
                                                c0016b.n(this);
                                            }
                                            c0016b.V(str2);
                                            c0016b.i();
                                        }
                                    }
                                }
                                c0016b.n(this);
                                return false;
                            }
                            String str3 = l.c;
                            ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList5 = c0016b.e;
                            int i = 0;
                            while (true) {
                                int i2 = i;
                                if (i2 < 8) {
                                    lVarR = c0016b.r(str3);
                                    if (lVarR == null) {
                                        return e(o, c0016b);
                                    }
                                    if (!c0016b.S(lVarR)) {
                                        c0016b.n(this);
                                    } else {
                                        if (!c0016b.x(lVarR.d0(), null)) {
                                            c0016b.n(this);
                                            return false;
                                        }
                                        if (c0016b.a() != lVarR) {
                                            c0016b.n(this);
                                        }
                                        int size5 = arrayList5.size();
                                        boolean z = false;
                                        com.github.catvod.spider.merge.C0.c0.l lVar8 = 0;
                                        int i3 = -1;
                                        int i4 = 0;
                                        while (true) {
                                            if (i4 >= size5 || i4 >= 64) {
                                                lVar = null;
                                            } else {
                                                com.github.catvod.spider.merge.C0.c0.l lVar9 = arrayList5.get(i4);
                                                if (lVar9 == lVarR) {
                                                    lVar8 = arrayList5.get(i4 - 1);
                                                    iW = c0016b.W(lVar9);
                                                    z = true;
                                                } else if (z && c0016b.O(lVar9)) {
                                                    lVar = lVar9;
                                                } else {
                                                    iW = i3;
                                                }
                                                i4++;
                                                i3 = iW;
                                                lVar8 = lVar8;
                                            }
                                        }
                                        if (lVar == null) {
                                            c0016b.V(lVarR.d0());
                                        } else {
                                            int i5 = 0;
                                            ?? r5 = lVar;
                                            ?? r2 = lVar;
                                            while (true) {
                                                int i6 = i5;
                                                if (i6 < 3) {
                                                    boolean zS = c0016b.S(r2);
                                                    ?? G = r2;
                                                    if (zS) {
                                                        G = c0016b.g(r2);
                                                    }
                                                    if (!c0016b.N(G)) {
                                                        c0016b.c0(G);
                                                        r7 = G;
                                                    } else if (G != lVarR) {
                                                        ?? lVar10 = new com.github.catvod.spider.merge.C0.c0.l(F.l(G.t(), D.d), c0016b.f, null);
                                                        c0016b.d0(G, lVar10);
                                                        ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList6 = c0016b.e;
                                                        int iLastIndexOf = arrayList6.lastIndexOf(G);
                                                        com.github.catvod.spider.merge.C0.N.a.f(iLastIndexOf != -1);
                                                        arrayList6.set(iLastIndexOf, (com.github.catvod.spider.merge.C0.c0.l) lVar10);
                                                        int iW2 = r5 == lVar ? c0016b.W(lVar10) + 1 : i3;
                                                        if (r5.f0() != null) {
                                                            r5.C();
                                                        }
                                                        lVar10.L(r5);
                                                        r5 = lVar10;
                                                        r7 = lVar10;
                                                        i3 = iW2;
                                                    }
                                                    i5 = i6 + 1;
                                                    r2 = r7;
                                                    r5 = r5;
                                                }
                                            }
                                            if (lVar8 != 0) {
                                                if (com.github.catvod.spider.merge.C0.b0.b.b(lVar8.d0(), C0063z.t)) {
                                                    if (r5.f0() != null) {
                                                        r5.C();
                                                    }
                                                    c0016b.I(r5);
                                                } else {
                                                    if (r5.f0() != null) {
                                                        r5.C();
                                                    }
                                                    lVar8.L(r5);
                                                }
                                            }
                                            com.github.catvod.spider.merge.C0.c0.l lVar11 = new com.github.catvod.spider.merge.C0.c0.l(lVarR.m0(), c0016b.f, null);
                                            lVar11.d().e(lVarR.d());
                                            for (com.github.catvod.spider.merge.C0.c0.r rVar : (com.github.catvod.spider.merge.C0.c0.r[]) lVar.i().toArray(new com.github.catvod.spider.merge.C0.c0.r[0])) {
                                                lVar11.L(rVar);
                                            }
                                            lVar.L(lVar11);
                                            c0016b.b0(lVarR);
                                            c0016b.Z(lVar11, i3);
                                            c0016b.c0(lVarR);
                                            int iLastIndexOf2 = c0016b.e.lastIndexOf(lVar);
                                            com.github.catvod.spider.merge.C0.N.a.f(iLastIndexOf2 != -1);
                                            c0016b.e.add(iLastIndexOf2 + 1, lVar11);
                                            i = i2 + 1;
                                        }
                                    }
                                }
                            }
                            c0016b.b0(lVarR);
                            return true;
                        case 14:
                        case 15:
                            return e(o, c0016b);
                    }
                }

                final boolean e(O o, C0016b c0016b) {
                    o.getClass();
                    String str = ((L) o).c;
                    ArrayList<com.github.catvod.spider.merge.C0.c0.l> arrayList = c0016b.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.C0.c0.l lVar = arrayList.get(size);
                        if (lVar.d0().equals(str)) {
                            c0016b.q(str);
                            if (!str.equals(c0016b.a().d0())) {
                                c0016b.n(this);
                            }
                            c0016b.V(str);
                            break;
                        }
                        if (c0016b.O(lVar)) {
                            c0016b.n(this);
                            return false;
                        }
                    }
                    return true;
                }
            }
