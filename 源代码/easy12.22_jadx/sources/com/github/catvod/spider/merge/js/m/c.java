            package com.github.catvod.spider.merge.js.m;

            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c extends f {
                public static final Pattern d = Pattern.compile("");
                public final com.google.re2j.Pattern c;

                public c(com.google.re2j.Pattern pattern) {
                    super(d);
                    this.c = pattern;
                }

                public static c c(String str) {
                    try {
                        return new c(com.google.re2j.Pattern.compile(str));
                    } catch (OutOfMemoryError | StackOverflowError unused) {
                        throw new h("Pattern complexity error");
                    } catch (RuntimeException e) {
                        throw new h("Pattern syntax error: " + e.getMessage());
                    }
                }

                @Override // com.github.catvod.spider.merge.js.m.f
                public final e b(String str) {
                    return new b(this.c.matcher(str));
                }

                @Override // com.github.catvod.spider.merge.js.m.f
                public final String toString() {
                    return this.c.toString();
                }
            }
