            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.v0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0056v0 extends h1 {
                C0056v0() {
                    super("BeforeAttributeValue", 36, null);
                }

                /* JADX WARN: Code duplicated, block: B:33:0x0051  */
                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0019c0 c0019c0 = h1.c;
                    C0064z0 c0064z0 = h1.P;
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE != ' ') {
                            if (cE == '\"') {
                                h1Var = h1.N;
                            } else {
                                if (cE != '`') {
                                    if (cE == 65535) {
                                        q.p(this);
                                    } else {
                                        if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                                            return;
                                        }
                                        if (cE != '&') {
                                            if (cE != '\'') {
                                                switch (cE) {
                                                    case '<':
                                                    case '=':
                                                        q.q(this);
                                                        q.i.k(cE);
                                                        break;
                                                    case '>':
                                                        q.q(this);
                                                        break;
                                                }
                                            } else {
                                                h1Var = h1.O;
                                            }
                                        }
                                        c0014a.G();
                                    }
                                    q.o();
                                    q.u(c0019c0);
                                    return;
                                }
                                q.q(this);
                                q.i.k(cE);
                            }
                            q.u(h1Var);
                            return;
                        }
                        return;
                    }
                    q.q(this);
                    q.i.k((char) 65533);
                    q.u(c0064z0);
                }
            }
