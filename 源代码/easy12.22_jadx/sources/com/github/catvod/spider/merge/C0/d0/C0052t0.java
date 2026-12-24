            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.t0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0052t0 extends h1 {
                C0052t0() {
                    super("AttributeName", 34, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:32:0x0055  */
                /* JADX WARN: Code duplicated, block: B:33:0x0059  */
                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    N n;
                    h1 h1Var;
                    C0019c0 c0019c0 = h1.c;
                    q.i.j(c0014a.q(h1.r0));
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE == ' ') {
                            h1Var = h1.L;
                        } else {
                            if (cE == '\"' || cE == '\'') {
                                q.q(this);
                            } else {
                                if (cE != '/') {
                                    if (cE == 65535) {
                                        q.p(this);
                                    } else {
                                        if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                                            switch (cE) {
                                                case '<':
                                                    q.q(this);
                                                    break;
                                                case '=':
                                                    h1Var = h1.M;
                                                    break;
                                                case '>':
                                                    q.o();
                                                    break;
                                            }
                                        }
                                        h1Var = h1.L;
                                    }
                                    q.u(c0019c0);
                                    return;
                                }
                                h1Var = h1.R;
                            }
                            n = q.i;
                        }
                        q.u(h1Var);
                        return;
                    }
                    q.q(this);
                    n = q.i;
                    cE = 65533;
                    n.i(cE);
                }
            }
