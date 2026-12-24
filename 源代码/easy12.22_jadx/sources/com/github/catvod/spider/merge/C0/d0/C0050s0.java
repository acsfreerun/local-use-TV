            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.s0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0050s0 extends h1 {
                C0050s0() {
                    super("BeforeAttributeName", 33, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:31:0x0055  */
                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    C0019c0 c0019c0 = h1.c;
                    C0052t0 c0052t0 = h1.K;
                    char cE = c0014a.e();
                    if (cE == 0) {
                        c0014a.G();
                        q.q(this);
                        q.i.u();
                    } else {
                        if (cE == ' ') {
                            return;
                        }
                        if (cE != '\"' && cE != '\'') {
                            if (cE == '/') {
                                q.u(h1.R);
                                return;
                            }
                            if (cE != 65535) {
                                if (cE == '\t' || cE == '\n' || cE == '\f' || cE == '\r') {
                                    return;
                                }
                                switch (cE) {
                                    case '<':
                                        c0014a.G();
                                        q.q(this);
                                        q.o();
                                        break;
                                    case '=':
                                        q.q(this);
                                        q.i.u();
                                        q.i.i(cE);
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
                        q.q(this);
                        q.i.u();
                        q.i.i(cE);
                    }
                    q.u(c0052t0);
                }
            }
