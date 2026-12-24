            package com.github.catvod.spider.merge.FM.G;

            import java.util.TimeZone;
            
            /* JADX INFO: loaded from: classes.dex */
            final class r {
                final TimeZone a;
                final int b;

                r(TimeZone timeZone, boolean z) {
                    this.a = timeZone;
                    this.b = z ? timeZone.getDSTSavings() : 0;
                }
            }
