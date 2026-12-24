            package com.github.catvod.spider.merge.u;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.u.v, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0332v extends C0313b {
                private final C0335y f;
                private final boolean g;

                public C0332v(AbstractC0320i abstractC0320i, int i, S s) {
                    super(abstractC0320i, i, s, b0.a);
                    this.g = false;
                    this.f = null;
                }

                public C0332v(C0332v c0332v, AbstractC0320i abstractC0320i) {
                    super(c0332v, abstractC0320i, c0332v.c, c0332v.e);
                    this.f = c0332v.f;
                    this.g = d(c0332v, abstractC0320i);
                }

                public C0332v(C0332v c0332v, AbstractC0320i abstractC0320i, S s) {
                    super(c0332v, abstractC0320i, s, c0332v.e);
                    this.f = c0332v.f;
                    this.g = d(c0332v, abstractC0320i);
                }

                public C0332v(C0332v c0332v, AbstractC0320i abstractC0320i, C0335y c0335y) {
                    super(c0332v, abstractC0320i, c0332v.c, c0332v.e);
                    this.f = c0335y;
                    this.g = d(c0332v, abstractC0320i);
                }

                private static boolean d(C0332v c0332v, AbstractC0320i abstractC0320i) {
                    return c0332v.g || ((abstractC0320i instanceof r) && ((r) abstractC0320i).h);
                }

                @Override // com.github.catvod.spider.merge.u.C0313b
                public final boolean a(C0313b c0313b) {
                    boolean zEquals = true;
                    if (this == c0313b) {
                        return true;
                    }
                    if (!(c0313b instanceof C0332v)) {
                        return false;
                    }
                    C0332v c0332v = (C0332v) c0313b;
                    if (this.g != c0332v.g) {
                        return false;
                    }
                    C0335y c0335y = this.f;
                    C0335y c0335y2 = c0332v.f;
                    if (c0335y != null) {
                        zEquals = c0335y.equals(c0335y2);
                    } else if (c0335y2 != null) {
                        zEquals = false;
                    }
                    if (zEquals) {
                        return super.a(c0313b);
                    }
                    return false;
                }

                public final C0335y e() {
                    return this.f;
                }

                public final boolean f() {
                    return this.g;
                }

                @Override // com.github.catvod.spider.merge.u.C0313b
                public final int hashCode() {
                    return com.github.catvod.spider.merge.F.a.b(com.github.catvod.spider.merge.F.a.i(com.github.catvod.spider.merge.F.a.h(com.github.catvod.spider.merge.F.a.i(com.github.catvod.spider.merge.F.a.i(com.github.catvod.spider.merge.F.a.h(com.github.catvod.spider.merge.F.a.h(7, this.a.b), this.b), this.c), this.e), this.g ? 1 : 0), this.f), 6);
                }
            }
