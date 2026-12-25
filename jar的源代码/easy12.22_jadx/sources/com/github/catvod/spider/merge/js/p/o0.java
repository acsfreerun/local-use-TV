            package com.github.catvod.spider.merge.js.p;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class o0 extends r0 {
                public final com.github.catvod.spider.merge.js.n.e d;
                public String e;
                public boolean f;
                public com.github.catvod.spider.merge.js.o.c g;
                public final com.github.catvod.spider.merge.js.n.e h;
                public final com.github.catvod.spider.merge.js.n.e i;
                public boolean j;
                public final c k;
                public int l;

                public o0(int i, c cVar) {
                    super(i);
                    this.d = new com.github.catvod.spider.merge.js.n.e();
                    this.f = false;
                    this.h = new com.github.catvod.spider.merge.js.n.e();
                    this.i = new com.github.catvod.spider.merge.js.n.e();
                    this.j = false;
                    this.k = cVar;
                    cVar.getClass();
                }

                public final void g(char c, int i, int i2) {
                    this.i.a(c);
                }

                public final void h(int[] iArr, int i, int i2) {
                    for (int i3 : iArr) {
                        com.github.catvod.spider.merge.js.n.e eVar = this.i;
                        StringBuilder sb = (StringBuilder) eVar.c;
                        if (sb != null) {
                            sb.appendCodePoint(i3);
                        } else if (((String) eVar.b) != null) {
                            StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                            eVar.c = sbB;
                            sbB.append((String) eVar.b);
                            eVar.b = null;
                            ((StringBuilder) eVar.c).appendCodePoint(i3);
                        } else {
                            eVar.b = String.valueOf(Character.toChars(i3));
                        }
                    }
                }

                public final void i(String str) {
                    String strReplace = str.replace((char) 0, (char) 65533);
                    com.github.catvod.spider.merge.js.n.e eVar = this.d;
                    eVar.b(strReplace);
                    this.e = com.github.catvod.spider.merge.js.n.b.c(eVar.g());
                }

                public final void j(c0 c0Var) {
                    this.k.getClass();
                }

                public final void k(String str) {
                    com.github.catvod.spider.merge.js.n.e eVar = this.d;
                    eVar.f();
                    eVar.b = str;
                    this.e = com.github.catvod.spider.merge.js.n.b.c(eVar.g());
                }

                public final void l() {
                    String strG;
                    if (this.g == null) {
                        this.g = new com.github.catvod.spider.merge.js.o.c();
                    }
                    com.github.catvod.spider.merge.js.n.e eVar = this.h;
                    boolean zD = eVar.d();
                    com.github.catvod.spider.merge.js.n.e eVar2 = this.i;
                    if (zD && this.g.size() < 512) {
                        String strTrim = eVar.g().trim();
                        if (!strTrim.isEmpty()) {
                            if (eVar2.d()) {
                                strG = eVar2.g();
                            } else {
                                strG = this.j ? "" : null;
                            }
                            this.g.a(strTrim, strG);
                            this.k.getClass();
                        }
                    }
                    eVar.f();
                    eVar2.f();
                    this.j = false;
                }

                public final String m() {
                    String str = this.e;
                    if (str == null || str.isEmpty()) {
                        throw new com.github.catvod.spider.merge.js.m.h("Must be false");
                    }
                    return this.e;
                }

                @Override // com.github.catvod.spider.merge.js.p.r0
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public o0 f() {
                    this.b = -1;
                    this.c = -1;
                    this.d.f();
                    this.e = null;
                    this.f = false;
                    this.g = null;
                    this.l = 0;
                    this.h.f();
                    this.i.f();
                    this.j = false;
                    return this;
                }

                public final String o() {
                    String strG = this.d.g();
                    return strG.isEmpty() ? "[unset]" : strG;
                }
            }
