            package com.github.catvod.spider.merge.C0.d0;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.C0.d0.z0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0064z0 extends h1 {
                C0064z0() {
                    super("AttributeValue_unquoted", 39, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:37:0x006d  */
                @Override // com.github.catvod.spider.merge.C0.d0.h1
                final void g(Q q, C0014a c0014a) {
                    N n;
                    C0019c0 c0019c0 = h1.c;
                    String strQ = c0014a.q(h1.s0);
                    if (strQ.length() > 0) {
                        q.i.l(strQ);
                    }
                    char cE = c0014a.e();
                    if (cE != 0) {
                        if (cE != ' ') {
                            if (cE != '\"' && cE != '`') {
                                if (cE == 65535) {
                                    q.p(this);
                                } else if (cE != '\t' && cE != '\n' && cE != '\f' && cE != '\r') {
                                    if (cE == '&') {
                                        int[] iArrD = q.d('>', true);
                                        N n2 = q.i;
                                        if (iArrD != null) {
                                            n2.m(iArrD);
                                            return;
                                        } else {
                                            n2.k('&');
                                            return;
                                        }
                                    }
                                    if (cE != '\'') {
                                        switch (cE) {
                                            case '<':
                                            case '=':
                                                q.q(this);
                                                break;
                                            case '>':
                                                q.o();
                                                break;
                                        }
                                    }
                                    q.q(this);
                                }
                                q.u(c0019c0);
                                return;
                            }
                            q.q(this);
                            n = q.i;
                        }
                        q.u(h1.J);
                        return;
                    }
                    q.q(this);
                    n = q.i;
                    cE = 65533;
                    n.k(cE);
                }
            }
