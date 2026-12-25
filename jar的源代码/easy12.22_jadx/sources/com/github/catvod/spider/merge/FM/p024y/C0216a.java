            package com.github.catvod.spider.merge.FM.p024y;

            import com.github.catvod.spider.merge.FM.A.k;
            import com.github.catvod.spider.merge.FM.p023x.D;
            import java.util.ArrayList;
            import java.util.BitSet;
            import java.util.HashSet;
            import java.util.LinkedHashMap;
            import java.util.List;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.y.a, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0216a {
                public final List<AbstractC0228m> a = new ArrayList();
                public final List<AbstractC0236v> b = new ArrayList();
                public d0[] c;
                public e0[] d;
                public final int e;
                public final int f;
                public int[] g;
                public C[] h;
                public final List<r0> i;

                public C0216a(int i, int i2) {
                    new LinkedHashMap();
                    this.i = new ArrayList();
                    this.e = i;
                    this.f = i2;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                public final void a(AbstractC0228m abstractC0228m) {
                    if (abstractC0228m != null) {
                        abstractC0228m.a = this;
                        abstractC0228m.b = this.a.size();
                    }
                    this.a.add(abstractC0228m);
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.v>] */
                /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.v>] */
                public final AbstractC0236v b(int i) {
                    if (this.b.isEmpty()) {
                        return null;
                    }
                    return (AbstractC0236v) this.b.get(i);
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                /* JADX WARN: Type inference failed for: r5v8, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.m>] */
                public final k c(int i, D d) {
                    if (i < 0 || i >= this.a.size()) {
                        throw new IllegalArgumentException("Invalid state number.");
                    }
                    k kVarE = e((AbstractC0228m) this.a.get(i));
                    if (!kVarE.d(-2)) {
                        return kVarE;
                    }
                    k kVar = new k(new int[0]);
                    kVar.c(kVarE);
                    kVar.h();
                    while (d != null && d.b >= 0 && kVarE.d(-2)) {
                        kVarE = e(((f0) ((AbstractC0228m) this.a.get(d.b)).d(0)).c);
                        kVar.c(kVarE);
                        kVar.h();
                        d = d.a;
                    }
                    if (kVarE.d(-2)) {
                        kVar.a(-1);
                    }
                    return kVar;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.y.v>] */
                public final int d() {
                    return this.b.size();
                }

                public final k e(AbstractC0228m abstractC0228m) {
                    k kVar = abstractC0228m.f;
                    if (kVar != null) {
                        return kVar;
                    }
                    k kVarF = f(abstractC0228m, null);
                    abstractC0228m.f = kVarF;
                    kVarF.i();
                    return abstractC0228m.f;
                }

                public final k f(AbstractC0228m abstractC0228m, D d) {
                    C0239y c0239y = new C0239y(this);
                    k kVar = new k(new int[0]);
                    c0239y.a(abstractC0228m, d != null ? X.a(abstractC0228m.a, d) : null, kVar, new HashSet(), new BitSet());
                    return kVar;
                }
            }
