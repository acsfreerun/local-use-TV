            package com.github.catvod.spider.merge.js.o;

            import com.github.catvod.spider.merge.js.p.g0;
            import java.lang.ref.WeakReference;
            import java.util.Collections;
            import java.util.Iterator;
            import java.util.List;
            import java.util.Map;
            import java.util.function.Consumer;
            import java.util.function.Function;
            import java.util.stream.Collectors;
            
            /* JADX INFO: loaded from: classes.dex */
            public class p extends w implements Iterable {
                public static final List g = Collections.EMPTY_LIST;
                public static final n h = new n(0);
                public static final String i = "/baseUri";
                public final com.github.catvod.spider.merge.js.p.e0 d;
                public n e;
                public c f;

                public p(com.github.catvod.spider.merge.js.p.e0 e0Var, String str, c cVar) {
                    com.github.catvod.spider.merge.js.m.g.e(e0Var);
                    this.e = h;
                    this.f = cVar;
                    this.d = e0Var;
                    if (com.github.catvod.spider.merge.js.n.j.f(str)) {
                        return;
                    }
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    K(str);
                }

                /* JADX WARN: Code duplicated, block: B:15:0x0023  */
                public static void G(StringBuilder sb, e0 e0Var) {
                    String strE = e0Var.E();
                    p pVar = e0Var.a;
                    if (pVar != null) {
                        int i2 = 0;
                        do {
                            if ((pVar.d.d & 64) == 0) {
                                pVar = pVar.a;
                                i2++;
                                if (i2 >= 6) {
                                    break;
                                }
                            }
                        } while (pVar != null);
                        if (!(e0Var instanceof d)) {
                            com.github.catvod.spider.merge.js.n.j.a(sb, strE, e0.H(sb));
                            return;
                        }
                    } else if (!(e0Var instanceof d)) {
                        com.github.catvod.spider.merge.js.n.j.a(sb, strE, e0.H(sb));
                        return;
                    }
                    sb.append(strE);
                }

                public final void E(w wVar) {
                    com.github.catvod.spider.merge.js.m.g.e(wVar);
                    D(wVar);
                    p pVar = wVar.a;
                    if (pVar != null) {
                        pVar.z(wVar);
                    }
                    wVar.a = this;
                    i();
                    this.e.add(wVar);
                    wVar.b = this.e.size() - 1;
                }

                public final p F(String str) {
                    String str2 = this.d.a;
                    i iVarV = v();
                    com.github.catvod.spider.merge.js.p.d0 d0Var = iVarV != null ? iVarV.k : new com.github.catvod.spider.merge.js.p.d0(new com.github.catvod.spider.merge.js.p.c());
                    g0 g0Var = d0Var.c;
                    if (g0Var == null) {
                        g0Var = new g0(g0.d, null);
                        d0Var.c = g0Var;
                    }
                    p pVar = new p(g0Var.d(str, null, str2, d0Var.b.a), d(), null);
                    E(pVar);
                    return pVar;
                }

                public final List H() {
                    List list;
                    Integer num;
                    c cVar = this.f;
                    if (cVar != null && cVar.g("/jsoup.userdata") != -1) {
                        Map mapM = this.f.m();
                        WeakReference weakReference = (WeakReference) mapM.get("jsoup.childEls");
                        if (weakReference != null && (list = (List) weakReference.get()) != null && (num = (Integer) mapM.get("jsoup.childElsMod")) != null && num.intValue() == this.e.b()) {
                            return list;
                        }
                    }
                    return null;
                }

                public final List I() {
                    List listH;
                    if (this.e.size() == 0) {
                        return g;
                    }
                    synchronized (this.e) {
                        try {
                            listH = H();
                            if (listH == null) {
                                listH = M(p.class);
                                Map mapM = c().m();
                                mapM.put("jsoup.childEls", new WeakReference(listH));
                                mapM.put("jsoup.childElsMod", Integer.valueOf(this.e.b()));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return listH;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public p g() {
                    return (p) super.g();
                }

                public final void K(String str) {
                    c().j(i, str);
                }

                public final int L() {
                    p pVar = this.a;
                    if (pVar == null) {
                        return 0;
                    }
                    List listI = pVar.I();
                    int size = listI.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (listI.get(i2) == this) {
                            return i2;
                        }
                    }
                    return 0;
                }

                public final List M(final Class cls) {
                    return (List) this.e.stream().filter(new k(cls, (byte) 0)).map(new Function() { // from class: com.github.catvod.spider.merge.js.o.l
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return cls.cast((w) obj);
                        }
                    }).collect(Collectors.collectingAndThen(Collectors.toList(), new com.github.catvod.spider.merge.js.j.b((byte) 5)));
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final p N() {
                    int size = this.e.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        w wVar = (w) this.e.get(i2);
                        if (wVar instanceof p) {
                            return (p) wVar;
                        }
                    }
                    return null;
                }

                public final boolean O() {
                    return (this.d.d & 4) != 0;
                }

                public void P(com.github.catvod.spider.merge.js.n.b bVar, h hVar) {
                    if (this.e.isEmpty()) {
                        return;
                    }
                    bVar.b("</").b(this.d.b).a('>');
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final String Q() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    for (int i2 = 0; i2 < this.e.size(); i2++) {
                        w wVar = (w) this.e.get(i2);
                        if (wVar instanceof e0) {
                            G(sbB, (e0) wVar);
                        } else if (wVar.m("br") && !e0.H(sbB)) {
                            sbB.append(" ");
                        }
                    }
                    return com.github.catvod.spider.merge.js.n.j.l(sbB).trim();
                }

                public final String R() {
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    com.github.catvod.spider.merge.js.m.g.j(new o(sbB), this);
                    return com.github.catvod.spider.merge.js.n.j.l(sbB).trim();
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final c c() {
                    c cVar = this.f;
                    if (cVar != null) {
                        return cVar;
                    }
                    c cVar2 = new c();
                    this.f = cVar2;
                    return cVar2;
                }

                /* JADX WARN: Code duplicated, block: B:11:0x001c A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:12:0x001d A[RETURN] */
                @Override // com.github.catvod.spider.merge.js.o.w
                public final String d() {
                    String strD;
                    while (this != null) {
                        c cVar = this.f;
                        if (cVar != null) {
                            String str = i;
                            if (cVar.g(str) != -1) {
                                strD = this.f.d(str);
                                if (strD != null) {
                                    return strD;
                                }
                                return "";
                            }
                        }
                        this = this.a;
                    }
                    strD = null;
                    if (strD != null) {
                        return strD;
                    }
                    return "";
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final int f() {
                    return this.e.size();
                }

                @Override // java.lang.Iterable
                public final void forEach(Consumer consumer) {
                    com.github.catvod.spider.merge.js.m.g.i(this, p.class).forEach(consumer);
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final w h(w wVar) {
                    p pVar = (p) super.h(wVar);
                    n nVar = new n(this.e.size());
                    pVar.e = nVar;
                    nVar.addAll(this.e);
                    c cVar = this.f;
                    if (cVar != null) {
                        c cVarC = cVar.clone();
                        pVar.f = cVarC;
                        if (cVarC.g("/jsoup.userdata") != -1) {
                            cVarC.m().remove("jsoup.childEls");
                        }
                    }
                    return pVar;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final List i() {
                    n nVar = this.e;
                    if (nVar != h) {
                        return nVar;
                    }
                    n nVar2 = new n(4);
                    this.e = nVar2;
                    return nVar2;
                }

                @Override // java.lang.Iterable
                public final Iterator iterator() {
                    return new x(this, p.class);
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final boolean l() {
                    return this.f != null;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public String p() {
                    return this.d.b;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final String q() {
                    return (String) this.e.stream().map(new com.github.catvod.spider.merge.js.j.b((byte) 4)).collect(com.github.catvod.spider.merge.js.n.j.k(""));
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final String r() {
                    return this.d.c;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public void u(com.github.catvod.spider.merge.js.n.b bVar, h hVar) {
                    com.github.catvod.spider.merge.js.p.e0 e0Var = this.d;
                    String str = e0Var.b;
                    bVar.a('<').b(str);
                    c cVar = this.f;
                    if (cVar != null) {
                        cVar.f(bVar, hVar);
                    }
                    if (!this.e.isEmpty()) {
                        bVar.a('>');
                        return;
                    }
                    boolean zEquals = e0Var.a.equals("http://www.w3.org/1999/xhtml");
                    if (!zEquals && (e0Var.c(32) || ((e0Var.d & 1) != 0 && (e0Var.d() || e0Var.e())))) {
                        bVar.b(" />");
                    } else if (zEquals && e0Var.d()) {
                        bVar.a('>');
                    } else {
                        bVar.b("></").b(str).a('>');
                    }
                }
            }
