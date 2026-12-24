            package com.github.catvod.spider.merge.js.p;

            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class c {
                public d0 a;
                public a b;
                public t0 c;
                public com.github.catvod.spider.merge.js.o.i d;
                public r0 f;
                public c0 g;
                public g0 h;
                public n0 i;
                public com.github.catvod.spider.merge.js.n.a k;
                public boolean l;
                public a0 m;
                public a0 n;
                public boolean o;
                public com.github.catvod.spider.merge.js.o.p p;
                public com.github.catvod.spider.merge.js.o.t q;
                public ArrayList r;
                public ArrayList s;
                public com.github.catvod.spider.merge.js.n.e t;
                public ArrayList u;
                public m0 v;
                public boolean w;
                public boolean x;
                public static final String[] y = {"mi", "mn", "mo", "ms", "mtext"};
                public static final String[] z = {"desc", "foreignObject", "title"};
                public static final String[] A = {"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
                public final ArrayList e = new ArrayList();
                public final m0 j = new m0(3, this);

                public static boolean B(com.github.catvod.spider.merge.js.o.p pVar) {
                    e0 e0Var = pVar.d;
                    if ("http://www.w3.org/1998/Math/MathML".equals(e0Var.a) && pVar.m("annotation-xml")) {
                        String strD = com.github.catvod.spider.merge.js.n.b.d(pVar.b("encoding"));
                        if (strD.equals("text/html") || strD.equals("application/xhtml+xml")) {
                            return true;
                        }
                    }
                    return "http://www.w3.org/2000/svg".equals(e0Var.a) && com.github.catvod.spider.merge.js.n.j.c(e0Var.b, z);
                }

                public static com.github.catvod.spider.merge.js.o.p M(com.github.catvod.spider.merge.js.o.p pVar) {
                    com.github.catvod.spider.merge.js.o.p pVar2 = new com.github.catvod.spider.merge.js.o.p(pVar.d, null, pVar.c().clone());
                    com.github.catvod.spider.merge.js.o.c0 c0VarC = pVar2.C();
                    if (c0VarC != null) {
                        c0VarC.d = -1;
                        c0VarC.e = -1;
                    }
                    return pVar2;
                }

                public final void A(n0 n0Var, boolean z2, boolean z3) {
                    com.github.catvod.spider.merge.js.o.t tVar = (com.github.catvod.spider.merge.js.o.t) g(n0Var, "http://www.w3.org/1999/xhtml", false);
                    if (!z3 || !C("template")) {
                        this.q = tVar;
                    }
                    j(tVar);
                    if (z2) {
                        return;
                    }
                    E();
                }

                public final boolean C(String str) {
                    return p(str) != null;
                }

                public final boolean D(String[] strArr) {
                    ArrayList arrayList = this.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (!com.github.catvod.spider.merge.js.n.j.d(((com.github.catvod.spider.merge.js.o.p) arrayList.get(size)).d.c, strArr)) {
                            return true;
                        }
                    }
                    return false;
                }

                public final com.github.catvod.spider.merge.js.o.p E() {
                    ArrayList arrayList = this.e;
                    return (com.github.catvod.spider.merge.js.o.p) arrayList.remove(arrayList.size() - 1);
                }

                public final void F(String str) {
                    for (int size = this.e.size() - 1; size >= 0; size--) {
                        e0 e0Var = E().d;
                        if (e0Var.c.equals(str) && e0Var.a.equals("http://www.w3.org/1999/xhtml")) {
                            return;
                        }
                    }
                }

                public final void G() {
                    if (this.s.size() > 0) {
                        ArrayList arrayList = this.s;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:82:0x0133  */
                /* JADX WARN: Code duplicated, block: B:85:0x0138  */
                /* JADX WARN: Code duplicated, block: B:87:0x013e  */
                /* JADX WARN: Code duplicated, block: B:94:0x015a  */
                public final boolean H(r0 r0Var) {
                    com.github.catvod.spider.merge.js.n.e eVar = this.t;
                    ArrayList arrayList = this.e;
                    boolean zC = true;
                    if (eVar != null) {
                        a0 a0Var = this.m;
                        x xVar = a0.g;
                        if (a0Var != xVar) {
                            int iA = com.github.catvod.spider.merge.js.o.g.a(r0Var.a);
                            if (iA == 0) {
                                l(this.m);
                                return false;
                            }
                            if (iA == 1) {
                                n0 n0Var = (n0) r0Var;
                                l3 l3VarH = T(n0Var).h();
                                com.github.catvod.spider.merge.js.o.p pVarX = x(n0Var);
                                if (l3VarH != null) {
                                    if (!n0Var.f) {
                                        this.c.m(l3VarH);
                                        this.n = this.m;
                                        this.m = xVar;
                                    } else if (h() == pVarX) {
                                        E();
                                    }
                                }
                                this.w = false;
                                return true;
                            }
                            if (iA != 2) {
                                if (iA == 3) {
                                    v((j0) r0Var);
                                    return true;
                                }
                                if (iA != 4) {
                                    if (iA != 6) {
                                        throw new IllegalStateException("Unexpected state: ".concat(p0.a(r0Var.a)));
                                    }
                                    l(this.m);
                                    k();
                                    return H(r0Var);
                                }
                                i0 i0Var = (i0) r0Var;
                                t(i0Var, false);
                                if (!com.github.catvod.spider.merge.js.n.j.f(i0Var.d.g())) {
                                    this.w = false;
                                }
                                return true;
                            }
                            String strM = ((m0) r0Var).m();
                            if (this.t == null) {
                                throw new com.github.catvod.spider.merge.js.m.h("Bug: noscript end tag processed with no island state");
                            }
                            if (strM.equals("noscript")) {
                                k();
                                return true;
                            }
                            com.github.catvod.spider.merge.js.n.e eVar2 = this.t;
                            if (eVar2 != null) {
                                for (int size = arrayList.size() - 1; size >= 0; size--) {
                                    com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                                    if (pVar == ((com.github.catvod.spider.merge.js.o.p) eVar2.b)) {
                                        break;
                                    }
                                    if (pVar.m(strM)) {
                                        if (!i(strM, "http://www.w3.org/1999/xhtml")) {
                                            l(this.m);
                                        }
                                        F(strM);
                                        return true;
                                    }
                                }
                            }
                            l(this.m);
                            return false;
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        com.github.catvod.spider.merge.js.o.p pVarH = h();
                        String str = pVarH.d.a;
                        if (!"http://www.w3.org/1999/xhtml".equals(str)) {
                            e0 e0Var = pVarH.d;
                            if ("http://www.w3.org/1998/Math/MathML".equals(e0Var.a) && com.github.catvod.spider.merge.js.n.j.d(e0Var.c, y)) {
                                if (r0Var.e()) {
                                    n0 n0Var2 = (n0) r0Var;
                                    if ("mglyph".equals(n0Var2.e) || "malignmark".equals(n0Var2.e)) {
                                        if (r0Var.a != 5) {
                                            zC = "http://www.w3.org/1998/Math/MathML".equals(str) ? r0Var.c() : r0Var.c();
                                        }
                                    }
                                } else if (r0Var.a != 5) {
                                    if ("http://www.w3.org/1998/Math/MathML".equals(str)) {
                                    }
                                }
                            } else if (("http://www.w3.org/1998/Math/MathML".equals(str) || !pVarH.m("annotation-xml") || !r0Var.e() || !"svg".equals(((n0) r0Var).e)) && (!B(pVarH) || (!r0Var.e() && r0Var.a != 5))) {
                            }
                        }
                    }
                    return (zC ? this.m : a0.w).d(r0Var, this);
                }

                public final boolean I(String str) {
                    r0 r0Var = this.f;
                    m0 m0Var = this.j;
                    if (r0Var == m0Var) {
                        m0 m0Var2 = new m0(3, this);
                        m0Var2.k(str);
                        return H(m0Var2);
                    }
                    m0Var.f();
                    m0Var.k(str);
                    return H(m0Var);
                }

                public final void J(String str) {
                    n0 n0Var = this.i;
                    if (this.f == n0Var) {
                        n0 n0Var2 = new n0(2, this);
                        n0Var2.k(str);
                        H(n0Var2);
                    } else {
                        n0Var.f();
                        n0Var.k(str);
                        H(n0Var);
                    }
                }

                public final void K(a0 a0Var) {
                    this.s.add(a0Var);
                }

                public final void L() {
                    com.github.catvod.spider.merge.js.o.p pVar;
                    boolean z2 = true;
                    if (this.r.size() > 0) {
                        ArrayList arrayList = this.r;
                        pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(arrayList.size() - 1);
                    } else {
                        pVar = null;
                    }
                    if (pVar == null) {
                        return;
                    }
                    ArrayList arrayList2 = this.e;
                    if (arrayList2.contains(pVar)) {
                        return;
                    }
                    int size = this.r.size();
                    int i = size - 12;
                    if (i < 0) {
                        i = 0;
                    }
                    int i2 = size - 1;
                    int i3 = i2;
                    while (i3 != i) {
                        i3--;
                        pVar = (com.github.catvod.spider.merge.js.o.p) this.r.get(i3);
                        if (pVar == null || arrayList2.contains(pVar)) {
                            z2 = false;
                            break;
                        }
                    }
                    while (true) {
                        if (!z2) {
                            i3++;
                            pVar = (com.github.catvod.spider.merge.js.o.p) this.r.get(i3);
                        }
                        com.github.catvod.spider.merge.js.m.g.e(pVar);
                        com.github.catvod.spider.merge.js.o.p pVarM = M(pVar);
                        j(pVarM);
                        this.r.set(i3, pVarM);
                        if (i3 == i2) {
                            return;
                        } else {
                            z2 = false;
                        }
                    }
                }

                public final void N(com.github.catvod.spider.merge.js.o.p pVar) {
                    for (int size = this.r.size() - 1; size >= 0; size--) {
                        if (((com.github.catvod.spider.merge.js.o.p) this.r.get(size)) == pVar) {
                            this.r.remove(size);
                            return;
                        }
                    }
                }

                public final void O(com.github.catvod.spider.merge.js.o.p pVar) {
                    ArrayList arrayList = this.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((com.github.catvod.spider.merge.js.o.p) arrayList.get(size)) == pVar) {
                            arrayList.remove(size);
                            return;
                        }
                    }
                }

                public final void P() {
                    if (!C("body")) {
                        com.github.catvod.spider.merge.js.o.i iVar = this.d;
                        com.github.catvod.spider.merge.js.o.p pVarN = iVar.N();
                        while (true) {
                            if (pVarN == null) {
                                pVarN = iVar.F("html");
                                break;
                            } else if (pVarN.m("html")) {
                                break;
                            } else {
                                pVarN = pVarN.n();
                            }
                        }
                        com.github.catvod.spider.merge.js.o.p pVarN2 = pVarN.N();
                        while (true) {
                            if (pVarN2 == null) {
                                pVarN2 = pVarN.F("body");
                                break;
                            } else if (pVarN2.m("body") || pVarN2.m("frameset")) {
                                break;
                            } else {
                                pVarN2 = pVarN2.n();
                            }
                        }
                        this.e.add(pVarN2);
                    }
                    this.m = a0.f;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:112:0x0176 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:113:0x0177 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:127:0x0137 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:16:0x0033  */
                /* JADX WARN: Code duplicated, block: B:96:0x0135 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:98:0x013c A[LOOP:0: B:6:0x0014->B:98:0x013c, LOOP_END] */
                public final boolean Q() {
                    String str;
                    a0 a0Var;
                    a0 a0Var2 = this.m;
                    ArrayList arrayList = this.e;
                    if (arrayList.size() == 0) {
                        this.m = a0.f;
                    }
                    int size = arrayList.size() - 1;
                    while (size >= 0) {
                        boolean z2 = size == 0;
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        if (pVar != null) {
                            e0 e0Var = pVar.d;
                            if ("http://www.w3.org/1999/xhtml".equals(e0Var.a)) {
                                str = e0Var.c;
                            } else {
                                str = "";
                            }
                        } else {
                            str = "";
                        }
                        str.getClass();
                        switch (str) {
                            case "frameset":
                                this.m = a0.s;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "template":
                                if (this.s.size() > 0) {
                                    ArrayList arrayList2 = this.s;
                                    a0Var = (a0) arrayList2.get(arrayList2.size() - 1);
                                } else {
                                    a0Var = null;
                                }
                                if (a0Var == null) {
                                    throw new com.github.catvod.spider.merge.js.m.h("Bug: no template insertion mode on stack!");
                                }
                                this.m = a0Var;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "select":
                                this.m = a0.o;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "colgroup":
                                this.m = a0.k;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "td":
                            case "th":
                                if (z2) {
                                    if (z2) {
                                        size--;
                                    } else {
                                        this.m = a0.f;
                                    }
                                    break;
                                } else {
                                    this.m = a0.n;
                                }
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "tr":
                                this.m = a0.m;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "body":
                                this.m = a0.f;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "head":
                                if (z2) {
                                    if (z2) {
                                        size--;
                                    } else {
                                        this.m = a0.f;
                                    }
                                    break;
                                } else {
                                    this.m = a0.d;
                                }
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "html":
                                this.m = this.p == null ? a0.c : a0.e;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "table":
                                this.m = a0.h;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "tbody":
                            case "tfoot":
                            case "thead":
                                this.m = a0.l;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            case "caption":
                                this.m = a0.j;
                                if (this.m != a0Var2) {
                                    return true;
                                }
                                return false;
                            default:
                                if (z2) {
                                    this.m = a0.f;
                                    if (this.m != a0Var2) {
                                        return true;
                                    }
                                    return false;
                                }
                                size--;
                                break;
                                break;
                        }
                    }
                    if (this.m != a0Var2) {
                        return true;
                    }
                    return false;
                }

                public final void R() {
                    com.github.catvod.spider.merge.js.n.e eVar = this.t;
                    if (eVar == null) {
                        throw new com.github.catvod.spider.merge.js.m.h("Bug: no noscript island state to restore");
                    }
                    this.t = null;
                    this.q = (com.github.catvod.spider.merge.js.o.t) eVar.c;
                }

                public final void S(n0 n0Var) {
                    this.t = new com.github.catvod.spider.merge.js.n.e(x(n0Var), this.q);
                    this.q = null;
                }

                public final e0 T(n0 n0Var) {
                    return this.h.d(n0Var.d.g(), n0Var.e, "http://www.w3.org/1999/xhtml", this.g.a);
                }

                public final com.github.catvod.spider.merge.js.o.p a(com.github.catvod.spider.merge.js.o.p pVar) {
                    ArrayList arrayList = this.e;
                    if (!arrayList.contains(pVar)) {
                        return null;
                    }
                    for (int size = arrayList.size() - 1; size > 0; size--) {
                        if (((com.github.catvod.spider.merge.js.o.p) arrayList.get(size)) == pVar) {
                            return (com.github.catvod.spider.merge.js.o.p) arrayList.get(size - 1);
                        }
                    }
                    return null;
                }

                public final void b(com.github.catvod.spider.merge.js.o.p pVar) {
                    int size = this.r.size();
                    int i = size - 13;
                    int i2 = 0;
                    if (i < 0) {
                        i = 0;
                    }
                    for (int i3 = size - 1; i3 >= i; i3--) {
                        com.github.catvod.spider.merge.js.o.p pVar2 = (com.github.catvod.spider.merge.js.o.p) this.r.get(i3);
                        if (pVar2 == null) {
                            return;
                        }
                        if (pVar.d.c.equals(pVar2.d.c) && pVar.c().equals(pVar2.c())) {
                            i2++;
                        }
                        if (i2 == 3) {
                            this.r.remove(i3);
                            return;
                        }
                    }
                }

                public final void c() {
                    while (!this.r.isEmpty()) {
                        int size = this.r.size();
                        if ((size > 0 ? (com.github.catvod.spider.merge.js.o.p) this.r.remove(size - 1) : null) == null) {
                            return;
                        }
                    }
                }

                public final void d(String... strArr) {
                    ArrayList arrayList = this.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        if ("http://www.w3.org/1999/xhtml".equals(pVar.d.a) && (com.github.catvod.spider.merge.js.n.j.c(pVar.d.c, strArr) || pVar.m("html"))) {
                            return;
                        }
                        E();
                    }
                }

                public final void e() {
                    d("table", "template");
                }

                public final void f() {
                    d("tr", "template");
                }

                public final com.github.catvod.spider.merge.js.o.p g(n0 n0Var, String str, boolean z2) {
                    com.github.catvod.spider.merge.js.o.c cVar = n0Var.g;
                    c0 c0Var = c0.d;
                    if (cVar != null && cVar.size() != 0) {
                        int i = 0;
                        if (!z2 && !this.g.b) {
                            for (int i2 = 0; i2 < cVar.a; i2++) {
                                String str2 = cVar.b[i2];
                                if (!com.github.catvod.spider.merge.js.o.c.i(str2)) {
                                    cVar.b[i2] = com.github.catvod.spider.merge.js.n.b.c(str2);
                                }
                            }
                        }
                        c0 c0Var2 = this.g;
                        if (cVar.a != 0) {
                            boolean z3 = c0Var2.b;
                            int i3 = 0;
                            while (i < cVar.a) {
                                String str3 = cVar.b[i];
                                i++;
                                int i4 = i;
                                while (i4 < cVar.a) {
                                    String str4 = cVar.b[i4];
                                    if (z3 ? str3.equals(str4) : str3.equalsIgnoreCase(str4)) {
                                        i3++;
                                        cVar.k(i4);
                                        i4--;
                                    }
                                    i4++;
                                }
                            }
                            i = i3;
                        }
                        if (i > 0) {
                            m("Dropped duplicate attribute(s) in tag [%s]", n0Var.e);
                        }
                        n0Var.j(z2 ? c0Var : this.g);
                    }
                    String strG = n0Var.d.g();
                    String str5 = n0Var.e;
                    if (!z2) {
                        c0Var = this.g;
                    }
                    e0 e0VarD = this.h.d(strG, str5, str, c0Var.a);
                    return e0VarD.c.equals("form") ? new com.github.catvod.spider.merge.js.o.t(e0VarD, cVar) : new com.github.catvod.spider.merge.js.o.p(e0VarD, null, cVar);
                }

                public final com.github.catvod.spider.merge.js.o.p h() {
                    ArrayList arrayList = this.e;
                    return (com.github.catvod.spider.merge.js.o.p) arrayList.get(arrayList.size() - 1);
                }

                public final boolean i(String str, String str2) {
                    if (!q()) {
                        return false;
                    }
                    com.github.catvod.spider.merge.js.o.p pVarH = h();
                    return pVarH.d.c.equals(str) && pVarH.d.a.equals(str2);
                }

                /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
                /* JADX WARN: Code duplicated, block: B:55:0x00e4  */
                /* JADX WARN: Code duplicated, block: B:58:0x00f8  */
                /* JADX WARN: Code duplicated, block: B:81:0x015e A[EDGE_INSN: B:102:0x015e->B:81:0x015e BREAK  A[LOOP:1: B:63:0x0114->B:68:0x0124]] */
                /* JADX WARN: Code duplicated, block: B:83:0x0164  */
                /* JADX WARN: Code duplicated, block: B:85:0x0177  */
                /* JADX WARN: Code duplicated, block: B:87:0x017f  */
                /* JADX WARN: Multi-variable type inference failed */
                public final void j(com.github.catvod.spider.merge.js.o.p pVar) {
                    ArrayList arrayList;
                    com.github.catvod.spider.merge.js.o.p pVarA;
                    boolean z2;
                    com.github.catvod.spider.merge.js.o.p pVar2;
                    int iB;
                    com.github.catvod.spider.merge.js.o.w[] wVarArr;
                    com.github.catvod.spider.merge.js.o.w wVar;
                    List listI;
                    com.github.catvod.spider.merge.js.o.p pVarW;
                    com.github.catvod.spider.merge.js.o.w wVar2;
                    com.github.catvod.spider.merge.js.o.p pVar3;
                    com.github.catvod.spider.merge.js.o.n nVar;
                    e0 e0Var = pVar.d;
                    this.a.getClass();
                    while (true) {
                        arrayList = this.e;
                        if (arrayList.size() < 512) {
                            break;
                        }
                        com.github.catvod.spider.merge.js.o.p pVarE = E();
                        if (pVarE == this.p) {
                            this.p = null;
                        }
                        if (pVarE == this.q) {
                            this.q = null;
                        }
                        N(pVarE);
                        if (pVarE.m("template")) {
                            c();
                            if (this.s.size() > 0) {
                                G();
                            }
                            Q();
                        } else {
                            com.github.catvod.spider.merge.js.n.e eVar = this.t;
                            if (eVar != null && pVarE == ((com.github.catvod.spider.merge.js.o.p) eVar.b)) {
                                R();
                            }
                        }
                    }
                    if (this.q != null && e0Var.a.equals("http://www.w3.org/1999/xhtml") && com.github.catvod.spider.merge.js.n.j.d(e0Var.c, A)) {
                        this.q.j.add(pVar);
                    }
                    if (this.a.a.a() && pVar.k("xmlns") && !pVar.b("xmlns").equals(e0Var.a)) {
                        m("Invalid xmlns attribute [%s] on tag [%s]", pVar.b("xmlns"), e0Var.b);
                    }
                    com.github.catvod.spider.merge.js.o.p pVarH = q() ? h() : this.d;
                    if (this.x && com.github.catvod.spider.merge.js.n.j.d(pVarH.d.c, b.I)) {
                        com.github.catvod.spider.merge.js.o.p pVarP = p("table");
                        int i = 1;
                        if (pVarP != null) {
                            pVarA = pVarP.a;
                            if (pVarA != null) {
                                z2 = true;
                            } else {
                                pVarA = a(pVarP);
                            }
                            if (z2) {
                                com.github.catvod.spider.merge.js.m.g.e(pVarP);
                                com.github.catvod.spider.merge.js.m.g.e(pVarP.a);
                                if (pVar.a == pVarP.a) {
                                    pVar.y();
                                }
                                pVar2 = pVarP.a;
                                iB = pVarP.B();
                                wVarArr = new com.github.catvod.spider.merge.js.o.w[]{pVar};
                                pVar2.getClass();
                                wVar = wVarArr[0];
                                if (wVar != null) {
                                    throw new com.github.catvod.spider.merge.js.m.h("Array must not contain any null objects");
                                }
                                pVar2.D(wVar);
                                listI = pVar2.i();
                                pVarW = wVarArr[0].w();
                                if (pVarW == null && pVarW.e.size() == 1) {
                                    List listI2 = pVarW.i();
                                    int i2 = 1;
                                    while (true) {
                                        int i3 = i2 - 1;
                                        if (i2 <= 0) {
                                            int size = pVarW.e.size();
                                            int i4 = 0;
                                            while (true) {
                                                nVar = pVarW.e;
                                                if (i4 >= size) {
                                                    break;
                                                }
                                                ((com.github.catvod.spider.merge.js.o.w) nVar.get(i4)).a = null;
                                                i4++;
                                            }
                                            nVar.clear();
                                            ((ArrayList) listI).addAll(iB, Arrays.asList(wVarArr));
                                            while (true) {
                                                int i5 = i - 1;
                                                if (i <= 0) {
                                                    break;
                                                }
                                                com.github.catvod.spider.merge.js.o.w wVar3 = wVarArr[i5];
                                                com.github.catvod.spider.merge.js.o.p pVar4 = wVar3.a;
                                                if (pVar4 != null) {
                                                    pVar4.z(wVar3);
                                                }
                                                wVar3.a = pVar2;
                                                i = i5;
                                            }
                                            pVar2.e.a = false;
                                        } else if (wVarArr[i3] != ((ArrayList) listI2).get(i3)) {
                                            break;
                                        } else {
                                            i2 = i3;
                                        }
                                    }
                                    wVar2 = wVarArr[0];
                                    pVar3 = wVar2.a;
                                    if (pVar3 != null) {
                                        pVar3.z(wVar2);
                                    }
                                    wVar2.a = pVar2;
                                    ((ArrayList) listI).addAll(iB, Arrays.asList(wVarArr));
                                    pVar2.e.a = false;
                                } else {
                                    wVar2 = wVarArr[0];
                                    pVar3 = wVar2.a;
                                    if (pVar3 != null) {
                                        pVar3.z(wVar2);
                                    }
                                    wVar2.a = pVar2;
                                    ((ArrayList) listI).addAll(iB, Arrays.asList(wVarArr));
                                    pVar2.e.a = false;
                                }
                            } else {
                                pVarA.E(pVar);
                            }
                        } else {
                            pVarA = (com.github.catvod.spider.merge.js.o.p) arrayList.get(0);
                        }
                        z2 = false;
                        if (z2) {
                            com.github.catvod.spider.merge.js.m.g.e(pVarP);
                            com.github.catvod.spider.merge.js.m.g.e(pVarP.a);
                            if (pVar.a == pVarP.a) {
                                pVar.y();
                            }
                            pVar2 = pVarP.a;
                            iB = pVarP.B();
                            wVarArr = new com.github.catvod.spider.merge.js.o.w[]{pVar};
                            pVar2.getClass();
                            wVar = wVarArr[0];
                            if (wVar != null) {
                                throw new com.github.catvod.spider.merge.js.m.h("Array must not contain any null objects");
                            }
                            pVar2.D(wVar);
                            listI = pVar2.i();
                            pVarW = wVarArr[0].w();
                            if (pVarW == null) {
                                wVar2 = wVarArr[0];
                                pVar3 = wVar2.a;
                                if (pVar3 != null) {
                                    pVar3.z(wVar2);
                                }
                                wVar2.a = pVar2;
                                ((ArrayList) listI).addAll(iB, Arrays.asList(wVarArr));
                                pVar2.e.a = false;
                            } else {
                                wVar2 = wVarArr[0];
                                pVar3 = wVar2.a;
                                if (pVar3 != null) {
                                    pVar3.z(wVar2);
                                }
                                wVar2.a = pVar2;
                                ((ArrayList) listI).addAll(iB, Arrays.asList(wVarArr));
                                pVar2.e.a = false;
                            }
                        } else {
                            pVarA.E(pVar);
                        }
                    } else {
                        pVarH.E(pVar);
                    }
                    arrayList.add(pVar);
                }

                public final void k() {
                    com.github.catvod.spider.merge.js.n.e eVar = this.t;
                    if (eVar == null) {
                        throw new com.github.catvod.spider.merge.js.m.h("Bug: noscript fallback closed with no island state");
                    }
                    com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) eVar.b;
                    ArrayList arrayList = this.e;
                    int size = arrayList.size();
                    do {
                        size--;
                        if (size < 0) {
                            size = -1;
                            break;
                        }
                    } while (arrayList.get(size) != pVar);
                    if (size == -1) {
                        l(this.m);
                        R();
                        return;
                    }
                    if (arrayList.get(arrayList.size() - 1) != pVar) {
                        l(this.m);
                    }
                    while (arrayList.size() > size) {
                        E();
                    }
                    R();
                }

                public final void l(a0 a0Var) {
                    if (this.a.a.a()) {
                        this.a.a.add(new com.github.catvod.spider.merge.js.n.e(this.b, "Unexpected %s token [%s] when in state [%s]", new Object[]{this.f.getClass().getSimpleName(), this.f, a0Var}));
                    }
                }

                public final void m(String str, Object... objArr) {
                    b0 b0Var = this.a.a;
                    if (b0Var.a()) {
                        b0Var.add(new com.github.catvod.spider.merge.js.n.e(this.b, str, objArr));
                    }
                }

                public final void n(String str) {
                    while (q() && h().d.b(32)) {
                        if (str != null && i(str, "http://www.w3.org/1999/xhtml")) {
                            return;
                        } else {
                            E();
                        }
                    }
                }

                public final void o(boolean z2) {
                    int i = z2 ? 64 : 32;
                    while (q() && h().d.b(i)) {
                        E();
                    }
                }

                public final com.github.catvod.spider.merge.js.o.p p(String str) {
                    ArrayList arrayList = this.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        e0 e0Var = pVar.d;
                        if (e0Var.c.equals(str) && e0Var.a.equals("http://www.w3.org/1999/xhtml")) {
                            return pVar;
                        }
                    }
                    return null;
                }

                public final boolean q() {
                    return !this.e.isEmpty();
                }

                public final boolean r(String str) {
                    ArrayList arrayList = this.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        if (pVar.d.c.equals(str)) {
                            return true;
                        }
                        if (!pVar.d.b(16)) {
                            return false;
                        }
                    }
                    return false;
                }

                public final boolean s(String str, int i) {
                    ArrayList arrayList = this.e;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        com.github.catvod.spider.merge.js.o.p pVar = (com.github.catvod.spider.merge.js.o.p) arrayList.get(size);
                        e0 e0Var = pVar.d;
                        if ("http://www.w3.org/1999/xhtml".equals(e0Var.a) && pVar.d.c.equals(str)) {
                            return true;
                        }
                        if (e0Var.b(i)) {
                            return false;
                        }
                    }
                    return false;
                }

                public final void t(i0 i0Var, boolean z2) {
                    com.github.catvod.spider.merge.js.n.e eVar = i0Var.d;
                    String strG = eVar.g();
                    if (strG.indexOf(0) != -1) {
                        String strReplace = z2 ? strG.replace((char) 0, (char) 65533) : strG.replace(i0.e, "");
                        eVar.f();
                        eVar.b = strReplace;
                    }
                    u(i0Var, q() ? h() : this.d);
                }

                public final String toString() {
                    StringBuilder sb = new StringBuilder("TreeBuilder{currentToken=");
                    sb.append(this.f);
                    sb.append(", state=");
                    sb.append(this.m);
                    sb.append(", currentElement=");
                    sb.append(q() ? h() : "none");
                    sb.append('}');
                    return sb.toString();
                }

                public final void u(i0 i0Var, com.github.catvod.spider.merge.js.o.p pVar) {
                    com.github.catvod.spider.merge.js.o.w fVar;
                    String strG = i0Var.d.g();
                    if (i0Var instanceof h0) {
                        fVar = new com.github.catvod.spider.merge.js.o.d(strG);
                    } else {
                        fVar = pVar.d.c(256) ? new com.github.catvod.spider.merge.js.o.f(strG) : new com.github.catvod.spider.merge.js.o.e0(strG);
                    }
                    pVar.E(fVar);
                }

                public final void v(j0 j0Var) {
                    w(j0Var, q() ? h() : this.d);
                }

                public final void w(j0 j0Var, com.github.catvod.spider.merge.js.o.p pVar) {
                    pVar.E(new com.github.catvod.spider.merge.js.o.e(j0Var.d.g()));
                }

                public final com.github.catvod.spider.merge.js.o.p x(n0 n0Var) {
                    com.github.catvod.spider.merge.js.o.p pVarG = g(n0Var, "http://www.w3.org/1999/xhtml", false);
                    e0 e0Var = pVarG.d;
                    j(pVarG);
                    if (n0Var.f) {
                        e0Var.d |= 32;
                        if (!e0Var.d()) {
                            if ((e0Var.d & 1) == 0 || !e0Var.e()) {
                                t0 t0Var = this.c;
                                Object[] objArr = {e0Var.c};
                                b0 b0Var = t0Var.b;
                                if (b0Var.a()) {
                                    b0Var.add(new com.github.catvod.spider.merge.js.n.e(t0Var.a, "Tag [%s] cannot be self-closing; not a void tag", objArr));
                                }
                            } else {
                                this.c.m(l3.a);
                                t0 t0Var2 = this.c;
                                m0 m0Var = this.v;
                                m0Var.f();
                                m0Var.k(e0Var.b);
                                t0Var2.f(m0Var);
                            }
                        }
                    }
                    if (e0Var.d()) {
                        E();
                    }
                    return pVarG;
                }

                public final com.github.catvod.spider.merge.js.o.p y(n0 n0Var) {
                    com.github.catvod.spider.merge.js.o.p pVarG = g(n0Var, "http://www.w3.org/1999/xhtml", false);
                    j(pVarG);
                    E();
                    return pVarG;
                }

                public final void z(n0 n0Var, String str) {
                    com.github.catvod.spider.merge.js.o.p pVarG = g(n0Var, str, true);
                    j(pVarG);
                    if (n0Var.f) {
                        pVarG.d.d |= 32;
                        E();
                    }
                }
            }
