            package com.github.catvod.spider.merge.t;

            import com.github.catvod.spider.merge.p027b.C0295x;
            import java.io.Serializable;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class i implements F, Serializable {
                protected int a;
                protected int b;
                protected int c;
                protected int d;
                protected com.github.catvod.spider.merge.w.k<B, InterfaceC0309d> e;
                protected String f;
                protected int g = -1;
                protected int h;
                protected int i;

                public i(com.github.catvod.spider.merge.w.k<B, InterfaceC0309d> kVar, int i, int i2, int i3, int i4) {
                    this.c = -1;
                    this.e = kVar;
                    this.a = i;
                    this.d = i2;
                    this.h = i3;
                    this.i = i4;
                    B b = kVar.a;
                    if (b != null) {
                        this.b = b.getLine();
                        this.c = kVar.a.a();
                    }
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final int a() {
                    return this.c;
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final B b() {
                    return this.e.a;
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final int c() {
                    return this.g;
                }

                @Override // com.github.catvod.spider.merge.t.F
                public final void d(int i) {
                    this.g = i;
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final int e() {
                    return this.d;
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final int getLine() {
                    return this.b;
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final String getText() {
                    int i;
                    String str = this.f;
                    if (str != null) {
                        return str;
                    }
                    InterfaceC0309d interfaceC0309d = this.e.b;
                    if (interfaceC0309d == null) {
                        return null;
                    }
                    int size = interfaceC0309d.size();
                    int i2 = this.h;
                    return (i2 >= size || (i = this.i) >= size) ? "<EOF>" : interfaceC0309d.d(com.github.catvod.spider.merge.w.h.b(i2, i));
                }

                @Override // com.github.catvod.spider.merge.t.z
                public final int getType() {
                    return this.a;
                }

                public final String toString() {
                    String string;
                    if (this.d > 0) {
                        StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a(",channel=");
                        sbA.append(this.d);
                        string = sbA.toString();
                    } else {
                        string = "";
                    }
                    String text = getText();
                    String strReplace = text != null ? text.replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") : "<no text>";
                    String strValueOf = String.valueOf(this.a);
                    StringBuilder sbA2 = com.github.catvod.spider.merge.p026a.a.a("[@");
                    sbA2.append(this.g);
                    sbA2.append(",");
                    sbA2.append(this.h);
                    sbA2.append(":");
                    sbA2.append(this.i);
                    sbA2.append("='");
                    sbA2.append(strReplace);
                    sbA2.append("',<");
                    C0295x.a(sbA2, strValueOf, ">", string, ",");
                    sbA2.append(this.b);
                    sbA2.append(":");
                    sbA2.append(this.c);
                    sbA2.append("]");
                    return sbA2.toString();
                }
            }
