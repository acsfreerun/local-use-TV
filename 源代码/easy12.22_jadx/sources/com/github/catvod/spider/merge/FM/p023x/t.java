            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.A.i;
            import com.github.catvod.spider.merge.FM.A.j;
            import com.github.catvod.spider.merge.FM.A.n;
            import com.github.catvod.spider.merge.FM.L.P;
            import com.github.catvod.spider.merge.FM.p024y.B;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class t extends C<Integer, B> implements G {
                public InterfaceC0208d d;
                protected n<G, InterfaceC0208d> e;
                public E g;
                public int i;
                public int j;
                public boolean k;
                public int l;
                public int m;
                protected F<?> f = C0209e.a;
                public int h = -1;
                public final i n = new i();
                public int o = 0;

                public t(InterfaceC0208d interfaceC0208d) {
                    this.d = interfaceC0208d;
                    this.e = new n<>(this, interfaceC0208d);
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.G
                public final int a() {
                    return ((B) this.b).g();
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.G
                public final InterfaceC0208d b() {
                    return this.d;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.G
                public final F<? extends E> c() {
                    return this.f;
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.G
                public final int getLine() {
                    return ((B) this.b).h();
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [com.github.catvod.spider.merge.FM.x.F<?>, com.github.catvod.spider.merge.FM.x.e] */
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
                public final E j() {
                    E eA = this.f.a(this.e, -1, null, 0, this.d.i(), this.d.i() - 1, ((B) this.b).h(), ((B) this.b).g());
                    this.g = eA;
                    return eA;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void k(u uVar) {
                    InterfaceC0208d interfaceC0208d = this.d;
                    String strE = interfaceC0208d.e(j.b(this.h, interfaceC0208d.i()));
                    StringBuilder sbB = P.b("token recognition error at: '");
                    StringBuilder sb = new StringBuilder();
                    for (char c : strE.toCharArray()) {
                        String strValueOf = String.valueOf(c);
                        if (c == -1) {
                            strValueOf = "<EOF>";
                        } else if (c == 13) {
                            strValueOf = "\\r";
                        } else if (c == 9) {
                            strValueOf = "\\t";
                        } else if (c == 10) {
                            strValueOf = "\\n";
                        }
                        sb.append(strValueOf);
                    }
                    sbB.append(sb.toString());
                    sbB.append("'");
                    ((z) e()).b(this, null, this.i, this.j, sbB.toString(), uVar);
                }

                /* JADX WARN: Type inference failed for: r1v14, types: [com.github.catvod.spider.merge.FM.x.F<?>, com.github.catvod.spider.merge.FM.x.e] */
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
                @Override // com.github.catvod.spider.merge.FM.p023x.G
                public final E nextToken() {
                    int i;
                    InterfaceC0208d interfaceC0208d = this.d;
                    if (interfaceC0208d == null) {
                        throw new IllegalStateException("nextToken requires a non-null input stream.");
                    }
                    interfaceC0208d.d();
                    loop0: while (true) {
                        try {
                            if (this.k) {
                                j();
                                break;
                            }
                            this.g = null;
                            this.l = 0;
                            this.h = this.d.i();
                            this.j = ((B) this.b).g();
                            this.i = ((B) this.b).h();
                            while (true) {
                                this.m = 0;
                                try {
                                    i = ((B) this.b).i(this.d, this.o);
                                } catch (u e) {
                                    k(e);
                                    if (this.d.h(1) != -1) {
                                        ((B) this.b).e(this.d);
                                    }
                                    i = -3;
                                }
                                if (this.d.h(1) == -1) {
                                    this.k = true;
                                }
                                if (this.m == 0) {
                                    this.m = i;
                                }
                                int i2 = this.m;
                                if (i2 == -3) {
                                    break;
                                }
                                if (i2 != -2) {
                                    if (this.g != null) {
                                        break loop0;
                                    }
                                    this.g = this.f.a(this.e, i2, null, this.l, this.h, this.d.i() - 1, this.i, this.j);
                                    break loop0;
                                }
                            }
                        } catch (Throwable th) {
                            this.d.a();
                            throw th;
                        }
                    }
                    E e2 = this.g;
                    this.d.a();
                    return e2;
                }
            }
