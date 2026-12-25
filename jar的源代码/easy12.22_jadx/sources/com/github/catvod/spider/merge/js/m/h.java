            package com.github.catvod.spider.merge.js.m;

            import java.util.ArrayList;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class h extends IllegalArgumentException {
                public static final String a = g.class.getName();

                @Override // java.lang.Throwable
                public final synchronized Throwable fillInStackTrace() {
                    try {
                        super.fillInStackTrace();
                        StackTraceElement[] stackTrace = getStackTrace();
                        ArrayList arrayList = new ArrayList();
                        for (StackTraceElement stackTraceElement : stackTrace) {
                            if (!stackTraceElement.getClassName().equals(a)) {
                                arrayList.add(stackTraceElement);
                            }
                        }
                        setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                    } catch (Throwable th) {
                        throw th;
                    }
                    return this;
                }
            }
