            package com.github.catvod.spider.merge.js.q;

            import com.github.catvod.spider.merge.js.p.s0;
            import java.util.Arrays;
            import java.util.regex.Matcher;
            import java.util.regex.Pattern;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class v implements AutoCloseable {
                public static final char[] d = {'>', '+', '~'};
                public static final String[] e = {"=", "!=", "^=", "$=", "*=", "~="};
                public static final char[] f = {',', ')'};
                public static final Pattern g = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
                public static final Pattern h = Pattern.compile("([+-])?(\\d+)");
                public final s0 a;
                public final String b;
                public boolean c;

                public v(String str) {
                    com.github.catvod.spider.merge.js.m.g.c(str);
                    String strTrim = str.trim();
                    this.b = strTrim;
                    this.a = new s0(strTrim);
                }

                public static p a(p pVar, p pVar2) {
                    if (pVar == null) {
                        return pVar2;
                    }
                    if (!(pVar instanceof b)) {
                        return new b(Arrays.asList(pVar, pVar2));
                    }
                    b bVar = (b) pVar;
                    bVar.a.add(pVar2);
                    bVar.g();
                    return pVar;
                }

                public static p j(String str) {
                    try {
                        v vVar = new v(str);
                        try {
                            p pVarL = vVar.l();
                            s0 s0Var = vVar.a;
                            s0Var.d();
                            com.github.catvod.spider.merge.js.p.a aVar = s0Var.a;
                            if (!aVar.k()) {
                                throw new x("Could not parse query '%s': unexpected token at '%s'", vVar.b, aVar.i());
                            }
                            vVar.close();
                            return pVarL;
                        } catch (Throwable th) {
                            try {
                                vVar.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (IllegalArgumentException e2) {
                        throw new x(e2.getMessage());
                    }
                    throw new x(e2.getMessage());
                }

                public final int b() {
                    String strTrim = c().trim();
                    boolean z = false;
                    if (strTrim != null && strTrim.length() != 0) {
                        int length = strTrim.length();
                        for (int i = 0; i < length; i++) {
                            if (com.github.catvod.spider.merge.js.n.j.g(strTrim.charAt(i))) {
                            }
                        }
                        z = true;
                    }
                    com.github.catvod.spider.merge.js.m.g.a("Index must be numeric", z);
                    return Integer.parseInt(strTrim);
                }

                public final String c() {
                    return this.a.b('(', ')');
                }

                @Override // java.lang.AutoCloseable
                public final void close() {
                    this.a.close();
                }

                public final p d(boolean z) {
                    String str = z ? ":containsOwn" : ":contains";
                    String strG = s0.g(c());
                    com.github.catvod.spider.merge.js.m.g.d(strG, str.concat("(text) query must not be empty"));
                    if (this.c) {
                        return new r(strG);
                    }
                    return z ? new h(strG, (byte) 4) : new h(strG, (byte) 5);
                }

                public final p e(boolean z) {
                    String str = z ? ":containsWholeOwnText" : ":containsWholeText";
                    String strG = s0.g(c());
                    com.github.catvod.spider.merge.js.m.g.d(strG, str.concat("(text) query must not be empty"));
                    boolean z2 = false;
                    return z ? new h(strG, (byte) 6, z2) : new h(strG, (byte) 7, z2);
                }

                /* JADX WARN: Code duplicated, block: B:26:0x0085 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:27:0x0087  */
                /* JADX WARN: Code duplicated, block: B:29:0x008d  */
                /* JADX WARN: Code duplicated, block: B:31:0x0093 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:32:0x0095  */
                /* JADX WARN: Code duplicated, block: B:34:0x009b  */
                public final n f(boolean z, boolean z2) {
                    int i;
                    int i2;
                    String strD = com.github.catvod.spider.merge.js.n.b.d(c());
                    if (!"odd".equals(strD)) {
                        if ("even".equals(strD)) {
                            i = 0;
                        } else {
                            Matcher matcher = g.matcher(strD);
                            if (matcher.matches()) {
                                if (matcher.group(3) != null) {
                                    i2 = Integer.parseInt(matcher.group(1).replaceFirst("^\\+", ""));
                                } else {
                                    i2 = "-".equals(matcher.group(2)) ? -1 : 1;
                                }
                                i = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                            } else {
                                Matcher matcher2 = h.matcher(strD);
                                if (!matcher2.matches()) {
                                    throw new x("Could not parse nth-index '%s': unexpected format", strD);
                                }
                                i = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                                i2 = 0;
                            }
                        }
                        if (z2) {
                            return z ? new n(i2, i, (byte) 2) : new n(i2, i, (byte) 3);
                        }
                        return z ? new n(i2, i, (byte) 1) : new n(i2, i, (byte) 0);
                    }
                    i = 1;
                    i2 = 2;
                    if (z2) {
                        if (z) {
                        }
                    }
                    if (z) {
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final p g(s0 s0Var) {
                    byte b;
                    Object[] objArr;
                    com.github.catvod.spider.merge.js.p.a aVar = s0Var.a;
                    StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                    loop0: while (true) {
                        b = 0;
                        objArr = 0;
                        if (aVar.k()) {
                            break;
                        }
                        for (int i = 0; i < 6; i++) {
                            if (aVar.q(e[i])) {
                                break loop0;
                            }
                        }
                        sbB.append(aVar.d());
                    }
                    String strD = com.github.catvod.spider.merge.js.n.b.d(com.github.catvod.spider.merge.js.n.j.l(sbB));
                    com.github.catvod.spider.merge.js.m.g.c(strD);
                    if (strD.equals("abs:")) {
                        throw new com.github.catvod.spider.merge.js.m.h("Absolute attribute key must have a name");
                    }
                    s0Var.d();
                    if (aVar.k()) {
                        if (strD.startsWith("^")) {
                            return new h(strD.substring(1), (byte) 1);
                        }
                        return strD.equals("*") ? new h("", (byte) 1) : new h(strD, b, objArr == true ? 1 : 0);
                    }
                    if (s0Var.f('=')) {
                        return new i(strD, aVar.i(), (byte) 0);
                    }
                    if (aVar.m("!=")) {
                        return new i(strD, aVar.i(), (byte) 3);
                    }
                    if (aVar.m("^=")) {
                        return new i(strD, aVar.i(), (byte) 4);
                    }
                    if (aVar.m("$=")) {
                        return new i(strD, aVar.i(), (byte) 2);
                    }
                    if (aVar.m("*=")) {
                        return new i(strD, aVar.i(), (byte) 1);
                    }
                    if (aVar.m("~=")) {
                        return new j(strD, com.github.catvod.spider.merge.js.m.f.a(aVar.i()));
                    }
                    throw new x("Could not parse attribute query '%s': unexpected token at '%s'", this.b, aVar.i());
                }

                public final p h(boolean z) {
                    String str = z ? ":matchesOwn" : ":matches";
                    String strC = c();
                    com.github.catvod.spider.merge.js.m.g.d(strC, str.concat("(regex) query must not be empty"));
                    com.github.catvod.spider.merge.js.m.f fVarA = com.github.catvod.spider.merge.js.m.f.a(strC);
                    if (this.c) {
                        return new r(fVarA);
                    }
                    return z ? new o(fVarA, (byte) 1) : new o(fVarA, (byte) 0);
                }

                public final p i(boolean z) {
                    String str = z ? ":matchesWholeOwnText" : ":matchesWholeText";
                    String strC = c();
                    com.github.catvod.spider.merge.js.m.g.d(strC, str.concat("(regex) query must not be empty"));
                    com.github.catvod.spider.merge.js.m.f fVarA = com.github.catvod.spider.merge.js.m.f.a(strC);
                    return z ? new o(fVarA, (byte) 2) : new o(fVarA, (byte) 3);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v10, types: [com.github.catvod.spider.merge.js.q.p] */
                /* JADX WARN: Type inference failed for: r3v12 */
                /* JADX WARN: Type inference failed for: r3v13 */
                /* JADX WARN: Type inference failed for: r3v14 */
                /* JADX WARN: Type inference failed for: r3v2 */
                /* JADX WARN: Type inference failed for: r3v3, types: [com.github.catvod.spider.merge.js.q.p] */
                /* JADX WARN: Type inference failed for: r3v4, types: [com.github.catvod.spider.merge.js.q.p] */
                /* JADX WARN: Type inference failed for: r3v5 */
                /* JADX WARN: Type inference failed for: r3v6, types: [com.github.catvod.spider.merge.js.q.b0, com.github.catvod.spider.merge.js.q.e0] */
                /* JADX WARN: Type inference failed for: r3v8, types: [com.github.catvod.spider.merge.js.q.p] */
                /* JADX WARN: Type inference failed for: r3v9 */
                public final p k() {
                    s0 s0Var = this.a;
                    s0Var.d();
                    com.github.catvod.spider.merge.js.p.a aVar = s0Var.a;
                    char[] cArr = d;
                    ?? gVar = aVar.o(cArr) ? new g((byte) 8) : m();
                    while (true) {
                        byte b = 0;
                        char cD = s0Var.d() ? ' ' : (char) 0;
                        if (!aVar.o(cArr)) {
                            if (!aVar.o(f)) {
                                break;
                            }
                            break;
                        }
                        cD = aVar.d();
                        if (cD == 0) {
                            break;
                        }
                        p pVarM = m();
                        if (cD == ' ') {
                            gVar = a(new z(gVar, b), pVarM);
                        } else if (cD == '+') {
                            gVar = a(new c0(gVar), pVarM);
                        } else if (cD == '>') {
                            gVar = gVar instanceof b0 ? (b0) gVar : new b0(gVar);
                            gVar.d.add(pVarM);
                            gVar.e = pVarM.a() + gVar.e;
                            gVar.b |= pVarM.f();
                        } else {
                            if (cD != '~') {
                                throw new x("Unknown combinator '%s'", Character.valueOf(cD));
                            }
                            gVar = a(new d0(gVar), pVarM);
                        }
                    }
                    return gVar;
                }

                public final p l() {
                    p pVarK = k();
                    while (this.a.f(',')) {
                        p pVarK2 = k();
                        if (pVarK instanceof c) {
                            c cVar = (c) pVarK;
                            cVar.a.add(pVarK2);
                            cVar.g();
                        } else {
                            pVarK = new c(pVarK, pVarK2);
                        }
                    }
                    return pVarK;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final p m() {
                    p hVar;
                    p pVarA;
                    s0 s0Var = this.a;
                    s0Var.d();
                    com.github.catvod.spider.merge.js.p.a aVar = s0Var.a;
                    byte b = 0;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    Object[] objArr3 = 0;
                    Object[] objArr4 = 0;
                    if (Character.isLetterOrDigit(aVar.j()) || aVar.q("*|")) {
                        StringBuilder sbB = com.github.catvod.spider.merge.js.n.j.b();
                        while (!aVar.k()) {
                            char cJ = aVar.j();
                            if (cJ != '\\') {
                                if (!Character.isLetterOrDigit(aVar.j()) && !aVar.o(s0.b)) {
                                    break;
                                }
                                sbB.append(cJ);
                                s0Var.a();
                            } else {
                                s0Var.a();
                                if (aVar.k()) {
                                    break;
                                }
                                sbB.append(aVar.d());
                            }
                        }
                        String strD = com.github.catvod.spider.merge.js.n.b.d(com.github.catvod.spider.merge.js.n.j.l(sbB));
                        com.github.catvod.spider.merge.js.m.g.c(strD);
                        byte b2 = 9;
                        if (strD.startsWith("*|")) {
                            String strSubstring = strD.substring(2);
                            hVar = new c(new h(strSubstring, b2, objArr4 == true ? 1 : 0), new h(":".concat(strSubstring), (byte) 10, objArr3 == true ? 1 : 0));
                        } else if (strD.endsWith("|*")) {
                            hVar = new h(strD.substring(0, strD.length() - 2).concat(":"), (byte) 11, objArr2 == true ? 1 : 0);
                        } else {
                            if (strD.contains("|")) {
                                strD = strD.replace("|", ":");
                            }
                            hVar = new h(strD, b2, objArr == true ? 1 : 0);
                        }
                        pVarA = hVar;
                    } else {
                        pVarA = s0Var.f('*') ? new g(b) : null;
                    }
                    while (true) {
                        p pVarN = n();
                        if (pVarN == null) {
                            break;
                        }
                        pVarA = a(pVarA, pVarN);
                    }
                    if (pVarA != null) {
                        return pVarA;
                    }
                    throw new x("Could not parse query '%s': unexpected token at '%s'", this.b, aVar.i());
                }

                /* JADX WARN: Code restructure failed: missing block: B:256:?, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:257:?, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:258:?, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:259:?, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:260:?, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:261:?, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:26:0x0077, code lost:
                
                    r5 = -1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
                
                    if (r0.equals("leafnode") != true) goto L256;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
                
                    r5 = 5;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
                
                    if (r0.equals("comment") != true) goto L257;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
                
                    r5 = 4;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
                
                    if (r0.equals("cdata") != true) goto L258;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
                
                    r5 = 3;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
                
                    if (r0.equals("text") == false) goto L259;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:43:0x00a9, code lost:
                
                    if (r0.equals("node") != true) goto L260;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
                
                    r5 = 1;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x00b4, code lost:
                
                    if (r0.equals("data") != true) goto L261;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:49:0x00b7, code lost:
                
                    r5 = 0;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:50:0x00b8, code lost:
                
                    switch(r5) {
                        case 0: goto L58;
                        case 1: goto L57;
                        case 2: goto L56;
                        case 3: goto L55;
                        case 4: goto L54;
                        case 5: goto L53;
                        default: goto L51;
                    };
                 */
                /* JADX WARN: Failed to clean up code after switch over string restore
                jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v0 byte, still in use, count: 4, list:
  (r5v0 byte) from 0x00b8: PHI (r5v12 byte) = 
  (r5v1 byte)
  (r5v2 byte)
  (r5v3 byte)
  (r5v4 byte)
  (r5v0 byte)
  (r5v5 byte)
  (r5v6 byte)
  (r5v7 byte)
  (r5v8 byte)
  (r5v9 byte)
  (r5v10 byte)
  (r5v11 byte)
  (r5v13 byte)
 binds: [B:261:?, B:49:0x00b7, B:260:?, B:45:0x00ac, B:40:0x00a0, B:259:?, B:258:?, B:38:0x0098, B:257:?, B:34:0x008d, B:256:?, B:30:0x0082, B:26:0x0077] A[DONT_GENERATE, DONT_INLINE, REMOVE]
  (r5v0 byte) from 0x0032: CONSTRUCTOR 
  (wrap java.lang.String:0x002e: INVOKE (r15v37 java.lang.String) VIRTUAL call: java.lang.String.trim():java.lang.String A[MD:():java.lang.String (c), WRAPPED])
  (r5v0 byte)
  (r4v0 boolean)
 A[MD:(java.lang.String, byte, boolean):void (m), REMOVE, WRAPPED] call: com.github.catvod.spider.merge.js.q.h.<init>(java.lang.String, byte, boolean):void type: CONSTRUCTOR
  (r5v0 byte) from 0x0310: CONSTRUCTOR 
  (wrap com.github.catvod.spider.merge.js.q.p:0x030c: INVOKE (r15v18 java.lang.String) STATIC call: com.github.catvod.spider.merge.js.q.v.j(java.lang.String):com.github.catvod.spider.merge.js.q.p A[MD:(java.lang.String):com.github.catvod.spider.merge.js.q.p (m), WRAPPED])
  (r5v0 byte)
 A[MD:(com.github.catvod.spider.merge.js.q.p, byte):void (m), REMOVE, WRAPPED] call: com.github.catvod.spider.merge.js.q.z.<init>(com.github.catvod.spider.merge.js.q.p, byte):void type: CONSTRUCTOR
  (r5v0 byte) from 0x0391: CONSTRUCTOR (r5v0 byte) A[MD:(byte):void (m), REMOVE, WRAPPED] call: com.github.catvod.spider.merge.js.q.g.<init>(byte):void type: CONSTRUCTOR
                	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
                	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
                	at jadx.core.utils.InsnRemover.removeAllMarked(InsnRemover.java:276)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:354)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
                	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final p n() {
                    p sVar;
                    s0 s0Var = this.a;
                    com.github.catvod.spider.merge.js.p.a aVar = s0Var.a;
                    byte b = 8;
                    boolean z = false;
                    if (s0Var.f('#')) {
                        String strC = s0Var.c();
                        com.github.catvod.spider.merge.js.m.g.c(strC);
                        return new h(strC, b, z);
                    }
                    if (s0Var.f('.')) {
                        String strC2 = s0Var.c();
                        com.github.catvod.spider.merge.js.m.g.c(strC2);
                        return new h(strC2.trim(), r5, z);
                    }
                    if (aVar.n('[')) {
                        s0 s0Var2 = new s0(s0Var.b('[', ']'));
                        try {
                            p pVarG = g(s0Var2);
                            s0Var2.close();
                            return pVarG;
                        } catch (Throwable th) {
                            try {
                                s0Var2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    boolean zM = aVar.m("::");
                    byte b2 = 5;
                    byte b3 = 4;
                    byte b4 = 3;
                    String str = this.b;
                    byte b5 = 1;
                    if (!zM) {
                        if (!s0Var.f(':')) {
                            return null;
                        }
                        String strC3 = s0Var.c();
                        byte b6 = 7;
                        byte b7 = 6;
                        switch (strC3.hashCode()) {
                            case -2141736343:
                                b = !strC3.equals("containsData") ? (byte) -1 : (byte) 0;
                                break;
                            case -2136991809:
                                b = !strC3.equals("first-child") ? (byte) -1 : (byte) 1;
                                break;
                            case -1939921007:
                                b = !strC3.equals("matchesWholeText") ? (byte) -1 : (byte) 2;
                                break;
                            case -1754914063:
                                b = !strC3.equals("nth-child") ? (byte) -1 : (byte) 3;
                                break;
                            case -1629748624:
                                b = !strC3.equals("nth-last-child") ? (byte) -1 : (byte) 4;
                                break;
                            case -947996741:
                                b = !strC3.equals("only-child") ? (byte) -1 : (byte) 5;
                                break;
                            case -897532411:
                                b = !strC3.equals("nth-of-type") ? (byte) -1 : (byte) 6;
                                break;
                            case -872629820:
                                b = !strC3.equals("nth-last-of-type") ? (byte) -1 : (byte) 7;
                                break;
                            case -567445985:
                                if (!strC3.equals("contains")) {
                                    b = -1;
                                }
                                break;
                            case -55413797:
                                b = !strC3.equals("containsWholeOwnText") ? (byte) -1 : (byte) 9;
                                break;
                            case 3244:
                                b = !strC3.equals("eq") ? (byte) -1 : (byte) 10;
                                break;
                            case 3309:
                                b = !strC3.equals("gt") ? (byte) -1 : (byte) 11;
                                break;
                            case 3370:
                                b = !strC3.equals("is") ? (byte) -1 : (byte) 12;
                                break;
                            case 3464:
                                b = !strC3.equals("lt") ? (byte) -1 : (byte) 13;
                                break;
                            case 103066:
                                b = !strC3.equals("has") ? (byte) -1 : (byte) 14;
                                break;
                            case 109267:
                                b = !strC3.equals("not") ? (byte) -1 : (byte) 15;
                                break;
                            case 3506402:
                                b = !strC3.equals("root") ? (byte) -1 : (byte) 16;
                                break;
                            case 93819220:
                                b = !strC3.equals("blank") ? (byte) -1 : (byte) 17;
                                break;
                            case 96634189:
                                b = !strC3.equals("empty") ? (byte) -1 : (byte) 18;
                                break;
                            case 208017639:
                                b = !strC3.equals("containsOwn") ? (byte) -1 : (byte) 19;
                                break;
                            case 614017170:
                                b = !strC3.equals("matchText") ? (byte) -1 : (byte) 20;
                                break;
                            case 835834661:
                                b = !strC3.equals("last-child") ? (byte) -1 : (byte) 21;
                                break;
                            case 840862003:
                                b = !strC3.equals("matches") ? (byte) -1 : (byte) 22;
                                break;
                            case 1255901423:
                                b = !strC3.equals("matchesWholeOwnText") ? (byte) -1 : (byte) 23;
                                break;
                            case 1292941139:
                                b = !strC3.equals("first-of-type") ? (byte) -1 : (byte) 24;
                                break;
                            case 1455900751:
                                b = !strC3.equals("only-of-type") ? (byte) -1 : (byte) 25;
                                break;
                            case 1870740819:
                                b = !strC3.equals("matchesOwn") ? (byte) -1 : (byte) 26;
                                break;
                            case 2014184485:
                                b = !strC3.equals("containsWholeText") ? (byte) -1 : (byte) 27;
                                break;
                            case 2025926969:
                                b = !strC3.equals("last-of-type") ? (byte) -1 : (byte) 28;
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        switch (b) {
                            case 0:
                                String strG = s0.g(c());
                                com.github.catvod.spider.merge.js.m.g.d(strG, ":containsData(text) query must not be empty");
                                return new h(strG, (byte) 3);
                            case 1:
                                return new g(r5);
                            case 2:
                                return i(false);
                            case 3:
                                return f(false, false);
                            case 4:
                                return f(true, false);
                            case 5:
                                return new g(b3);
                            case 6:
                                return f(false, true);
                            case 7:
                                return f(true, true);
                            case 8:
                                return d(false);
                            case 9:
                                return e(true);
                            case 10:
                                return new k(b(), (byte) 0);
                            case 11:
                                return new k(b(), (byte) 1);
                            case 12:
                                com.github.catvod.spider.merge.js.m.g.a(":is() must have a selector", s0Var.f('('));
                                p pVarL = l();
                                com.github.catvod.spider.merge.js.m.g.a(":is() must have a selector", s0Var.f(')'));
                                return new z(pVarL, b5);
                            case 13:
                                return new k(b(), (byte) 2);
                            case 14:
                                com.github.catvod.spider.merge.js.m.g.a(":has() must have a selector", s0Var.f('('));
                                p pVarL2 = l();
                                com.github.catvod.spider.merge.js.m.g.a(":has() must have a selector", s0Var.f(')'));
                                return new a0(pVarL2);
                            case 15:
                                String strC4 = c();
                                com.github.catvod.spider.merge.js.m.g.d(strC4, ":not(selector) subselect must not be empty");
                                return new z(j(strC4), r5);
                            case 16:
                                return new g(b7);
                            case 17:
                                return new q();
                            case 18:
                                return new g(b5);
                            case 19:
                                return d(true);
                            case 20:
                                g gVar = new g(b6);
                                if (!g.b) {
                                    g.b = true;
                                    System.err.println("WARNING: :matchText selector is deprecated and will be removed in jsoup 1.24.1. Use Element#selectNodes(String, Class) with selector ::textnode and class TextNode instead.");
                                }
                                return gVar;
                            case 21:
                                return new g(b4);
                            case 22:
                                return h(false);
                            case 23:
                                return i(true);
                            case 24:
                                return new l(0, 1, (byte) 3);
                            case 25:
                                return new g(b2);
                            case 26:
                                return h(true);
                            case 27:
                                return e(false);
                            case 28:
                                return new m(0, 1, (byte) 2);
                            default:
                                throw new x("Could not parse query '%s': unexpected token at '%s'", str, aVar.i());
                        }
                    }
                    String strC5 = s0Var.c();
                    this.c = true;
                    switch (strC5) {
                        case "data":
                            sVar = new s(com.github.catvod.spider.merge.js.o.f.class, strC5);
                            break;
                        case "node":
                            sVar = new s(com.github.catvod.spider.merge.js.o.w.class, strC5);
                            break;
                        case "text":
                            sVar = new s(com.github.catvod.spider.merge.js.o.e0.class, strC5);
                            break;
                        case "cdata":
                            sVar = new s(com.github.catvod.spider.merge.js.o.d.class, strC5);
                            break;
                        case "comment":
                            sVar = new s(com.github.catvod.spider.merge.js.o.e.class, strC5);
                            break;
                        case "leafnode":
                            sVar = new s(com.github.catvod.spider.merge.js.o.v.class, strC5);
                            break;
                        default:
                            throw new x("Could not parse query '%s': unknown node type '::%s'", str, strC5);
                    }
                    while (true) {
                        p pVarN = n();
                        if (pVarN == null) {
                            this.c = false;
                            return sVar;
                        }
                        sVar = a(sVar, pVarN);
                    }
                }

                public final String toString() {
                    return this.b;
                }
            }
