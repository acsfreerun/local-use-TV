            package com.github.catvod.spider.merge.y;

            import java.util.Objects;
            
            /* JADX INFO: loaded from: classes.dex */
            public final class d {
                public static void a(StringBuffer stringBuffer, Object obj) {
                    Objects.requireNonNull(obj, new g("object", new Object[0]));
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    stringBuffer.ensureCapacity(hexString.length() + name.length() + stringBuffer.length() + 1);
                    stringBuffer.append(name);
                    stringBuffer.append('@');
                    stringBuffer.append(hexString);
                }
            }
