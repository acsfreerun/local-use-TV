            package com.github.catvod.spider.merge.js.o;

            import java.net.MalformedURLException;
            import java.net.URL;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.LinkedList;
            import java.util.List;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class w implements Cloneable {
                public static final List c = Collections.EMPTY_LIST;
                public p a;
                public int b;

                public final void A(p pVar) {
                    p pVar2 = this.a;
                    if (pVar2 == null) {
                        pVar2 = pVar.a;
                        this.a = pVar2;
                    }
                    com.github.catvod.spider.merge.js.m.g.e(pVar2);
                    p pVar3 = this.a;
                    pVar3.getClass();
                    com.github.catvod.spider.merge.js.m.g.b(this.a == pVar3);
                    if (this == pVar) {
                        return;
                    }
                    pVar3.D(pVar);
                    p pVar4 = pVar.a;
                    if (pVar4 != null) {
                        pVar4.z(pVar);
                    }
                    pVar.a = pVar3;
                    int iB = B();
                    ((ArrayList) pVar3.i()).set(iB, pVar);
                    pVar.b = iB;
                    this.a = null;
                    pVar3.e.a();
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final int B() {
                    n nVar;
                    p pVar = this.a;
                    if (pVar != null) {
                        n nVar2 = pVar.e;
                        if (!nVar2.a) {
                            int size = nVar2.size();
                            int i = 0;
                            while (true) {
                                nVar = pVar.e;
                                if (i >= size) {
                                    break;
                                }
                                ((w) nVar.get(i)).b = i;
                                i++;
                            }
                            nVar.a = true;
                        }
                    }
                    return this.b;
                }

                public c0 C() {
                    if (l()) {
                        return c().l();
                    }
                    return null;
                }

                public final void D(w wVar) {
                    if (wVar == this) {
                        throw new com.github.catvod.spider.merge.js.m.h("Cannot add a node here because it would create a cycle.");
                    }
                    if (wVar.f() == 0) {
                        return;
                    }
                    do {
                        this = this.a;
                        if (this == null) {
                            return;
                        }
                    } while (this != wVar);
                    throw new com.github.catvod.spider.merge.js.m.h("Cannot add a node here because it would create a cycle.");
                }

                /* JADX WARN: Code duplicated, block: B:27:0x0098  */
                public String a(String str) {
                    com.github.catvod.spider.merge.js.m.g.c(str);
                    String str2 = "";
                    if (!l() || c().h(str) == -1) {
                        return "";
                    }
                    String strD = d();
                    String strE = c().e(str);
                    Pattern pattern = com.github.catvod.spider.merge.js.n.j.d;
                    String strReplaceAll = pattern.matcher(strD).replaceAll("");
                    String strReplaceAll2 = pattern.matcher(strE).replaceAll("");
                    try {
                        try {
                            return com.github.catvod.spider.merge.js.n.j.m(new URL(strReplaceAll), strReplaceAll2).toExternalForm();
                        } catch (MalformedURLException unused) {
                            URL url = new URL(strReplaceAll2);
                            String protocol = url.getProtocol();
                            if ((protocol.equalsIgnoreCase("http") || protocol.equalsIgnoreCase("https")) && url.getHost().isEmpty()) {
                                throw new MalformedURLException("Invalid URL: host is missing");
                            }
                            return url.toExternalForm();
                        }
                    } catch (MalformedURLException unused2) {
                        if (com.github.catvod.spider.merge.js.n.j.c.matcher(strReplaceAll2).find()) {
                            int iIndexOf = strReplaceAll2.indexOf(58);
                            if (iIndexOf > 0) {
                                String strSubstring = strReplaceAll2.substring(0, iIndexOf);
                                if (!strSubstring.equalsIgnoreCase("http") && !strSubstring.equalsIgnoreCase("https")) {
                                    str2 = strReplaceAll2;
                                }
                            } else {
                                str2 = strReplaceAll2;
                            }
                        }
                        return str2;
                    }
                }

                public String b(String str) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    if (!l()) {
                        return "";
                    }
                    String strE = c().e(str);
                    if (strE.length() > 0) {
                        return strE;
                    }
                    return str.startsWith("abs:") ? a(str.substring(4)) : "";
                }

                public abstract c c();

                public String d() {
                    p pVar = this.a;
                    return pVar != null ? pVar.d() : "";
                }

                public final w e(int i) {
                    return (w) i().get(i);
                }

                public final boolean equals(Object obj) {
                    return this == obj;
                }

                public int f() {
                    return 0;
                }

                @Override // 
                public w g() {
                    w wVarH = h(null);
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(wVarH);
                    while (!linkedList.isEmpty()) {
                        w wVar = (w) linkedList.remove();
                        int iF = wVar.f();
                        for (int i = 0; i < iF; i++) {
                            List listI = wVar.i();
                            w wVarH2 = ((w) listI.get(i)).h(wVar);
                            listI.set(i, wVarH2);
                            linkedList.add(wVarH2);
                        }
                    }
                    return wVarH;
                }

                public w h(w wVar) {
                    i iVarV;
                    try {
                        w wVar2 = (w) super.clone();
                        wVar2.a = (p) wVar;
                        wVar2.b = wVar == null ? 0 : B();
                        if (wVar == null && !(this instanceof i) && (iVarV = v()) != null) {
                            i iVar = new i(iVarV.d.a, iVarV.d(), iVarV.k);
                            c cVar = iVarV.f;
                            if (cVar != null) {
                                iVar.f = cVar.clone();
                            }
                            iVar.j = iVarV.j.clone();
                            wVar2.a = iVar;
                            ((ArrayList) iVar.i()).add(wVar2);
                        }
                        return wVar2;
                    } catch (CloneNotSupportedException e) {
                        throw new RuntimeException(e);
                    }
                }

                public List i() {
                    return c;
                }

                public final w j() {
                    if (f() == 0) {
                        return null;
                    }
                    return (w) i().get(0);
                }

                public final boolean k(String str) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    if (!l()) {
                        return false;
                    }
                    if (str.startsWith("abs:")) {
                        String strSubstring = str.substring(4);
                        if (c().h(strSubstring) != -1 && !a(strSubstring).isEmpty()) {
                            return true;
                        }
                    }
                    return c().h(str) != -1;
                }

                public abstract boolean l();

                public final boolean m(String str) {
                    return r().equals(str);
                }

                public final p n() {
                    do {
                        this = this.o();
                        if (this == null) {
                            return null;
                        }
                    } while (!(this instanceof p));
                    return (p) this;
                }

                public final w o() {
                    p pVar = this.a;
                    if (pVar == null) {
                        return null;
                    }
                    List listI = pVar.i();
                    int iB = B() + 1;
                    ArrayList arrayList = (ArrayList) listI;
                    if (arrayList.size() > iB) {
                        return (w) arrayList.get(iB);
                    }
                    return null;
                }

                public String p() {
                    return "#comment";
                }

                public abstract String q();

                public String r() {
                    return p();
                }

                public final String s() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    t(com.github.catvod.spider.merge.js.n.b.e(sbB));
                    return com.github.catvod.spider.merge.js.n.j.l(sbB);
                }

                public void t(com.github.catvod.spider.merge.js.n.b bVar) {
                    i iVarV = v();
                    if (iVarV == null) {
                        iVarV = new i();
                    }
                    h hVar = iVarV.j;
                    hVar.getClass();
                    y yVar = new y(this, bVar, hVar);
                    yVar.d = false;
                    for (w wVar = this; wVar != null; wVar = wVar.a) {
                        if ((wVar instanceof p) && ((p) wVar).d.c(64)) {
                            yVar.d = true;
                            break;
                        }
                    }
                    com.github.catvod.spider.merge.js.m.g.j(yVar, this);
                }

                public String toString() {
                    return s();
                }

                public abstract void u(com.github.catvod.spider.merge.js.n.b bVar, h hVar);

                public final i v() {
                    while (this != null) {
                        if (this instanceof i) {
                            return (i) this;
                        }
                        this = this.a;
                    }
                    return null;
                }

                public p w() {
                    return this.a;
                }

                public final w x() {
                    if (this.a == null || B() <= 0) {
                        return null;
                    }
                    return (w) ((ArrayList) this.a.i()).get(this.b - 1);
                }

                public final void y() {
                    p pVar = this.a;
                    if (pVar != null) {
                        pVar.z(this);
                    }
                }

                public void z(w wVar) {
                    com.github.catvod.spider.merge.js.m.g.b(wVar.a == this);
                    p pVar = (p) this;
                    if (pVar.e.a) {
                        ((ArrayList) i()).remove(wVar.b);
                    } else {
                        ((ArrayList) i()).remove(wVar);
                    }
                    pVar.e.a = false;
                    wVar.a = null;
                }
            }
