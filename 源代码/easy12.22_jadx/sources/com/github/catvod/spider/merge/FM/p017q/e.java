            package com.github.catvod.spider.merge.FM.p017q;

            import java.util.ArrayList;
            import java.util.Arrays;
            import java.util.List;
            
            /* JADX INFO: loaded from: classes.dex */
            final class e implements h {
                private final ThreadLocal<String> a = new ThreadLocal<>();
                private final List<b> b = new ArrayList();

                e() {
                }

                @Override // com.github.catvod.spider.merge.FM.p017q.h
                public final void a(Object obj) {
                    String strDeepToString;
                    if (obj == null) {
                        strDeepToString = "null";
                    } else if (!obj.getClass().isArray()) {
                        strDeepToString = obj.toString();
                    } else if (obj instanceof boolean[]) {
                        strDeepToString = Arrays.toString((boolean[]) obj);
                    } else if (obj instanceof byte[]) {
                        strDeepToString = Arrays.toString((byte[]) obj);
                    } else if (obj instanceof char[]) {
                        strDeepToString = Arrays.toString((char[]) obj);
                    } else if (obj instanceof short[]) {
                        strDeepToString = Arrays.toString((short[]) obj);
                    } else if (obj instanceof int[]) {
                        strDeepToString = Arrays.toString((int[]) obj);
                    } else if (obj instanceof long[]) {
                        strDeepToString = Arrays.toString((long[]) obj);
                    } else if (obj instanceof float[]) {
                        strDeepToString = Arrays.toString((float[]) obj);
                    } else if (obj instanceof double[]) {
                        strDeepToString = Arrays.toString((double[]) obj);
                    } else {
                        strDeepToString = obj instanceof Object[] ? Arrays.deepToString((Object[]) obj) : "Couldn't find a correct type for the object";
                    }
                    synchronized (this) {
                        strDeepToString.getClass();
                        String str = this.a.get();
                        if (str != null) {
                            this.a.remove();
                        } else {
                            str = null;
                        }
                        c(str, strDeepToString);
                    }
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.q.b>] */
                public final void b(b bVar) {
                    this.b.add(bVar);
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [java.util.ArrayList, java.util.List<com.github.catvod.spider.merge.FM.q.b>] */
                public final synchronized void c(String str, String str2) {
                    boolean z;
                    if (str2 != null) {
                        try {
                            z = str2.length() == 0;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (z) {
                        str2 = "Empty/NULL log message";
                    }
                    for (b bVar : this.b) {
                        bVar.a();
                        bVar.b(str, str2);
                    }
                }

                public final h d(String str) {
                    this.a.set(str);
                    return this;
                }
            }
