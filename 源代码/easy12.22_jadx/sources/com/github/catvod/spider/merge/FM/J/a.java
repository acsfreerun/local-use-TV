            package com.github.catvod.spider.merge.FM.J;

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
