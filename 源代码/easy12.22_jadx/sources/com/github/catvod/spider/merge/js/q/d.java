            package com.github.catvod.spider.merge.js.q;

            import java.util.ArrayList;
            import java.util.Comparator;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            public abstract class d extends p {
                public final ArrayList a;
                public final ArrayList b;
                public int c;
                public int d;
                public boolean e;

                public d() {
                    this.c = 0;
                    this.d = 0;
                    this.a = new ArrayList();
                    this.b = new ArrayList();
                }

                public d(List list) {
                    this();
                    this.a.addAll(list);
                    g();
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final int a() {
                    return this.d;
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final void e() {
                    ArrayList arrayList = this.a;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((p) obj).e();
                    }
                }

                @Override // com.github.catvod.spider.merge.js.q.p
                public final boolean f() {
                    return this.e;
                }

                public final void g() {
                    ArrayList arrayList = this.a;
                    this.c = arrayList.size();
                    int i = 0;
                    this.d = 0;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        this.d = ((p) obj).a() + this.d;
                    }
                    ArrayList arrayList2 = this.b;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    arrayList2.sort(Comparator.comparingInt(new a()));
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (((p) obj2).f()) {
                            this.e = true;
                            return;
                        }
                    }
                }
            }
