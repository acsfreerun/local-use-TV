            package com.github.catvod.spider.merge.js.k;

            import java.text.DecimalFormat;
            import java.util.Arrays;
            import java.util.List;
            import java.util.Locale;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class b {
                public static final List a = Arrays.asList("mp4", "mkv", "mov", "wav", "wma", "wmv", "flv", "avi", "iso", "mpg", "ts", "mp3", "aac", "flac", "m4a", "ape", "ogg", "rm", "rmvb", "asf", "dts", "dsf", "dff");
                public static final List b = Arrays.asList("srt", "ass", "ssa", "vtt");

                public static String a(String str) {
                    if (str.contains(".")) {
                        str = str.substring(str.lastIndexOf(".") + 1);
                    }
                    return str.toLowerCase(Locale.ROOT);
                }

                public static String b(double d) {
                    if (d <= 0.0d) {
                        return "";
                    }
                    int iLog10 = (int) (Math.log10(d) / Math.log10(1024.0d));
                    return new DecimalFormat("#,##0.#").format(d / Math.pow(1024.0d, iLog10)) + " " + new String[]{"bytes", "KB", "MB", "GB", "TB"}[iLog10];
                }

                public static String c(String str) {
                    return str.contains(".") ? str.substring(0, str.lastIndexOf(".")) : str;
                }
            }
