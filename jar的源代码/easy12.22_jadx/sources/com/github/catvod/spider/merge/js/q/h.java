            package com.github.catvod.spider.merge.js.q;

            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.Iterator;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h extends p {
                public final /* synthetic */ byte a;
                public final String b;

                public h(String str, byte b) {
                    this.a = b;
                    switch (b) {
                        case 3:
                            this.b = com.github.catvod.spider.merge.js.n.b.c(str);
                            break;
                        case 4:
                            StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                            com.github.catvod.spider.merge.js.n.j.a(sbB, str, false);
                            this.b = com.github.catvod.spider.merge.js.n.b.c(com.github.catvod.spider.merge.js.n.j.l(sbB));
                            break;
                        case 5:
                            StringBuilder sbB2 = com.github.catvod.spider.merge.js.n.j.b();
                            com.github.catvod.spider.merge.js.n.j.a(sbB2, str, false);
                            this.b = com.github.catvod.spider.merge.js.n.b.c(com.github.catvod.spider.merge.js.n.j.l(sbB2));
                            break;
                        default:
                            this.b = com.github.catvod.spider.merge.js.n.b.c(str);
                            break;
                    }
                }

                public /* synthetic */ h(String str, byte b, boolean z) {
                    this.a = b;
                    this.b = str;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public int a() {
                    switch (this.a) {
                        case 0:
                            return 2;
                        case 1:
                            return 6;
                        case 2:
                            return 8;
                        case 3:
                        case 4:
                        case 6:
                        default:
                            return super.a();
                        case 5:
                            return 10;
                        case 7:
                            return 10;
                        case 8:
                            return 2;
                        case 9:
                            return 1;
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean b(com.github.catvod.spider.merge.js.o.p pVar, com.github.catvod.spider.merge.js.o.p pVar2) {
                    byte b = this.a;
                    String str = this.b;
                    switch (b) {
                        case 0:
                            return pVar2.k(str);
                        case 1:
                            com.github.catvod.spider.merge.js.o.c cVarC = pVar2.c();
                            cVarC.getClass();
                            ArrayList arrayList = new ArrayList(cVarC.a);
                            for (int i = 0; i < cVarC.a; i++) {
                                String str2 = cVarC.b[i];
                                if (!com.github.catvod.spider.merge.js.o.c.i(str2)) {
                                    arrayList.add(new com.github.catvod.spider.merge.js.o.a(str2, (String) cVarC.c[i], cVarC));
                                }
                            }
                            Iterator it = Collections.unmodifiableList(arrayList).iterator();
                            while (it.hasNext()) {
                                if (com.github.catvod.spider.merge.js.n.b.c(((com.github.catvod.spider.merge.js.o.a) it.next()).a).startsWith(str)) {
                                    return true;
                                }
                            }
                            return false;
                        case 2:
                            com.github.catvod.spider.merge.js.o.c cVar = pVar2.f;
                            if (cVar == null) {
                                return false;
                            }
                            String strE = cVar.e("class");
                            int length = strE.length();
                            String str3 = this.b;
                            int length2 = str3.length();
                            if (length == 0 || length < length2) {
                                return false;
                            }
                            if (length == length2) {
                                return str3.equalsIgnoreCase(strE);
                            }
                            int i2 = 0;
                            while (i2 < length) {
                                int i3 = i2;
                                while (i3 < length && com.github.catvod.spider.merge.js.n.j.i(strE.charAt(i3))) {
                                    i3++;
                                }
                                if (i3 == length) {
                                    return false;
                                }
                                i2 = i3;
                                while (i2 < length && !com.github.catvod.spider.merge.js.n.j.i(strE.charAt(i2))) {
                                    i2++;
                                }
                                if (i2 - i3 == length2 && strE.regionMatches(true, i3, str3, 0, length2)) {
                                    return true;
                                }
                            }
                            return false;
                        case 3:
                            pVar2.getClass();
                            final StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                            com.github.catvod.spider.merge.js.m.g.j(new u() { // from class: com.github.catvod.spider.merge.js.o.m
                                @Override // com.github.catvod.spider.merge.js.q.u
                                public final void a(w wVar, int i4) {
                                    boolean z = wVar instanceof f;
                                    StringBuilder sb = sbB;
                                    if (z) {
                                        sb.append(((f) wVar).E());
                                    } else if (wVar instanceof e) {
                                        sb.append(((e) wVar).E());
                                    } else if (wVar instanceof d) {
                                        sb.append(((d) wVar).E());
                                    }
                                }
                            }, pVar2);
                            return com.github.catvod.spider.merge.js.n.b.c(com.github.catvod.spider.merge.js.n.j.l(sbB)).contains(str);
                        case 4:
                            return com.github.catvod.spider.merge.js.n.b.c(pVar2.Q()).contains(str);
                        case 5:
                            return com.github.catvod.spider.merge.js.n.b.c(pVar2.R()).contains(str);
                        case 6:
                            return ((String) pVar2.e.stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 4)).collect(com.github.catvod.spider.merge.js.n.j.k(""))).contains(str);
                        case 7:
                            pVar2.getClass();
                            return ((String) com.github.catvod.spider.merge.js.m.g.i(pVar2, com.github.catvod.spider.merge.js.o.w.class).map(new com.github.catvod.spider.merge.js.j.b((byte) 4)).collect(com.github.catvod.spider.merge.js.n.j.k(""))).contains(str);
                        case 8:
                            com.github.catvod.spider.merge.js.o.c cVar2 = pVar2.f;
                            return str.equals(cVar2 != null ? cVar2.e("id") : "");
                        case 9:
                            return pVar2.m(str);
                        case 10:
                            return pVar2.d.c.endsWith(str);
                        default:
                            return pVar2.d.c.startsWith(str);
                    }
                }

                public final String toString() {
                    byte b = this.a;
                    String str = this.b;
                    switch (b) {
                        case 0:
                            return "[" + str + "]";
                        case 1:
                            return "[^" + str + "]";
                        case 2:
                            return "." + str;
                        case 3:
                            return ":containsData(" + str + ")";
                        case 4:
                            return ":containsOwn(" + str + ")";
                        case 5:
                            return ":contains(" + str + ")";
                        case 6:
                            return ":containsWholeOwnText(" + str + ")";
                        case 7:
                            return ":containsWholeText(" + str + ")";
                        case 8:
                            return "#".concat(str);
                        case 9:
                            return str;
                        case 10:
                            return "*|".concat(str);
                        default:
                            return str.concat("|*");
                    }
                }
            }
