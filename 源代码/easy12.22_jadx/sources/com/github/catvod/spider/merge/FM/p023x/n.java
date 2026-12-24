            package com.github.catvod.spider.merge.FM.p023x;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class n extends C0207c {
                public n(G g) {
                    super(g);
                }

                /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.x.E>] */
                @Override // com.github.catvod.spider.merge.FM.p023x.C0207c, com.github.catvod.spider.merge.FM.p023x.H
                public final E g(int i) {
                    m();
                    if (i == 0) {
                        return null;
                    }
                    if (i < 0) {
                        return p(-i);
                    }
                    int iN = this.c;
                    for (int i2 = 1; i2 < i; i2++) {
                        int i3 = iN + 1;
                        if (o(i3)) {
                            iN = n(i3);
                        }
                    }
                    return (E) this.b.get(iN);
                }

                @Override // com.github.catvod.spider.merge.FM.p023x.C0207c
                protected final int k(int i) {
                    return n(i);
                }

                /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.x.E>] */
                /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.x.E>] */
                protected final E p(int i) {
                    if (i != 0) {
                        int size = this.c;
                        if (size - i >= 0) {
                            for (int i2 = 1; i2 <= i && size > 0; i2++) {
                                size--;
                                o(size);
                                if (size >= size()) {
                                    size = size() - 1;
                                } else {
                                    while (size >= 0) {
                                        E e = (E) this.b.get(size);
                                        if (e.getType() == -1 || e.e() == 0) {
                                            break;
                                        }
                                        size--;
                                    }
                                }
                            }
                            if (size < 0) {
                                return null;
                            }
                            return (E) this.b.get(size);
                        }
                    }
                    return null;
                }
            }
