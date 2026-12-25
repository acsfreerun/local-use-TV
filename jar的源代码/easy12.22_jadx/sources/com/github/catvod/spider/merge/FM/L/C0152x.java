            package com.github.catvod.spider.merge.FM.L;

            import com.base.model.proto.DramaDetailProto;
            import com.github.catvod.spider.merge.FM.p023x.C0211g;
            import com.google.protobuf.DescriptorProtos;
            import java.util.ArrayList;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.x, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0152x extends B {
                C0152x() {
                    super("InBody", 6, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:104:0x016c  */
                /* JADX WARN: Code duplicated, block: B:223:0x034a  */
                /* JADX WARN: Code duplicated, block: B:225:0x0356  */
                /* JADX WARN: Code duplicated, block: B:227:0x035c  */
                /* JADX WARN: Code duplicated, block: B:229:0x0363  */
                /* JADX WARN: Code duplicated, block: B:231:0x0369  */
                /* JADX WARN: Code duplicated, block: B:235:0x03a2  */
                /* JADX WARN: Code duplicated, block: B:236:0x03a4  */
                /* JADX WARN: Code duplicated, block: B:245:0x03d0  */
                /* JADX WARN: Code duplicated, block: B:430:0x0768  */
                /* JADX WARN: Code duplicated, block: B:442:0x07a3 A[PHI: r5
  0x07a3: PHI (r5v61 java.lang.String) = (r5v18 java.lang.String), (r5v19 java.lang.String), (r5v20 java.lang.String), (r5v62 java.lang.String) binds: [B:441:0x07a1, B:437:0x078e, B:433:0x077b, B:430:0x0768] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:478:0x0838 A[PHI: r5 r6
  0x0838: PHI (r5v15 java.lang.String) = 
  (r5v14 java.lang.String)
  (r5v16 java.lang.String)
  (r5v17 java.lang.String)
  (r5v61 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
 binds: [B:477:0x0836, B:449:0x07cb, B:445:0x07b7, B:442:0x07a3, B:266:0x0458, B:473:0x0824, B:469:0x0816, B:465:0x0808, B:461:0x07fa, B:457:0x07eb, B:453:0x07db] A[DONT_GENERATE, DONT_INLINE]
  0x0838: PHI (r6v12 java.lang.String) = 
  (r6v11 java.lang.String)
  (r6v13 java.lang.String)
  (r6v14 java.lang.String)
  (r6v58 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
 binds: [B:477:0x0836, B:449:0x07cb, B:445:0x07b7, B:442:0x07a3, B:266:0x0458, B:473:0x0824, B:469:0x0816, B:465:0x0808, B:461:0x07fa, B:457:0x07eb, B:453:0x07db] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:633:0x0b81 A[PHI: r0 r13
  0x0b81: PHI (r0v26 java.lang.String) = (r0v20 java.lang.String), (r0v27 java.lang.String) binds: [B:632:0x0b7f, B:606:0x0afb] A[DONT_GENERATE, DONT_INLINE]
  0x0b81: PHI (r13v14 com.github.catvod.spider.merge.FM.L.N) = (r13v10 com.github.catvod.spider.merge.FM.L.N), (r13v15 com.github.catvod.spider.merge.FM.L.N) binds: [B:632:0x0b7f, B:606:0x0afb] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code restructure failed: missing block: B:112:0x018c, code lost:
                
                    if (r44.h("body") != false) goto L164;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:524:0x0950, code lost:
                
                    if (r44.M(r28).c("type").equalsIgnoreCase("hidden") == false) goto L675;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:711:0x0cef, code lost:
                
                    if (com.github.catvod.spider.merge.FM.J.b.c(r1, com.github.catvod.spider.merge.FM.L.A.o) != false) goto L550;
                 */
                /* JADX WARN: Failed to clean up code after switch over string restore
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 int, still in use, count: 3, list:
  (r2v3 int) from 0x044b: IF  (r2v3 int) == (97 int)  -> B:480:0x0840 A[HIDDEN]
  (r2v3 int) from 0x044f: IF  (r2v3 int) != (98 int)  -> B:264:0x0451 A[HIDDEN]
  (r2v3 int) from 0x0451: SWITCH (r2v3 int)
 case -1644953643: goto B:448:0x07c1
 case -1377687758: goto B:444:0x07af
 case -1191214428: goto B:440:0x0799
 case -1134665583: goto B:436:0x0786
 case -1010136971: goto B:432:0x0775
 case -1003243718: goto B:428:0x0760
 case -906021636: goto B:424:0x074d
 case -891985998: goto B:420:0x073a
 case -891980137: goto B:416:0x0727
 case -80773204: goto B:412:0x0714
 case 105: goto B:408:0x0700
 case 115: goto B:404:0x06ec
 case 117: goto B:400:0x06d8
 case 3152: goto B:396:0x06c5
 case 3200: goto B:392:0x06b3
 case 3216: goto B:388:0x06a1
 case 3240: goto B:384:0x068d
 case 3338: goto B:380:0x067b
 case 3453: goto B:376:0x0669
 case 3646: goto B:372:0x0655
 case 3650: goto B:368:0x0641
 case 3712: goto B:364:0x062d
 case 97536: goto B:360:0x0619
 case 104387: goto B:356:0x0607
 case 111267: goto B:352:0x05f3
 case 114276: goto B:348:0x05e1
 case 117511: goto B:344:0x05cd
 case 118811: goto B:340:0x05b9
 case 3002509: goto B:336:0x05a5
 case 3029410: goto B:332:0x0593
 case 3059181: goto B:328:0x057f
 case 3148879: goto B:324:0x056b
 case 3148996: goto B:320:0x0559
 case 3213227: goto B:316:0x0547
 case 3344136: goto B:312:0x0533
 case 3386833: goto B:308:0x0521
 case 3536714: goto B:304:0x050f
 case 96620249: goto B:300:0x04fb
 case 100313435: goto B:296:0x04e7
 case 100358090: goto B:292:0x04d3
 case 109548807: goto B:288:0x04bf
 case 110115790: goto B:284:0x04ab
 case 181975684: goto B:280:0x0497
 case 1973234167: goto B:276:0x0483
 case 2091304424: goto B:272:0x0471
 case 2115613112: goto B:268:0x045d
 default: goto B:265:0x0454 A[RegionRef:SW:264]
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
                 */
                /* JADX WARN: Failed to clean up code after switch over string restore
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 int, still in use, count: 3, list:
  (r2v3 int) from 0x044b: IF  (r2v3 int) == (97 int)  -> B:480:0x0840 A[HIDDEN]
  (r2v3 int) from 0x044f: IF  (r2v3 int) != (98 int)  -> B:264:0x0451 A[HIDDEN]
  (r2v3 int) from 0x0451: SWITCH (r2v3 int)
 case -1644953643: goto B:448:0x07c1
 case -1377687758: goto B:444:0x07af
 case -1191214428: goto B:440:0x0799
 case -1134665583: goto B:436:0x0786
 case -1010136971: goto B:432:0x0775
 case -1003243718: goto B:428:0x0760
 case -906021636: goto B:424:0x074d
 case -891985998: goto B:420:0x073a
 case -891980137: goto B:416:0x0727
 case -80773204: goto B:412:0x0714
 case 105: goto B:408:0x0700
 case 115: goto B:404:0x06ec
 case 117: goto B:400:0x06d8
 case 3152: goto B:396:0x06c5
 case 3200: goto B:392:0x06b3
 case 3216: goto B:388:0x06a1
 case 3240: goto B:384:0x068d
 case 3338: goto B:380:0x067b
 case 3453: goto B:376:0x0669
 case 3646: goto B:372:0x0655
 case 3650: goto B:368:0x0641
 case 3712: goto B:364:0x062d
 case 97536: goto B:360:0x0619
 case 104387: goto B:356:0x0607
 case 111267: goto B:352:0x05f3
 case 114276: goto B:348:0x05e1
 case 117511: goto B:344:0x05cd
 case 118811: goto B:340:0x05b9
 case 3002509: goto B:336:0x05a5
 case 3029410: goto B:332:0x0593
 case 3059181: goto B:328:0x057f
 case 3148879: goto B:324:0x056b
 case 3148996: goto B:320:0x0559
 case 3213227: goto B:316:0x0547
 case 3344136: goto B:312:0x0533
 case 3386833: goto B:308:0x0521
 case 3536714: goto B:304:0x050f
 case 96620249: goto B:300:0x04fb
 case 100313435: goto B:296:0x04e7
 case 100358090: goto B:292:0x04d3
 case 109548807: goto B:288:0x04bf
 case 110115790: goto B:284:0x04ab
 case 181975684: goto B:280:0x0497
 case 1973234167: goto B:276:0x0483
 case 2091304424: goto B:272:0x0471
 case 2115613112: goto B:268:0x045d
 default: goto B:265:0x0454 A[RegionRef:SW:264]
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
                /* JADX WARN: Type inference failed for: r11v2 */
                /* JADX WARN: Type inference failed for: r11v3, types: [com.github.catvod.spider.merge.FM.K.m] */
                /* JADX WARN: Type inference failed for: r11v4 */
                /* JADX WARN: Type inference failed for: r11v5 */
                /* JADX WARN: Type inference failed for: r11v6 */
                /* JADX WARN: Type inference failed for: r12v10 */
                /* JADX WARN: Type inference failed for: r12v5 */
                /* JADX WARN: Type inference failed for: r12v6, types: [com.github.catvod.spider.merge.FM.K.m, com.github.catvod.spider.merge.FM.K.s] */
                /* JADX WARN: Type inference failed for: r12v7 */
                /* JADX WARN: Type inference failed for: r12v8 */
                /* JADX WARN: Type inference failed for: r15v3, types: [com.github.catvod.spider.merge.FM.K.m, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r44v0, types: [com.github.catvod.spider.merge.FM.L.b, com.github.catvod.spider.merge.FM.L.k1] */
                /* JADX WARN: Type inference failed for: r9v10, types: [com.github.catvod.spider.merge.FM.K.m, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r9v14 */
                /* JADX WARN: Type inference failed for: r9v16 */
                /* JADX WARN: Type inference failed for: r9v23 */
                /* JADX WARN: Type inference failed for: r9v24 */
                /* JADX WARN: Type inference failed for: r9v25 */
                /* JADX WARN: Type inference failed for: r9v26 */
                /* JADX WARN: Type inference failed for: r9v8, types: [com.github.catvod.spider.merge.FM.K.m] */
                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // com.github.catvod.spider.merge.FM.L.B
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                final boolean d(Q q, C0109b c0109b) {
                    String str;
                    String str2;
                    String str3;
                    byte b;
                    B b2;
                    N n;
                    N n2;
                    N n3;
                    String str4;
                    com.github.catvod.spider.merge.FM.K.m mVarA;
                    boolean z;
                    com.github.catvod.spider.merge.FM.K.p pVarZ;
                    byte b3;
                    com.github.catvod.spider.merge.FM.K.m mVar;
                    int iLastIndexOf;
                    boolean z2;
                    int iA = C0211g.a(q.a);
                    if (iA == 0) {
                        c0109b.t(this);
                        return false;
                    }
                    if (iA == 1) {
                        N n4 = (N) q;
                        String str5 = n4.e;
                        str5.getClass();
                        N n5 = n4;
                        if (iHashCode == 97) {
                            str = "option";
                            str2 = "button";
                            str3 = "a";
                            b = !str5.equals(str3) ? (byte) -1 : (byte) 10;
                        } else if (iHashCode != 98) {
                            switch (iHashCode) {
                                case -1644953643:
                                    str = "option";
                                    str2 = "button";
                                    if (str5.equals("frameset")) {
                                        str3 = "a";
                                        b = 0;
                                    } else {
                                        str3 = "a";
                                    }
                                    break;
                                case -1377687758:
                                    str = "option";
                                    str2 = "button";
                                    if (str5.equals(str2)) {
                                        str3 = "a";
                                        b = 1;
                                    } else {
                                        str3 = "a";
                                    }
                                    break;
                                case -1191214428:
                                    str = "option";
                                    if (str5.equals("iframe")) {
                                        str2 = "button";
                                        str3 = "a";
                                        b = 2;
                                    } else {
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -1134665583:
                                    str = "option";
                                    if (str5.equals("keygen")) {
                                        str2 = "button";
                                        str3 = "a";
                                        b = 3;
                                    } else {
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -1010136971:
                                    str = "option";
                                    if (str5.equals(str)) {
                                        str2 = "button";
                                        str3 = "a";
                                        b = 4;
                                    } else {
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -1003243718:
                                    if (str5.equals("textarea")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 5;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -906021636:
                                    if (str5.equals("select")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 6;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -891985998:
                                    if (str5.equals("strike")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 7;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -891980137:
                                    if (str5.equals("strong")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 8;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case -80773204:
                                    if (str5.equals("optgroup")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 9;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 105:
                                    if (str5.equals("i")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 12;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 115:
                                    if (str5.equals("s")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 13;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 117:
                                    if (str5.equals("u")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 14;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3152:
                                    if (str5.equals("br")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 15;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3200:
                                    if (str5.equals("dd")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 16;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3216:
                                    if (str5.equals("dt")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 17;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3240:
                                    if (str5.equals("em")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 18;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3338:
                                    if (str5.equals("hr")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 25;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3453:
                                    if (str5.equals("li")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 26;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3646:
                                    if (str5.equals("rp")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 27;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3650:
                                    if (str5.equals("rt")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 28;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3712:
                                    if (str5.equals("tt")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 29;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 97536:
                                    if (str5.equals("big")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 30;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 104387:
                                    if (str5.equals("img")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 31;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 111267:
                                    if (str5.equals("pre")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 32;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 114276:
                                    if (str5.equals("svg")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 33;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 117511:
                                    if (str5.equals("wbr")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 34;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 118811:
                                    if (str5.equals("xmp")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 35;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3002509:
                                    if (str5.equals("area")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 36;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3029410:
                                    if (str5.equals("body")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 37;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3059181:
                                    if (str5.equals("code")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 38;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3148879:
                                    if (str5.equals("font")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 39;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3148996:
                                    if (str5.equals("form")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 40;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3213227:
                                    if (str5.equals("html")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 41;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3344136:
                                    if (str5.equals("math")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 42;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3386833:
                                    if (str5.equals("nobr")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 43;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 3536714:
                                    if (str5.equals("span")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 44;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 96620249:
                                    if (str5.equals("embed")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 45;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 100313435:
                                    if (str5.equals("image")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 46;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 100358090:
                                    if (str5.equals("input")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 47;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 109548807:
                                    if (str5.equals("small")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 48;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 110115790:
                                    if (str5.equals("table")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 49;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 181975684:
                                    if (str5.equals("listing")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 50;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 1973234167:
                                    if (str5.equals("plaintext")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 51;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 2091304424:
                                    if (str5.equals("isindex")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 52;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                case 2115613112:
                                    if (str5.equals("noembed")) {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                        b = 53;
                                    } else {
                                        str = "option";
                                        str2 = "button";
                                        str3 = "a";
                                    }
                                    break;
                                default:
                                    str = "option";
                                    str2 = "button";
                                    switch (str5) {
                                        case "h1":
                                            str3 = "a";
                                            b = 19;
                                            break;
                                        case "h2":
                                            str3 = "a";
                                            b = 20;
                                            break;
                                        case "h3":
                                            str3 = "a";
                                            b = 21;
                                            break;
                                        case "h4":
                                            str3 = "a";
                                            b = 22;
                                            break;
                                        case "h5":
                                            str3 = "a";
                                            b = 23;
                                            break;
                                        case "h6":
                                            str3 = "a";
                                            b = 24;
                                            break;
                                        default:
                                            str3 = "a";
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            str = "option";
                            str2 = "button";
                            if (str5.equals("b")) {
                                str3 = "a";
                                b = 11;
                            } else {
                                str3 = "a";
                            }
                        }
                        switch (b) {
                            case 0:
                                c0109b.t(this);
                                ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList = c0109b.e;
                                if (arrayList.size() != 1 && ((arrayList.size() <= 2 || arrayList.get(1).i0().equals("body")) && c0109b.v())) {
                                    com.github.catvod.spider.merge.FM.K.m mVar2 = arrayList.get(1);
                                    if (mVar2.k0() != null) {
                                        mVar2.B();
                                    }
                                    while (arrayList.size() > 1) {
                                        arrayList.remove(arrayList.size() - 1);
                                    }
                                    c0109b.J(n5);
                                    b2 = B.t;
                                    c0109b.u0(b2);
                                    return true;
                                }
                                return false;
                            case 1:
                                if (c0109b.D(str2)) {
                                    c0109b.t(this);
                                    c0109b.h(str2);
                                    c0109b.g(n5);
                                } else {
                                    c0109b.j0();
                                    c0109b.J(n5);
                                    z = false;
                                    c0109b.u(z);
                                }
                                return true;
                            case 2:
                                c0109b.u(false);
                                B.b(n5, c0109b);
                                return true;
                            case 3:
                            case 15:
                            case 31:
                            case 34:
                            case 36:
                            case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                                n = n5;
                                c0109b.j0();
                                c0109b.M(n);
                                z = false;
                                c0109b.u(z);
                                return true;
                            case 4:
                            case 9:
                                n2 = n5;
                                if (c0109b.b(str)) {
                                    c0109b.h(str);
                                }
                                c0109b.j0();
                                c0109b.J(n2);
                                return true;
                            case 5:
                                c0109b.J(n5);
                                if (!n5.m) {
                                    c0109b.c.v(j1.c);
                                    c0109b.U();
                                    c0109b.u(false);
                                    b2 = B.h;
                                    c0109b.u0(b2);
                                }
                                return true;
                            case 6:
                                c0109b.j0();
                                c0109b.J(n5);
                                c0109b.u(false);
                                if (!n5.m) {
                                    B bS0 = c0109b.s0();
                                    b2 = (bS0.equals(B.i) || bS0.equals(B.k) || bS0.equals(B.m) || bS0.equals(B.n) || bS0.equals(B.o)) ? B.q : B.p;
                                    c0109b.u0(b2);
                                }
                                return true;
                            case 7:
                            case 8:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 18:
                            case 29:
                            case 30:
                            case 38:
                            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            case 48:
                                n3 = n5;
                                c0109b.j0();
                                c0109b.g0(c0109b.J(n3));
                                return true;
                            case 10:
                                n3 = n5;
                                if (c0109b.y(str3) != null) {
                                    c0109b.t(this);
                                    c0109b.h(str3);
                                    com.github.catvod.spider.merge.FM.K.m mVarA2 = c0109b.A(str3);
                                    if (mVarA2 != null) {
                                        c0109b.k0(mVarA2);
                                        c0109b.l0(mVarA2);
                                    }
                                }
                                c0109b.j0();
                                c0109b.g0(c0109b.J(n3));
                                return true;
                            case 16:
                            case 17:
                                str4 = "p";
                                n2 = n5;
                                c0109b.u(false);
                                ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList2 = c0109b.e;
                                int size = arrayList2.size() - 1;
                                int i = size >= 24 ? size - 24 : 0;
                                while (size >= i) {
                                    com.github.catvod.spider.merge.FM.K.m mVar3 = arrayList2.get(size);
                                    if (com.github.catvod.spider.merge.FM.J.b.c(mVar3.i0(), A.k)) {
                                        c0109b.h(mVar3.i0());
                                    } else if (!c0109b.T(mVar3) || com.github.catvod.spider.merge.FM.J.b.c(mVar3.i0(), A.j)) {
                                        size--;
                                    }
                                    if (c0109b.D(str4)) {
                                        c0109b.h(str4);
                                    }
                                    c0109b.J(n2);
                                    return true;
                                }
                                if (c0109b.D(str4)) {
                                    c0109b.h(str4);
                                }
                                c0109b.J(n2);
                                return true;
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                                n2 = n5;
                                if (c0109b.D("p")) {
                                    c0109b.h("p");
                                }
                                if (com.github.catvod.spider.merge.FM.J.b.c(c0109b.a().i0(), A.i)) {
                                    c0109b.t(this);
                                    c0109b.b0();
                                }
                                c0109b.J(n2);
                                return true;
                            case 25:
                                n = n5;
                                if (c0109b.D("p")) {
                                    c0109b.h("p");
                                }
                                c0109b.M(n);
                                z = false;
                                c0109b.u(z);
                                return true;
                            case 26:
                                str4 = "p";
                                n2 = n5;
                                c0109b.u(false);
                                ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList3 = c0109b.e;
                                for (int size2 = arrayList3.size() - 1; size2 > 0; size2--) {
                                    com.github.catvod.spider.merge.FM.K.m mVar4 = arrayList3.get(size2);
                                    if (mVar4.i0().equals("li")) {
                                        c0109b.h("li");
                                    } else if (!c0109b.T(mVar4) || com.github.catvod.spider.merge.FM.J.b.c(mVar4.i0(), A.j)) {
                                    }
                                    if (c0109b.D(str4)) {
                                        c0109b.h(str4);
                                    }
                                    c0109b.J(n2);
                                    return true;
                                }
                                if (c0109b.D(str4)) {
                                    c0109b.h(str4);
                                }
                                c0109b.J(n2);
                                return true;
                            case 27:
                            case 28:
                                n2 = n5;
                                if (c0109b.E("ruby", null)) {
                                    c0109b.x(false);
                                    if (!c0109b.b("ruby")) {
                                        c0109b.t(this);
                                        for (int size3 = c0109b.e.size() - 1; size3 >= 0 && !c0109b.e.get(size3).i0().equals("ruby"); size3--) {
                                            c0109b.e.remove(size3);
                                        }
                                    }
                                    c0109b.J(n2);
                                }
                                return true;
                            case DramaDetailProto.DramaDetailBean.FAVORITE_FIELD_NUMBER /* 32 */:
                            case 50:
                                if (c0109b.D("p")) {
                                    c0109b.h("p");
                                }
                                c0109b.J(n5);
                                c0109b.b.C("\n");
                                z = false;
                                c0109b.u(z);
                                return true;
                            case 33:
                            case 42:
                            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                n2 = n5;
                                c0109b.j0();
                                c0109b.J(n2);
                                return true;
                            case 35:
                                if (c0109b.D("p")) {
                                    c0109b.h("p");
                                }
                                c0109b.j0();
                                c0109b.u(false);
                                B.b(n5, c0109b);
                                return true;
                            case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                                c0109b.t(this);
                                ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList4 = c0109b.e;
                                if (arrayList4.size() != 1 && ((arrayList4.size() <= 2 || arrayList4.get(1).i0().equals("body")) && !c0109b.Y("template"))) {
                                    c0109b.u(false);
                                    if (n5.u() && (mVarA = c0109b.A("body")) != null) {
                                        for (com.github.catvod.spider.merge.FM.K.a aVar : n5.n) {
                                            if (!mVarA.n(aVar.a())) {
                                                mVarA.d().v(aVar);
                                            }
                                        }
                                    }
                                    return true;
                                }
                                return false;
                            case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                                if (c0109b.z() == null || c0109b.Y("template")) {
                                    if (c0109b.D("p")) {
                                        c0109b.s();
                                    }
                                    c0109b.N(n5, true, true);
                                    return true;
                                }
                                c0109b.t(this);
                                return false;
                            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                c0109b.t(this);
                                if (!c0109b.Y("template")) {
                                    if (c0109b.e.size() > 0) {
                                        com.github.catvod.spider.merge.FM.K.m mVar5 = c0109b.e.get(0);
                                        if (n5.u()) {
                                            for (com.github.catvod.spider.merge.FM.K.a aVar2 : n5.n) {
                                                if (!mVar5.n(aVar2.a())) {
                                                    mVar5.d().v(aVar2);
                                                }
                                            }
                                        }
                                    }
                                    return true;
                                }
                                return false;
                            case 43:
                                n3 = n5;
                                c0109b.j0();
                                if (c0109b.E("nobr", null)) {
                                    c0109b.t(this);
                                    c0109b.h("nobr");
                                    c0109b.j0();
                                }
                                c0109b.g0(c0109b.J(n3));
                                return true;
                            case 46:
                                n2 = n5;
                                if (c0109b.A("svg") == null) {
                                    n2.v("img");
                                    return c0109b.g(n2);
                                }
                                c0109b.J(n2);
                                return true;
                            case 47:
                                c0109b.j0();
                                break;
                            case 49:
                                if (c0109b.d.E0() != 2 && c0109b.D("p")) {
                                    c0109b.h("p");
                                }
                                c0109b.J(n5);
                                c0109b.u(false);
                                b2 = B.i;
                                c0109b.u0(b2);
                                return true;
                            case 51:
                                if (c0109b.D("p")) {
                                    c0109b.h("p");
                                }
                                c0109b.J(n5);
                                c0109b.c.v(j1.g);
                                return true;
                            case 52:
                                c0109b.t(this);
                                if (c0109b.z() == null) {
                                    c0109b.j("form");
                                    if (n5.t("action") && (pVarZ = c0109b.z()) != null && n5.t("action")) {
                                        pVarZ.d().w("action", n5.n.l("action"));
                                    }
                                    c0109b.j("hr");
                                    c0109b.j("label");
                                    String strL = n5.t("prompt") ? n5.n.l("prompt") : "This is a searchable index. Enter search keywords: ";
                                    I i2 = new I();
                                    i2.k(strL);
                                    c0109b.g(i2);
                                    com.github.catvod.spider.merge.FM.K.c cVar = new com.github.catvod.spider.merge.FM.K.c();
                                    if (n5.u()) {
                                        for (com.github.catvod.spider.merge.FM.K.a aVar3 : n5.n) {
                                            if (!com.github.catvod.spider.merge.FM.J.b.c(aVar3.a(), A.n)) {
                                                cVar.v(aVar3);
                                            }
                                        }
                                    }
                                    cVar.w("name", "isindex");
                                    c0109b.i(cVar);
                                    c0109b.h("label");
                                    c0109b.j("hr");
                                    c0109b.h("form");
                                    return true;
                                }
                                return false;
                            case 53:
                                n5 = n5;
                                B.b(n5, c0109b);
                                return true;
                            default:
                                n2 = n5;
                                if (G.h(str5)) {
                                    if (com.github.catvod.spider.merge.FM.J.b.c(str5, A.h)) {
                                        if (c0109b.D("p")) {
                                            c0109b.h("p");
                                        }
                                        c0109b.J(n2);
                                    } else {
                                        if (com.github.catvod.spider.merge.FM.J.b.c(str5, A.g)) {
                                            return c0109b.f0(q, B.d);
                                        }
                                        if (com.github.catvod.spider.merge.FM.J.b.c(str5, A.l)) {
                                            c0109b.j0();
                                            c0109b.J(n2);
                                            c0109b.P();
                                            z = false;
                                            c0109b.u(z);
                                        } else if (com.github.catvod.spider.merge.FM.J.b.c(str5, A.m)) {
                                            c0109b.M(n2);
                                        }
                                    }
                                    break;
                                } else {
                                    c0109b.J(n2);
                                }
                                return true;
                        }
                    } else {
                        if (iA != 2) {
                            if (iA == 3) {
                                c0109b.L((J) q);
                                return true;
                            }
                            if (iA != 4) {
                                if (iA == 5 && c0109b.t0() > 0) {
                                    return c0109b.f0(q, B.r);
                                }
                                return true;
                            }
                            I i3 = (I) q;
                            if (i3.l().equals(B.y)) {
                                c0109b.t(this);
                                return false;
                            }
                            if (c0109b.v() && B.a(i3)) {
                                c0109b.j0();
                                c0109b.K(i3);
                                return true;
                            }
                            c0109b.j0();
                            c0109b.K(i3);
                            c0109b.u(false);
                            return true;
                        }
                        M m = (M) q;
                        String str6 = m.e;
                        str6.getClass();
                        switch (str6.hashCode()) {
                            case -1321546630:
                                if (str6.equals("template")) {
                                    b3 = 0;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 112:
                                if (str6.equals("p")) {
                                    b3 = 1;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3152:
                                if (str6.equals("br")) {
                                    b3 = 2;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3200:
                                if (str6.equals("dd")) {
                                    b3 = 3;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3216:
                                if (str6.equals("dt")) {
                                    b3 = 4;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3453:
                                if (str6.equals("li")) {
                                    b3 = 11;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3029410:
                                if (str6.equals("body")) {
                                    b3 = 12;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3148996:
                                if (str6.equals("form")) {
                                    b3 = 13;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3213227:
                                if (str6.equals("html")) {
                                    b3 = 14;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 3536714:
                                if (str6.equals("span")) {
                                    b3 = 15;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            case 1869063452:
                                if (str6.equals("sarcasm")) {
                                    b3 = 16;
                                } else {
                                    b3 = -1;
                                }
                                break;
                            default:
                                switch (str6) {
                                    case "h1":
                                        b3 = 5;
                                        break;
                                    case "h2":
                                        b3 = 6;
                                        break;
                                    case "h3":
                                        b3 = 7;
                                        break;
                                    case "h4":
                                        b3 = 8;
                                        break;
                                    case "h5":
                                        b3 = 9;
                                        break;
                                    case "h6":
                                        b3 = 10;
                                        break;
                                    default:
                                        b3 = -1;
                                        break;
                                }
                                break;
                        }
                        switch (b3) {
                            case 0:
                                c0109b.f0(q, B.d);
                                return true;
                            case 1:
                                if (!c0109b.D(str6)) {
                                    c0109b.t(this);
                                    c0109b.j(str6);
                                    return c0109b.g(m);
                                }
                                c0109b.w(str6);
                                if (!c0109b.b(str6)) {
                                    c0109b.t(this);
                                }
                                c0109b.c0(str6);
                                return true;
                            case 2:
                                c0109b.t(this);
                                c0109b.j("br");
                                return false;
                            case 3:
                            case 4:
                                if (c0109b.E(str6, null)) {
                                    c0109b.w(str6);
                                    if (!c0109b.b(str6)) {
                                        c0109b.t(this);
                                    }
                                    c0109b.c0(str6);
                                    return true;
                                }
                                c0109b.t(this);
                                return false;
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                String[] strArr = A.i;
                                if (c0109b.F(strArr)) {
                                    c0109b.w(str6);
                                    if (!c0109b.b(str6)) {
                                        c0109b.t(this);
                                    }
                                    for (int size4 = c0109b.e.size() - 1; size4 >= 0; size4--) {
                                        com.github.catvod.spider.merge.FM.K.m mVar6 = c0109b.e.get(size4);
                                        c0109b.e.remove(size4);
                                        if (com.github.catvod.spider.merge.FM.J.b.c(mVar6.i0(), strArr)) {
                                            return true;
                                        }
                                    }
                                    return true;
                                }
                                c0109b.t(this);
                                return false;
                            case 11:
                                if (c0109b.E(str6, C0109b.y)) {
                                    c0109b.w(str6);
                                    if (!c0109b.b(str6)) {
                                        c0109b.t(this);
                                    }
                                    c0109b.c0(str6);
                                    return true;
                                }
                                c0109b.t(this);
                                return false;
                            case 12:
                                if (c0109b.E("body", null)) {
                                    e(q, c0109b);
                                    c0109b.u0(B.s);
                                    return true;
                                }
                                c0109b.t(this);
                                return false;
                            case 13:
                                if (!c0109b.Y("template")) {
                                    com.github.catvod.spider.merge.FM.K.p pVarZ2 = c0109b.z();
                                    c0109b.p0();
                                    if (pVarZ2 != null && c0109b.E(str6, null)) {
                                        c0109b.x(false);
                                        if (!c0109b.b(str6)) {
                                            c0109b.t(this);
                                        }
                                        c0109b.l0(pVarZ2);
                                        return true;
                                    }
                                } else if (c0109b.E(str6, null)) {
                                    c0109b.x(false);
                                    if (!c0109b.b(str6)) {
                                        c0109b.t(this);
                                    }
                                    c0109b.c0(str6);
                                    return true;
                                }
                                c0109b.t(this);
                                return false;
                            case 14:
                                break;
                            default:
                                if (!com.github.catvod.spider.merge.FM.J.b.c(str6, A.q)) {
                                    if (com.github.catvod.spider.merge.FM.J.b.c(str6, A.p)) {
                                        if (c0109b.E(str6, null)) {
                                            c0109b.x(false);
                                            if (!c0109b.b(str6)) {
                                                c0109b.t(this);
                                            }
                                            c0109b.c0(str6);
                                        }
                                    } else if (com.github.catvod.spider.merge.FM.J.b.c(str6, A.l)) {
                                        if (!c0109b.E("name", null)) {
                                            if (c0109b.E(str6, null)) {
                                                c0109b.x(false);
                                                if (!c0109b.b(str6)) {
                                                    c0109b.t(this);
                                                }
                                                c0109b.c0(str6);
                                                c0109b.n();
                                            }
                                        }
                                    }
                                    c0109b.t(this);
                                    return false;
                                }
                                String str7 = m.e;
                                ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList5 = c0109b.e;
                                int i4 = 0;
                                while (i4 < 8) {
                                    com.github.catvod.spider.merge.FM.K.m mVarY = c0109b.y(str7);
                                    if (mVarY == null) {
                                        return e(q, c0109b);
                                    }
                                    if (!c0109b.X(mVarY)) {
                                        c0109b.t(this);
                                    } else {
                                        if (!c0109b.E(mVarY.i0(), null)) {
                                            c0109b.t(this);
                                            return false;
                                        }
                                        if (c0109b.a() != mVarY) {
                                            c0109b.t(this);
                                        }
                                        int size5 = arrayList5.size();
                                        boolean z3 = false;
                                        int iE0 = -1;
                                        ?? r11 = 0;
                                        int i5 = 1;
                                        while (true) {
                                            if (i5 >= size5 || i5 >= 64) {
                                                mVar = null;
                                            } else {
                                                mVar = arrayList5.get(i5);
                                                if (mVar == mVarY) {
                                                    com.github.catvod.spider.merge.FM.K.m mVar7 = arrayList5.get(i5 - 1);
                                                    iE0 = c0109b.e0(mVar);
                                                    r11 = mVar7;
                                                    z3 = true;
                                                } else if (!z3 || !c0109b.T(mVar)) {
                                                }
                                                i5++;
                                                r11 = r11;
                                            }
                                        }
                                        if (mVar == null) {
                                            c0109b.c0(mVarY.i0());
                                        } else {
                                            com.github.catvod.spider.merge.FM.K.m mVar8 = mVar;
                                            ?? r12 = mVar8;
                                            int i6 = 0;
                                            ?? r9 = mVar8;
                                            while (i6 < 3) {
                                                boolean zX = c0109b.X(r9);
                                                ?? L = r9;
                                                if (zX) {
                                                    L = c0109b.l(r9);
                                                }
                                                if (!c0109b.S(L)) {
                                                    c0109b.l0(L);
                                                } else if (L == mVarY) {
                                                    String str8 = str7;
                                                    if (r11 != 0) {
                                                        if (com.github.catvod.spider.merge.FM.J.b.c(r11.i0(), A.r)) {
                                                            if (r12.k0() != null) {
                                                                r12.B();
                                                            }
                                                            c0109b.O(r12);
                                                        } else {
                                                            if (r12.k0() != null) {
                                                                r12.B();
                                                            }
                                                            r11.L(r12);
                                                        }
                                                    }
                                                    com.github.catvod.spider.merge.FM.K.m mVar9 = new com.github.catvod.spider.merge.FM.K.m(mVarY.s0(), c0109b.f, null);
                                                    mVar9.d().e(mVarY.d());
                                                    mVar9.M(mVar.h());
                                                    mVar.L(mVar9);
                                                    c0109b.k0(mVarY);
                                                    c0109b.i0(mVar9, iE0);
                                                    c0109b.l0(mVarY);
                                                    iLastIndexOf = c0109b.e.lastIndexOf(mVar);
                                                    if (iLastIndexOf != -1) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    com.github.catvod.spider.merge.FM.I.c.c(z2);
                                                    c0109b.e.add(iLastIndexOf + 1, mVar9);
                                                    i4++;
                                                    str7 = str8;
                                                } else {
                                                    ?? mVar10 = new com.github.catvod.spider.merge.FM.K.m(c0109b.k(L.s(), E.d), c0109b.f, null);
                                                    c0109b.m0(L, mVar10);
                                                    ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList6 = c0109b.e;
                                                    int iLastIndexOf2 = arrayList6.lastIndexOf(L);
                                                    com.github.catvod.spider.merge.FM.I.c.c(iLastIndexOf2 != -1);
                                                    arrayList6.set(iLastIndexOf2, (com.github.catvod.spider.merge.FM.K.m) mVar10);
                                                    if (r12 == mVar) {
                                                        iE0 = c0109b.e0(mVar10) + 1;
                                                    }
                                                    if (r12.k0() != null) {
                                                        r12.B();
                                                    }
                                                    mVar10.L(r12);
                                                    L = mVar10;
                                                    r12 = L;
                                                }
                                                i6++;
                                                str7 = str7;
                                                r9 = L;
                                                r12 = r12;
                                            }
                                            String str9 = str7;
                                            if (r11 != 0) {
                                                if (com.github.catvod.spider.merge.FM.J.b.c(r11.i0(), A.r)) {
                                                    if (r12.k0() != null) {
                                                        r12.B();
                                                    }
                                                    c0109b.O(r12);
                                                } else {
                                                    if (r12.k0() != null) {
                                                        r12.B();
                                                    }
                                                    r11.L(r12);
                                                }
                                            }
                                            com.github.catvod.spider.merge.FM.K.m mVar11 = new com.github.catvod.spider.merge.FM.K.m(mVarY.s0(), c0109b.f, null);
                                            mVar11.d().e(mVarY.d());
                                            mVar11.M(mVar.h());
                                            mVar.L(mVar11);
                                            c0109b.k0(mVarY);
                                            c0109b.i0(mVar11, iE0);
                                            c0109b.l0(mVarY);
                                            iLastIndexOf = c0109b.e.lastIndexOf(mVar);
                                            if (iLastIndexOf != -1) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            com.github.catvod.spider.merge.FM.I.c.c(z2);
                                            c0109b.e.add(iLastIndexOf + 1, mVar11);
                                            i4++;
                                            str7 = str9;
                                        }
                                    }
                                    c0109b.k0(mVarY);
                                }
                                return true;
                            case 15:
                            case 16:
                                return e(q, c0109b);
                        }
                    }
                }

                final boolean e(Q q, C0109b c0109b) {
                    q.getClass();
                    String str = ((M) q).e;
                    ArrayList<com.github.catvod.spider.merge.FM.K.m> arrayList = c0109b.e;
                    if (c0109b.A(str) == null) {
                        c0109b.t(this);
                        return false;
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.FM.K.m mVar = arrayList.get(size);
                        if (mVar.i0().equals(str)) {
                            c0109b.w(str);
                            if (!c0109b.b(str)) {
                                c0109b.t(this);
                            }
                            c0109b.c0(str);
                            break;
                        }
                        if (c0109b.T(mVar)) {
                            c0109b.t(this);
                            return false;
                        }
                    }
                    return true;
                }
            }
