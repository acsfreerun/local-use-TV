            package com.github.catvod.spider.merge.p038m;

            import android.view.View;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            class AuthClickListener implements View.OnClickListener {
                private final Map map;
                private final G parent;

                public AuthClickListener(G g, Map map) {
                    this.parent = g;
                    this.map = map;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    G.b(this.parent, this.map);
                }
            }
