            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum I0 extends h1 {
                I0() {
                    super("CommentEnd", 48, null);
                }

                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    G0 g0 = h1.W;
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE == '!') {
                            q.q(this);
                            q.u(h1.Z);
                            return;
                        }
                        if (cE == '-') {
                            q.q(this);
                            q.n.i('-');
                            return;
                        }
                        if (cE != '>') {
                            if (cE != 65535) {
                                q.q(this);
                                I i = q.n;
                                i.j("--");
                                i.i(cE);
                            } else {
                                q.p(this);
                            }
                        }
                        q.m();
                        q.u(c0019c0);
                        return;
                    }
                    q.q(this);
                    I i2 = q.n;
                    i2.j("--");
                    i2.i((char) 65533);
                    q.u(g0);
                }
            }
