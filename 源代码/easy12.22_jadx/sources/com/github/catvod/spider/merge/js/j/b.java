            package com.github.catvod.spider.merge.js.j;

            import com.github.catvod.spider.Demo;
            import com.github.catvod.spider.merge.js.n.i;
            import com.github.catvod.spider.merge.js.n.j;
            import com.github.catvod.spider.merge.js.o.e0;
            import com.github.catvod.spider.merge.js.o.h;
            import com.github.catvod.spider.merge.js.o.p;
            import com.github.catvod.spider.merge.js.o.w;
            import com.github.catvod.spider.merge.js.o.y;
            import com.google.gson.Gson;
            import com.google.gson.JsonObject;
            import java.util.Collections;
            import java.util.HashMap;
            import java.util.List;
            import java.util.WeakHashMap;
            import java.util.function.Function;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class b implements Function {
                public final /* synthetic */ byte a;

                public /* synthetic */ b(byte b) {
                    this.a = b;
                }

                /* JADX WARN: Code duplicated, block: B:25:0x0064 A[LOOP:1: B:24:0x0062->B:25:0x0064, LOOP_END] */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    switch (this.a) {
                        case 0:
                            Gson gson = Demo.e;
                            return ((JsonObject) obj).get("name").getAsString();
                        case 1:
                            Gson gson2 = Demo.e;
                            return ((JsonObject) obj).get("year").getAsString();
                        case 2:
                            Gson gson3 = Demo.e;
                            return ((JsonObject) obj).get("id").getAsString();
                        case 3:
                            i iVar = (i) obj;
                            String strL = j.l(iVar.a);
                            iVar.a = null;
                            return strL;
                        case 4:
                            w wVar = (w) obj;
                            if (wVar instanceof e0) {
                                return ((e0) wVar).E();
                            }
                            return wVar.m("br") ? "\n" : "";
                        case 5:
                            return Collections.unmodifiableList((List) obj);
                        case 6:
                            return new HashMap();
                        case 7:
                            p pVar = (p) obj;
                            pVar.getClass();
                            StringBuilder sbB = j.b();
                            com.github.catvod.spider.merge.js.n.b bVarE = com.github.catvod.spider.merge.js.n.b.e(sbB);
                            w wVarJ = pVar.j();
                            if (wVarJ != null) {
                                com.github.catvod.spider.merge.js.o.i iVarV = wVarJ.v();
                                if (iVarV == null) {
                                    iVarV = new com.github.catvod.spider.merge.js.o.i();
                                }
                                h hVar = iVarV.j;
                                hVar.getClass();
                                y yVar = new y(wVarJ, bVarE, hVar);
                                yVar.d = false;
                                for (w wVar2 = wVarJ; wVar2 != null; wVar2 = wVar2.a) {
                                    if ((wVar2 instanceof p) && ((p) wVar2).d.c(64)) {
                                        yVar.d = true;
                                        while (wVarJ != null) {
                                            com.github.catvod.spider.merge.js.m.g.j(yVar, wVarJ);
                                            wVarJ = wVarJ.o();
                                        }
                                    }
                                }
                                while (wVarJ != null) {
                                    com.github.catvod.spider.merge.js.m.g.j(yVar, wVarJ);
                                    wVarJ = wVarJ.o();
                                }
                            }
                            String strL2 = j.l(sbB);
                            com.github.catvod.spider.merge.js.o.i iVarV2 = pVar.v();
                            if (iVarV2 == null) {
                                iVarV2 = new com.github.catvod.spider.merge.js.o.i();
                            }
                            iVarV2.j.getClass();
                            return strL2.trim();
                        case 8:
                            return ((p) obj).R();
                        case 9:
                            return ((w) obj).s();
                        default:
                            return new WeakHashMap();
                    }
                }
            }
