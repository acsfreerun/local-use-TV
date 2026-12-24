            package com.github.catvod.spider.merge.js.n;

            import com.github.catvod.spider.merge.js.o.p;
            import com.github.catvod.spider.merge.js.o.t;
            import java.lang.ref.SoftReference;
            import java.util.ArrayDeque;
            import java.util.function.Supplier;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class e {
                public final /* synthetic */ byte a = 3;
                public Object b;
                public Object c;

                public /* synthetic */ e() {
                }

                public e(p pVar, t tVar) {
                    this.b = pVar;
                    this.c = tVar;
                }

                public e(com.github.catvod.spider.merge.js.p.a aVar, String str) {
                    aVar.getClass();
                    this.b = aVar.s();
                    this.c = str;
                }

                public e(com.github.catvod.spider.merge.js.p.a aVar, String str, Object[] objArr) {
                    aVar.getClass();
                    this.b = aVar.s();
                    this.c = String.format(str, objArr);
                }

                public e(Supplier supplier) {
                    this.c = supplier;
                    final c cVar = new c((byte) 0);
                    this.b = new ThreadLocal() { // from class: com.github.catvod.spider.merge.js.n.d
                        @Override // java.lang.ThreadLocal
                        public final /* synthetic */ Object initialValue() {
                            return cVar.get();
                        }
                    };
                }

                public void a(char c) {
                    StringBuilder sb = (StringBuilder) this.c;
                    if (sb != null) {
                        sb.append(c);
                        return;
                    }
                    if (((String) this.b) == null) {
                        this.b = String.valueOf(c);
                        return;
                    }
                    StringBuilder sbB = j.b();
                    this.c = sbB;
                    sbB.append((String) this.b);
                    this.b = null;
                    ((StringBuilder) this.c).append(c);
                }

                public void b(String str) {
                    StringBuilder sb = (StringBuilder) this.c;
                    if (sb != null) {
                        sb.append(str);
                        return;
                    }
                    if (((String) this.b) == null) {
                        this.b = str;
                        return;
                    }
                    StringBuilder sbB = j.b();
                    this.c = sbB;
                    sbB.append((String) this.b);
                    this.b = null;
                    ((StringBuilder) this.c).append(str);
                }

                public Object c() {
                    d dVar = (d) this.b;
                    ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) dVar.get()).get();
                    if (arrayDeque == null) {
                        arrayDeque = new ArrayDeque();
                        dVar.set(new SoftReference(arrayDeque));
                    }
                    return !arrayDeque.isEmpty() ? arrayDeque.pop() : ((Supplier) this.c).get();
                }

                public boolean d() {
                    return (((StringBuilder) this.c) == null && ((String) this.b) == null) ? false : true;
                }

                public void e(Object obj) {
                    d dVar = (d) this.b;
                    ArrayDeque arrayDeque = (ArrayDeque) ((SoftReference) dVar.get()).get();
                    if (arrayDeque == null) {
                        arrayDeque = new ArrayDeque();
                        dVar.set(new SoftReference(arrayDeque));
                    }
                    if (arrayDeque.size() < 12) {
                        arrayDeque.push(obj);
                    }
                }

                public void f() {
                    StringBuilder sb = (StringBuilder) this.c;
                    if (sb != null) {
                        String[] strArr = j.a;
                        if (sb.length() <= 8192) {
                            sb.delete(0, sb.length());
                            j.e.e(sb);
                        }
                        this.c = null;
                    }
                    this.b = null;
                }

                public String g() {
                    StringBuilder sb = (StringBuilder) this.c;
                    if (sb == null) {
                        String str = (String) this.b;
                        return str != null ? str : "";
                    }
                    String strL = j.l(sb);
                    this.b = strL;
                    this.c = null;
                    return strL;
                }

                public String toString() {
                    switch (this.a) {
                        case 2:
                            return "<" + ((String) this.b) + ">: " + ((String) this.c);
                        case 3:
                            StringBuilder sb = (StringBuilder) this.c;
                            if (sb != null) {
                                return sb.toString();
                            }
                            String str = (String) this.b;
                            return str != null ? str : "";
                        default:
                            return super.toString();
                    }
                }
            }
