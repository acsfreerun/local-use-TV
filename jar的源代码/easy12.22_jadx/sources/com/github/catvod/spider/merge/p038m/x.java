            package com.github.catvod.spider.merge.p038m;

            import android.content.DialogInterface;
            import com.github.catvod.spider.Init;
            import java.util.Map;
            
            /* JADX INFO: loaded from: classes.dex */
            public final /* synthetic */ class x implements DialogInterface.OnClickListener {
                public final /* synthetic */ int a;
                public final /* synthetic */ G b;
                public final /* synthetic */ Map c;

                public /* synthetic */ x(G g, Map map, int i) {
                    this.a = i;
                    this.b = g;
                    this.c = map;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    switch (this.a) {
                        case 0:
                            G.j(this.b, this.c);
                            break;
                        default:
                            G g = this.b;
                            Map map = this.c;
                            g.getClass();
                            map.put("model", "");
                            map.put("flag", "请输入天翼云盘账号密码");
                            Init.execute(new t(g, map, 1));
                            break;
                    }
                }
            }
