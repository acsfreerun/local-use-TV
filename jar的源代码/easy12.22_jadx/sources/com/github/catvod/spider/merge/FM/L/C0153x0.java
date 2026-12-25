            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.FM.L.x0, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            final enum C0153x0 extends j1 {
                C0153x0() {
                    super("BeforeAttributeValue", 36, null);
                }

                /* JADX WARN: Code duplicated, block: B:31:0x004c  */
                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    j1 j1Var;
                    C0116e0 c0116e0 = j1.a;
                    B0 b0 = j1.N;
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF != ' ') {
                            if (cF == '\"') {
                                j1Var = j1.L;
                            } else {
                                if (cF != '`') {
                                    if (cF == 65535) {
                                        t.q(this);
                                    } else {
                                        if (cF == '\t' || cF == '\n' || cF == '\f' || cF == '\r') {
                                            return;
                                        }
                                        if (cF != '&') {
                                            if (cF != '\'') {
                                                switch (cF) {
                                                    case '<':
                                                    case '=':
                                                        t.r(this);
                                                        t.k.m(cF);
                                                        break;
                                                    case '>':
                                                        t.r(this);
                                                        break;
                                                }
                                            } else {
                                                j1Var = j1.M;
                                            }
                                        }
                                        c0107a.P();
                                    }
                                    t.p();
                                    t.v(c0116e0);
                                    return;
                                }
                                t.r(this);
                                t.k.m(cF);
                            }
                            t.v(j1Var);
                            return;
                        }
                        return;
                    }
                    t.r(this);
                    t.k.m((char) 65533);
                    t.v(b0);
                }
            }
