            package com.github.catvod.spider.merge.C0.b0;

            import java.util.Stack;
            
            /* JADX INFO: loaded from: classes.dex */
            final class a extends ThreadLocal<Stack<StringBuilder>> {
                a() {
                }

                @Override // java.lang.ThreadLocal
                protected final Stack<StringBuilder> initialValue() {
                    return new Stack<>();
                }
            }
