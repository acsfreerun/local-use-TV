            package com.github.catvod.spider.merge.p027b;

            import java.util.Random;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class Gb {
                private static final Random a = new Random();

                /* JADX WARN: Multi-variable type inference failed */
                public static String a(int i, char[] cArr, Random random) {
                    char cNextInt;
                    if (cArr != 0 && cArr.length == 0) {
                        throw new IllegalArgumentException("The chars array must not be empty");
                    }
                    if (i == 0) {
                        i = cArr != 0 ? cArr.length : 1114111;
                    } else if (i <= 0) {
                        throw new IllegalArgumentException("Parameter end (" + i + ") must be greater than start (0)");
                    }
                    int i2 = 32;
                    StringBuilder sb = new StringBuilder(32);
                    while (true) {
                        int i3 = i2 - 1;
                        if (i2 == 0) {
                            return sb.toString();
                        }
                        if (cArr == 0) {
                            cNextInt = random.nextInt(i);
                            int type = Character.getType(cNextInt);
                            if (type == 0 || type == 18 || type == 19) {
                            }
                        } else {
                            cNextInt = cArr[random.nextInt(i)];
                        }
                        int iCharCount = Character.charCount(cNextInt);
                        if (i3 != 0 || iCharCount <= 1) {
                            sb.appendCodePoint(cNextInt);
                            i2 = iCharCount == 2 ? i2 - 2 : i3;
                        }
                    }
                }

                public static String b(String str) {
                    Random random = a;
                    char[] charArray = str.toCharArray();
                    return charArray == null ? a(0, null, random) : a(charArray.length, charArray, random);
                }

                public static String genTraceparent() {
                    StringBuilder sb = new StringBuilder();
                    Random random = new Random();
                    for (int i = 0; i < 16; i++) {
                        String hexString = Integer.toHexString(random.nextInt(256));
                        if (hexString.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(hexString);
                    }
                    String string = sb.toString();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i2 = 0; i2 < 8; i2++) {
                        String hexString2 = Integer.toHexString(random.nextInt(256));
                        if (hexString2.length() == 1) {
                            sb2.append("0");
                        }
                        sb2.append(hexString2);
                    }
                    return "00-" + string + "-" + sb2.toString() + "-01";
                }
            }
