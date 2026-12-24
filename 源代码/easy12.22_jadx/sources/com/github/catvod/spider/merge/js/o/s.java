            package com.github.catvod.spider.merge.js.o;

            import java.io.IOException;
            import java.nio.CharBuffer;
            import java.nio.charset.Charset;
            import java.nio.charset.CharsetEncoder;
            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.HashMap;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class s {
                public static final char[] a = {',', ';'};
                public static final HashMap b = new HashMap();
                public static final ArrayList c = new ArrayList(106);
                public static final q d = new q(new com.github.catvod.spider.merge.js.n.c(2), (byte) 0);
                public static final ThreadLocal e = new ThreadLocal();

                /* JADX WARN: Code duplicated, block: B:9:0x001c  */
                public static void a(com.github.catvod.spider.merge.js.n.b bVar, r rVar, int i) {
                    String str;
                    int iBinarySearch = Arrays.binarySearch(rVar.c, i);
                    if (iBinarySearch >= 0) {
                        String[] strArr = rVar.d;
                        if (iBinarySearch < strArr.length - 1) {
                            int i2 = iBinarySearch + 1;
                            if (rVar.c[i2] == i) {
                                str = strArr[i2];
                            } else {
                                str = strArr[iBinarySearch];
                            }
                        } else {
                            str = strArr[iBinarySearch];
                        }
                    } else {
                        str = "";
                    }
                    if ("".equals(str)) {
                        bVar.b("&#x").b(Integer.toHexString(i)).a(';');
                    } else {
                        bVar.a('&').b(str).a(';');
                    }
                }

                /* JADX WARN: Code duplicated, block: B:18:0x0038 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:19:0x0039 A[RETURN] */
                public static boolean b(int i, int i2, CharsetEncoder charsetEncoder) {
                    int iA = g.a(i);
                    if (iA == 0) {
                        if (i2 < 128) {
                            return true;
                        }
                        return false;
                    }
                    if (iA != 1) {
                        if (i2 < 65536) {
                            return charsetEncoder.canEncode((char) i2);
                        }
                        char[] cArr = (char[]) d.get();
                        return charsetEncoder.canEncode(CharBuffer.wrap(cArr, 0, Character.toChars(i2, cArr, 0)));
                    }
                    if (i2 < 55296 || i2 > 57343) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Code duplicated, block: B:103:0x0166  */
                /* JADX WARN: Code duplicated, block: B:106:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:25:0x0061 A[PHI: r8 r9 r10
  0x0061: PHI (r8v4 boolean) = 
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v2 boolean)
  (r8v1 boolean)
  (r8v1 boolean)
 binds: [B:92:0x012f, B:91:0x012a, B:90:0x0123, B:87:0x0118, B:86:0x0111, B:85:0x010a, B:84:0x0103, B:82:0x00fa, B:81:0x00f5, B:80:0x00ee, B:79:0x00e7, B:73:0x00d9, B:72:0x00d5, B:46:0x009e, B:48:0x00a3, B:24:0x005f, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0061: PHI (r9v4 boolean) = 
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v2 boolean)
  (r9v1 boolean)
  (r9v1 boolean)
 binds: [B:92:0x012f, B:91:0x012a, B:90:0x0123, B:87:0x0118, B:86:0x0111, B:85:0x010a, B:84:0x0103, B:82:0x00fa, B:81:0x00f5, B:80:0x00ee, B:79:0x00e7, B:73:0x00d9, B:72:0x00d5, B:46:0x009e, B:48:0x00a3, B:24:0x005f, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0061: PHI (r10v4 boolean) = 
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v2 boolean)
  (r10v1 boolean)
  (r10v1 boolean)
 binds: [B:92:0x012f, B:91:0x012a, B:90:0x0123, B:87:0x0118, B:86:0x0111, B:85:0x010a, B:84:0x0103, B:82:0x00fa, B:81:0x00f5, B:80:0x00ee, B:79:0x00e7, B:73:0x00d9, B:72:0x00d5, B:46:0x009e, B:48:0x00a3, B:24:0x005f, B:22:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
                /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
                /* JADX WARN: Code duplicated, block: B:52:0x00ac A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:92:0x012f  */
                /* JADX WARN: Code duplicated, block: B:93:0x0134  */
                /* JADX WARN: Code duplicated, block: B:95:0x013a  */
                /* JADX WARN: Code duplicated, block: B:97:0x014c  */
                public static void c(com.github.catvod.spider.merge.js.n.b bVar, String str, h hVar, int i) {
                    r rVar;
                    char c2;
                    char[] cArr;
                    int chars;
                    r rVar2 = hVar.a;
                    Charset charset = hVar.b;
                    String strName = charset.name();
                    int i2 = strName.equals("US-ASCII") ? 1 : strName.startsWith("UTF-") ? 2 : 3;
                    ThreadLocal threadLocal = e;
                    CharsetEncoder charsetEncoderNewEncoder = (CharsetEncoder) threadLocal.get();
                    if (charsetEncoderNewEncoder == null || !charsetEncoderNewEncoder.charset().equals(charset)) {
                        charsetEncoderNewEncoder = charset.newEncoder();
                        threadLocal.set(charsetEncoderNewEncoder);
                    }
                    int length = str.length();
                    int iCharCount = 0;
                    boolean z = false;
                    boolean z2 = false;
                    boolean z3 = false;
                    while (iCharCount < length) {
                        int iCodePointAt = str.codePointAt(iCharCount);
                        if ((i & 4) == 0) {
                            rVar = r.xhtml;
                            if (rVar == rVar2 || iCodePointAt == 9 || iCodePointAt == 10 || iCodePointAt == 13 || ((iCodePointAt >= 32 && iCodePointAt <= 55295) || ((iCodePointAt >= 57344 && iCodePointAt <= 65533) || (iCodePointAt >= 65536 && iCodePointAt <= 1114111)))) {
                                c2 = (char) iCodePointAt;
                                if (iCodePointAt < 65536) {
                                    if (c2 != '\t' || c2 == '\n' || c2 == '\r') {
                                        bVar.a(c2);
                                    } else if (c2 != '\"') {
                                        if (c2 == '<') {
                                            bVar.b("&lt;");
                                        } else if (c2 == '>') {
                                            bVar.b("&gt;");
                                        } else if (c2 != 160) {
                                            if (c2 == '&') {
                                                bVar.b("&amp;");
                                            } else if (c2 != '\'') {
                                                if (c2 < ' ' || !b(i2, iCodePointAt, charsetEncoderNewEncoder)) {
                                                    a(bVar, rVar2, iCodePointAt);
                                                } else {
                                                    bVar.a(c2);
                                                }
                                            } else if ((i & 2) == 0 || (i & 1) == 0) {
                                                bVar.a('\'');
                                            } else if (rVar2 == rVar) {
                                                bVar.b("&#x27;");
                                            } else {
                                                bVar.b("&apos;");
                                            }
                                        } else if (rVar2 != rVar) {
                                            bVar.b("&nbsp;");
                                        } else {
                                            bVar.b("&#xa0;");
                                        }
                                    } else if ((i & 2) != 0) {
                                        bVar.b("&quot;");
                                    } else {
                                        bVar.a(c2);
                                    }
                                } else if (b(i2, iCodePointAt, charsetEncoderNewEncoder)) {
                                    cArr = (char[]) d.get();
                                    chars = Character.toChars(iCodePointAt, cArr, 0);
                                    switch (bVar.a) {
                                        case 0:
                                            try {
                                                bVar.b.append(new String(cArr, 0, chars));
                                            } catch (IOException e2) {
                                                throw new com.github.catvod.spider.merge.js.l.a(e2);
                                            }
                                            break;
                                        default:
                                            ((StringBuilder) bVar.b).append(cArr, 0, chars);
                                            break;
                                    }
                                } else {
                                    a(bVar, rVar2, iCodePointAt);
                                }
                            }
                        } else if (!com.github.catvod.spider.merge.js.n.j.i(iCodePointAt)) {
                            if (z) {
                                bVar.a(' ');
                                z = false;
                            }
                            z2 = true;
                            z3 = false;
                            rVar = r.xhtml;
                            if (rVar == rVar2) {
                                c2 = (char) iCodePointAt;
                                if (iCodePointAt < 65536) {
                                    if (c2 != '\t') {
                                        bVar.a(c2);
                                    } else {
                                        bVar.a(c2);
                                    }
                                } else if (b(i2, iCodePointAt, charsetEncoderNewEncoder)) {
                                    cArr = (char[]) d.get();
                                    chars = Character.toChars(iCodePointAt, cArr, 0);
                                    switch (bVar.a) {
                                        case 0:
                                            bVar.b.append(new String(cArr, 0, chars));
                                            break;
                                        default:
                                            ((StringBuilder) bVar.b).append(cArr, 0, chars);
                                            break;
                                    }
                                } else {
                                    a(bVar, rVar2, iCodePointAt);
                                }
                            } else {
                                c2 = (char) iCodePointAt;
                                if (iCodePointAt < 65536) {
                                    if (c2 != '\t') {
                                        bVar.a(c2);
                                    } else {
                                        bVar.a(c2);
                                    }
                                } else if (b(i2, iCodePointAt, charsetEncoderNewEncoder)) {
                                    cArr = (char[]) d.get();
                                    chars = Character.toChars(iCodePointAt, cArr, 0);
                                    switch (bVar.a) {
                                        case 0:
                                            bVar.b.append(new String(cArr, 0, chars));
                                            break;
                                        default:
                                            ((StringBuilder) bVar.b).append(cArr, 0, chars);
                                            break;
                                    }
                                } else {
                                    a(bVar, rVar2, iCodePointAt);
                                }
                            }
                        } else if (((i & 8) == 0 || z2) && !z3) {
                            if ((i & 16) != 0) {
                                z = true;
                            } else {
                                bVar.a(' ');
                                z3 = true;
                            }
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
            }
