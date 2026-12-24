            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.l;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.z, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0240z extends C0217b {
                private final D f;
                private final boolean g;

                public C0240z(AbstractC0228m abstractC0228m, int i, X x) {
                    super(abstractC0228m, i, x, l0.a);
                    this.g = false;
                    this.f = null;
                }

                public C0240z(C0240z c0240z, AbstractC0228m abstractC0228m) {
                    super(c0240z, abstractC0228m, c0240z.c, c0240z.e);
                    this.f = c0240z.f;
                    this.g = d(c0240z, abstractC0228m);
                }

                public C0240z(C0240z c0240z, AbstractC0228m abstractC0228m, D d) {
                    super(c0240z, abstractC0228m, c0240z.c, c0240z.e);
                    this.f = d;
                    this.g = d(c0240z, abstractC0228m);
                }

                public C0240z(C0240z c0240z, AbstractC0228m abstractC0228m, X x) {
                    super(c0240z, abstractC0228m, x, c0240z.e);
                    this.f = c0240z.f;
                    this.g = d(c0240z, abstractC0228m);
                }

                private static boolean d(C0240z c0240z, AbstractC0228m abstractC0228m) {
                    return c0240z.g || ((abstractC0228m instanceof AbstractC0236v) && ((AbstractC0236v) abstractC0228m).h);
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C0217b
                public final boolean a(C0217b c0217b) {
                    boolean zEquals = true;
                    if (this == c0217b) {
                        return true;
                    }
                    if (!(c0217b instanceof C0240z)) {
                        return false;
                    }
                    C0240z c0240z = (C0240z) c0217b;
                    if (this.g != c0240z.g) {
                        return false;
                    }
                    D d = this.f;
                    D d2 = c0240z.f;
                    if (d != null) {
                        zEquals = d.equals(d2);
                    } else if (d2 != null) {
                        zEquals = false;
                    }
                    if (zEquals) {
                        return super.a(c0217b);
                    }
                    return false;
                }

                public final D e() {
                    return this.f;
                }

                public final boolean f() {
                    return this.g;
                }

                @Override // com.github.catvod.spider.merge.FM.p024y.C0217b
                public final int hashCode() {
                    return l.c(l.j(l.i(l.j(l.j(l.i(l.i(7, this.a.b), this.b), this.c), this.e), this.g ? 1 : 0), this.f), 6);
                }
            }
