            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.u0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0054u0 extends h1 {
                C0054u0() {
                    super("AfterAttributeName", 35, null);
                }

                /* JADX WARN: Code duplicated, block: B:32:0x0052  */
                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    h1 h1Var;
                    C0019c0 c0019c0 = h1.c;
                    C0052t0 c0052t0 = h1.K;
                    char cE = c0014a.e();
                    if (cE == 0) {
                        q.q(this);
                        q.i.i((char) 65533);
                    } else {
                        if (cE == ' ') {
                            return;
                        }
                        if (cE != '\"' && cE != '\'') {
                            if (cE != '/') {
                                if (cE != 65535) {
                                    if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                                        return;
                                    }
                                    switch (cE) {
                                        case '<':
                                            q.q(this);
                                            q.i.u();
                                            q.i.i(cE);
                                            break;
                                        case '=':
                                            h1Var = h1.M;
                                            break;
                                        case '>':
                                            q.o();
                                            break;
                                        default:
                                            q.i.u();
                                            c0014a.G();
                                            break;
                                    }
                                }
                                q.p(this);
                                q.u(c0019c0);
                                return;
                            }
                            h1Var = h1.R;
                            q.u(h1Var);
                            return;
                        }
                        q.q(this);
                        q.i.u();
                        q.i.i(cE);
                    }
                    q.u(c0052t0);
                }
            }
