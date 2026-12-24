            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.h, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0121h extends B {
                C0121h() {
                    super("InCell", 14, null);
                }

                @Override // com.github.catvod.spider.merge.FM.L.B
                final boolean d(Q q, C0109b c0109b) {
                    C0119g c0119g = B.n;
                    C0152x c0152x = B.g;
                    if (!q.f()) {
                        if (!q.g() || !com.github.catvod.spider.merge.FM.J.b.c(((N) q).e, A.y)) {
                            return c0109b.f0(q, c0152x);
                        }
                        if (c0109b.I("td") || c0109b.I("th")) {
                            c0109b.h(c0109b.I("td") ? "td" : "th");
                            return c0109b.g(q);
                        }
                        c0109b.t(this);
                        return false;
                    }
                    String str = ((M) q).e;
                    if (!com.github.catvod.spider.merge.FM.J.b.c(str, A.v)) {
                        if (com.github.catvod.spider.merge.FM.J.b.c(str, A.w)) {
                            c0109b.t(this);
                            return false;
                        }
                        if (!com.github.catvod.spider.merge.FM.J.b.c(str, A.x)) {
                            return c0109b.f0(q, c0152x);
                        }
                        if (c0109b.I(str)) {
                            c0109b.h(c0109b.I("td") ? "td" : "th");
                            return c0109b.g(q);
                        }
                        c0109b.t(this);
                        return false;
                    }
                    if (!c0109b.I(str)) {
                        c0109b.t(this);
                        c0109b.u0(c0119g);
                        return false;
                    }
                    c0109b.x(false);
                    if (!c0109b.b(str)) {
                        c0109b.t(this);
                    }
                    c0109b.c0(str);
                    c0109b.n();
                    c0109b.u0(c0119g);
                    return true;
                }
            }
