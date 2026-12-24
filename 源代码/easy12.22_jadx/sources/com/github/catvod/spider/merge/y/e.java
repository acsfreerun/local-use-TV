            package com.github.catvod.spider.merge.y;

            import com.github.catvod.spider.merge.B.i;
            import com.github.catvod.spider.merge.B.j;
            import com.github.catvod.spider.merge.B.k;
            import java.io.IOException;
            import java.io.StringWriter;
            import java.io.Writer;
            import java.lang.reflect.Array;
            
            /* JADX INFO: loaded from: classes.dex */
            @Deprecated
            public final class e {
                public static final com.github.catvod.spider.merge.B.a a;
                public static final com.github.catvod.spider.merge.B.a b;

                static class a extends com.github.catvod.spider.merge.B.b {
                    private static final String b = String.valueOf('\"');
                    private static final char[] c = {',', '\"', '\r', '\n'};

                    @Override // com.github.catvod.spider.merge.B.b
                    public final int a(CharSequence charSequence, int i, Writer writer) throws IOException {
                        boolean z;
                        if (i != 0) {
                            throw new IllegalStateException("CsvEscaper should never reach the [1] index");
                        }
                        String string = charSequence.toString();
                        char[] cArr = c;
                        int i2 = f.a;
                        if (string == null || cArr == null) {
                            z = true;
                        } else {
                            int length = string.length();
                            int i3 = length - 1;
                            int length2 = cArr.length;
                            int i4 = length2 - 1;
                            int i5 = 0;
                            while (true) {
                                if (i5 < length) {
                                    char cCharAt = string.charAt(i5);
                                    int i6 = 0;
                                    while (true) {
                                        if (i6 >= length2) {
                                            i5++;
                                        } else if (cArr[i6] != cCharAt || (Character.isHighSurrogate(cCharAt) && i6 != i4 && (i5 >= i3 || cArr[i6 + 1] != string.charAt(i5 + 1)))) {
                                            i6++;
                                        } else {
                                            z = false;
                                        }
                                    }
                                } else {
                                    z = true;
                                }
                            }
                        }
                        if (z) {
                            writer.write(charSequence.toString());
                        } else {
                            writer.write(34);
                            String string2 = charSequence.toString();
                            String str = b;
                            writer.write(f.h(string2, str, str + str));
                            writer.write(34);
                        }
                        return Character.codePointCount(charSequence, 0, charSequence.length());
                    }
                }

                static class b extends com.github.catvod.spider.merge.B.b {
                    private static final String b = String.valueOf('\"');
                    private static final char[] c = {',', '\"', '\r', '\n'};

                    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
                    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
                    @Override // com.github.catvod.spider.merge.B.b
                    public final int a(CharSequence charSequence, int i, Writer writer) throws IOException {
                        String string;
                        if (i != 0) {
                            throw new IllegalStateException("CsvUnescaper should never reach the [1] index");
                        }
                        if (charSequence.charAt(0) == '\"') {
                            boolean z = true;
                            if (charSequence.charAt(charSequence.length() - 1) != '\"') {
                                string = charSequence.toString();
                            } else {
                                String string2 = charSequence.subSequence(1, charSequence.length() - 1).toString();
                                char[] cArr = c;
                                if (f.c(string2)) {
                                    z = false;
                                    break;
                                }
                                if ((cArr == null ? 0 : Array.getLength(cArr)) == 0) {
                                    z = false;
                                    break;
                                }
                                int length = string2.length();
                                int length2 = cArr.length;
                                int i2 = length - 1;
                                int i3 = length2 - 1;
                                int i4 = 0;
                                loop0: while (true) {
                                    if (i4 >= length) {
                                        z = false;
                                        break;
                                    }
                                    char cCharAt = string2.charAt(i4);
                                    for (int i5 = 0; i5 < length2; i5++) {
                                        if (cArr[i5] == cCharAt && (!Character.isHighSurrogate(cCharAt) || i5 == i3 || (i4 < i2 && cArr[i5 + 1] == string2.charAt(i4 + 1)))) {
                                            break loop0;
                                        }
                                    }
                                    i4++;
                                }
                                if (z) {
                                    StringBuilder sb = new StringBuilder();
                                    String str = b;
                                    sb.append(str);
                                    sb.append(str);
                                    string = f.h(string2, sb.toString(), str);
                                } else {
                                    string = charSequence.toString();
                                }
                            }
                        } else {
                            string = charSequence.toString();
                        }
                        writer.write(string);
                        return Character.codePointCount(charSequence, 0, charSequence.length());
                    }
                }

                static {
                    com.github.catvod.spider.merge.B.f fVar = new com.github.catvod.spider.merge.B.f(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"});
                    com.github.catvod.spider.merge.B.b[] bVarArr = {new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.i())};
                    com.github.catvod.spider.merge.B.b[] bVarArr2 = new com.github.catvod.spider.merge.B.b[2];
                    bVarArr2[0] = fVar;
                    System.arraycopy(bVarArr, 0, bVarArr2, 1, 1);
                    com.github.catvod.spider.merge.B.a aVar = new com.github.catvod.spider.merge.B.a(bVarArr2);
                    com.github.catvod.spider.merge.B.b[] bVarArr3 = {new com.github.catvod.spider.merge.B.e()};
                    com.github.catvod.spider.merge.B.b[] bVarArr4 = new com.github.catvod.spider.merge.B.b[2];
                    bVarArr4[0] = aVar;
                    System.arraycopy(bVarArr3, 0, bVarArr4, 1, 1);
                    new com.github.catvod.spider.merge.B.a(bVarArr4);
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(new String[]{"'", "\\'"}, new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{"/", "\\/"}), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.i()), new com.github.catvod.spider.merge.B.e());
                    a = new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{"/", "\\/"}), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.i()), new com.github.catvod.spider.merge.B.e());
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.c()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.a()));
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.c()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.a()), new com.github.catvod.spider.merge.B.f(new String[]{"\u0000", ""}, new String[]{"\u0001", ""}, new String[]{"\u0002", ""}, new String[]{"\u0003", ""}, new String[]{"\u0004", ""}, new String[]{"\u0005", ""}, new String[]{"\u0006", ""}, new String[]{"\u0007", ""}, new String[]{"\b", ""}, new String[]{"\u000b", ""}, new String[]{"\f", ""}, new String[]{"\u000e", ""}, new String[]{"\u000f", ""}, new String[]{"\u0010", ""}, new String[]{"\u0011", ""}, new String[]{"\u0012", ""}, new String[]{"\u0013", ""}, new String[]{"\u0014", ""}, new String[]{"\u0015", ""}, new String[]{"\u0016", ""}, new String[]{"\u0017", ""}, new String[]{"\u0018", ""}, new String[]{"\u0019", ""}, new String[]{"\u001a", ""}, new String[]{"\u001b", ""}, new String[]{"\u001c", ""}, new String[]{"\u001d", ""}, new String[]{"\u001e", ""}, new String[]{"\u001f", ""}, new String[]{"\ufffe", ""}, new String[]{"\uffff", ""}), com.github.catvod.spider.merge.B.g.c(127, 132), com.github.catvod.spider.merge.B.g.c(134, 159), new k());
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.c()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.a()), new com.github.catvod.spider.merge.B.f(new String[]{"\u0000", ""}, new String[]{"\u000b", "&#11;"}, new String[]{"\f", "&#12;"}, new String[]{"\ufffe", ""}, new String[]{"\uffff", ""}), com.github.catvod.spider.merge.B.g.c(1, 8), com.github.catvod.spider.merge.B.g.c(14, 31), com.github.catvod.spider.merge.B.g.c(127, 132), com.github.catvod.spider.merge.B.g.c(134, 159), new k());
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.c()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.g()));
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.c()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.g()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.e()));
                    b = new com.github.catvod.spider.merge.B.a(new i(), new j(), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.j()), new com.github.catvod.spider.merge.B.f(new String[]{"\\\\", "\\"}, new String[]{"\\\"", "\""}, new String[]{"\\'", "'"}, new String[]{"\\", ""}));
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.d()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.h()), new com.github.catvod.spider.merge.B.h(new com.github.catvod.spider.merge.B.h.a[0]));
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.d()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.h()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.f()), new com.github.catvod.spider.merge.B.h(new com.github.catvod.spider.merge.B.h.a[0]));
                    new com.github.catvod.spider.merge.B.a(new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.d()), new com.github.catvod.spider.merge.B.f(com.github.catvod.spider.merge.B.d.b()), new com.github.catvod.spider.merge.B.h(new com.github.catvod.spider.merge.B.h.a[0]));
                }

                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                public static final String a(String str) {
                    com.github.catvod.spider.merge.B.a aVar = a;
                    aVar.getClass();
                    if (str == null) {
                        return null;
                    }
                    try {
                        StringWriter stringWriter = new StringWriter(str.length() * 2);
                        int length = str.length();
                        int iCharCount = 0;
                        while (iCharCount < length) {
                            int iA = aVar.a(str, iCharCount, stringWriter);
                            if (iA == 0) {
                                char cCharAt = str.charAt(iCharCount);
                                stringWriter.write(cCharAt);
                                iCharCount++;
                                if (Character.isHighSurrogate(cCharAt) && iCharCount < length) {
                                    char cCharAt2 = str.charAt(iCharCount);
                                    if (Character.isLowSurrogate(cCharAt2)) {
                                        stringWriter.write(cCharAt2);
                                        iCharCount++;
                                    }
                                }
                            } else {
                                for (int i = 0; i < iA; i++) {
                                    iCharCount += Character.charCount(Character.codePointAt(str, iCharCount));
                                }
                            }
                        }
                        return stringWriter.toString();
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
