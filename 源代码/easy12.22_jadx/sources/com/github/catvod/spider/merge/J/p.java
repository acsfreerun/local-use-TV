            package com.github.catvod.spider.merge.J;

            import java.lang.annotation.Retention;
            import java.lang.annotation.RetentionPolicy;
            
            /* JADX INFO: loaded from: classes.dex */
            @Retention(RetentionPolicy.RUNTIME)
            public @interface p {
                String[] alternate() default {};

                String value();
            }
