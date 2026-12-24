            package com.github.catvod.spider.merge.js.m;

            import com.google.re2j.Matcher;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b implements e {
                public final Matcher a;

                public b(Matcher matcher) {
                    this.a = matcher;
                }

                @Override // com.github.catvod.spider.merge.js.m.e
                public final boolean a() {
                    try {
                        return this.a.find();
                    } catch (OutOfMemoryError | StackOverflowError unused) {
                        throw new h("Pattern complexity error");
                    }
                }
            }
