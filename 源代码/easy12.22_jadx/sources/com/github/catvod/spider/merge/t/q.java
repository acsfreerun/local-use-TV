            package com.github.catvod.spider.merge.t;

            import com.github.catvod.spider.merge.u.C0333w;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class q extends x<Integer, C0333w> implements B {
                public InterfaceC0309d d;
                protected com.github.catvod.spider.merge.w.k<B, InterfaceC0309d> e;
                public z g;
                public int i;
                public int j;
                public boolean k;
                public int l;
                public int m;
                protected A<?> f = j.a;
                public int h = -1;
                public final com.github.catvod.spider.merge.w.g n = new com.github.catvod.spider.merge.w.g();
                public int o = 0;

                public q(InterfaceC0309d interfaceC0309d) {
                    this.d = interfaceC0309d;
                    this.e = new com.github.catvod.spider.merge.w.k<>(this, interfaceC0309d);
                }

                @Override // com.github.catvod.spider.merge.t.B
                public final int a() {
                    return ((C0333w) this.b).g();
                }

                @Override // com.github.catvod.spider.merge.t.B
                public final A<? extends z> b() {
                    return this.f;
                }

                @Override // com.github.catvod.spider.merge.t.B
                public final InterfaceC0309d getInputStream() {
                    return this.d;
                }

                @Override // com.github.catvod.spider.merge.t.B
                public final int getLine() {
                    return ((C0333w) this.b).h();
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [com.github.catvod.spider.merge.t.A<?>, com.github.catvod.spider.merge.t.j] */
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
                public final z i() {
                    z zVarA = this.f.a(this.e, -1, null, 0, this.d.h(), this.d.h() - 1, ((C0333w) this.b).h(), ((C0333w) this.b).g());
                    this.g = zVarA;
                    return zVarA;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void j(r rVar) {
                    InterfaceC0309d interfaceC0309d = this.d;
                    String strD = interfaceC0309d.d(com.github.catvod.spider.merge.w.h.b(this.h, interfaceC0309d.h()));
                    StringBuilder sbA = com.github.catvod.spider.merge.p026a.a.a("token recognition error at: '");
                    StringBuilder sb = new StringBuilder();
                    for (char c : strD.toCharArray()) {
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
                    sbA.append(sb.toString());
                    sbA.append("'");
                    ((v) d()).d(this, null, this.i, this.j, sbA.toString(), rVar);
                }

                /* JADX WARN: Type inference failed for: r1v14, types: [com.github.catvod.spider.merge.t.A<?>, com.github.catvod.spider.merge.t.j] */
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
                @Override // com.github.catvod.spider.merge.t.B
                public final z nextToken() {
                    int i;
                    InterfaceC0309d interfaceC0309d = this.d;
                    if (interfaceC0309d == null) {
                        throw new IllegalStateException("nextToken requires a non-null input stream.");
                    }
                    interfaceC0309d.c();
                    loop0: while (true) {
                        try {
                            if (this.k) {
                                i();
                                break;
                            }
                            this.g = null;
                            this.l = 0;
                            this.h = this.d.h();
                            this.j = ((C0333w) this.b).g();
                            this.i = ((C0333w) this.b).h();
                            while (true) {
                                this.m = 0;
                                try {
                                    i = ((C0333w) this.b).i(this.d, this.o);
                                } catch (r e) {
                                    j(e);
                                    if (this.d.g(1) != -1) {
                                        ((C0333w) this.b).e(this.d);
                                    }
                                    i = -3;
                                }
                                if (this.d.g(1) == -1) {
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
                                    this.g = this.f.a(this.e, i2, null, this.l, this.h, this.d.h() - 1, this.i, this.j);
                                    break loop0;
                                }
                            }
                        } catch (Throwable th) {
                            this.d.release();
                            throw th;
                        }
                    }
                    z zVar = this.g;
                    this.d.release();
                    return zVar;
                }
            }
