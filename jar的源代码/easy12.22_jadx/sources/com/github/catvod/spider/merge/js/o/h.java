            package com.github.catvod.spider.merge.js.o;

            import java.nio.charset.Charset;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h implements Cloneable {
                public r a = r.base;
                public Charset b = com.github.catvod.spider.merge.js.m.a.a;

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final h clone() {
                    try {
                        h hVar = (h) super.clone();
                        String strName = this.b.name();
                        hVar.getClass();
                        hVar.b = Charset.forName(strName);
                        hVar.a = (r) Enum.valueOf(r.class, this.a.name());
                        return hVar;
                    } catch (CloneNotSupportedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
