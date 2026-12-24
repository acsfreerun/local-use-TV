            package com.github.catvod.spider.merge.Z;

            import android.app.Application;
            
            /* JADX INFO: renamed from: com.github.catvod.spider.merge.Z.a, reason: case insensitive filesystem */
            /* JADX INFO: loaded from: classes.dex */
            public final class C0281a {
                private static C0281a b;
                private boolean a = false;

                private C0281a() {
                }

                public static C0281a a() {
                    if (b == null) {
                        synchronized (C0281a.class) {
                            if (b == null) {
                                b = new C0281a();
                            }
                        }
                    }
                    return b;
                }

                public final void b(Application application) {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    application.registerActivityLifecycleCallbacks(new C0282b());
                }
            }
