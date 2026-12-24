            package com.github.catvod.spider.merge.FM.p023x;

            import com.github.catvod.spider.merge.FM.B.b;
            import com.github.catvod.spider.merge.FM.B.c;
            import com.github.catvod.spider.merge.FM.B.f;
            import java.util.ArrayList;
            import java.util.Collections;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public class y extends D {
                public List<b> d;
                public E e;
                public E f;

                public y() {
                }

                public y(y yVar, int i) {
                    super(yVar, i);
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                @Override // com.github.catvod.spider.merge.FM.p023x.D, com.github.catvod.spider.merge.FM.B.b
                public final b c(int i) {
                    ?? r0 = this.d;
                    if (r0 == 0 || i < 0 || i >= r0.size()) {
                        return null;
                    }
                    return (b) this.d.get(i);
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                @Override // com.github.catvod.spider.merge.FM.p023x.D, com.github.catvod.spider.merge.FM.B.b
                public final int d() {
                    ?? r0 = this.d;
                    if (r0 != 0) {
                        return r0.size();
                    }
                    return 0;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                public final <T extends b> T g(T t) {
                    if (this.d == null) {
                        this.d = new ArrayList();
                    }
                    this.d.add(t);
                    return t;
                }

                public void h(c cVar) {
                }

                public void i(c cVar) {
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                public final y j(Class cls) {
                    b bVar;
                    ?? r0 = this.d;
                    if (r0 == 0 || r0.size() <= 0) {
                        bVar = null;
                    } else {
                        for (b bVar2 : this.d) {
                            if (cls.isInstance(bVar2)) {
                                bVar = (b) cls.cast(bVar2);
                            }
                        }
                        bVar = null;
                    }
                    return (y) bVar;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                public final <T extends y> List<T> k(Class<? extends T> cls) {
                    ?? r0 = this.d;
                    if (r0 == 0) {
                        return Collections.emptyList();
                    }
                    ArrayList arrayList = null;
                    for (b bVar : r0) {
                        if (cls.isInstance(bVar)) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(cls.cast(bVar));
                        }
                    }
                    return arrayList == null ? Collections.emptyList() : arrayList;
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.B.b>] */
                public final f l(int i) {
                    ?? r0 = this.d;
                    if (r0 == 0 || r0.size() <= 0) {
                        return null;
                    }
                    for (b bVar : this.d) {
                        if (bVar instanceof f) {
                            f fVar = (f) bVar;
                            if (fVar.a().getType() == i) {
                                return fVar;
                            }
                        }
                    }
                    return null;
                }
            }
