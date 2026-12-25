            package com.github.catvod.spider.merge.js.o;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class v extends w {
                public Object d;

                public v(String str) {
                    com.github.catvod.spider.merge.js.m.g.e(str);
                    this.d = str;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final c0 C() {
                    Object obj = this.d;
                    return obj instanceof u ? ((u) obj).b : super.C();
                }

                public final String E() {
                    Object obj = this.d;
                    if (obj instanceof c) {
                        return ((c) obj).d(p());
                    }
                    return obj instanceof u ? ((u) obj).a : (String) obj;
                }

                public final void F() {
                    if (this.d instanceof c) {
                        return;
                    }
                    String strE = E();
                    c cVar = new c();
                    c0 c0VarC = C();
                    this.d = cVar;
                    cVar.j(p(), strE);
                    if (c0VarC != null) {
                        int iG = cVar.g("/jsoup.spans");
                        if (iG == -1) {
                            cVar.a("/jsoup.spans", c0VarC);
                        } else {
                            cVar.c[iG] = c0VarC;
                        }
                    }
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final String a(String str) {
                    F();
                    return super.a(str);
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final String b(String str) {
                    if (this.d instanceof c) {
                        return super.b(str);
                    }
                    return "#doctype".equals(str) ? E() : "";
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final c c() {
                    F();
                    return (c) this.d;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final w h(w wVar) {
                    v vVar = (v) super.h(wVar);
                    Object obj = this.d;
                    if (obj instanceof c) {
                        vVar.d = ((c) obj).clone();
                        return vVar;
                    }
                    if (obj instanceof u) {
                        u uVar = (u) obj;
                        vVar.d = new u(uVar.a, uVar.b.a());
                    }
                    return vVar;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final boolean l() {
                    return this.d instanceof c;
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final String q() {
                    return E();
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final p w() {
                    return this.a;
                }
            }
