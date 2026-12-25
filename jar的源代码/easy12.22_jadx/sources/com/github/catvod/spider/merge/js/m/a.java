            package com.github.catvod.spider.merge.js.m;

            import com.github.catvod.spider.merge.js.q.v;
            import java.nio.charset.Charset;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class a {
                public static final Charset a;

                static {
                    Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
                    Charset charsetForName = Charset.forName("UTF-8");
                    a = charsetForName;
                    charsetForName.name();
                    v.j("meta[http-equiv=content-type], meta[charset]");
                }
            }
