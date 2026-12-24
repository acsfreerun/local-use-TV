            package com.github.catvod.spider.merge.A;

            import android.text.TextUtils;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public class l {
                /* JADX WARN: Code duplicated, block: B:19:0x00ce  */
                public static String format(String str, String str2) {
                    String str3;
                    if (str == null || TextUtils.isEmpty(str)) {
                        return "";
                    }
                    String strReplace = processDot(str).replace("#", "").replace("+", "");
                    Matcher matcher = Pattern.compile("第\\s*(\\d+)\\s*(?:集|话)").matcher(strReplace);
                    if (matcher.find()) {
                        str3 = String.format("[%04d]", Integer.valueOf(Integer.parseInt(matcher.group(1)))) + strReplace;
                    } else {
                        Matcher matcher2 = Pattern.compile("S\\d+E(\\d{2,3})").matcher(strReplace);
                        if (matcher2.find()) {
                            str3 = String.format("[%04d]", Integer.valueOf(Integer.parseInt(matcher2.group(1)))) + strReplace;
                        } else {
                            int iLastIndexOf = strReplace.lastIndexOf(".");
                            if (iLastIndexOf > 0) {
                                String strSubstring = strReplace.substring(0, iLastIndexOf);
                                if (Pattern.compile("^\\d+$").matcher(strSubstring).matches()) {
                                    str3 = String.format("[%04d]", Integer.valueOf(Integer.parseInt(strSubstring))) + strReplace;
                                } else {
                                    str3 = strReplace;
                                }
                            } else {
                                str3 = strReplace;
                            }
                        }
                    }
                    return (str2 == null || TextUtils.isEmpty(str2)) ? str3 : str3 + str2;
                }

                public static String getFirstFiveOrDefault(String str) {
                    int length;
                    return (str == null || (length = str.length()) == 0 || length < 5) ? "" : str.substring(0, 5);
                }

                private static String processDot(String str) {
                    int iLastIndexOf = str.lastIndexOf(46);
                    if (iLastIndexOf < 0) {
                        return str;
                    }
                    String strSubstring = str.substring(0, iLastIndexOf);
                    String strSubstring2 = str.substring(iLastIndexOf + 1);
                    Matcher matcher = Pattern.compile("S\\d+E\\d{2,3}").matcher(strSubstring);
                    if (matcher.find()) {
                        return matcher.group() + "." + strSubstring2;
                    }
                    return strSubstring.replaceAll("\\.", "·") + "." + strSubstring2;
                }
            }
