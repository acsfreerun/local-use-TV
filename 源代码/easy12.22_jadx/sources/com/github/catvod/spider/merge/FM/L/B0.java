            package com.github.catvod.spider.merge.FM.L;
            
            /* JADX INFO: loaded from: classes.dex */
            final enum B0 extends j1 {
                B0() {
                    super("AttributeValue_unquoted", 39, null);
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:36:0x0068  */
                @Override // com.github.catvod.spider.merge.FM.L.j1
                final void g(T t, C0107a c0107a) {
                    O o;
                    C0116e0 c0116e0 = j1.a;
                    String strR = c0107a.r(j1.q0);
                    if (strR.length() > 0) {
                        t.k.n(strR);
                    }
                    char cF = c0107a.f();
                    if (cF != 0) {
                        if (cF != ' ') {
                            if (cF != '\"' && cF != '`') {
                                if (cF == 65535) {
                                    t.q(this);
                                } else if (cF != '\t' && cF != '\n' && cF != '\f' && cF != '\r') {
                                    if (cF == '&') {
                                        int[] iArrE = t.e('>', true);
                                        O o2 = t.k;
                                        if (iArrE != null) {
                                            o2.o(iArrE);
                                            return;
                                        } else {
                                            o2.m('&');
                                            return;
                                        }
                                    }
                                    if (cF != '\'') {
                                        switch (cF) {
                                            case '<':
                                            case '=':
                                                t.r(this);
                                                break;
                                            case '>':
                                                t.p();
                                                break;
                                        }
                                    }
                                    t.r(this);
                                }
                                t.v(c0116e0);
                                return;
                            }
                            t.r(this);
                            o = t.k;
                        }
                        t.v(j1.H);
                        return;
                    }
                    t.r(this);
                    o = t.k;
                    cF = 65533;
                    o.m(cF);
                }
            }
