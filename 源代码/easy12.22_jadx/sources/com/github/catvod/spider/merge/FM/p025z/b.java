            package com.github.catvod.spider.merge.FM.p025z;

            import com.github.catvod.spider.merge.FM.p023x.J;
            import com.github.catvod.spider.merge.FM.p024y.AbstractC0236v;
            import com.github.catvod.spider.merge.FM.p024y.C0221f;
            import com.github.catvod.spider.merge.FM.p024y.p0;
            import java.util.Arrays;
            import java.util.HashMap;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {
                public final Map<e, e> a = new HashMap();
                public volatile e b;
                public final int c;
                public final AbstractC0236v d;
                private final boolean e;

                public b(AbstractC0236v abstractC0236v, int i) {
                    this.d = abstractC0236v;
                    this.c = i;
                    boolean z = true;
                    if ((abstractC0236v instanceof p0) && ((p0) abstractC0236v).j) {
                        e eVar = new e(new C0221f(true));
                        eVar.c = new e[0];
                        eVar.d = false;
                        eVar.g = false;
                        this.b = eVar;
                    } else {
                        z = false;
                    }
                    this.e = z;
                }

                public final e a(int i) {
                    if (!this.e) {
                        throw new IllegalStateException("Only precedence DFAs may contain a precedence start state.");
                    }
                    if (i < 0 || i >= this.b.c.length) {
                        return null;
                    }
                    return this.b.c[i];
                }

                public final boolean b() {
                    return this.e;
                }

                public final void c(int i, e eVar) {
                    if (!this.e) {
                        throw new IllegalStateException("Only precedence DFAs may contain a precedence start state.");
                    }
                    if (i < 0) {
                        return;
                    }
                    synchronized (this.b) {
                        if (i >= this.b.c.length) {
                            this.b.c = (e[]) Arrays.copyOf(this.b.c, i + 1);
                        }
                        this.b.c[i] = eVar;
                    }
                }

                public final String toString() {
                    return this.b == null ? "" : new c(this, J.e).toString();
                }
            }
