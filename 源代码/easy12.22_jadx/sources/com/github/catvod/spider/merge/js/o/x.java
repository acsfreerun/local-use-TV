            package com.github.catvod.spider.merge.js.o;

            import java.util.Iterator;
            import java.util.NoSuchElementException;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class x implements Iterator {
                public w a;
                public w b;
                public w c;
                public w d;
                public w e;
                public final Class f;

                public x(w wVar, Class cls) {
                    this.f = cls;
                    if (cls.isInstance(wVar)) {
                        this.b = (w) cls.cast(wVar);
                    }
                    this.c = wVar;
                    this.d = wVar;
                    this.a = wVar;
                    this.e = wVar.w();
                }

                public final void a() {
                    w wVar;
                    Class cls;
                    if (this.b != null) {
                        return;
                    }
                    if (this.e != null && this.c.a == null) {
                        this.c = this.d;
                    }
                    w wVarW = this.c;
                    do {
                        wVar = null;
                        if (wVarW.f() > 0) {
                            wVarW = wVarW.e(0);
                        } else {
                            w wVar2 = this.a;
                            wVar2.getClass();
                            if (wVar2 == wVarW) {
                                wVarW = null;
                            } else if (wVarW.o() != null) {
                                wVarW = wVarW.o();
                            } else {
                                do {
                                    wVarW = wVarW.w();
                                    if (wVarW != null) {
                                        w wVar3 = this.a;
                                        wVar3.getClass();
                                        if (wVar3 == wVarW) {
                                        }
                                    }
                                    this.b = wVar;
                                } while (wVarW.o() == null);
                                wVarW = wVarW.o();
                            }
                        }
                        if (wVarW != null) {
                            cls = this.f;
                        }
                        this.b = wVar;
                    } while (!cls.isInstance(wVarW));
                    wVar = (w) cls.cast(wVarW);
                    this.b = wVar;
                }

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    a();
                    return this.b != null;
                }

                @Override // java.util.Iterator
                public final Object next() {
                    a();
                    w wVar = this.b;
                    if (wVar == null) {
                        throw new NoSuchElementException();
                    }
                    this.d = this.c;
                    this.c = wVar;
                    this.e = wVar.w();
                    this.b = null;
                    return wVar;
                }

                @Override // java.util.Iterator
                public final void remove() {
                    this.c.y();
                }
            }
