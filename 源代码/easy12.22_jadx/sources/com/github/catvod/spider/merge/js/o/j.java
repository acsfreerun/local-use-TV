            package com.github.catvod.spider.merge.js.o;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class j extends v {
                public static final String e = "/doctypeInternalSubset";

                public final boolean G(String str) {
                    return !com.github.catvod.spider.merge.js.n.j.f(b(str));
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final String p() {
                    return "#doctype";
                }

                @Override // com.github.catvod.spider.merge.js.o.w
                public final void u(com.github.catvod.spider.merge.js.n.b bVar, h hVar) {
                    if (G("publicId") || G("systemId")) {
                        bVar.b("<!DOCTYPE");
                    } else {
                        bVar.b("<!doctype");
                    }
                    if (G("name")) {
                        bVar.b(" ").b(b("name"));
                    }
                    if (G("pubSysKey")) {
                        bVar.b(" ").b(b("pubSysKey"));
                    }
                    if (G("publicId")) {
                        bVar.b(" \"").b(b("publicId")).a('\"');
                    }
                    if (G("systemId")) {
                        String strB = b("systemId");
                        char c = strB.indexOf(34) >= 0 ? '\'' : '\"';
                        bVar.a(' ').a(c).b(strB).a(c);
                    }
                    c cVarC = c();
                    String str = e;
                    if (cVarC.g(str) != -1) {
                        bVar.b(" [").b(b(str)).a(']');
                    }
                    bVar.a('>');
                }
            }
