            package com.github.catvod.spider.merge.H;

            import com.base.model.proto.DramaDetailProto;
            import com.google.protobuf.DescriptorProtos;
            import java.util.ArrayList;
            
            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* JADX INFO: loaded from: classes.dex */
            abstract class c {
                public static final k a;
                public static final q b;
                public static final r c;
                public static final s d;
                public static final t e;
                public static final u f;
                public static final v g;
                public static final w h;
                public static final x i;
                public static final a j;
                public static final b k;
                public static final C0002c l;
                public static final d m;
                public static final e n;
                public static final f o;
                public static final g p;
                public static final h q;
                public static final i r;
                public static final j s;
                public static final l t;
                public static final m u;
                public static final n v;
                public static final o w;
                public static final p x;
                private static final String y;
                private static final /* synthetic */ c[] z;

                final enum a extends c {
                    a() {
                        super("InTableText", 9, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar = c.g;
                        if (iVar.a == 5) {
                            com.github.catvod.spider.merge.H.i.b bVar2 = (com.github.catvod.spider.merge.H.i.b) iVar;
                            if (bVar2.l().equals(c.y)) {
                                bVar.r(this);
                                return false;
                            }
                            ((ArrayList) bVar.A()).add(bVar2.l());
                            return true;
                        }
                        if (((ArrayList) bVar.A()).size() > 0) {
                            for (String str : (ArrayList) bVar.A()) {
                                if (com.github.catvod.spider.merge.F.b.d(str)) {
                                    com.github.catvod.spider.merge.H.i.b bVar3 = new com.github.catvod.spider.merge.H.i.b();
                                    bVar3.k(str);
                                    bVar.I(bVar3);
                                } else {
                                    bVar.r(this);
                                    if (com.github.catvod.spider.merge.F.b.c(bVar.a().h0(), y.A)) {
                                        bVar.o0(true);
                                        com.github.catvod.spider.merge.H.i.b bVar4 = new com.github.catvod.spider.merge.H.i.b();
                                        bVar4.k(str);
                                        bVar.d0(bVar4, cVar);
                                        bVar.o0(false);
                                    } else {
                                        com.github.catvod.spider.merge.H.i.b bVar5 = new com.github.catvod.spider.merge.H.i.b();
                                        bVar5.k(str);
                                        bVar.d0(bVar5, cVar);
                                    }
                                }
                            }
                            bVar.U();
                        }
                        bVar.s0(bVar.Y());
                        return bVar.e(iVar);
                    }
                }

                final enum b extends c {
                    b() {
                        super("InCaption", 10, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (iVar.f()) {
                            com.github.catvod.spider.merge.H.i.f fVar = (com.github.catvod.spider.merge.H.i.f) iVar;
                            if (fVar.e.equals("caption")) {
                                if (!bVar.G(fVar.e)) {
                                    bVar.r(this);
                                    return false;
                                }
                                bVar.v(false);
                                if (!bVar.b("caption")) {
                                    bVar.r(this);
                                }
                                bVar.a0("caption");
                                bVar.l();
                                bVar.s0(c.i);
                                return true;
                            }
                        }
                        if ((iVar.g() && com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.g) iVar).e, y.y)) || (iVar.f() && ((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("table"))) {
                            bVar.r(this);
                            if (bVar.f("caption")) {
                                return bVar.e(iVar);
                            }
                            return true;
                        }
                        if (!iVar.f() || !com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.f) iVar).e, y.J)) {
                            return bVar.d0(iVar, c.g);
                        }
                        bVar.r(this);
                        return false;
                    }
                }

                /* JADX INFO: renamed from: com.github.catvod.spider.merge.H.c$c, reason: collision with other inner class name */
                final enum C0002c extends c {
                    C0002c() {
                        super("InColumnGroup", 11, null);
                    }

                    private boolean e(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (!bVar.b("colgroup")) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.Z();
                        bVar.s0(c.i);
                        bVar.e(iVar);
                        return true;
                    }

                    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
                    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        s sVar = c.d;
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        int iA = com.github.catvod.spider.merge.t.g.a(iVar.a);
                        if (iA != 0) {
                            byte b = 0;
                            if (iA == 1) {
                                com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                                String str = gVar.e;
                                str.getClass();
                                int iHashCode = str.hashCode();
                                if (iHashCode != -1321546630) {
                                    if (iHashCode != 98688) {
                                        if (iHashCode == 3213227 && str.equals("html")) {
                                            b = 2;
                                        } else {
                                            b = -1;
                                        }
                                    } else if (str.equals("col")) {
                                        b = 1;
                                    } else {
                                        b = -1;
                                    }
                                } else if (!str.equals("template")) {
                                    b = -1;
                                }
                                if (b == 0) {
                                    bVar.d0(iVar, sVar);
                                } else {
                                    if (b != 1) {
                                        return b != 2 ? e(iVar, bVar) : bVar.d0(iVar, c.g);
                                    }
                                    bVar.K(gVar);
                                }
                            } else if (iA == 2) {
                                String str2 = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                                str2.getClass();
                                if (str2.equals("template")) {
                                    bVar.d0(iVar, sVar);
                                } else {
                                    if (!str2.equals("colgroup")) {
                                        return e(iVar, bVar);
                                    }
                                    if (!bVar.b(str2)) {
                                        bVar.r(this);
                                        return false;
                                    }
                                    bVar.Z();
                                    bVar.s0(c.i);
                                }
                            } else {
                                if (iA != 3) {
                                    if (iA == 5 && bVar.b("html")) {
                                        return true;
                                    }
                                    return e(iVar, bVar);
                                }
                                bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            }
                        } else {
                            bVar.r(this);
                        }
                        return true;
                    }
                }

                final enum d extends c {
                    d() {
                        super("InTableBody", 12, null);
                    }

                    private boolean e(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (!bVar.G("tbody") && !bVar.G("thead") && !bVar.C("tfoot", null)) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.n();
                        bVar.f(bVar.a().h0());
                        return bVar.e(iVar);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar = c.i;
                        int iA = com.github.catvod.spider.merge.t.g.a(iVar.a);
                        if (iA == 1) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str = gVar.e;
                            if (!str.equals("tr")) {
                                if (!com.github.catvod.spider.merge.F.b.c(str, y.v)) {
                                    return com.github.catvod.spider.merge.F.b.c(str, y.B) ? e(iVar, bVar) : bVar.d0(iVar, cVar);
                                }
                                bVar.r(this);
                                bVar.h("tr");
                                return bVar.e(gVar);
                            }
                            bVar.n();
                            bVar.H(gVar);
                            bVar.s0(c.n);
                        } else {
                            if (iA != 2) {
                                return bVar.d0(iVar, cVar);
                            }
                            String str2 = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                            if (!com.github.catvod.spider.merge.F.b.c(str2, y.H)) {
                                if (str2.equals("table")) {
                                    return e(iVar, bVar);
                                }
                                if (!com.github.catvod.spider.merge.F.b.c(str2, y.C)) {
                                    return bVar.d0(iVar, cVar);
                                }
                                bVar.r(this);
                                return false;
                            }
                            if (!bVar.G(str2)) {
                                bVar.r(this);
                                return false;
                            }
                            bVar.n();
                            bVar.Z();
                            bVar.s0(cVar);
                        }
                        return true;
                    }
                }

                final enum e extends c {
                    e() {
                        super("InRow", 13, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        d dVar = c.m;
                        x xVar = c.i;
                        if (iVar.g()) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str = gVar.e;
                            if (com.github.catvod.spider.merge.F.b.c(str, y.v)) {
                                bVar.p();
                                bVar.H(gVar);
                                bVar.s0(c.o);
                                bVar.N();
                                return true;
                            }
                            if (!com.github.catvod.spider.merge.F.b.c(str, y.D)) {
                                return bVar.d0(iVar, xVar);
                            }
                            if (bVar.f("tr")) {
                                return bVar.e(iVar);
                            }
                            return false;
                        }
                        if (!iVar.f()) {
                            return bVar.d0(iVar, xVar);
                        }
                        String str2 = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                        if (str2.equals("tr")) {
                            if (!bVar.G(str2)) {
                                bVar.r(this);
                                return false;
                            }
                        } else {
                            if (str2.equals("table")) {
                                if (bVar.f("tr")) {
                                    return bVar.e(iVar);
                                }
                                return false;
                            }
                            if (!com.github.catvod.spider.merge.F.b.c(str2, y.s)) {
                                if (!com.github.catvod.spider.merge.F.b.c(str2, y.E)) {
                                    return bVar.d0(iVar, xVar);
                                }
                                bVar.r(this);
                                return false;
                            }
                            if (!bVar.G(str2) || !bVar.G("tr")) {
                                bVar.r(this);
                                return false;
                            }
                        }
                        bVar.p();
                        bVar.Z();
                        bVar.s0(dVar);
                        return true;
                    }
                }

                final enum f extends c {
                    f() {
                        super("InCell", 14, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        e eVar = c.n;
                        v vVar = c.g;
                        if (!iVar.f()) {
                            if (!iVar.g() || !com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.g) iVar).e, y.y)) {
                                return bVar.d0(iVar, vVar);
                            }
                            if (bVar.G("td") || bVar.G("th")) {
                                bVar.f(bVar.G("td") ? "td" : "th");
                                return bVar.e(iVar);
                            }
                            bVar.r(this);
                            return false;
                        }
                        String str = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                        if (!com.github.catvod.spider.merge.F.b.c(str, y.v)) {
                            if (com.github.catvod.spider.merge.F.b.c(str, y.w)) {
                                bVar.r(this);
                                return false;
                            }
                            if (!com.github.catvod.spider.merge.F.b.c(str, y.x)) {
                                return bVar.d0(iVar, vVar);
                            }
                            if (bVar.G(str)) {
                                bVar.f(bVar.G("td") ? "td" : "th");
                                return bVar.e(iVar);
                            }
                            bVar.r(this);
                            return false;
                        }
                        if (!bVar.G(str)) {
                            bVar.r(this);
                            bVar.s0(eVar);
                            return false;
                        }
                        bVar.v(false);
                        if (!bVar.b(str)) {
                            bVar.r(this);
                        }
                        bVar.a0(str);
                        bVar.l();
                        bVar.s0(eVar);
                        return true;
                    }
                }

                final enum g extends c {
                    g() {
                        super("InSelect", 15, null);
                    }

                    /* JADX WARN: Code duplicated, block: B:66:0x00d3  */
                    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar = c.d;
                        int iA = com.github.catvod.spider.merge.t.g.a(iVar.a);
                        if (iA == 0) {
                            bVar.r(this);
                            return false;
                        }
                        if (iA == 1) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str = gVar.e;
                            if (str.equals("html")) {
                                return bVar.d0(gVar, c.g);
                            }
                            if (!str.equals("option")) {
                                if (!str.equals("optgroup")) {
                                    if (str.equals("select")) {
                                        bVar.r(this);
                                        return bVar.f("select");
                                    }
                                    if (com.github.catvod.spider.merge.F.b.c(str, y.F)) {
                                        bVar.r(this);
                                        if (!bVar.E("select")) {
                                            return false;
                                        }
                                        bVar.f("select");
                                        return bVar.e(gVar);
                                    }
                                    if (str.equals("script") || str.equals("template")) {
                                        return bVar.d0(iVar, cVar);
                                    }
                                    bVar.r(this);
                                    return false;
                                }
                                if (bVar.b("option")) {
                                    bVar.f("option");
                                }
                                if (bVar.b("optgroup")) {
                                    bVar.f("optgroup");
                                }
                            } else if (bVar.b("option")) {
                                bVar.f("option");
                            }
                            bVar.H(gVar);
                        } else if (iA == 2) {
                            String str2 = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                            str2.getClass();
                            byte b = -1;
                            switch (str2.hashCode()) {
                                case -1321546630:
                                    if (str2.equals("template")) {
                                        b = 0;
                                    }
                                    break;
                                case -1010136971:
                                    if (str2.equals("option")) {
                                        b = 1;
                                    }
                                    break;
                                case -906021636:
                                    if (str2.equals("select")) {
                                        b = 2;
                                    }
                                    break;
                                case -80773204:
                                    if (str2.equals("optgroup")) {
                                        b = 3;
                                    }
                                    break;
                            }
                            if (b == 0) {
                                return bVar.d0(iVar, cVar);
                            }
                            if (b != 1) {
                                if (b != 2) {
                                    if (b != 3) {
                                        bVar.r(this);
                                        return false;
                                    }
                                    if (bVar.b("option") && bVar.j(bVar.a()) != null && bVar.j(bVar.a()).h0().equals("optgroup")) {
                                        bVar.f("option");
                                    }
                                    if (bVar.b("optgroup")) {
                                        bVar.Z();
                                    } else {
                                        bVar.r(this);
                                    }
                                } else {
                                    if (!bVar.E(str2)) {
                                        bVar.r(this);
                                        return false;
                                    }
                                    bVar.a0(str2);
                                    bVar.m0();
                                }
                            } else if (bVar.b("option")) {
                                bVar.Z();
                            } else {
                                bVar.r(this);
                            }
                        } else if (iA == 3) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                        } else if (iA == 4) {
                            com.github.catvod.spider.merge.H.i.b bVar2 = (com.github.catvod.spider.merge.H.i.b) iVar;
                            if (bVar2.l().equals(c.y)) {
                                bVar.r(this);
                                return false;
                            }
                            bVar.I(bVar2);
                        } else {
                            if (iA != 5) {
                                bVar.r(this);
                                return false;
                            }
                            if (!bVar.b("html")) {
                                bVar.r(this);
                            }
                        }
                        return true;
                    }
                }

                final enum h extends c {
                    h() {
                        super("InSelectInTable", 16, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (iVar.g() && com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.g) iVar).e, y.G)) {
                            bVar.r(this);
                            bVar.a0("select");
                            bVar.m0();
                            return bVar.e(iVar);
                        }
                        if (iVar.f()) {
                            com.github.catvod.spider.merge.H.i.f fVar = (com.github.catvod.spider.merge.H.i.f) iVar;
                            if (com.github.catvod.spider.merge.F.b.c(fVar.e, y.G)) {
                                bVar.r(this);
                                if (!bVar.G(fVar.e)) {
                                    return false;
                                }
                                bVar.a0("select");
                                bVar.m0();
                                return bVar.e(iVar);
                            }
                        }
                        return bVar.d0(iVar, c.p);
                    }
                }

                final enum i extends c {
                    i() {
                        super("InTemplate", 17, null);
                    }

                    /* JADX WARN: Code duplicated, block: B:53:0x00e5  */
                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        s sVar = c.d;
                        v vVar = c.g;
                        int iA = com.github.catvod.spider.merge.t.g.a(iVar.a);
                        if (iA == 0) {
                            bVar.d0(iVar, vVar);
                        } else {
                            if (iA == 1) {
                                String str = ((com.github.catvod.spider.merge.H.i.g) iVar).e;
                                if (!com.github.catvod.spider.merge.F.b.c(str, y.K)) {
                                    if (com.github.catvod.spider.merge.F.b.c(str, y.L)) {
                                        bVar.b0();
                                        x xVar = c.i;
                                        bVar.f0(xVar);
                                        bVar.s0(xVar);
                                        return bVar.e(iVar);
                                    }
                                    if (str.equals("col")) {
                                        bVar.b0();
                                        C0002c c0002c = c.l;
                                        bVar.f0(c0002c);
                                        bVar.s0(c0002c);
                                        return bVar.e(iVar);
                                    }
                                    if (str.equals("tr")) {
                                        bVar.b0();
                                        d dVar = c.m;
                                        bVar.f0(dVar);
                                        bVar.s0(dVar);
                                        return bVar.e(iVar);
                                    }
                                    if (!str.equals("td") && !str.equals("th")) {
                                        bVar.b0();
                                        bVar.f0(vVar);
                                        bVar.s0(vVar);
                                        return bVar.e(iVar);
                                    }
                                    bVar.b0();
                                    e eVar = c.n;
                                    bVar.f0(eVar);
                                    bVar.s0(eVar);
                                    return bVar.e(iVar);
                                }
                            } else if (iA != 2) {
                                if (iA != 3 && iA != 4) {
                                    if (iA != 5 || !bVar.W("template")) {
                                        return true;
                                    }
                                    bVar.r(this);
                                    bVar.a0("template");
                                    bVar.l();
                                    bVar.b0();
                                    bVar.m0();
                                    if (bVar.q0() == c.r || bVar.r0() >= 12) {
                                        return true;
                                    }
                                    return bVar.e(iVar);
                                }
                                bVar.d0(iVar, vVar);
                            } else if (!((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("template")) {
                                bVar.r(this);
                                return false;
                            }
                            bVar.d0(iVar, sVar);
                        }
                        return true;
                    }
                }

                final enum j extends c {
                    j() {
                        super("AfterBody", 18, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (iVar.d()) {
                            bVar.r(this);
                            return false;
                        }
                        if (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("html")) {
                            return bVar.d0(iVar, c.g);
                        }
                        if (iVar.f() && ((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("html")) {
                            bVar.getClass();
                            if (bVar.W("html")) {
                                bVar.a0("html");
                            }
                            bVar.s0(c.v);
                            return true;
                        }
                        if (iVar.e()) {
                            return true;
                        }
                        bVar.r(this);
                        bVar.l0();
                        return bVar.e(iVar);
                    }
                }

                final enum k extends c {
                    k() {
                        super("Initial", 0, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        q qVar = c.b;
                        if (c.a(iVar)) {
                            return true;
                        }
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                        } else {
                            if (!iVar.d()) {
                                bVar.s0(qVar);
                                return bVar.e(iVar);
                            }
                            com.github.catvod.spider.merge.H.i.d dVar = (com.github.catvod.spider.merge.H.i.d) iVar;
                            com.github.catvod.spider.merge.G.g gVar = new com.github.catvod.spider.merge.G.g(bVar.h.d(dVar.d.toString()), dVar.f.toString(), dVar.g.toString());
                            gVar.L(dVar.e);
                            bVar.d.M(gVar);
                            if (dVar.h) {
                                bVar.d.B0();
                            }
                            bVar.s0(qVar);
                        }
                        return true;
                    }
                }

                final enum l extends c {
                    l() {
                        super("InFrameset", 19, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar;
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                        } else if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                        } else {
                            if (iVar.d()) {
                                bVar.r(this);
                                return false;
                            }
                            if (iVar.g()) {
                                com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                                String str = gVar.e;
                                str.getClass();
                                switch (str) {
                                    case "frameset":
                                        bVar.H(gVar);
                                        break;
                                    case "html":
                                        cVar = c.g;
                                        return bVar.d0(gVar, cVar);
                                    case "frame":
                                        bVar.K(gVar);
                                        break;
                                    case "noframes":
                                        cVar = c.d;
                                        return bVar.d0(gVar, cVar);
                                    default:
                                        bVar.r(this);
                                        return false;
                                }
                            } else if (iVar.f() && ((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("frameset")) {
                                if (bVar.b("html")) {
                                    bVar.r(this);
                                    return false;
                                }
                                bVar.Z();
                                if (!bVar.b("frameset")) {
                                    bVar.s0(c.u);
                                }
                            } else {
                                if (!iVar.e()) {
                                    bVar.r(this);
                                    return false;
                                }
                                if (!bVar.b("html")) {
                                    bVar.r(this);
                                }
                            }
                        }
                        return true;
                    }
                }

                final enum m extends c {
                    m() {
                        super("AfterFrameset", 20, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar;
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (iVar.d()) {
                            bVar.r(this);
                            return false;
                        }
                        if (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("html")) {
                            cVar = c.g;
                        } else {
                            if (iVar.f() && ((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("html")) {
                                bVar.s0(c.w);
                                return true;
                            }
                            if (!iVar.g() || !((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("noframes")) {
                                if (iVar.e()) {
                                    return true;
                                }
                                bVar.r(this);
                                return false;
                            }
                            cVar = c.d;
                        }
                        return bVar.d0(iVar, cVar);
                    }
                }

                final enum n extends c {
                    n() {
                        super("AfterAfterBody", 21, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (iVar.d() || (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("html"))) {
                            return bVar.d0(iVar, c.g);
                        }
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.e()) {
                            return true;
                        }
                        bVar.r(this);
                        bVar.l0();
                        return bVar.e(iVar);
                    }
                }

                final enum o extends c {
                    o() {
                        super("AfterAfterFrameset", 22, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (iVar.d() || c.a(iVar) || (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("html"))) {
                            return bVar.d0(iVar, c.g);
                        }
                        if (iVar.e()) {
                            return true;
                        }
                        if (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("noframes")) {
                            return bVar.d0(iVar, c.d);
                        }
                        bVar.r(this);
                        return false;
                    }
                }

                final enum q extends c {
                    q() {
                        super("BeforeHtml", 1, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        r rVar = c.c;
                        if (iVar.d()) {
                            bVar.r(this);
                            return false;
                        }
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.g()) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            if (gVar.e.equals("html")) {
                                bVar.H(gVar);
                                bVar.s0(rVar);
                                return true;
                            }
                        }
                        if (!(iVar.f() && com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.f) iVar).e, y.e)) && iVar.f()) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.P();
                        bVar.s0(rVar);
                        return bVar.e(iVar);
                    }
                }

                final enum r extends c {
                    r() {
                        super("BeforeHead", 2, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (iVar.d()) {
                            bVar.r(this);
                            return false;
                        }
                        if (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("html")) {
                            return c.g.d(iVar, bVar);
                        }
                        if (iVar.g()) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            if (gVar.e.equals("head")) {
                                bVar.p0(bVar.H(gVar));
                                bVar.s0(c.d);
                                return true;
                            }
                        }
                        if (iVar.f() && com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.f) iVar).e, y.e)) {
                            bVar.h("head");
                            return bVar.e(iVar);
                        }
                        if (iVar.f()) {
                            bVar.r(this);
                            return false;
                        }
                        bVar.h("head");
                        return bVar.e(iVar);
                    }
                }

                final enum s extends c {
                    s() {
                        super("InHead", 3, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar;
                        w wVar = c.h;
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        int iA = com.github.catvod.spider.merge.t.g.a(iVar.a);
                        if (iA == 0) {
                            bVar.r(this);
                            return false;
                        }
                        if (iA == 1) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str = gVar.e;
                            if (str.equals("html")) {
                                return c.g.d(iVar, bVar);
                            }
                            if (com.github.catvod.spider.merge.F.b.c(str, y.a)) {
                                com.github.catvod.spider.merge.G.i iVarK = bVar.K(gVar);
                                if (str.equals("base") && iVarK.o("href")) {
                                    bVar.T(iVarK);
                                }
                            } else if (str.equals("meta")) {
                                bVar.K(gVar);
                            } else if (str.equals("title")) {
                                bVar.c.v(com.github.catvod.spider.merge.H.l.c);
                                bVar.S();
                                bVar.s0(wVar);
                                bVar.H(gVar);
                            } else if (com.github.catvod.spider.merge.F.b.c(str, y.b)) {
                                c.b(gVar, bVar);
                            } else if (str.equals("noscript")) {
                                bVar.H(gVar);
                                cVar = c.e;
                                bVar.s0(cVar);
                            } else if (str.equals("script")) {
                                bVar.c.v(com.github.catvod.spider.merge.H.l.f);
                                bVar.S();
                                bVar.s0(wVar);
                                bVar.H(gVar);
                            } else {
                                if (str.equals("head")) {
                                    bVar.r(this);
                                    return false;
                                }
                                if (!str.equals("template")) {
                                    bVar.f("head");
                                    return bVar.e(iVar);
                                }
                                bVar.H(gVar);
                                bVar.N();
                                bVar.s(false);
                                i iVar2 = c.r;
                                bVar.s0(iVar2);
                                bVar.f0(iVar2);
                            }
                        } else if (iA == 2) {
                            String str2 = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                            if (str2.equals("head")) {
                                bVar.Z();
                                cVar = c.f;
                                bVar.s0(cVar);
                            } else {
                                if (com.github.catvod.spider.merge.F.b.c(str2, y.c)) {
                                    bVar.f("head");
                                    return bVar.e(iVar);
                                }
                                if (!str2.equals("template")) {
                                    bVar.r(this);
                                    return false;
                                }
                                if (bVar.W(str2)) {
                                    bVar.v(true);
                                    if (!str2.equals(bVar.a().h0())) {
                                        bVar.r(this);
                                    }
                                    bVar.a0(str2);
                                    bVar.l();
                                    bVar.b0();
                                    bVar.m0();
                                } else {
                                    bVar.r(this);
                                }
                            }
                        } else {
                            if (iA != 3) {
                                bVar.f("head");
                                return bVar.e(iVar);
                            }
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                        }
                        return true;
                    }
                }

                final enum t extends c {
                    t() {
                        super("InHeadNoscript", 4, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        com.github.catvod.spider.merge.H.i.b bVar2;
                        s sVar = c.d;
                        if (iVar.d()) {
                            bVar.r(this);
                        } else {
                            if (iVar.g() && ((com.github.catvod.spider.merge.H.i.g) iVar).e.equals("html")) {
                                return bVar.d0(iVar, c.g);
                            }
                            if (!iVar.f() || !((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("noscript")) {
                                if (c.a(iVar) || iVar.c() || (iVar.g() && com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.g) iVar).e, y.f))) {
                                    return bVar.d0(iVar, sVar);
                                }
                                if (iVar.f() && ((com.github.catvod.spider.merge.H.i.f) iVar).e.equals("br")) {
                                    bVar.r(this);
                                    bVar2 = new com.github.catvod.spider.merge.H.i.b();
                                } else {
                                    if ((iVar.g() && com.github.catvod.spider.merge.F.b.c(((com.github.catvod.spider.merge.H.i.g) iVar).e, y.I)) || iVar.f()) {
                                        bVar.r(this);
                                        return false;
                                    }
                                    bVar.r(this);
                                    bVar2 = new com.github.catvod.spider.merge.H.i.b();
                                }
                                bVar2.k(iVar.toString());
                                bVar.I(bVar2);
                                return true;
                            }
                            bVar.Z();
                            bVar.s0(sVar);
                        }
                        return true;
                    }
                }

                final enum u extends c {
                    u() {
                        super("AfterHead", 5, null);
                    }

                    private boolean e(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        bVar.h("body");
                        bVar.s(true);
                        return bVar.e(iVar);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        s sVar = c.d;
                        v vVar = c.g;
                        if (c.a(iVar)) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.c()) {
                            bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                            return true;
                        }
                        if (iVar.d()) {
                            bVar.r(this);
                            return true;
                        }
                        if (iVar.g()) {
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str = gVar.e;
                            if (str.equals("html")) {
                                return bVar.d0(iVar, vVar);
                            }
                            if (str.equals("body")) {
                                bVar.H(gVar);
                                bVar.s(false);
                                bVar.s0(vVar);
                                return true;
                            }
                            if (str.equals("frameset")) {
                                bVar.H(gVar);
                                bVar.s0(c.t);
                                return true;
                            }
                            if (com.github.catvod.spider.merge.F.b.c(str, y.g)) {
                                bVar.r(this);
                                com.github.catvod.spider.merge.G.i iVarZ = bVar.z();
                                bVar.e.add(iVarZ);
                                bVar.d0(iVar, sVar);
                                bVar.j0(iVarZ);
                                return true;
                            }
                            if (str.equals("head")) {
                                bVar.r(this);
                                return false;
                            }
                        } else if (iVar.f()) {
                            String str2 = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                            if (!com.github.catvod.spider.merge.F.b.c(str2, y.d)) {
                                if (str2.equals("template")) {
                                    bVar.d0(iVar, sVar);
                                    return true;
                                }
                                bVar.r(this);
                                return false;
                            }
                        }
                        e(iVar, bVar);
                        return true;
                    }
                }

                final enum v extends c {
                    v() {
                        super("InBody", 6, null);
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:104:0x016c  */
                    /* JADX WARN: Code duplicated, block: B:223:0x034a  */
                    /* JADX WARN: Code duplicated, block: B:225:0x0356  */
                    /* JADX WARN: Code duplicated, block: B:227:0x035c  */
                    /* JADX WARN: Code duplicated, block: B:229:0x0363  */
                    /* JADX WARN: Code duplicated, block: B:231:0x0369  */
                    /* JADX WARN: Code duplicated, block: B:235:0x03a2  */
                    /* JADX WARN: Code duplicated, block: B:236:0x03a4  */
                    /* JADX WARN: Code duplicated, block: B:245:0x03d0  */
                    /* JADX WARN: Code duplicated, block: B:430:0x0768  */
                    /* JADX WARN: Code duplicated, block: B:442:0x07a3 A[PHI: r5
  0x07a3: PHI (r5v61 java.lang.String) = (r5v18 java.lang.String), (r5v19 java.lang.String), (r5v20 java.lang.String), (r5v62 java.lang.String) binds: [B:441:0x07a1, B:437:0x078e, B:433:0x077b, B:430:0x0768] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Code duplicated, block: B:478:0x0838 A[PHI: r5 r6
  0x0838: PHI (r5v15 java.lang.String) = 
  (r5v14 java.lang.String)
  (r5v16 java.lang.String)
  (r5v17 java.lang.String)
  (r5v61 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
  (r5v64 java.lang.String)
 binds: [B:477:0x0836, B:449:0x07cb, B:445:0x07b7, B:442:0x07a3, B:266:0x0458, B:473:0x0824, B:469:0x0816, B:465:0x0808, B:461:0x07fa, B:457:0x07eb, B:453:0x07db] A[DONT_GENERATE, DONT_INLINE]
  0x0838: PHI (r6v12 java.lang.String) = 
  (r6v11 java.lang.String)
  (r6v13 java.lang.String)
  (r6v14 java.lang.String)
  (r6v58 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
  (r6v60 java.lang.String)
 binds: [B:477:0x0836, B:449:0x07cb, B:445:0x07b7, B:442:0x07a3, B:266:0x0458, B:473:0x0824, B:469:0x0816, B:465:0x0808, B:461:0x07fa, B:457:0x07eb, B:453:0x07db] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Code duplicated, block: B:633:0x0b81 A[PHI: r0 r13
  0x0b81: PHI (r0v26 java.lang.String) = (r0v20 java.lang.String), (r0v27 java.lang.String) binds: [B:632:0x0b7f, B:606:0x0afb] A[DONT_GENERATE, DONT_INLINE]
  0x0b81: PHI (r13v14 com.github.catvod.spider.merge.H.i$g) = (r13v10 com.github.catvod.spider.merge.H.i$g), (r13v15 com.github.catvod.spider.merge.H.i$g) binds: [B:632:0x0b7f, B:606:0x0afb] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Code restructure failed: missing block: B:112:0x018c, code lost:
                    
                        if (r44.f("body") != false) goto L164;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:524:0x0950, code lost:
                    
                        if (r44.K(r28).d("type").equalsIgnoreCase("hidden") == false) goto L675;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:711:0x0cef, code lost:
                    
                        if (com.github.catvod.spider.merge.F.b.c(r1, com.github.catvod.spider.merge.H.c.y.o) != false) goto L550;
                     */
                    /* JADX WARN: Failed to clean up code after switch over string restore
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 int, still in use, count: 3, list:
  (r2v3 int) from 0x044b: IF  (r2v3 int) == (97 int)  -> B:480:0x0840 A[HIDDEN]
  (r2v3 int) from 0x044f: IF  (r2v3 int) != (98 int)  -> B:264:0x0451 A[HIDDEN]
  (r2v3 int) from 0x0451: SWITCH (r2v3 int)
 case -1644953643: goto B:448:0x07c1
 case -1377687758: goto B:444:0x07af
 case -1191214428: goto B:440:0x0799
 case -1134665583: goto B:436:0x0786
 case -1010136971: goto B:432:0x0775
 case -1003243718: goto B:428:0x0760
 case -906021636: goto B:424:0x074d
 case -891985998: goto B:420:0x073a
 case -891980137: goto B:416:0x0727
 case -80773204: goto B:412:0x0714
 case 105: goto B:408:0x0700
 case 115: goto B:404:0x06ec
 case 117: goto B:400:0x06d8
 case 3152: goto B:396:0x06c5
 case 3200: goto B:392:0x06b3
 case 3216: goto B:388:0x06a1
 case 3240: goto B:384:0x068d
 case 3338: goto B:380:0x067b
 case 3453: goto B:376:0x0669
 case 3646: goto B:372:0x0655
 case 3650: goto B:368:0x0641
 case 3712: goto B:364:0x062d
 case 97536: goto B:360:0x0619
 case 104387: goto B:356:0x0607
 case 111267: goto B:352:0x05f3
 case 114276: goto B:348:0x05e1
 case 117511: goto B:344:0x05cd
 case 118811: goto B:340:0x05b9
 case 3002509: goto B:336:0x05a5
 case 3029410: goto B:332:0x0593
 case 3059181: goto B:328:0x057f
 case 3148879: goto B:324:0x056b
 case 3148996: goto B:320:0x0559
 case 3213227: goto B:316:0x0547
 case 3344136: goto B:312:0x0533
 case 3386833: goto B:308:0x0521
 case 3536714: goto B:304:0x050f
 case 96620249: goto B:300:0x04fb
 case 100313435: goto B:296:0x04e7
 case 100358090: goto B:292:0x04d3
 case 109548807: goto B:288:0x04bf
 case 110115790: goto B:284:0x04ab
 case 181975684: goto B:280:0x0497
 case 1973234167: goto B:276:0x0483
 case 2091304424: goto B:272:0x0471
 case 2115613112: goto B:268:0x045d
 default: goto B:265:0x0454 A[RegionRef:SW:264]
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
                    /* JADX WARN: Failed to clean up code after switch over string restore
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v3 int, still in use, count: 3, list:
  (r2v3 int) from 0x044b: IF  (r2v3 int) == (97 int)  -> B:480:0x0840 A[HIDDEN]
  (r2v3 int) from 0x044f: IF  (r2v3 int) != (98 int)  -> B:264:0x0451 A[HIDDEN]
  (r2v3 int) from 0x0451: SWITCH (r2v3 int)
 case -1644953643: goto B:448:0x07c1
 case -1377687758: goto B:444:0x07af
 case -1191214428: goto B:440:0x0799
 case -1134665583: goto B:436:0x0786
 case -1010136971: goto B:432:0x0775
 case -1003243718: goto B:428:0x0760
 case -906021636: goto B:424:0x074d
 case -891985998: goto B:420:0x073a
 case -891980137: goto B:416:0x0727
 case -80773204: goto B:412:0x0714
 case 105: goto B:408:0x0700
 case 115: goto B:404:0x06ec
 case 117: goto B:400:0x06d8
 case 3152: goto B:396:0x06c5
 case 3200: goto B:392:0x06b3
 case 3216: goto B:388:0x06a1
 case 3240: goto B:384:0x068d
 case 3338: goto B:380:0x067b
 case 3453: goto B:376:0x0669
 case 3646: goto B:372:0x0655
 case 3650: goto B:368:0x0641
 case 3712: goto B:364:0x062d
 case 97536: goto B:360:0x0619
 case 104387: goto B:356:0x0607
 case 111267: goto B:352:0x05f3
 case 114276: goto B:348:0x05e1
 case 117511: goto B:344:0x05cd
 case 118811: goto B:340:0x05b9
 case 3002509: goto B:336:0x05a5
 case 3029410: goto B:332:0x0593
 case 3059181: goto B:328:0x057f
 case 3148879: goto B:324:0x056b
 case 3148996: goto B:320:0x0559
 case 3213227: goto B:316:0x0547
 case 3344136: goto B:312:0x0533
 case 3386833: goto B:308:0x0521
 case 3536714: goto B:304:0x050f
 case 96620249: goto B:300:0x04fb
 case 100313435: goto B:296:0x04e7
 case 100358090: goto B:292:0x04d3
 case 109548807: goto B:288:0x04bf
 case 110115790: goto B:284:0x04ab
 case 181975684: goto B:280:0x0497
 case 1973234167: goto B:276:0x0483
 case 2091304424: goto B:272:0x0471
 case 2115613112: goto B:268:0x045d
 default: goto B:265:0x0454 A[RegionRef:SW:264]
                    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
                    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
                    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
                    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
                    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
                    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
                    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
                    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
                    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
                    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
                     */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v2 */
                    /* JADX WARN: Type inference failed for: r11v3, types: [com.github.catvod.spider.merge.G.i] */
                    /* JADX WARN: Type inference failed for: r11v4 */
                    /* JADX WARN: Type inference failed for: r11v5 */
                    /* JADX WARN: Type inference failed for: r11v6 */
                    /* JADX WARN: Type inference failed for: r12v10 */
                    /* JADX WARN: Type inference failed for: r12v5 */
                    /* JADX WARN: Type inference failed for: r12v6, types: [com.github.catvod.spider.merge.G.i, com.github.catvod.spider.merge.G.m] */
                    /* JADX WARN: Type inference failed for: r12v7 */
                    /* JADX WARN: Type inference failed for: r12v8 */
                    /* JADX WARN: Type inference failed for: r15v3, types: [com.github.catvod.spider.merge.G.i, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r44v0, types: [com.github.catvod.spider.merge.H.b, com.github.catvod.spider.merge.H.m] */
                    /* JADX WARN: Type inference failed for: r9v10, types: [com.github.catvod.spider.merge.G.i, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r9v14 */
                    /* JADX WARN: Type inference failed for: r9v16 */
                    /* JADX WARN: Type inference failed for: r9v23 */
                    /* JADX WARN: Type inference failed for: r9v24 */
                    /* JADX WARN: Type inference failed for: r9v25 */
                    /* JADX WARN: Type inference failed for: r9v26 */
                    /* JADX WARN: Type inference failed for: r9v8, types: [com.github.catvod.spider.merge.G.i] */
                    /* JADX WARN: Type inference incomplete: some casts might be missing */
                    @Override // com.github.catvod.spider.merge.H.c
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        String str;
                        String str2;
                        String str3;
                        byte b;
                        c cVar;
                        com.github.catvod.spider.merge.H.i.g gVar;
                        com.github.catvod.spider.merge.H.i.g gVar2;
                        com.github.catvod.spider.merge.H.i.g gVar3;
                        String str4;
                        com.github.catvod.spider.merge.G.i iVarY;
                        boolean z;
                        com.github.catvod.spider.merge.G.k kVarX;
                        byte b2;
                        com.github.catvod.spider.merge.G.i iVar2;
                        int iLastIndexOf;
                        boolean z2;
                        int iA = com.github.catvod.spider.merge.t.g.a(iVar.a);
                        if (iA == 0) {
                            bVar.r(this);
                            return false;
                        }
                        if (iA == 1) {
                            com.github.catvod.spider.merge.H.i.g gVar4 = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str5 = gVar4.e;
                            str5.getClass();
                            com.github.catvod.spider.merge.H.i.g gVar5 = gVar4;
                            if (iHashCode == 97) {
                                str = "option";
                                str2 = "button";
                                str3 = "a";
                                b = !str5.equals(str3) ? (byte) -1 : (byte) 10;
                            } else if (iHashCode != 98) {
                                switch (iHashCode) {
                                    case -1644953643:
                                        str = "option";
                                        str2 = "button";
                                        if (str5.equals("frameset")) {
                                            str3 = "a";
                                            b = 0;
                                        } else {
                                            str3 = "a";
                                        }
                                        break;
                                    case -1377687758:
                                        str = "option";
                                        str2 = "button";
                                        if (str5.equals(str2)) {
                                            str3 = "a";
                                            b = 1;
                                        } else {
                                            str3 = "a";
                                        }
                                        break;
                                    case -1191214428:
                                        str = "option";
                                        if (str5.equals("iframe")) {
                                            str2 = "button";
                                            str3 = "a";
                                            b = 2;
                                        } else {
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -1134665583:
                                        str = "option";
                                        if (str5.equals("keygen")) {
                                            str2 = "button";
                                            str3 = "a";
                                            b = 3;
                                        } else {
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -1010136971:
                                        str = "option";
                                        if (str5.equals(str)) {
                                            str2 = "button";
                                            str3 = "a";
                                            b = 4;
                                        } else {
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -1003243718:
                                        if (str5.equals("textarea")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 5;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -906021636:
                                        if (str5.equals("select")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 6;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -891985998:
                                        if (str5.equals("strike")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 7;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -891980137:
                                        if (str5.equals("strong")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 8;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case -80773204:
                                        if (str5.equals("optgroup")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 9;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 105:
                                        if (str5.equals("i")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 12;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 115:
                                        if (str5.equals("s")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 13;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 117:
                                        if (str5.equals("u")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 14;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3152:
                                        if (str5.equals("br")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 15;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3200:
                                        if (str5.equals("dd")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 16;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3216:
                                        if (str5.equals("dt")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 17;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3240:
                                        if (str5.equals("em")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 18;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3338:
                                        if (str5.equals("hr")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 25;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3453:
                                        if (str5.equals("li")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 26;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3646:
                                        if (str5.equals("rp")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 27;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3650:
                                        if (str5.equals("rt")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 28;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3712:
                                        if (str5.equals("tt")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 29;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 97536:
                                        if (str5.equals("big")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 30;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 104387:
                                        if (str5.equals("img")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 31;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 111267:
                                        if (str5.equals("pre")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 32;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 114276:
                                        if (str5.equals("svg")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 33;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 117511:
                                        if (str5.equals("wbr")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 34;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 118811:
                                        if (str5.equals("xmp")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 35;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3002509:
                                        if (str5.equals("area")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 36;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3029410:
                                        if (str5.equals("body")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 37;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3059181:
                                        if (str5.equals("code")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 38;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3148879:
                                        if (str5.equals("font")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 39;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3148996:
                                        if (str5.equals("form")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 40;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3213227:
                                        if (str5.equals("html")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 41;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3344136:
                                        if (str5.equals("math")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 42;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3386833:
                                        if (str5.equals("nobr")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 43;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 3536714:
                                        if (str5.equals("span")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 44;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 96620249:
                                        if (str5.equals("embed")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 45;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 100313435:
                                        if (str5.equals("image")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 46;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 100358090:
                                        if (str5.equals("input")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 47;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 109548807:
                                        if (str5.equals("small")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 48;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 110115790:
                                        if (str5.equals("table")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 49;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 181975684:
                                        if (str5.equals("listing")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 50;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 1973234167:
                                        if (str5.equals("plaintext")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 51;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 2091304424:
                                        if (str5.equals("isindex")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 52;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    case 2115613112:
                                        if (str5.equals("noembed")) {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                            b = 53;
                                        } else {
                                            str = "option";
                                            str2 = "button";
                                            str3 = "a";
                                        }
                                        break;
                                    default:
                                        str = "option";
                                        str2 = "button";
                                        switch (str5) {
                                            case "h1":
                                                str3 = "a";
                                                b = 19;
                                                break;
                                            case "h2":
                                                str3 = "a";
                                                b = 20;
                                                break;
                                            case "h3":
                                                str3 = "a";
                                                b = 21;
                                                break;
                                            case "h4":
                                                str3 = "a";
                                                b = 22;
                                                break;
                                            case "h5":
                                                str3 = "a";
                                                b = 23;
                                                break;
                                            case "h6":
                                                str3 = "a";
                                                b = 24;
                                                break;
                                            default:
                                                str3 = "a";
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                str = "option";
                                str2 = "button";
                                if (str5.equals("b")) {
                                    str3 = "a";
                                    b = 11;
                                } else {
                                    str3 = "a";
                                }
                            }
                            switch (b) {
                                case 0:
                                    bVar.r(this);
                                    ArrayList<com.github.catvod.spider.merge.G.i> arrayList = bVar.e;
                                    if (arrayList.size() != 1 && ((arrayList.size() <= 2 || arrayList.get(1).h0().equals("body")) && bVar.t())) {
                                        com.github.catvod.spider.merge.G.i iVar3 = arrayList.get(1);
                                        if (iVar3.j0() != null) {
                                            iVar3.C();
                                        }
                                        while (arrayList.size() > 1) {
                                            arrayList.remove(arrayList.size() - 1);
                                        }
                                        bVar.H(gVar5);
                                        cVar = c.t;
                                        bVar.s0(cVar);
                                        return true;
                                    }
                                    return false;
                                case 1:
                                    if (bVar.B(str2)) {
                                        bVar.r(this);
                                        bVar.f(str2);
                                        bVar.e(gVar5);
                                    } else {
                                        bVar.h0();
                                        bVar.H(gVar5);
                                        z = false;
                                        bVar.s(z);
                                    }
                                    return true;
                                case 2:
                                    bVar.s(false);
                                    c.b(gVar5, bVar);
                                    return true;
                                case 3:
                                case 15:
                                case 31:
                                case 34:
                                case 36:
                                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                                    gVar = gVar5;
                                    bVar.h0();
                                    bVar.K(gVar);
                                    z = false;
                                    bVar.s(z);
                                    return true;
                                case 4:
                                case 9:
                                    gVar2 = gVar5;
                                    if (bVar.b(str)) {
                                        bVar.f(str);
                                    }
                                    bVar.h0();
                                    bVar.H(gVar2);
                                    return true;
                                case 5:
                                    bVar.H(gVar5);
                                    if (!gVar5.m) {
                                        bVar.c.v(com.github.catvod.spider.merge.H.l.c);
                                        bVar.S();
                                        bVar.s(false);
                                        cVar = c.h;
                                        bVar.s0(cVar);
                                    }
                                    return true;
                                case 6:
                                    bVar.h0();
                                    bVar.H(gVar5);
                                    bVar.s(false);
                                    if (!gVar5.m) {
                                        c cVarQ0 = bVar.q0();
                                        cVar = (cVarQ0.equals(c.i) || cVarQ0.equals(c.k) || cVarQ0.equals(c.m) || cVarQ0.equals(c.n) || cVarQ0.equals(c.o)) ? c.q : c.p;
                                        bVar.s0(cVar);
                                    }
                                    return true;
                                case 7:
                                case 8:
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 18:
                                case 29:
                                case 30:
                                case 38:
                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                case 48:
                                    gVar3 = gVar5;
                                    bVar.h0();
                                    bVar.e0(bVar.H(gVar3));
                                    return true;
                                case 10:
                                    gVar3 = gVar5;
                                    if (bVar.w(str3) != null) {
                                        bVar.r(this);
                                        bVar.f(str3);
                                        com.github.catvod.spider.merge.G.i iVarY2 = bVar.y(str3);
                                        if (iVarY2 != null) {
                                            bVar.i0(iVarY2);
                                            bVar.j0(iVarY2);
                                        }
                                    }
                                    bVar.h0();
                                    bVar.e0(bVar.H(gVar3));
                                    return true;
                                case 16:
                                case 17:
                                    str4 = "p";
                                    gVar2 = gVar5;
                                    bVar.s(false);
                                    ArrayList<com.github.catvod.spider.merge.G.i> arrayList2 = bVar.e;
                                    int size = arrayList2.size() - 1;
                                    int i = size >= 24 ? size - 24 : 0;
                                    while (size >= i) {
                                        com.github.catvod.spider.merge.G.i iVar4 = arrayList2.get(size);
                                        if (com.github.catvod.spider.merge.F.b.c(iVar4.h0(), y.k)) {
                                            bVar.f(iVar4.h0());
                                        } else if (!bVar.R(iVar4) || com.github.catvod.spider.merge.F.b.c(iVar4.h0(), y.j)) {
                                            size--;
                                        }
                                        if (bVar.B(str4)) {
                                            bVar.f(str4);
                                        }
                                        bVar.H(gVar2);
                                        return true;
                                    }
                                    if (bVar.B(str4)) {
                                        bVar.f(str4);
                                    }
                                    bVar.H(gVar2);
                                    return true;
                                case 19:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case 24:
                                    gVar2 = gVar5;
                                    if (bVar.B("p")) {
                                        bVar.f("p");
                                    }
                                    if (com.github.catvod.spider.merge.F.b.c(bVar.a().h0(), y.i)) {
                                        bVar.r(this);
                                        bVar.Z();
                                    }
                                    bVar.H(gVar2);
                                    return true;
                                case 25:
                                    gVar = gVar5;
                                    if (bVar.B("p")) {
                                        bVar.f("p");
                                    }
                                    bVar.K(gVar);
                                    z = false;
                                    bVar.s(z);
                                    return true;
                                case 26:
                                    str4 = "p";
                                    gVar2 = gVar5;
                                    bVar.s(false);
                                    ArrayList<com.github.catvod.spider.merge.G.i> arrayList3 = bVar.e;
                                    for (int size2 = arrayList3.size() - 1; size2 > 0; size2--) {
                                        com.github.catvod.spider.merge.G.i iVar5 = arrayList3.get(size2);
                                        if (iVar5.h0().equals("li")) {
                                            bVar.f("li");
                                        } else if (!bVar.R(iVar5) || com.github.catvod.spider.merge.F.b.c(iVar5.h0(), y.j)) {
                                        }
                                        if (bVar.B(str4)) {
                                            bVar.f(str4);
                                        }
                                        bVar.H(gVar2);
                                        return true;
                                    }
                                    if (bVar.B(str4)) {
                                        bVar.f(str4);
                                    }
                                    bVar.H(gVar2);
                                    return true;
                                case 27:
                                case 28:
                                    gVar2 = gVar5;
                                    if (bVar.C("ruby", null)) {
                                        bVar.v(false);
                                        if (!bVar.b("ruby")) {
                                            bVar.r(this);
                                            for (int size3 = bVar.e.size() - 1; size3 >= 0 && !bVar.e.get(size3).h0().equals("ruby"); size3--) {
                                                bVar.e.remove(size3);
                                            }
                                        }
                                        bVar.H(gVar2);
                                    }
                                    return true;
                                case DramaDetailProto.DramaDetailBean.FAVORITE_FIELD_NUMBER /* 32 */:
                                case 50:
                                    if (bVar.B("p")) {
                                        bVar.f("p");
                                    }
                                    bVar.H(gVar5);
                                    bVar.b.C("\n");
                                    z = false;
                                    bVar.s(z);
                                    return true;
                                case 33:
                                case 42:
                                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                    gVar2 = gVar5;
                                    bVar.h0();
                                    bVar.H(gVar2);
                                    return true;
                                case 35:
                                    if (bVar.B("p")) {
                                        bVar.f("p");
                                    }
                                    bVar.h0();
                                    bVar.s(false);
                                    c.b(gVar5, bVar);
                                    return true;
                                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                                    bVar.r(this);
                                    ArrayList<com.github.catvod.spider.merge.G.i> arrayList4 = bVar.e;
                                    if (arrayList4.size() != 1 && ((arrayList4.size() <= 2 || arrayList4.get(1).h0().equals("body")) && !bVar.W("template"))) {
                                        bVar.s(false);
                                        if (gVar5.u() && (iVarY = bVar.y("body")) != null) {
                                            for (com.github.catvod.spider.merge.G.a aVar : gVar5.n) {
                                                if (!iVarY.o(aVar.a())) {
                                                    iVarY.e().v(aVar);
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                    return false;
                                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                                    if (bVar.x() == null || bVar.W("template")) {
                                        if (bVar.B("p")) {
                                            bVar.q();
                                        }
                                        bVar.L(gVar5, true, true);
                                        return true;
                                    }
                                    bVar.r(this);
                                    return false;
                                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                    bVar.r(this);
                                    if (!bVar.W("template")) {
                                        if (bVar.e.size() > 0) {
                                            com.github.catvod.spider.merge.G.i iVar6 = bVar.e.get(0);
                                            if (gVar5.u()) {
                                                for (com.github.catvod.spider.merge.G.a aVar2 : gVar5.n) {
                                                    if (!iVar6.o(aVar2.a())) {
                                                        iVar6.e().v(aVar2);
                                                    }
                                                }
                                            }
                                        }
                                        return true;
                                    }
                                    return false;
                                case 43:
                                    gVar3 = gVar5;
                                    bVar.h0();
                                    if (bVar.C("nobr", null)) {
                                        bVar.r(this);
                                        bVar.f("nobr");
                                        bVar.h0();
                                    }
                                    bVar.e0(bVar.H(gVar3));
                                    return true;
                                case 46:
                                    gVar2 = gVar5;
                                    if (bVar.y("svg") == null) {
                                        gVar2.v("img");
                                        return bVar.e(gVar2);
                                    }
                                    bVar.H(gVar2);
                                    return true;
                                case 47:
                                    bVar.h0();
                                    break;
                                case 49:
                                    if (bVar.d.C0() != 2 && bVar.B("p")) {
                                        bVar.f("p");
                                    }
                                    bVar.H(gVar5);
                                    bVar.s(false);
                                    cVar = c.i;
                                    bVar.s0(cVar);
                                    return true;
                                case 51:
                                    if (bVar.B("p")) {
                                        bVar.f("p");
                                    }
                                    bVar.H(gVar5);
                                    bVar.c.v(com.github.catvod.spider.merge.H.l.g);
                                    return true;
                                case 52:
                                    bVar.r(this);
                                    if (bVar.x() == null) {
                                        bVar.h("form");
                                        if (gVar5.t("action") && (kVarX = bVar.x()) != null && gVar5.t("action")) {
                                            kVarX.e().w("action", gVar5.n.l("action"));
                                        }
                                        bVar.h("hr");
                                        bVar.h("label");
                                        String strL = gVar5.t("prompt") ? gVar5.n.l("prompt") : "This is a searchable index. Enter search keywords: ";
                                        com.github.catvod.spider.merge.H.i.b bVar2 = new com.github.catvod.spider.merge.H.i.b();
                                        bVar2.k(strL);
                                        bVar.e(bVar2);
                                        com.github.catvod.spider.merge.G.b bVar3 = new com.github.catvod.spider.merge.G.b();
                                        if (gVar5.u()) {
                                            for (com.github.catvod.spider.merge.G.a aVar3 : gVar5.n) {
                                                if (!com.github.catvod.spider.merge.F.b.c(aVar3.a(), y.n)) {
                                                    bVar3.v(aVar3);
                                                }
                                            }
                                        }
                                        bVar3.w("name", "isindex");
                                        bVar.g(bVar3);
                                        bVar.f("label");
                                        bVar.h("hr");
                                        bVar.f("form");
                                        return true;
                                    }
                                    return false;
                                case 53:
                                    gVar5 = gVar5;
                                    c.b(gVar5, bVar);
                                    return true;
                                default:
                                    gVar2 = gVar5;
                                    if (com.github.catvod.spider.merge.H.h.h(str5)) {
                                        if (com.github.catvod.spider.merge.F.b.c(str5, y.h)) {
                                            if (bVar.B("p")) {
                                                bVar.f("p");
                                            }
                                            bVar.H(gVar2);
                                        } else {
                                            if (com.github.catvod.spider.merge.F.b.c(str5, y.g)) {
                                                return bVar.d0(iVar, c.d);
                                            }
                                            if (com.github.catvod.spider.merge.F.b.c(str5, y.l)) {
                                                bVar.h0();
                                                bVar.H(gVar2);
                                                bVar.N();
                                                z = false;
                                                bVar.s(z);
                                            } else if (com.github.catvod.spider.merge.F.b.c(str5, y.m)) {
                                                bVar.K(gVar2);
                                            }
                                        }
                                        break;
                                    } else {
                                        bVar.H(gVar2);
                                    }
                                    return true;
                            }
                        } else {
                            if (iA != 2) {
                                if (iA == 3) {
                                    bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                                    return true;
                                }
                                if (iA != 4) {
                                    if (iA == 5 && bVar.r0() > 0) {
                                        return bVar.d0(iVar, c.r);
                                    }
                                    return true;
                                }
                                com.github.catvod.spider.merge.H.i.b bVar4 = (com.github.catvod.spider.merge.H.i.b) iVar;
                                if (bVar4.l().equals(c.y)) {
                                    bVar.r(this);
                                    return false;
                                }
                                if (bVar.t() && c.a(bVar4)) {
                                    bVar.h0();
                                    bVar.I(bVar4);
                                    return true;
                                }
                                bVar.h0();
                                bVar.I(bVar4);
                                bVar.s(false);
                                return true;
                            }
                            com.github.catvod.spider.merge.H.i.f fVar = (com.github.catvod.spider.merge.H.i.f) iVar;
                            String str6 = fVar.e;
                            str6.getClass();
                            switch (str6.hashCode()) {
                                case -1321546630:
                                    if (str6.equals("template")) {
                                        b2 = 0;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 112:
                                    if (str6.equals("p")) {
                                        b2 = 1;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3152:
                                    if (str6.equals("br")) {
                                        b2 = 2;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3200:
                                    if (str6.equals("dd")) {
                                        b2 = 3;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3216:
                                    if (str6.equals("dt")) {
                                        b2 = 4;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3453:
                                    if (str6.equals("li")) {
                                        b2 = 11;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3029410:
                                    if (str6.equals("body")) {
                                        b2 = 12;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3148996:
                                    if (str6.equals("form")) {
                                        b2 = 13;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3213227:
                                    if (str6.equals("html")) {
                                        b2 = 14;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 3536714:
                                    if (str6.equals("span")) {
                                        b2 = 15;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                case 1869063452:
                                    if (str6.equals("sarcasm")) {
                                        b2 = 16;
                                    } else {
                                        b2 = -1;
                                    }
                                    break;
                                default:
                                    switch (str6) {
                                        case "h1":
                                            b2 = 5;
                                            break;
                                        case "h2":
                                            b2 = 6;
                                            break;
                                        case "h3":
                                            b2 = 7;
                                            break;
                                        case "h4":
                                            b2 = 8;
                                            break;
                                        case "h5":
                                            b2 = 9;
                                            break;
                                        case "h6":
                                            b2 = 10;
                                            break;
                                        default:
                                            b2 = -1;
                                            break;
                                    }
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    bVar.d0(iVar, c.d);
                                    return true;
                                case 1:
                                    if (!bVar.B(str6)) {
                                        bVar.r(this);
                                        bVar.h(str6);
                                        return bVar.e(fVar);
                                    }
                                    bVar.u(str6);
                                    if (!bVar.b(str6)) {
                                        bVar.r(this);
                                    }
                                    bVar.a0(str6);
                                    return true;
                                case 2:
                                    bVar.r(this);
                                    bVar.h("br");
                                    return false;
                                case 3:
                                case 4:
                                    if (bVar.C(str6, null)) {
                                        bVar.u(str6);
                                        if (!bVar.b(str6)) {
                                            bVar.r(this);
                                        }
                                        bVar.a0(str6);
                                        return true;
                                    }
                                    bVar.r(this);
                                    return false;
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                    String[] strArr = y.i;
                                    if (bVar.D(strArr)) {
                                        bVar.u(str6);
                                        if (!bVar.b(str6)) {
                                            bVar.r(this);
                                        }
                                        for (int size4 = bVar.e.size() - 1; size4 >= 0; size4--) {
                                            com.github.catvod.spider.merge.G.i iVar7 = bVar.e.get(size4);
                                            bVar.e.remove(size4);
                                            if (com.github.catvod.spider.merge.F.b.c(iVar7.h0(), strArr)) {
                                                return true;
                                            }
                                        }
                                        return true;
                                    }
                                    bVar.r(this);
                                    return false;
                                case 11:
                                    if (bVar.C(str6, com.github.catvod.spider.merge.H.b.y)) {
                                        bVar.u(str6);
                                        if (!bVar.b(str6)) {
                                            bVar.r(this);
                                        }
                                        bVar.a0(str6);
                                        return true;
                                    }
                                    bVar.r(this);
                                    return false;
                                case 12:
                                    if (bVar.C("body", null)) {
                                        e(iVar, bVar);
                                        bVar.s0(c.s);
                                        return true;
                                    }
                                    bVar.r(this);
                                    return false;
                                case 13:
                                    if (!bVar.W("template")) {
                                        com.github.catvod.spider.merge.G.k kVarX2 = bVar.x();
                                        bVar.n0();
                                        if (kVarX2 != null && bVar.C(str6, null)) {
                                            bVar.v(false);
                                            if (!bVar.b(str6)) {
                                                bVar.r(this);
                                            }
                                            bVar.j0(kVarX2);
                                            return true;
                                        }
                                    } else if (bVar.C(str6, null)) {
                                        bVar.v(false);
                                        if (!bVar.b(str6)) {
                                            bVar.r(this);
                                        }
                                        bVar.a0(str6);
                                        return true;
                                    }
                                    bVar.r(this);
                                    return false;
                                case 14:
                                    break;
                                default:
                                    if (!com.github.catvod.spider.merge.F.b.c(str6, y.q)) {
                                        if (com.github.catvod.spider.merge.F.b.c(str6, y.p)) {
                                            if (bVar.C(str6, null)) {
                                                bVar.v(false);
                                                if (!bVar.b(str6)) {
                                                    bVar.r(this);
                                                }
                                                bVar.a0(str6);
                                            }
                                        } else if (com.github.catvod.spider.merge.F.b.c(str6, y.l)) {
                                            if (!bVar.C("name", null)) {
                                                if (bVar.C(str6, null)) {
                                                    bVar.v(false);
                                                    if (!bVar.b(str6)) {
                                                        bVar.r(this);
                                                    }
                                                    bVar.a0(str6);
                                                    bVar.l();
                                                }
                                            }
                                        }
                                        bVar.r(this);
                                        return false;
                                    }
                                    String str7 = fVar.e;
                                    ArrayList<com.github.catvod.spider.merge.G.i> arrayList5 = bVar.e;
                                    int i2 = 0;
                                    while (i2 < 8) {
                                        com.github.catvod.spider.merge.G.i iVarW = bVar.w(str7);
                                        if (iVarW == null) {
                                            return e(iVar, bVar);
                                        }
                                        if (!bVar.V(iVarW)) {
                                            bVar.r(this);
                                        } else {
                                            if (!bVar.C(iVarW.h0(), null)) {
                                                bVar.r(this);
                                                return false;
                                            }
                                            if (bVar.a() != iVarW) {
                                                bVar.r(this);
                                            }
                                            int size5 = arrayList5.size();
                                            boolean z3 = false;
                                            int iC0 = -1;
                                            ?? r11 = 0;
                                            int i3 = 1;
                                            while (true) {
                                                if (i3 >= size5 || i3 >= 64) {
                                                    iVar2 = null;
                                                } else {
                                                    iVar2 = arrayList5.get(i3);
                                                    if (iVar2 == iVarW) {
                                                        com.github.catvod.spider.merge.G.i iVar8 = arrayList5.get(i3 - 1);
                                                        iC0 = bVar.c0(iVar2);
                                                        r11 = iVar8;
                                                        z3 = true;
                                                    } else if (!z3 || !bVar.R(iVar2)) {
                                                    }
                                                    i3++;
                                                    r11 = r11;
                                                }
                                            }
                                            if (iVar2 == null) {
                                                bVar.a0(iVarW.h0());
                                            } else {
                                                com.github.catvod.spider.merge.G.i iVar9 = iVar2;
                                                ?? r12 = iVar9;
                                                int i4 = 0;
                                                ?? r9 = iVar9;
                                                while (i4 < 3) {
                                                    boolean zV = bVar.V(r9);
                                                    ?? J = r9;
                                                    if (zV) {
                                                        J = bVar.j(r9);
                                                    }
                                                    if (!bVar.Q(J)) {
                                                        bVar.j0(J);
                                                    } else if (J == iVarW) {
                                                        String str8 = str7;
                                                        if (r11 != 0) {
                                                            if (com.github.catvod.spider.merge.F.b.c(r11.h0(), y.r)) {
                                                                if (r12.j0() != null) {
                                                                    r12.C();
                                                                }
                                                                bVar.M(r12);
                                                            } else {
                                                                if (r12.j0() != null) {
                                                                    r12.C();
                                                                }
                                                                r11.M(r12);
                                                            }
                                                        }
                                                        com.github.catvod.spider.merge.G.i iVar10 = new com.github.catvod.spider.merge.G.i(iVarW.q0(), bVar.f, null);
                                                        iVar10.e().e(iVarW.e());
                                                        iVar10.N(iVar2.i());
                                                        iVar2.M(iVar10);
                                                        bVar.i0(iVarW);
                                                        bVar.g0(iVar10, iC0);
                                                        bVar.j0(iVarW);
                                                        iLastIndexOf = bVar.e.lastIndexOf(iVar2);
                                                        if (iLastIndexOf != -1) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        com.github.catvod.spider.merge.E.c.c(z2);
                                                        bVar.e.add(iLastIndexOf + 1, iVar10);
                                                        i2++;
                                                        str7 = str8;
                                                    } else {
                                                        ?? iVar11 = new com.github.catvod.spider.merge.G.i(bVar.i(J.t(), com.github.catvod.spider.merge.H.f.d), bVar.f, null);
                                                        bVar.k0(J, iVar11);
                                                        ArrayList<com.github.catvod.spider.merge.G.i> arrayList6 = bVar.e;
                                                        int iLastIndexOf2 = arrayList6.lastIndexOf(J);
                                                        com.github.catvod.spider.merge.E.c.c(iLastIndexOf2 != -1);
                                                        arrayList6.set(iLastIndexOf2, (com.github.catvod.spider.merge.G.i) iVar11);
                                                        if (r12 == iVar2) {
                                                            iC0 = bVar.c0(iVar11) + 1;
                                                        }
                                                        if (r12.j0() != null) {
                                                            r12.C();
                                                        }
                                                        iVar11.M(r12);
                                                        J = iVar11;
                                                        r12 = J;
                                                    }
                                                    i4++;
                                                    str7 = str7;
                                                    r9 = J;
                                                    r12 = r12;
                                                }
                                                String str9 = str7;
                                                if (r11 != 0) {
                                                    if (com.github.catvod.spider.merge.F.b.c(r11.h0(), y.r)) {
                                                        if (r12.j0() != null) {
                                                            r12.C();
                                                        }
                                                        bVar.M(r12);
                                                    } else {
                                                        if (r12.j0() != null) {
                                                            r12.C();
                                                        }
                                                        r11.M(r12);
                                                    }
                                                }
                                                com.github.catvod.spider.merge.G.i iVar12 = new com.github.catvod.spider.merge.G.i(iVarW.q0(), bVar.f, null);
                                                iVar12.e().e(iVarW.e());
                                                iVar12.N(iVar2.i());
                                                iVar2.M(iVar12);
                                                bVar.i0(iVarW);
                                                bVar.g0(iVar12, iC0);
                                                bVar.j0(iVarW);
                                                iLastIndexOf = bVar.e.lastIndexOf(iVar2);
                                                if (iLastIndexOf != -1) {
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                com.github.catvod.spider.merge.E.c.c(z2);
                                                bVar.e.add(iLastIndexOf + 1, iVar12);
                                                i2++;
                                                str7 = str9;
                                            }
                                        }
                                        bVar.i0(iVarW);
                                    }
                                    return true;
                                case 15:
                                case 16:
                                    return e(iVar, bVar);
                            }
                        }
                    }

                    final boolean e(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        iVar.getClass();
                        String str = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                        ArrayList<com.github.catvod.spider.merge.G.i> arrayList = bVar.e;
                        if (bVar.y(str) == null) {
                            bVar.r(this);
                            return false;
                        }
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            com.github.catvod.spider.merge.G.i iVar2 = arrayList.get(size);
                            if (iVar2.h0().equals(str)) {
                                bVar.u(str);
                                if (!bVar.b(str)) {
                                    bVar.r(this);
                                }
                                bVar.a0(str);
                                break;
                            }
                            if (bVar.R(iVar2)) {
                                bVar.r(this);
                                return false;
                            }
                        }
                        return true;
                    }
                }

                final enum w extends c {
                    w() {
                        super("Text", 7, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        if (iVar.b()) {
                            bVar.I((com.github.catvod.spider.merge.H.i.b) iVar);
                            return true;
                        }
                        if (iVar.e()) {
                            bVar.r(this);
                            bVar.Z();
                            bVar.s0(bVar.Y());
                            return bVar.e(iVar);
                        }
                        if (!iVar.f()) {
                            return true;
                        }
                        bVar.Z();
                        bVar.s0(bVar.Y());
                        return true;
                    }
                }

                final enum x extends c {
                    x() {
                        super("InTable", 8, null);
                    }

                    @Override // com.github.catvod.spider.merge.H.c
                    final boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        c cVar;
                        s sVar = c.d;
                        if (!iVar.b() || !com.github.catvod.spider.merge.F.b.c(bVar.a().h0(), y.A)) {
                            if (iVar.c()) {
                                bVar.J((com.github.catvod.spider.merge.H.i.c) iVar);
                                return true;
                            }
                            if (iVar.d()) {
                                bVar.r(this);
                                return false;
                            }
                            if (!iVar.g()) {
                                if (!iVar.f()) {
                                    if (!iVar.e()) {
                                        e(iVar, bVar);
                                        return true;
                                    }
                                    if (bVar.b("html")) {
                                        bVar.r(this);
                                    }
                                    return true;
                                }
                                String str = ((com.github.catvod.spider.merge.H.i.f) iVar).e;
                                if (str.equals("table")) {
                                    if (!bVar.G(str)) {
                                        bVar.r(this);
                                        return false;
                                    }
                                    bVar.a0("table");
                                    bVar.m0();
                                } else {
                                    if (com.github.catvod.spider.merge.F.b.c(str, y.z)) {
                                        bVar.r(this);
                                        return false;
                                    }
                                    if (!str.equals("template")) {
                                        e(iVar, bVar);
                                        return true;
                                    }
                                    bVar.d0(iVar, sVar);
                                }
                                return true;
                            }
                            com.github.catvod.spider.merge.H.i.g gVar = (com.github.catvod.spider.merge.H.i.g) iVar;
                            String str2 = gVar.e;
                            if (str2.equals("caption")) {
                                bVar.o();
                                bVar.N();
                                bVar.H(gVar);
                                cVar = c.k;
                            } else if (str2.equals("colgroup")) {
                                bVar.o();
                                bVar.H(gVar);
                                cVar = c.l;
                            } else {
                                if (!str2.equals("col")) {
                                    if (com.github.catvod.spider.merge.F.b.c(str2, y.s)) {
                                        bVar.o();
                                        bVar.H(gVar);
                                        cVar = c.m;
                                    } else if (com.github.catvod.spider.merge.F.b.c(str2, y.t)) {
                                        bVar.o();
                                        bVar.h("tbody");
                                    } else {
                                        if (str2.equals("table")) {
                                            bVar.r(this);
                                            if (!bVar.G(str2)) {
                                                return false;
                                            }
                                            bVar.a0(str2);
                                            if (bVar.m0()) {
                                                return bVar.e(iVar);
                                            }
                                            bVar.H(gVar);
                                            return true;
                                        }
                                        if (com.github.catvod.spider.merge.F.b.c(str2, y.u)) {
                                            return bVar.d0(iVar, sVar);
                                        }
                                        if (str2.equals("input")) {
                                            if (!gVar.u() || !gVar.n.l("type").equalsIgnoreCase("hidden")) {
                                                e(iVar, bVar);
                                                return true;
                                            }
                                            bVar.K(gVar);
                                        } else {
                                            if (!str2.equals("form")) {
                                                e(iVar, bVar);
                                                return true;
                                            }
                                            bVar.r(this);
                                            if (bVar.x() != null || bVar.W("template")) {
                                                return false;
                                            }
                                            bVar.L(gVar, false, false);
                                        }
                                    }
                                    return true;
                                }
                                bVar.o();
                                bVar.h("colgroup");
                            }
                            bVar.s0(cVar);
                            return true;
                        }
                        bVar.U();
                        bVar.S();
                        bVar.s0(c.j);
                        return bVar.e(iVar);
                    }

                    final void e(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar) {
                        bVar.r(this);
                        bVar.o0(true);
                        bVar.d0(iVar, c.g);
                        bVar.o0(false);
                    }
                }

                static final class y {
                    static final String[] a = {"base", "basefont", "bgsound", "command", "link"};
                    static final String[] b = {"noframes", "style"};
                    static final String[] c = {"body", "br", "html"};
                    static final String[] d = {"body", "br", "html"};
                    static final String[] e = {"body", "br", "head", "html"};
                    static final String[] f = {"basefont", "bgsound", "link", "meta", "noframes", "style"};
                    static final String[] g = {"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "template", "title"};
                    static final String[] h = {"address", "article", "aside", "blockquote", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", "summary", "ul"};
                    static final String[] i = {"h1", "h2", "h3", "h4", "h5", "h6"};
                    static final String[] j = {"address", "div", "p"};
                    static final String[] k = {"dd", "dt"};
                    static final String[] l = {"applet", "marquee", "object"};
                    static final String[] m = {"param", "source", "track"};
                    static final String[] n = {"action", "name", "prompt"};
                    static final String[] o = {"caption", "col", "colgroup", "frame", "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
                    static final String[] p = {"address", "article", "aside", "blockquote", "button", "center", "details", "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", "summary", "ul"};
                    static final String[] q = {"a", "b", "big", "code", "em", "font", "i", "nobr", "s", "small", "strike", "strong", "tt", "u"};
                    static final String[] r = {"table", "tbody", "tfoot", "thead", "tr"};
                    static final String[] s = {"tbody", "tfoot", "thead"};
                    static final String[] t = {"td", "th", "tr"};
                    static final String[] u = {"script", "style", "template"};
                    static final String[] v = {"td", "th"};
                    static final String[] w = {"body", "caption", "col", "colgroup", "html"};
                    static final String[] x = {"table", "tbody", "tfoot", "thead", "tr"};
                    static final String[] y = {"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
                    static final String[] z = {"body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
                    static final String[] A = {"table", "tbody", "tfoot", "thead", "tr"};
                    static final String[] B = {"caption", "col", "colgroup", "tbody", "tfoot", "thead"};
                    static final String[] C = {"body", "caption", "col", "colgroup", "html", "td", "th", "tr"};
                    static final String[] D = {"caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr"};
                    static final String[] E = {"body", "caption", "col", "colgroup", "html", "td", "th"};
                    static final String[] F = {"input", "keygen", "textarea"};
                    static final String[] G = {"caption", "table", "tbody", "td", "tfoot", "th", "thead", "tr"};
                    static final String[] H = {"tbody", "tfoot", "thead"};
                    static final String[] I = {"head", "noscript"};
                    static final String[] J = {"body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr"};
                    static final String[] K = {"base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "template", "title"};
                    static final String[] L = {"caption", "colgroup", "tbody", "tfoot", "thead"};
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r23v0, types: [com.github.catvod.spider.merge.H.c$p] */
                static {
                    k kVar = new k();
                    a = kVar;
                    q qVar = new q();
                    b = qVar;
                    r rVar = new r();
                    c = rVar;
                    s sVar = new s();
                    d = sVar;
                    t tVar = new t();
                    e = tVar;
                    u uVar = new u();
                    f = uVar;
                    v vVar = new v();
                    g = vVar;
                    w wVar = new w();
                    h = wVar;
                    x xVar = new x();
                    i = xVar;
                    a aVar = new a();
                    j = aVar;
                    b bVar = new b();
                    k = bVar;
                    C0002c c0002c = new C0002c();
                    l = c0002c;
                    d dVar = new d();
                    m = dVar;
                    e eVar = new e();
                    n = eVar;
                    f fVar = new f();
                    o = fVar;
                    g gVar = new g();
                    p = gVar;
                    h hVar = new h();
                    q = hVar;
                    i iVar = new i();
                    r = iVar;
                    j jVar = new j();
                    s = jVar;
                    l lVar = new l();
                    t = lVar;
                    m mVar = new m();
                    u = mVar;
                    n nVar = new n();
                    v = nVar;
                    o oVar = new o();
                    w = oVar;
                    ?? r23 = new c() { // from class: com.github.catvod.spider.merge.H.c.p
                        @Override // com.github.catvod.spider.merge.H.c
                        final boolean d(com.github.catvod.spider.merge.H.i iVar2, com.github.catvod.spider.merge.H.b bVar2) {
                            return true;
                        }
                    };
                    x = r23;
                    z = new c[]{kVar, qVar, rVar, sVar, tVar, uVar, vVar, wVar, xVar, aVar, bVar, c0002c, dVar, eVar, fVar, gVar, hVar, iVar, jVar, lVar, mVar, nVar, oVar, r23};
                    y = String.valueOf((char) 0);
                }

                c(String str, int i2, k kVar) {
                    super(str, i2);
                }

                static boolean a(com.github.catvod.spider.merge.H.i iVar) {
                    if (iVar.b()) {
                        return com.github.catvod.spider.merge.F.b.d(((com.github.catvod.spider.merge.H.i.b) iVar).l());
                    }
                    return false;
                }

                static void b(com.github.catvod.spider.merge.H.i.g gVar, com.github.catvod.spider.merge.H.b bVar) {
                    bVar.c.v(com.github.catvod.spider.merge.H.l.e);
                    bVar.S();
                    bVar.s0(h);
                    bVar.H(gVar);
                }

                public static c valueOf(String str) {
                    return (c) Enum.valueOf(c.class, str);
                }

                public static c[] values() {
                    return (c[]) z.clone();
                }

                abstract boolean d(com.github.catvod.spider.merge.H.i iVar, com.github.catvod.spider.merge.H.b bVar);
            }
