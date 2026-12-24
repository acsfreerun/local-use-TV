            package com.github.catvod.spider.merge.p027b;

            import android.annotation.SuppressLint;
            import java.text.DecimalFormat;
            import java.text.SimpleDateFormat;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.Calendar;
            import java.util.Date;
            import java.util.List;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            import org.json.JSONObject;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class Gf {
                public static final Pattern a = Pattern.compile("http((?!http).){12,}?\\.(m3u8|mp4|mkv|flv|mp3|m4a|aac)\\?.*|http((?!http).){12,}\\.(m3u8|mp4|mkv|flv|mp3|m4a|aac)|http((?!http).)*?video/tos*");
                public static final Pattern b = Pattern.compile("(magnet|thunder|ed2k):.*");
                public static final List<String> c = Arrays.asList("mp4", "mkv", "mov", "wav", "wma", "wmv", "flv", "avi", "iso", "mpg", "ts", "mp3", "aac", "flac", "m4a", "ape", "ogg", "rmvb");
                public static final List<String> d = Arrays.asList("srt", "ass", "ssa", "vtt");

                @SuppressLint({"SimpleDateFormat"})
                public static final SimpleDateFormat e = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

                @SuppressLint({"SimpleDateFormat"})
                public static final SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss+00:00");

                @SuppressLint({"SimpleDateFormat"})
                public static final SimpleDateFormat g = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");

                @SuppressLint({"SimpleDateFormat"})
                public static final SimpleDateFormat h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");

                @SuppressLint({"SimpleDateFormat"})
                public static final SimpleDateFormat i = new SimpleDateFormat("HH:mm MM/dd/yyyy");
                public static final ArrayList j = new ArrayList();

                public static JSONObject b(String str) {
                    return null;
                }

                public static boolean b(CharSequence charSequence) {
                    int length = charSequence == null ? 0 : charSequence.length();
                    if (length == 0) {
                        return true;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        if (!Character.isWhitespace(charSequence.charAt(i2))) {
                            return false;
                        }
                    }
                    return true;
                }

                public static String c(String str, String str2) {
                    return null;
                }

                public static String d(Long l) {
                    Date date = new Date();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    calendar.add(13, l.intValue());
                    return e.format(calendar.getTime());
                }

                public static String h(String str) {
                    String str2;
                    try {
                        Matcher matcher = Pattern.compile(".*(1080|720|2160|4k|4K).*").matcher(str);
                        if (matcher.find()) {
                            str2 = matcher.group(1) + " " + str;
                        } else {
                            str2 = str;
                        }
                        Matcher matcher2 = Pattern.compile("^([0-9]+)").matcher(str);
                        if (matcher2.find()) {
                            str2 = s(matcher2.group(1)) + " " + str2;
                        }
                        return str2.replaceAll("\\D+", "") + " " + str2.replaceAll("\\d+", "");
                    } catch (Exception unused) {
                        return "";
                    }
                }

                public static String i(String str) {
                    if (str.contains(".")) {
                        str = str.substring(str.lastIndexOf(".") + 1);
                    }
                    return str.toLowerCase();
                }

                public static String l(double d2) {
                    if (d2 <= 0.0d) {
                        return "";
                    }
                    int iLog10 = (int) (Math.log10(d2) / Math.log10(1024.0d));
                    return new DecimalFormat("#,##0.#").format(d2 / Math.pow(1024.0d, iLog10)) + " " + new String[]{"bytes", "KB", "MB", "GB", "TB"}[iLog10];
                }

                public static boolean m(String str) {
                    try {
                        if (b((CharSequence) str)) {
                            return false;
                        }
                        return i(str).contains("iso");
                    } catch (Exception unused) {
                        return false;
                    }
                }

                public static boolean n(String str) {
                    return c.contains(i(str).toLowerCase());
                }

                public static boolean o(String str) {
                    return d.contains(i(str).toLowerCase());
                }

                private static String s(String str) {
                    if (str == null) {
                        return String.format("%6s", "").replace(' ', '0');
                    }
                    if (str.isEmpty()) {
                    }
                    if (str.length() >= 6) {
                        return str;
                    }
                    return String.format("%6s", str).replace(' ', '0');
                }

                public static String u(String str) {
                    return str.contains(".") ? str.substring(0, str.lastIndexOf(".")) : str;
                }
            }
