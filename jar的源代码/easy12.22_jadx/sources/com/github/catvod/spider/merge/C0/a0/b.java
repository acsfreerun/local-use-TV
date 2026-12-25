            package com.github.catvod.spider.merge.C0.a0;

            import java.nio.charset.Charset;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class b {
                public static final Charset a;

                static {
                    Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");
                    Charset charsetForName = Charset.forName("UTF-8");
                    a = charsetForName;
                    charsetForName.name();
                    "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
                }
            }
