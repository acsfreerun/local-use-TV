            package com.github.catvod.spider.merge.js.n;

            import java.io.IOException;
            import java.util.Locale;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {
                public static final String[] c = {"input", "keygen", "object", "select", "textarea"};
                public final /* synthetic */ byte a;
                public final Appendable b;

                public /* synthetic */ b(Appendable appendable, byte b) {
                    this.a = b;
                    this.b = appendable;
                }

                public static String c(String str) {
                    return str != null ? str.toLowerCase(Locale.ROOT) : "";
                }

                public static String d(String str) {
                    return c(str).trim();
                }

                public static b e(StringBuilder sb) {
                    return sb != null ? new b(sb, (byte) 1) : new b(sb, (byte) 0);
                }

                public final b a(char c2) {
                    byte b = this.a;
                    Appendable appendable = this.b;
                    switch (b) {
                        case 0:
                            try {
                                appendable.append(c2);
                                return this;
                            } catch (IOException e) {
                                throw new com.github.catvod.spider.merge.js.l.a(e);
                            }
                        default:
                            ((StringBuilder) appendable).append(c2);
                            return this;
                    }
                }

                public final b b(String str) {
                    byte b = this.a;
                    Appendable appendable = this.b;
                    switch (b) {
                        case 0:
                            try {
                                appendable.append(str);
                                return this;
                            } catch (IOException e) {
                                throw new com.github.catvod.spider.merge.js.l.a(e);
                            }
                        default:
                            ((StringBuilder) appendable).append((CharSequence) str);
                            return this;
                    }
                }

                public String toString() {
                    switch (this.a) {
                        case 1:
                            return ((StringBuilder) this.b).toString();
                        default:
                            return super.toString();
                    }
                }
            }
